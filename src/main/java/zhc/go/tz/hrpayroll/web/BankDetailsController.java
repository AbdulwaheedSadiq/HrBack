package zhc.go.tz.hrpayroll.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.bank_details.BankDetailsRequestDto;
import zhc.go.tz.hrpayroll.dto.bank_details.BankDetailsResponseDto;
import zhc.go.tz.hrpayroll.dto.banks.BankResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.Bank;
import zhc.go.tz.hrpayroll.model.BankDetails;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.UserLogs;
import zhc.go.tz.hrpayroll.services.BankDetailsService;
import zhc.go.tz.hrpayroll.services.BankService;
import zhc.go.tz.hrpayroll.services.EmployeeService;
import zhc.go.tz.hrpayroll.services.UserLogService;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.BankDetailsApi;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class BankDetailsController implements BankDetailsApi {

    @Autowired
    private BankDetailsService myService;

    @Autowired
    private BankService bankService;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private Mapper mapper;

    @Autowired
    private Generics generics;

    @Autowired
    private Commons commons;

    @Autowired
    private UserLogService logService;

    @Autowired
    private HttpServletRequest http;

    @Override
    public ResponseEntity<BankDetailsResponseDto> Create(BankDetailsRequestDto request) throws ResourceNotFoundException {
        Optional<Bank> bank = bankService.GetById(request.getBankId());

        Optional<Employee> employee = employeeService.GetById(request.getEmployeeId());

        if(!bank.isPresent()){
            throw  new ResourceNotFoundException("Bank with provided ID [" + request.getBankId() + "] does not exist.");
        } else if (!employee.isPresent()) {
            throw  new ResourceNotFoundException("Employee with provided ID [" + request.getEmployeeId() + "] does not exist.");
        }

            Bank bank1 = bank.get();
            Employee employee1 = employee.get();

            BankDetails bankDetails = new BankDetails();

            bankDetails.setAccountNumber(request.getAccountNumber());
            bankDetails.setCreatedDate(LocalDate.now());
            bankDetails.setEmployee(employee1);
            bankDetails.setBank(bank1);
            myService.Save(bankDetails);

            UserLogs log = new UserLogs();
            log.setUserId(request.getCreatedBy());
            log.setAction("Registered new Bank Details with the ID " + bankDetails.getId());
            log.setCreatedDate(LocalDate.now());
            log.setHost(http.getRemoteHost());
            log.setCreatedTime(LocalTime.now().toString());
            logService.SaveLog(log);

            BankDetailsResponseDto response = commons.GenerateBankDetailsResponse(bankDetails);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<BankDetailsResponseDto>>> GetAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page,size);
        List<BankDetails> bankDetails = myService.GetAll(pageRequest);
        List<BankDetailsResponseDto> response = new ArrayList<>();
        for (BankDetails b : bankDetails){
            BankDetailsResponseDto resp = commons.GenerateBankDetailsResponse(b);
            response.add(resp);
        }

        GenericResponse<List<BankDetailsResponseDto>> r = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        r.setTotalItems(total);
        r.setTotalPages(generics.GetTotalNumberOfPages(total));
        r.setData(response);
        return ResponseEntity.ok(r);
    }

    @Override
    public ResponseEntity<GenericResponse<List<BankDetailsResponseDto>>> GetEmployeeBankDetails(Long id) throws ResourceNotFoundException {

        Optional<Employee> employee = employeeService.GetById(id);

        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Bank Details with provided Employee ID [" + id + "] does not exist.");
        }

        List<BankDetails> bankDetails = myService.GetByEmployee(employee.get());
        List<BankDetailsResponseDto> response = new ArrayList<>();

        for (BankDetails b : bankDetails){
            BankDetailsResponseDto resp = commons.GenerateBankDetailsResponse(b);
            response.add(resp);
        }

        GenericResponse<List<BankDetailsResponseDto>> r = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        r.setTotalItems(total);
        r.setTotalPages(generics.GetTotalNumberOfPages(total));
        r.setData(response);
        return ResponseEntity.ok(r);
    }

    @Override
    public ResponseEntity<BankDetailsResponseDto> GetById(Long id) throws ResourceNotFoundException {
        Optional<BankDetails> bankDetails = myService.GetById(id);

        if(!bankDetails.isPresent()){
            throw  new ResourceNotFoundException("Bank Details with provided ID [" + id + "] does not exist.");
        }

        BankDetails b = bankDetails.get();
        BankDetailsResponseDto response = commons.GenerateBankDetailsResponse(b);
        return  ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<BankDetailsResponseDto> Update(BankDetailsRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<BankDetails> bankDetails = myService.GetById(id);
        Optional<Employee> employee = employeeService.GetById(request.getEmployeeId());
        Optional<Bank> bank = bankService.GetById(request.getBankId());

        if(!bankDetails.isPresent()){
            throw  new ResourceNotFoundException("Bank Details with provided ID [" + id + "] does not exist.");
        }else
        if(!bank.isPresent()){
            throw  new ResourceNotFoundException("Bank with provided ID [" + request.getBankId() + "] does not exist.");
        } else if (!employee.isPresent()) {
            throw  new ResourceNotFoundException("Employee with provided ID [" + request.getEmployeeId() + "] does not exist.");
        }

        Bank bank1 = bank.get();
        Employee employee1 = employee.get();

        BankDetails b1 = bankDetails.get();

        b1.setAccountNumber(request.getAccountNumber());
        b1.setEmployee(employee1);
        b1.setBank(bank1);
        b1.setCreatedDate(LocalDate.now());
        myService.Save(b1);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Updated Bank Details with the ID " + b1.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        BankDetailsResponseDto response = commons.GenerateBankDetailsResponse(b1);
        return ResponseEntity.ok(response);
    }
}
