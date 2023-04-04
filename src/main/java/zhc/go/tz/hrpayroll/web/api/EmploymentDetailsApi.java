package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.bank_details.BankDetailsResponseDto;
import zhc.go.tz.hrpayroll.dto.employment_details.EmploymentDetailsRequestDto;
import zhc.go.tz.hrpayroll.dto.employment_details.EmploymentDetailsResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.utils.GenericResponse;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/employeeDetails")
@Api(value = "Employee Employee Details", description = "Manage Employee Details on the web")
public interface EmploymentDetailsApi {

    @ApiOperation(value = "Create Employee Details", notes = "Create Employee Details ")
    @RequestMapping(value = "", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
    public ResponseEntity<EmploymentDetailsResponseDto> Create(@Valid @RequestBody EmploymentDetailsRequestDto request) throws ResourceNotFoundException;

    @ApiOperation(value = "View All Employee Details", notes = "View All Employee Details")
    @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<EmploymentDetailsResponseDto>>> GetAll(@RequestParam(defaultValue = "0", required = false) int page, @RequestParam(defaultValue = "10", required = false) int size);

    @ApiOperation(value = "View All Employee Details By Employee", notes = "View All Employee Details By Employee")
    @RequestMapping(value = "empDetails/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<EmploymentDetailsResponseDto>>> GetEmployeeEmploymentDetails(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Get Employee Details By Id", notes = "Get Employee Details By Id")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<EmploymentDetailsResponseDto> GetById(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Update Employee Details", notes = "Employee Details")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> Update(@Valid @RequestBody EmploymentDetailsRequestDto request, @PathVariable Long id)
            throws ResourceNotFoundException;
}
