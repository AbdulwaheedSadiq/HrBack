package zhc.go.tz.hrpayroll.web;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceRequestDto;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.Allowance;
import zhc.go.tz.hrpayroll.model.UserLogs;
import zhc.go.tz.hrpayroll.services.AllowanceService;
import zhc.go.tz.hrpayroll.services.UserLogService;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.AllowanceApi;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class AllowanceController implements AllowanceApi {

    @Autowired
    private AllowanceService myService;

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
    public ResponseEntity<AllowanceResponseDto> Create(AllowanceRequestDto request) {

        Allowance a = new Allowance();
        a.setAllowanceName(request.getAllowanceName());
        a.setType(request.getType());
        a.setAmount(request.getAmount());
        a.setCreatedBy(request.getCreatedBy());
        a.setCreatedDate(LocalDate.now());
        myService.Save(a);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Registered new Allowance with the ID " + a.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        AllowanceResponseDto response = commons.GenerateAllowanceResponse(a);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<GenericResponse<List<AllowanceResponseDto>>> GetAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page,size);
        List<Allowance> allowances = myService.GetAll(pageRequest);
        List<AllowanceResponseDto> response = new ArrayList<>();
        for(Allowance a : allowances){
            AllowanceResponseDto resp =commons.GenerateAllowanceResponse(a);
            response.add(resp);
        }

        GenericResponse<List<AllowanceResponseDto>> r = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        r.setTotalItems(total);
        r.setTotalPages(generics.GetTotalNumberOfPages(total));
        r.setData(response);
        return ResponseEntity.ok(r);

    }

    @Override
    public ResponseEntity<AllowanceResponseDto> GetById(Long id) throws ResourceNotFoundException {
        Optional<Allowance> allowance = myService.GetById(id);

        if(!allowance.isPresent()){
            throw  new ResourceNotFoundException("Allowance with provided ID [" + id + "] does not exist.");
        }

        Allowance a = allowance.get();

        AllowanceResponseDto response = commons.GenerateAllowanceResponse(a);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<?> Update(AllowanceRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<Allowance> allowance = myService.GetById(id);

        if(!allowance.isPresent()){
            throw  new ResourceNotFoundException("Allowance with provided ID [" + id + "] does not exist.");
        }

        Allowance a = allowance.get();
        a.setAllowanceName(request.getAllowanceName());
        a.setType(request.getType());
        a.setAmount(request.getAmount());
        a.setLastModifiedBy(request.getCreatedBy());
        a.setLastModifiedDate(LocalDate.now());
        myService.Save(a);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Updated new Allowance with the ID " + a.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        AllowanceResponseDto response = commons.GenerateAllowanceResponse(a);
        return ResponseEntity.ok(response);

    }
}
