package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.salary_details.SalaryDetailsRequestDto;
import zhc.go.tz.hrpayroll.dto.salary_details.SalaryDetailsResponseDto;
import zhc.go.tz.hrpayroll.dto.salary_scale.SalaryScaleRequestDto;
import zhc.go.tz.hrpayroll.dto.salary_scale.SalaryScaleResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.utils.GenericResponse;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/salaryDetails")
@Api(value = "Salary Details Management", description = "Manage Details scale on the web")
public interface SalaryDetailsApi {

    @ApiOperation(value = "Create Salary Details", notes = "Create Salary Details")
    @RequestMapping(value = "", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
    public ResponseEntity<SalaryDetailsResponseDto> Create(@Valid @RequestBody SalaryDetailsRequestDto request) throws ResourceNotFoundException;

    @ApiOperation(value = "View All Salary Details", notes = "View All Salary Details")
    @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<SalaryDetailsResponseDto>>> GetAll(@RequestParam(defaultValue = "0", required = false) int page, @RequestParam(defaultValue = "10", required = false) int size);

    @ApiOperation(value = "Get Salary Details By Id", notes = "Get Salary Details By Id")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<SalaryDetailsResponseDto> GetById(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Get Salary Details By Employee Id", notes = "Get Salary Details By Employee Id")
    @RequestMapping(value = "/EmpSalary/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<SalaryDetailsResponseDto>>> GetSalaryByEmployeeId(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Update Salary Details", notes = "Salary Details")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> Update(@Valid @RequestBody SalaryDetailsRequestDto request, @PathVariable Long id)
            throws ResourceNotFoundException;
}
