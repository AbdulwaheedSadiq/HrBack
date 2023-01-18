package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.salary_scale.SalaryScaleRequestDto;
import zhc.go.tz.hrpayroll.dto.salary_scale.SalaryScaleResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.utils.GenericResponse;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/salaryScale")
@Api(value = "Salary scale Management", description = "Manage Salary scale on the web")
public interface SalaryScaleApi {

    @ApiOperation(value = "Create Salary scale", notes = "Create Salary scale")
    @RequestMapping(value = "", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
    public ResponseEntity<SalaryScaleResponseDto> Create(@Valid @RequestBody SalaryScaleRequestDto request);

    @ApiOperation(value = "View All Salary scale", notes = "View All Salary scale")
    @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<SalaryScaleResponseDto>>> GetAll(@RequestParam(defaultValue = "0", required = false) int page, @RequestParam(defaultValue = "10", required = false) int size);

    @ApiOperation(value = "Get Salary scale By Id", notes = "Get Salary scale By Id")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<SalaryScaleResponseDto> GetById(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Update Salary scale", notes = "Salary Scale")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> Update(@Valid @RequestBody SalaryScaleRequestDto request, @PathVariable Long id)
            throws ResourceNotFoundException;
}
