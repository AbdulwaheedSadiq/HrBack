package zhc.go.tz.hrpayroll.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.deduction.DeductionRequestDto;
import zhc.go.tz.hrpayroll.dto.deduction.DeductionResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.Deduction;
import zhc.go.tz.hrpayroll.model.UserLogs;
import zhc.go.tz.hrpayroll.services.DeductionService;
import zhc.go.tz.hrpayroll.services.UserLogService;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.DeductionApi;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class DeductionController implements DeductionApi {
    @Autowired
    private DeductionService myService;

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
    public ResponseEntity<DeductionResponseDto> Create(DeductionRequestDto request) {
        Deduction d = new Deduction();
        d.setDeductionName(request.getDeductionName());
        d.setType(request.getType());
        d.setAmount(request.getAmount());
        d.setCreatedBy(d.getCreatedBy());
        d.setCreatedDate(LocalDate.now());
        myService.Save(d);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Registered new Deduction with the ID " + d.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        DeductionResponseDto response = commons.GenerateDeductionResponse(d);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<DeductionResponseDto>>> GetAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page,size);
        List<Deduction> deductions = myService.GetAll(pageRequest);

        List<DeductionResponseDto> response = new ArrayList<>();
        for (Deduction d : deductions){
            DeductionResponseDto resp  = commons.GenerateDeductionResponse(d);
            response.add(resp);
        }

        GenericResponse<List<DeductionResponseDto>> r = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        r.setTotalItems(total);
        r.setTotalPages(generics.GetTotalNumberOfPages(total));
        r.setData(response);
        return ResponseEntity.ok(r);
    }

    @Override
    public ResponseEntity<DeductionResponseDto> GetById(Long id) throws ResourceNotFoundException {
        Optional<Deduction> deduction = myService.GetById(id);

        if(!deduction.isPresent()){
            throw  new ResourceNotFoundException("Deduction with provided ID [" + id + "] does not exist.");
        }

        Deduction d = deduction.get();
        DeductionResponseDto response = commons.GenerateDeductionResponse(d);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<?> Update(DeductionRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<Deduction> deduction = myService.GetById(id);

        if(!deduction.isPresent()){
            throw  new ResourceNotFoundException("Deduction with provided ID [" + id + "] does not exist.");
        }

        Deduction d = deduction.get();
        d.setDeductionName(request.getDeductionName());
        d.setType(request.getType());
        d.setAmount(request.getAmount());
        d.setLastModifiedBy(request.getCreatedBy());
        d.setLastModifiedDate(LocalDate.now());
        myService.Save(d);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Updated Deduction with the ID " + d.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        DeductionResponseDto response = commons.GenerateDeductionResponse(d);
        return ResponseEntity.ok(d);

    }
}
