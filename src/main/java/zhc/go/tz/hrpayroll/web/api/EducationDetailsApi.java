package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.education_details.EducationDetailsRequestDto;
import zhc.go.tz.hrpayroll.dto.education_details.EducationDetailsResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.utils.GenericResponse;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/educationDetails")
@Api(value = "Education Details Management", description = "Manage Education Details on the web")
public interface EducationDetailsApi {
    @ApiOperation(value = "Create Education Details", notes = "Create Education Details")
    @RequestMapping(value = "", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
    public ResponseEntity<EducationDetailsResponseDto> Create(@Valid @RequestBody EducationDetailsRequestDto request) throws ResourceNotFoundException;

    @ApiOperation(value = "View All Education Details", notes = "View All Education Details")
    @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<EducationDetailsResponseDto>>> GetAll(@RequestParam(defaultValue = "0", required = false) int page, @RequestParam(defaultValue = "10", required = false) int size);

    @ApiOperation(value = "Get Education Details By Id", notes = "Get Education Details By Id")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<EducationDetailsResponseDto> GetById(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Get Education Details By Id", notes = "Get Education Details By Id")
    @RequestMapping(value = "/eduDetails/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<List<EducationDetailsResponseDto>> GetByEmployeeId(@PathVariable Long id) throws ResourceNotFoundException;

    @ApiOperation(value = "Update Education Details", notes = "Education Details")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> Update(@Valid @RequestBody EducationDetailsRequestDto request, @PathVariable Long id)
            throws ResourceNotFoundException;


}
