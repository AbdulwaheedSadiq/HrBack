package zhc.go.tz.hrpayroll.web;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.logs.LogRequest;
import zhc.go.tz.hrpayroll.dto.logs.LogResponse;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.ApplicationUser;
import zhc.go.tz.hrpayroll.model.UserLogs;
import zhc.go.tz.hrpayroll.services.UserLogService;
import zhc.go.tz.hrpayroll.services.UserService;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.LogApi;

import javax.validation.Valid;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
public class LogsController implements LogApi {
  @Autowired
  private UserLogService logService;

  @Autowired
  private Mapper mapper;

  @Autowired
  private UserService userService;

  @Autowired
  private Generics generics;

  public LogResponse GenerateResponse(UserLogs log) {
    ModelMapper modelMapper = this.mapper.getModelMapper();
    LogResponse response = (LogResponse) modelMapper.map(log, LogResponse.class);
    return response;
  }

  public List<LogResponse> GenerateResponseList(List<UserLogs> logs) {
    ModelMapper modelMapper = this.mapper.getModelMapper();
    List<LogResponse> response = (List<LogResponse>) logs.stream()
            .map(v -> (LogResponse) modelMapper.map(v, LogResponse.class)).collect(Collectors.toList());
    return response;
  }

  public ResponseEntity<LogResponse> CreateLog(@Valid LogRequest request) throws ResourceNotFoundException {
    Optional<ApplicationUser> user = this.userService.GetUserById(request.getUserId());
    if (!user.isPresent())
      throw new ResourceNotFoundException("User with provided ID [" + request.getUserId() + "] does not exist.");

    DateFormat dateFormat = new SimpleDateFormat("hh.mm aa");
    String dateString = dateFormat.format(new Date()).toString();

    UserLogs log = new UserLogs();
    log.setUserId(request.getUserId());
    log.setAction(request.getAction());
    log.setCreatedDate(LocalDate.now());
    log.setHost(request.getHost());
    log.setCreatedTime(dateString);
    UserLogs savedLog = this.logService.SaveLog(log);
    LogResponse response = GenerateResponse(savedLog);
    return ResponseEntity.ok(response);
  }

  public ResponseEntity<?> GetLogById(Long id) throws ResourceNotFoundException {
    Optional<UserLogs> log = this.logService.GetLogById(id);
    if (!log.isPresent())
      throw new ResourceNotFoundException("Log with provided ID [" + id + "] does not exist.");
    UserLogs l = log.get();
    LogResponse response = GenerateResponse(l);
    return ResponseEntity.ok(response);
  }

  public ResponseEntity<GenericResponse<List<LogResponse>>> GetAllLogs(int page, int size) {
    PageRequest pageRequest = PageRequest.of(page, size);
    List<UserLogs> logs = this.logService.GetAllLogs((Pageable) pageRequest);
    List<LogResponse> r = GenerateResponseList(logs);
    GenericResponse<List<LogResponse>> response = new GenericResponse<List<LogResponse>>();
    response.setTotalItems(logService.GetTotalCount().intValue());
    response.setTotalPages(generics.GetTotalNumberOfPages(logService.GetTotalCount().intValue()));
    response.setData(r);
    return ResponseEntity.ok(response);
  }

  public ResponseEntity<GenericResponse<List<LogResponse>>> GetAllLogsByUser(int page, int size, Long userId)
          throws ResourceNotFoundException {
    Optional<ApplicationUser> user = this.userService.GetUserById(userId);
    if (!user.isPresent())
      throw new ResourceNotFoundException("User with provided ID [" + userId + "] does not exist.");
    PageRequest pageRequest = PageRequest.of(page, size);
    List<UserLogs> logs = this.logService.GetAllLogsByUser(userId, (Pageable) pageRequest);
    List<LogResponse> r = GenerateResponseList(logs);

    GenericResponse<List<LogResponse>> response = new GenericResponse<List<LogResponse>>();
    response.setTotalItems(logService.GetTotalCountByUser(userId).intValue());
    response.setTotalPages(generics.GetTotalNumberOfPages(logService.GetTotalCountByUser(userId).intValue()));
    response.setData(r);
    return ResponseEntity.ok(response);
  }

  public ResponseEntity<GenericResponse<List<LogResponse>>> GetAllLogsByUserAndDate(int page, int size, Long userId,
                                                                                    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                                                    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) throws ResourceNotFoundException {
    Optional<ApplicationUser> user = this.userService.GetUserById(userId);
    if (!user.isPresent())
      throw new ResourceNotFoundException("User with provided ID [" + userId + "] does not exist.");
    PageRequest pageRequest = PageRequest.of(page, size);
    List<UserLogs> logs = this.logService.GetAllLogsByDateAndUser(userId, startDate, endDate, (Pageable) pageRequest);
    List<LogResponse> r = GenerateResponseList(logs);
    GenericResponse<List<LogResponse>> response = new GenericResponse<List<LogResponse>>();
    response.setTotalItems(logService.GetTotalCountByUserAndDate(userId, startDate, endDate).intValue());
    response.setTotalPages(
            generics.GetTotalNumberOfPages(logService.GetTotalCountByUserAndDate(userId, startDate, endDate).intValue()));
    response.setData(r);
    return ResponseEntity.ok(response);
  }

  public ResponseEntity<GenericResponse<List<LogResponse>>> GetAllLogsByDate(int page, int size,
                                                                             @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                                             @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
    PageRequest pageRequest = PageRequest.of(page, size);
    List<UserLogs> logs = this.logService.GetAllLogsByDate(startDate, endDate, (Pageable) pageRequest);
    List<LogResponse> r = GenerateResponseList(logs);
    GenericResponse<List<LogResponse>> response = new GenericResponse<List<LogResponse>>();
    response.setTotalItems(logService.GetTotalCountByDate(startDate, endDate).intValue());
    response
            .setTotalPages(generics.GetTotalNumberOfPages(logService.GetTotalCountByDate(startDate, endDate).intValue()));
    response.setData(r);
    return ResponseEntity.ok(response);
  }
}
