package zhc.go.tz.hrpayroll.web.api;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import zhc.go.tz.hrpayroll.dto.bank_details.BankDetailsRequestDto;
import zhc.go.tz.hrpayroll.dto.bank_details.BankDetailsResponseDto;
import zhc.go.tz.hrpayroll.dto.banks.BankResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.utils.GenericResponse;

import javax.validation.Valid;
import java.util.List;

@RequestMapping("api/bankDetails")
@Api(value = "Bank Details Management", description = "Manage Banks Details on the web")
public interface BankDetailsApi {

    @ApiOperation(value = "Create Bank Details", notes = "Create Bank Details")
    @RequestMapping(value = "", method = RequestMethod.POST, produces = "application/json", consumes = "application/json")
    public ResponseEntity<BankDetailsResponseDto> Create(@Valid @RequestBody BankDetailsRequestDto request) throws ResourceNotFoundException;


    @ApiOperation(value = "View All Bank Details", notes = "View All Bank Details")
    @RequestMapping(value = "", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<BankDetailsResponseDto>>> GetAll(@RequestParam(defaultValue = "0", required = false) int page, @RequestParam(defaultValue = "10", required = false) int size);

    @ApiOperation(value = "View All Bank Details By Employee", notes = "View All Bank Details By Employee")
    @RequestMapping(value = "empBankDetails/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<GenericResponse<List<BankDetailsResponseDto>>> GetEmployeeBankDetails(@PathVariable Long id) throws ResourceNotFoundException;


    @ApiOperation(value = "Get Bank Details By Id", notes = "Get Bank Details By Id")
    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<BankDetailsResponseDto> GetById(@PathVariable Long id) throws ResourceNotFoundException;


    @ApiOperation(value = "Update Bank Details", notes = "Bank Details")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = "application/json", consumes = "application/json")
    public ResponseEntity<BankDetailsResponseDto> Update(@Valid @RequestBody BankDetailsRequestDto request, @PathVariable Long id)
            throws ResourceNotFoundException;
}
