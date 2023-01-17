package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceRequestDto;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.services.AllowanceService;
import zhc.go.tz.hrpayroll.utils.GenericResponse;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/allowance")
@Api(value = "Allowance Management", description = "Manage Allowances on the web")
public interface AllowanceApi {


    @ApiOperation(value = "Create Allowance", notes = "Create Allowance")
    @RequestMapping(value = "", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
    public ResponseEntity<AllowanceResponseDto> Create(@Valid @RequestBody AllowanceRequestDto request);


    @ApiOperation(value = "View All Allowances", notes = "View All Allowance")
    @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<AllowanceResponseDto>>> GetAll(@RequestParam(defaultValue = "0", required = false) int page, @RequestParam(defaultValue = "10", required = false) int size);


    @ApiOperation(value = "Get Allowance By Id", notes = "Get Allowance By Id")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<AllowanceResponseDto> GetById(@PathVariable Long id) throws ResourceNotFoundException;


    @ApiOperation(value = "Update Allowance", notes = "Allowance")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> Update(@Valid @RequestBody AllowanceRequestDto request, @PathVariable Long id)
            throws ResourceNotFoundException;
}
