package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.users.*;
import zhc.go.tz.hrpayroll.enums.UserRoleEnum;
import zhc.go.tz.hrpayroll.enums.UserStatusEnum;
import zhc.go.tz.hrpayroll.enums.ZoneEnum;
import zhc.go.tz.hrpayroll.exceptions.*;
import zhc.go.tz.hrpayroll.utils.GenericResponse;


import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/users")
@Api(value = "User Management", description = "Manage Users on the web")
public interface UserApi {
        @ApiOperation(value = "Create User Account", notes = "Create User Account")
        @RequestMapping(value = "/", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
        public ResponseEntity<UserResponseDto> CreateUserAccount(@Valid @RequestBody UserRequestDto request)
                throws EmailExistsException;

        @ApiOperation(value = "Activate Account", notes = "Activate Account")
        @RequestMapping(value = "/activate/", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
        public ResponseEntity<UserResponseDto> ActivateAccount(@Valid @RequestBody AccountActivationDto request)
                throws ResourceNotFoundException, InvalidOtpException;

        @ApiOperation(value = "User Login", notes = "User Login")
        @RequestMapping(value = "/login", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
        public ResponseEntity<UserResponseDto> UserLogin(@Valid @RequestBody LoginDto request)
                throws ResourceNotFoundException, LoginFailedException, InActiveUserException;

        @ApiOperation(value = "View All Users", notes = "View All Users")
        @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
        public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetAllUsers(@RequestParam(defaultValue = "0", required = false) int page,
                                                                                  @RequestParam(defaultValue = "10", required = false) int size);

        @ApiOperation(value = "Get User By Id", notes = "Get User By Id")
        @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
        public ResponseEntity<?> GetUserById(@PathVariable Long id) throws ResourceNotFoundException;

        @ApiOperation(value = "Change Password", notes = "Change Password")
        @RequestMapping(value = "/change-password", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
        public ResponseEntity<?> ChangePassword(@Valid @RequestBody ChangePasswordDto request)
                throws ResourceNotFoundException, InvalidPasswordException;

        @ApiOperation(value = "Reset Password", notes = "Reset Password")
        @RequestMapping(value = "/reset-password", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
        public ResponseEntity<?> ResetPassword(@Valid @RequestBody ResetPasswordDto request)
                throws ResourceNotFoundException;

        @ApiOperation(value = "Suspend Account", notes = "Suspend Account")
        @RequestMapping(value = "/de-activate/", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
        public ResponseEntity<?> DeActivateAccount(@Valid @RequestBody AccountDeActivationDto request)
                throws ResourceNotFoundException;

        @ApiOperation(value = "Update User  Account", notes = "Update User Account")
        @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
        public ResponseEntity<?> UpdateUser(@Valid @RequestBody UserRequestDto request, @PathVariable Long id)
                throws ResourceNotFoundException;

        @ApiOperation(value = "Get User By Zone", notes = "Get User By Zone")
        @RequestMapping(value = "zone/", method = RequestMethod.GET, produces = "application/json")
        public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetUserListByZone(@RequestParam(defaultValue = "0", required = false) int page,
                                                                                        @RequestParam(defaultValue = "10", required = false) int size,@RequestParam ZoneEnum zone);

        @ApiOperation(value = "Get User By Status", notes = "Get User By Zone")
        @RequestMapping(value = "status/", method = RequestMethod.GET, produces = "application/json")
        public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetUserListByStatus(@RequestParam(defaultValue = "0", required = false) int page,
                                                                                          @RequestParam(defaultValue = "10", required = false) int size,@RequestParam UserStatusEnum status);

        @ApiOperation(value = "Get User By Role", notes = "Get User By Role")
        @RequestMapping(value = "role/", method = RequestMethod.GET, produces = "application/json")
        public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetUserListByRole(@RequestParam(defaultValue = "0", required = false) int page,
                                                                                        @RequestParam(defaultValue = "10", required = false) int size,@RequestParam UserRoleEnum role);

        @ApiOperation(value = "Get User By Role And Zone", notes = "Get User By Role And Zone")
        @RequestMapping(value = "role_and_zone/", method = RequestMethod.GET, produces = "application/json")
        public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetUserListByRoleAndZone(@RequestParam(defaultValue = "0", required = false) int page,
                                                                                               @RequestParam(defaultValue = "10", required = false) int size,@RequestParam UserRoleEnum role,@RequestParam ZoneEnum zone);

        @ApiOperation(value = "Get User By Role And Status", notes = "Get User By Role And Status")
        @RequestMapping(value = "role_and_status/", method = RequestMethod.GET, produces = "application/json")
        public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetUserListByRoleAndStatus(@RequestParam(defaultValue = "0", required = false) int page,
                                                                                                 @RequestParam(defaultValue = "10", required = false) int size,@RequestParam UserRoleEnum role,@RequestParam UserStatusEnum status);

        @ApiOperation(value = "Get User By Role And Status And Zone", notes = "Get User By Role And Status And Zone")
        @RequestMapping(value = "role_and_status_and_zone/", method = RequestMethod.GET, produces = "application/json")
        public ResponseEntity<GenericResponse<List<UserResponseDto>>> GetUserListByRoleAndStatusAndZone(@RequestParam(defaultValue = "0", required = false) int page,
                                                                                                        @RequestParam(defaultValue = "10", required = false) int size,@RequestParam UserRoleEnum role,@RequestParam UserStatusEnum status,@RequestParam ZoneEnum zone);

}
