package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.logs.LogRequest;
import zhc.go.tz.hrpayroll.dto.logs.LogResponse;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.utils.GenericResponse;


import javax.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@RequestMapping({"/logs"})
@Api(value = "Logs Management", description = "Manage Logs on the web")
public interface LogApi {
  @ApiOperation(value = "Create Log", notes = "Create Log")
  @RequestMapping(value = {"/"}, method = {RequestMethod.POST}, produces = {"application/json"}, consumes = {"application/json"})
  public ResponseEntity<LogResponse> CreateLog(@Valid @RequestBody LogRequest paramLogRequest) throws ResourceNotFoundException;

  @ApiOperation(value = "Get Log By Id", notes = "Get Log By Id")
  @RequestMapping(value = {"/{id}"}, method = {RequestMethod.GET}, produces = {"application/json"})
  public ResponseEntity<?> GetLogById(@PathVariable Long paramLong) throws ResourceNotFoundException;

  @ApiOperation(value = "View All Logs", notes = "View All Logs")
  @RequestMapping(value = {"/"}, method = {RequestMethod.GET}, produces = {"application/json"})
  public ResponseEntity<GenericResponse<List<LogResponse>>> GetAllLogs(@RequestParam(defaultValue = "0", required = false) int paramInt1, @RequestParam(defaultValue = "10", required = false) int paramInt2);

  @ApiOperation(value = "View All Logs By User", notes = "View All Logs By User")
  @RequestMapping(value = {"/user"}, method = {RequestMethod.GET}, produces = {"application/json"})
  public ResponseEntity<GenericResponse<List<LogResponse>>> GetAllLogsByUser(@RequestParam(defaultValue = "0", required = false) int paramInt1, @RequestParam(defaultValue = "10", required = false) int paramInt2, @RequestParam Long paramLong) throws ResourceNotFoundException;

  @ApiOperation(value = "View All Logs By User And Date", notes = "View All Logs By User And Date")
  @RequestMapping(value = {"/user-date"}, method = {RequestMethod.GET}, produces = {"application/json"})
  public ResponseEntity<GenericResponse<List<LogResponse>>> GetAllLogsByUserAndDate(@RequestParam(defaultValue = "0", required = false) int paramInt1, @RequestParam(defaultValue = "10", required = false) int paramInt2, @RequestParam Long paramLong, @RequestParam LocalDate paramLocalDate1, @RequestParam LocalDate paramLocalDate2) throws ResourceNotFoundException;

  @ApiOperation(value = "View All Logs By Date", notes = "View All Logs By Date")
  @RequestMapping(value = {"/date"}, method = {RequestMethod.GET}, produces = {"application/json"})
  public ResponseEntity<GenericResponse<List<LogResponse>>> GetAllLogsByDate(@RequestParam(defaultValue = "0", required = false) int paramInt1, @RequestParam(defaultValue = "10", required = false) int paramInt2, @RequestParam LocalDate paramLocalDate1, @RequestParam LocalDate paramLocalDate2);
}
