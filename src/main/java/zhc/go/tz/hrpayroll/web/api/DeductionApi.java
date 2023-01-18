package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.deduction.DeductionRequestDto;
import zhc.go.tz.hrpayroll.dto.deduction.DeductionResponseDto;
import zhc.go.tz.hrpayroll.dto.position.PositionRequestDto;
import zhc.go.tz.hrpayroll.dto.position.PositionResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.utils.GenericResponse;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/deduction")
@Api(value = "Deduction Management", description = "Manage Deduction on the web")
public interface DeductionApi {
    @ApiOperation(value = "Create Deduction", notes = "Create Deduction")
    @RequestMapping(value = "", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
    public ResponseEntity<DeductionResponseDto> Create(@Valid @RequestBody DeductionRequestDto request);

    @ApiOperation(value = "View All Deduction", notes = "View All Deduction")
    @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<DeductionResponseDto>>> GetAll(@RequestParam(defaultValue = "0", required = false) int page, @RequestParam(defaultValue = "10", required = false) int size);

    @ApiOperation(value = "Get Deduction By Id", notes = "Get Deduction By Id")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<DeductionResponseDto> GetById(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Update Deduction", notes = "Deduction")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> Update(@Valid @RequestBody DeductionRequestDto request, @PathVariable Long id)
            throws ResourceNotFoundException;
}
