package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.employee.EmployeeRequestDto;
import zhc.go.tz.hrpayroll.dto.employee.EmployeeResponseDto;
import zhc.go.tz.hrpayroll.dto.employee_allowance.EmployeeAllowanceRequestDto;
import zhc.go.tz.hrpayroll.dto.employee_allowance.EmployeeAllowanceResponceDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.utils.GenericResponse;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/employeeAllowance")
@Api(value = "Employee Employee Allowance", description = "Manage Employee Allowance on the web")
public interface EmployeeAllowanceApi {
    @ApiOperation(value = "Create Employee Allowance", notes = "Create Employee Allowance ")
    @RequestMapping(value = "", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
    public ResponseEntity<EmployeeAllowanceResponceDto> Create(@Valid @RequestBody EmployeeAllowanceRequestDto request) throws ResourceNotFoundException;

    @ApiOperation(value = "View All Employee Allowance", notes = "View All Employee Allowance")
    @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<EmployeeAllowanceResponceDto>>> GetAll(@RequestParam(defaultValue = "0", required = false) int page, @RequestParam(defaultValue = "10", required = false) int size);

    @ApiOperation(value = "Get Employee Allowance By Id", notes = "Get Employee Allowance By Id")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<EmployeeAllowanceResponceDto> GetById(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Get Employee Allowance By Employee Id", notes = "Get Employee Allowance By Employee Id")
    @RequestMapping(value = "/empAllowance/{id}", method = RequestMethod.GET, produces = "application/json")
    ResponseEntity<GenericResponse<List<EmployeeAllowanceResponceDto>>> GetByEmployeeId(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Update Employee Allowance", notes = "Employee Allowance")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> Update(@Valid @RequestBody EmployeeAllowanceRequestDto request, @PathVariable Long id)
            throws ResourceNotFoundException;
}
