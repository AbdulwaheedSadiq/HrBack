package zhc.go.tz.hrpayroll.web;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.users.*;
import zhc.go.tz.hrpayroll.enums.UserRoleEnum;
import zhc.go.tz.hrpayroll.enums.UserStatusEnum;
import zhc.go.tz.hrpayroll.enums.ZoneEnum;
import zhc.go.tz.hrpayroll.exceptions.*;
import zhc.go.tz.hrpayroll.model.ApplicationUser;
import zhc.go.tz.hrpayroll.model.UserLogs;
import zhc.go.tz.hrpayroll.services.NotificationService;
import zhc.go.tz.hrpayroll.services.UserLogService;
import zhc.go.tz.hrpayroll.services.UserService;
import zhc.go.tz.hrpayroll.utils.*;
import zhc.go.tz.hrpayroll.web.api.UserApi;


import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
public class UserController implements UserApi {

    @Autowired
    private UserService userService;

    @Autowired
    private RandomPasswordGenerator passGen;

    @Autowired
    private PasswordEncoder pass;

    @Autowired
    private Mapper mapper;

    @Autowired
    private SmsBuilder sms;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private Generics generics;

    @Autowired
    private UserLogService logService;

    @Autowired
    private HttpServletRequest http;

    @Override
    public ResponseEntity<UserResponseDto> CreateUserAccount(@Valid UserRequestDto request)
            throws EmailExistsException {

        Optional<ApplicationUser> usr = userService.GetUserByEmail(request.getEmail());
        if (usr.isPresent()) {
            throw new EmailExistsException("User with provided email [" + request.getEmail() + "] already exist.");
        }

        ModelMapper modelMapper = mapper.getModelMapper();
        ApplicationUser user = modelMapper.map(request, ApplicationUser.class);
        user.setUserStatus(UserStatusEnum.INACTIVE);
        user.setCreatedDate(LocalDate.now());
        String generatedOtp = passGen.generateRandomNumbers(6);
        user.setOtp(generatedOtp);
        ApplicationUser savedUser = userService.SaveUser(user);
        String message = sms.NewUserRegistrationSMS(savedUser);
        String mobile = savedUser.getMobile();

        notificationService.SendSMSToQueue(message, mobile);
        notificationService.SendEmailToQueue(message, "ZHC USER CREDENTIALS", savedUser.getEmail());


        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Registered new User with the ID " + user.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        UserResponseDto response = modelMapper.map(savedUser, UserResponseDto.class);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<UserResponseDto> ActivateAccount(@Valid AccountActivationDto request)
            throws ResourceNotFoundException, InvalidOtpException {
        Optional<ApplicationUser> usr = userService.GetUserByEmail(request.getEmail());
        if (!usr.isPresent()) {
            throw new ResourceNotFoundException(
                    "User with provided email [" + request.getEmail() + "] does not exist.");
        }

        ApplicationUser user = usr.get();
        String userOtp = user.getOtp();
        String otp = request.getOtp();
        if (userOtp.equals(otp) == true) {
            String password = request.getPassword();
            String password_key = pass.getSaltvalue(30);
            String encrypted_password = pass.generateSecurePassword(password, password_key);

            user.setPassword(encrypted_password);
            user.setPasswordKey(password_key);
            user.setUserStatus(UserStatusEnum.ACTIVE);
            user.setOtp("null");
            ApplicationUser savedUser = userService.SaveUser(user);


            UserLogs log = new UserLogs();
            log.setUserId(savedUser.getId());
            log.setAction("Activated User Account");
            log.setCreatedDate(LocalDate.now());
            log.setHost(http.getRemoteHost());
            log.setCreatedTime(LocalTime.now().toString());
            logService.SaveLog(log);

            ModelMapper modelMapper = mapper.getModelMapper();
            UserResponseDto response = modelMapper.map(savedUser, UserResponseDto.class);
            return ResponseEntity.ok(response);
        } else {
            throw new InvalidOtpException("Invalid OTP for the user");

        }
    }

    @Override
    public ResponseEntity<UserResponseDto> UserLogin(@Valid LoginDto request)
            throws ResourceNotFoundException, LoginFailedException, InActiveUserException {
        Optional<ApplicationUser> usr = userService.GetUserByEmail(request.getEmail());
        if (!usr.isPresent()) {
            throw new ResourceNotFoundException(

                    "User with provided email [" + request.getEmail() + "] does not exist.");
        }

        if (usr.get().getUserStatus() != UserStatusEnum.ACTIVE) {
            throw new InActiveUserException(
                    "User with provided email [" + request.getEmail() + "] is INACTIVE. Contact your Administrator");
        }
        ApplicationUser u = usr.get();
        String encrypted_password = u.getPassword();
        String password_key = u.getPasswordKey();

        Boolean login = pass.verifyUserPassword(request.getPassword(), encrypted_password, password_key);

        if (login == false) {
            throw new LoginFailedException("Invalid Credentials");
        } else {

            UserLogs log = new UserLogs();
            log.setUserId(u.getId());
            log.setAction("Successful Login");
            log.setCreatedDate(LocalDate.now());
            log.setHost(http.getRemoteHost());
            log.setCreatedTime(LocalTime.now().toString());
            logService.SaveLog(log);
            ModelMapper modelMapper = mapper.getModelMapper();
            UserResponseDto response = modelMapper.map(u, UserResponseDto.class);
            return ResponseEntity.ok(response);
        }

    }

    @Override
    public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetAllUsers(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<ApplicationUser> users = userService.GetAllUsers(pageRequest);
        ModelMapper modelMapper = mapper.getModelMapper();
        List<UserResponseDto> r = users.stream().map(v -> modelMapper.map(v, UserResponseDto.class))
                .collect(Collectors.toList());

        GenericResponse<List<UserResponseDto>> response = new GenericResponse<List<UserResponseDto>>();
        Integer items = userService.GetTotalCount().intValue();
        response.setTotalItems(items);
        response.setTotalPages(generics.GetTotalNumberOfPages(items));
        response.setData(r);


        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<?> GetUserById(Long id) throws ResourceNotFoundException {
        Optional<ApplicationUser> user = userService.GetUserById(id);

        if (!user.isPresent()) {
            throw new ResourceNotFoundException("User with provided ID [" + id + "] does not exist.");
        }
        ModelMapper modelMapper = mapper.getModelMapper();
        UserResponseDto response = modelMapper.map(user.get(), UserResponseDto.class);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<?> ChangePassword(@Valid ChangePasswordDto request)
            throws ResourceNotFoundException, InvalidPasswordException {
        Optional<ApplicationUser> usr = userService.GetUserByEmail(request.getEmail());
        if (!usr.isPresent()) {
            throw new ResourceNotFoundException(
                    "User with provided Email [" + request.getEmail() + "] does not exist.");
        }
        ApplicationUser user = usr.get();

        String encrypted_password = user.getPassword();
        String password_key = user.getPasswordKey();

        Boolean isPasswordOk = pass.verifyUserPassword(request.getOldPassword(), encrypted_password, password_key);
        if (isPasswordOk == false) {
            throw new InvalidPasswordException("User password provided does not match.");
        } else {

            String encrypted_pass = pass.generateSecurePassword(request.getNewPassword(), password_key);
            user.setPassword(encrypted_pass);
            ApplicationUser u = userService.SaveUser(user);


            UserLogs log = new UserLogs();
            log.setUserId(u.getId());
            log.setAction("Changed Password");
            log.setCreatedDate(LocalDate.now());
            log.setHost(http.getRemoteHost());
            log.setCreatedTime(LocalTime.now().toString());
            logService.SaveLog(log);


            ModelMapper modelMapper = mapper.getModelMapper();
            UserResponseDto response = modelMapper.map(u, UserResponseDto.class);
            return ResponseEntity.ok(response);
        }

    }

    @Override
    public ResponseEntity<?> ResetPassword(@Valid ResetPasswordDto request) throws ResourceNotFoundException {
        Optional<ApplicationUser> usr = userService.GetUserByEmail(request.getEmail());
        if (!usr.isPresent()) {
            throw new ResourceNotFoundException(
                    "User with provided Username [" + request.getEmail() + "] does not exist.");
        }

        ApplicationUser user = usr.get();

        String generatedOtp = passGen.generateRandomNumbers(6);

        user.setUserStatus(UserStatusEnum.INACTIVE);
        user.setPassword("null");
        user.setPasswordKey("null");
        user.setOtp(generatedOtp);
        ApplicationUser u = userService.SaveUser(user);

        String msg = sms.ForgotPasswordSMS(u);
        notificationService.SendSMSToQueue(msg, u.getMobile());
        notificationService.SendEmailToQueue(msg, "PASSWORD RESET OTP", u.getEmail());


        UserLogs log = new UserLogs();
        log.setUserId(u.getId());
        log.setAction("Reset Password");
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);


        ModelMapper modelMapper = mapper.getModelMapper();
        UserResponseDto response = modelMapper.map(u, UserResponseDto.class);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<?> DeActivateAccount(@Valid AccountDeActivationDto request) throws ResourceNotFoundException {
        Optional<ApplicationUser> usr = userService.GetUserByEmail(request.getEmail());
        if (!usr.isPresent()) {
            throw new ResourceNotFoundException(
                    "User with provided Username [" + request.getEmail() + "] does not exist.");
        }

        ApplicationUser user = usr.get();
        user.setUserStatus(request.getUserStatus());
        ApplicationUser savedUser = userService.SaveUser(user);


        UserLogs log = new UserLogs();
        log.setUserId(savedUser.getId());
        log.setAction("Activated/DeActivated User");
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        ModelMapper modelMapper = mapper.getModelMapper();
        UserResponseDto response = modelMapper.map(savedUser, UserResponseDto.class);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<?> UpdateUser(@Valid UserRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<ApplicationUser> usr = userService.GetUserById(id);
        if (!usr.isPresent()) {
            throw new ResourceNotFoundException("User with provided ID [" + id + "] does not exist.");
        }

        ApplicationUser u = usr.get();
        u.setEmail(request.getEmail());
        u.setEmployeeNumber(request.getEmployeeNumber());
        u.setFullname(request.getFullname());
        u.setMobile(request.getMobile());
        u.setUserRole(request.getUserRole());
        u.setZone(request.getZone());
        ApplicationUser savedUser = userService.SaveUser(u);


        UserLogs log = new UserLogs();
        log.setUserId(u.getId());
        log.setAction("Updated User with the ID "+ savedUser.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);
        ModelMapper modelMapper = mapper.getModelMapper();
        UserResponseDto response = modelMapper.map(savedUser, UserResponseDto.class);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetUserListByZone(int page, int size,
                                                                                    ZoneEnum zone) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<ApplicationUser> users = userService.GetAllUserByZone(zone, pageRequest);
        ModelMapper modelMapper = mapper.getModelMapper();
        List<UserResponseDto> r = users.stream().map(v -> modelMapper.map(v, UserResponseDto.class))
                .collect(Collectors.toList());

        GenericResponse<List<UserResponseDto>> response = new GenericResponse<List<UserResponseDto>>();
        Integer items = userService.GetTotalCountByZone(zone).intValue();
        response.setTotalItems(items);
        response.setTotalPages(generics.GetTotalNumberOfPages(items));
        response.setData(r);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetUserListByStatus(int page, int size,
                                                                                      UserStatusEnum status) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<ApplicationUser> users = userService.GetAllUserByStatus(status, pageRequest);
        ModelMapper modelMapper = mapper.getModelMapper();
        List<UserResponseDto> r = users.stream().map(v -> modelMapper.map(v, UserResponseDto.class))
                .collect(Collectors.toList());

        GenericResponse<List<UserResponseDto>> response = new GenericResponse<List<UserResponseDto>>();
        Integer items = userService.GetTotalCountByStatus(status).intValue();
        response.setTotalItems(items);
        response.setTotalPages(generics.GetTotalNumberOfPages(items));
        response.setData(r);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetUserListByRole(int page, int size,
                                                                                    UserRoleEnum role) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<ApplicationUser> users = userService.GetAllUserByRole(role, pageRequest);
        ModelMapper modelMapper = mapper.getModelMapper();
        List<UserResponseDto> r = users.stream().map(v -> modelMapper.map(v, UserResponseDto.class))
                .collect(Collectors.toList());
        GenericResponse<List<UserResponseDto>> response = new GenericResponse<List<UserResponseDto>>();
        Integer items = userService.GetTotalCountByRole(role).intValue();
        response.setTotalItems(items);
        response.setTotalPages(generics.GetTotalNumberOfPages(items));
        response.setData(r);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetUserListByRoleAndZone(int page, int size,
                                                                                           UserRoleEnum role, ZoneEnum zone) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<ApplicationUser> users = userService.GetAllUserByRoleAndZone(role, zone, pageRequest);
        ModelMapper modelMapper = mapper.getModelMapper();
        List<UserResponseDto> r = users.stream().map(v -> modelMapper.map(v, UserResponseDto.class))
                .collect(Collectors.toList());
        GenericResponse<List<UserResponseDto>> response = new GenericResponse<List<UserResponseDto>>();
        Integer items = userService.GetTotalCountByRoleAndZone(role, zone).intValue();
        response.setTotalItems(items);
        response.setTotalPages(generics.GetTotalNumberOfPages(items));
        response.setData(r);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetUserListByRoleAndStatus(int page, int size,
                                                                                             UserRoleEnum role,
                                                                                             UserStatusEnum status) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<ApplicationUser> users = userService.GetAllUserByRoleAndStatus(role, status, pageRequest);
        ModelMapper modelMapper = mapper.getModelMapper();
        List<UserResponseDto> r = users.stream().map(v -> modelMapper.map(v, UserResponseDto.class))
                .collect(Collectors.toList());
        GenericResponse<List<UserResponseDto>> response = new GenericResponse<List<UserResponseDto>>();
        Integer items = userService.GetTotalCountByRoleAndStatus(role, status).intValue();
        response.setTotalItems(items);
        response.setTotalPages(generics.GetTotalNumberOfPages(items));
        response.setData(r);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetUserListByRoleAndStatusAndZone(int page, int size,
                                                                                                    UserRoleEnum role,
                                                                                                    UserStatusEnum status, ZoneEnum zone) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<ApplicationUser> users = userService.GetAllUserByRoleAndStatusAndZone(role, status, zone, pageRequest);
        ModelMapper modelMapper = mapper.getModelMapper();
        List<UserResponseDto> r = users.stream().map(v -> modelMapper.map(v, UserResponseDto.class))
                .collect(Collectors.toList());

        GenericResponse<List<UserResponseDto>> response = new GenericResponse<List<UserResponseDto>>();
        Integer items = userService.GetTotalCountByRoleAndZoneAndStatus(role,zone, status).intValue();
        response.setTotalItems(items);
        response.setTotalPages(generics.GetTotalNumberOfPages(items));
        response.setData(r);
        return ResponseEntity.ok(response);
    }

}
