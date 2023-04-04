package zhc.go.tz.hrpayroll.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.banks.BankRequestDto;
import zhc.go.tz.hrpayroll.dto.banks.BankResponseDto;
import zhc.go.tz.hrpayroll.dto.employee.EmployeeRequestDto;
import zhc.go.tz.hrpayroll.dto.employee.EmployeeResponseDto;
import zhc.go.tz.hrpayroll.enums.EmployeeStatusEnum;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.Bank;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.UserLogs;
import zhc.go.tz.hrpayroll.services.BankService;
import zhc.go.tz.hrpayroll.services.EmployeeService;
import zhc.go.tz.hrpayroll.services.UserLogService;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.EmployeeApi;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

@RestController
public class EmployeeController implements EmployeeApi {

   @Autowired
    private EmployeeService myService;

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
    public ResponseEntity<EmployeeResponseDto> Create(EmployeeRequestDto request) {
        Employee e = new Employee();
        e.setEmployeeNumber(request.getEmployeeNumber());
        e.setFullname(request.getFullname());
        e.setGender(request.getGender());
        e.setMobile(request.getMobile());
        e.setEmail(request.getEmail());
        e.setIsDeclared(request.getIsDeclared());
        e.setCreatedBy(request.getCreatedBy());
        e.setCreatedDate(LocalDate.now());
        e.setEmployeeStatus(EmployeeStatusEnum.ACTIVE);
        myService.Save(e);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Registered new Employee with the ID " + e.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        EmployeeResponseDto response = commons.GenerateEmployeeResponse(e);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<GenericResponse<List<EmployeeResponseDto>>> GetAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<Employee> employee = myService.GetAll(pageRequest);
        List<EmployeeResponseDto> response = new ArrayList<>();
        for(Employee e : employee){
            EmployeeResponseDto resp = commons.GenerateEmployeeResponse(e);
            response.add(resp);
        }

        GenericResponse<List<EmployeeResponseDto>> e = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        e.setTotalItems(total);
        e.setTotalPages(generics.GetTotalNumberOfPages(total));
        e.setData(response);
        return ResponseEntity.ok(e);
    }

    @Override
    public ResponseEntity<EmployeeResponseDto> GetById(Long id) throws ResourceNotFoundException {
        Optional<Employee> employee = myService.GetById(id);

        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee with provided ID [" + id + "] does not exist.");
        }

        Employee e = employee.get();
        EmployeeResponseDto response = commons.GenerateEmployeeResponse(e);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<?> Update(EmployeeRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<Employee> employee = myService.GetById(id);

        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee with provided ID [" + id + "] does not exist.");
        }

        Employee e = employee.get();
        e.setEmployeeNumber(request.getEmployeeNumber());
        e.setFullname(request.getFullname());
        e.setGender(request.getGender());
        e.setMobile(request.getMobile());
        e.setEmail(request.getEmail());
        e.setIsDeclared(request.getIsDeclared());
        e.setEmployeeStatus(EmployeeStatusEnum.ACTIVE);
        e.setLastModifiedBy(request.getCreatedBy());
        e.setLastModifiedDate(LocalDate.now());
        myService.Save(e);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Updated Employee with the ID " + e.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        EmployeeResponseDto response = commons.GenerateEmployeeResponse(e);
        return ResponseEntity.ok(response);
    }
}
