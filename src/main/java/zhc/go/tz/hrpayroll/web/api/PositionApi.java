package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.employee.EmployeeRequestDto;
import zhc.go.tz.hrpayroll.dto.employee.EmployeeResponseDto;
import zhc.go.tz.hrpayroll.dto.position.PositionRequestDto;
import zhc.go.tz.hrpayroll.dto.position.PositionResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.utils.GenericResponse;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/position")
@Api(value = "Position Management", description = "Manage Position on the web")
public interface PositionApi {

    @ApiOperation(value = "Create Position", notes = "Create Position")
    @RequestMapping(value = "", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
    public ResponseEntity<PositionResponseDto> Create(@Valid @RequestBody PositionRequestDto request);

    @ApiOperation(value = "View All Position", notes = "View All Position")
    @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<PositionResponseDto>>> GetAll(@RequestParam(defaultValue = "0", required = false) int page, @RequestParam(defaultValue = "10", required = false) int size);

    @ApiOperation(value = "Get Position By Id", notes = "Get Position By Id")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<PositionResponseDto> GetById(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Update Position", notes = "Position")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> Update(@Valid @RequestBody PositionRequestDto request, @PathVariable Long id)
            throws ResourceNotFoundException;
}
