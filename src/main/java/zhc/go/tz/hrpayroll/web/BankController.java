package zhc.go.tz.hrpayroll.web;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceResponseDto;
import zhc.go.tz.hrpayroll.dto.banks.BankRequestDto;
import zhc.go.tz.hrpayroll.dto.banks.BankResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.Allowance;
import zhc.go.tz.hrpayroll.model.Bank;
import zhc.go.tz.hrpayroll.model.UserLogs;
import zhc.go.tz.hrpayroll.services.BankService;
import zhc.go.tz.hrpayroll.services.UserLogService;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.BankApi;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class BankController implements BankApi {

    @Autowired
    private BankService myService;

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
    public ResponseEntity<BankResponseDto> Create(BankRequestDto request) {

        Bank b = new Bank();
        b.setBankName(request.getBankName());
        b.setShortName(request.getShortName());
        b.setCreatedBy(request.getCreatedBy());
        b.setCreatedDate(LocalDate.now());
        myService.Save(b);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Registered new Bank with the ID " + b.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        BankResponseDto response = commons.GenerateBankResponse(b);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<BankResponseDto>>> GetAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page,size);
        List<Bank> banks = myService.GetAll(pageRequest);
        List<BankResponseDto> response = new ArrayList<>();
        for(Bank b : banks){
            BankResponseDto resp = commons.GenerateBankResponse(b);
            response.add(resp);
        }

        GenericResponse<List<BankResponseDto>> r = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        r.setTotalItems(total);
        r.setTotalPages(generics.GetTotalNumberOfPages(total));
        r.setData(response);
        return ResponseEntity.ok(r);
    }

    @Override
    public ResponseEntity<BankResponseDto> GetById(Long id) throws ResourceNotFoundException {
        Optional<Bank> bank = myService.GetById(id);

        if(!bank.isPresent()){
            throw  new ResourceNotFoundException("Bank with provided ID [" + id + "] does not exist.");
        }

        Bank b = bank.get();
        BankResponseDto response = commons.GenerateBankResponse(b);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<BankResponseDto> Update(BankRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<Bank> bank = myService.GetById(id);

        if(!bank.isPresent()){
            throw  new ResourceNotFoundException("Bank with provided ID [" + id + "] does not exist.");
        }

        Bank b = bank.get();
        b.setBankName(request.getBankName());
        b.setShortName(request.getShortName());
        b.setLastModifiedBy(request.getCreatedBy());
        b.setLastModifiedDate(LocalDate.now());
        myService.Save(b);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Updated Bank with the ID " + b.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        BankResponseDto response = commons.GenerateBankResponse(b);
        return ResponseEntity.ok(response);
    }
}
