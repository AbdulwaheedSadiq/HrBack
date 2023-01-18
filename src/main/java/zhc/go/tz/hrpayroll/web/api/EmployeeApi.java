package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceRequestDto;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceResponseDto;
import zhc.go.tz.hrpayroll.dto.employee.EmployeeRequestDto;
import zhc.go.tz.hrpayroll.dto.employee.EmployeeResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.utils.GenericResponse;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/employee")
@Api(value = "Employee Management", description = "Manage Employee on the web")
public interface EmployeeApi {

    @ApiOperation(value = "Create Employee", notes = "Create Employee")
    @RequestMapping(value = "", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
    public ResponseEntity<EmployeeResponseDto> Create(@Valid @RequestBody EmployeeRequestDto request);


    @ApiOperation(value = "View All Employees", notes = "View All Employees")
    @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<EmployeeResponseDto>>> GetAll(@RequestParam(defaultValue = "0", required = false) int page, @RequestParam(defaultValue = "10", required = false) int size);

    @ApiOperation(value = "Get Employee By Id", notes = "Get Employee By Id")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<EmployeeResponseDto> GetById(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Update Employee", notes = "Employee")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> Update(@Valid @RequestBody EmployeeRequestDto request, @PathVariable Long id)
            throws ResourceNotFoundException;
}
