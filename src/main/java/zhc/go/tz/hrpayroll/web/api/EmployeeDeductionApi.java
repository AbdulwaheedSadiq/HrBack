package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.employee_deduction.EmployeeDeductionRequestDto;
import zhc.go.tz.hrpayroll.dto.employee_deduction.EmployeeDeductionResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.utils.GenericResponse;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/employeeDeduction")
@Api(value = "Employee Employee Deduction", description = "Manage Employee Deduction on the web")
public interface EmployeeDeductionApi {
    @ApiOperation(value = "Create Employee Deduction", notes = "Create Employee Deduction ")
    @RequestMapping(value = "", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
    public ResponseEntity<EmployeeDeductionResponseDto> Create(@Valid @RequestBody EmployeeDeductionRequestDto request) throws ResourceNotFoundException;

    @ApiOperation(value = "View All Employee Deduction", notes = "View All Employee Deduction")
    @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<EmployeeDeductionResponseDto>>> GetAll(@RequestParam(defaultValue = "0", required = false) int page, @RequestParam(defaultValue = "10", required = false) int size);

    @ApiOperation(value = "Get Employee Deduction By Id", notes = "Get Employee Deduction By Id")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<EmployeeDeductionResponseDto> GetById(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Get Employee Deduction By Employee Id", notes = "Get Employee Deduction By Employee Id")
    @RequestMapping(value = "/empDeduction/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<EmployeeDeductionResponseDto>>> GetByEmployeeId(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Update Employee Deduction", notes = "Employee Deduction")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> Update(@Valid @RequestBody EmployeeDeductionRequestDto request, @PathVariable Long id)
            throws ResourceNotFoundException;
}
