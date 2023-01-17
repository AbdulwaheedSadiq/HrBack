package zhc.go.tz.hrpayroll.web.api;


import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceRequestDto;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceResponseDto;
import zhc.go.tz.hrpayroll.dto.banks.BankRequestDto;
import zhc.go.tz.hrpayroll.dto.banks.BankResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.utils.GenericResponse;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/bank")
@Api(value = "Bank Management", description = "Manage Banks on the web")
public interface BankApi {

    @ApiOperation(value = "Create Bank", notes = "Create Bank")
    @RequestMapping(value = "", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
    public ResponseEntity<BankResponseDto> Create(@Valid @RequestBody BankRequestDto request);


    @ApiOperation(value = "View All Banks", notes = "View All Banks")
    @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<BankResponseDto>>> GetAll(@RequestParam(defaultValue = "0", required = false) int page, @RequestParam(defaultValue = "10", required = false) int size);


    @ApiOperation(value = "Get Bank By Id", notes = "Get Bank By Id")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<BankResponseDto> GetById(@PathVariable Long id) throws ResourceNotFoundException;


    @ApiOperation(value = "Update Bank", notes = "Bank")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
    public ResponseEntity<BankResponseDto> Update(@Valid @RequestBody BankRequestDto request, @PathVariable Long id)
            throws ResourceNotFoundException;
}
