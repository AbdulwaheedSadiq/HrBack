package zhc.go.tz.hrpayroll.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.employee_deduction.EmployeeDeductionRequestDto;
import zhc.go.tz.hrpayroll.dto.employee_deduction.EmployeeDeductionResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.*;
import zhc.go.tz.hrpayroll.services.*;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.EmployeeDeductionApi;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class EmployeeDeductionController implements EmployeeDeductionApi {

    @Autowired
    private EmployeeDeductionService myService;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DeductionService deductionService;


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
    public ResponseEntity<EmployeeDeductionResponseDto> Create(EmployeeDeductionRequestDto request) throws ResourceNotFoundException {
        Optional<Employee> employee = employeeService.GetById(request.getEmployeeId());
        Optional<Deduction> deduction = deductionService.GetById(request.getDeductionId());
        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee Details with provided ID [" + request.getEmployeeId() + "] does not exist.");
        } else if (!deduction.isPresent()) {
            throw  new ResourceNotFoundException("Deduction with provided ID [" + request.getDeductionId() + "] does not exist.");
        }
        Deduction deduction1 = deduction.get();
        Employee employee1 = employee.get();

        EmployeeDeduction deduction2 = new EmployeeDeduction();
        deduction2.setEmployee(employee1);
        deduction2.setDeduction(deduction1);
        deduction2.setCreatedBy(request.getCreatedBy());
        deduction2.setCreatedDate(LocalDate.now());
        myService.Save(deduction2);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Registered new Employee Deduction with the ID " + deduction2.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        EmployeeDeductionResponseDto response = commons.GenerateEmployeeDeductionResponse(deduction2);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<EmployeeDeductionResponseDto>>> GetAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<EmployeeDeduction> deductions = myService.GetAll(pageRequest);
        List<EmployeeDeductionResponseDto> response = new ArrayList<>();
        for (EmployeeDeduction e : deductions){
            EmployeeDeductionResponseDto resp = commons.GenerateEmployeeDeductionResponse(e);
            response.add(resp);
        }

        GenericResponse<List<EmployeeDeductionResponseDto>> e = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        e.setTotalItems(total);
        e.setTotalPages(generics.GetTotalNumberOfPages(total));
        e.setData(response);
        return ResponseEntity.ok(e);
    }

    @Override
    public ResponseEntity<EmployeeDeductionResponseDto> GetById(Long id) throws ResourceNotFoundException {
        Optional<EmployeeDeduction> employeeDeduction = myService.GetById(id);

        if(!employeeDeduction.isPresent()){
            throw  new ResourceNotFoundException("Employee Deduction with provided ID [" + id + "] does not exist.");
        }

        EmployeeDeduction employeeDeduction1 = employeeDeduction.get();
        EmployeeDeductionResponseDto response = commons.GenerateEmployeeDeductionResponse(employeeDeduction1);
        return  ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<EmployeeDeductionResponseDto>>> GetByEmployeeId(Long id) throws ResourceNotFoundException {
        Optional<Employee> employee = employeeService.GetById(id);

        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee Details with provided ID [" + id + "] does not exist.");
        }

        List<EmployeeDeduction> employeeDeductions = myService.GetByEmployeeId(employee.get());
        List<EmployeeDeductionResponseDto> responseDtos = new ArrayList<>();
        for(EmployeeDeduction e : employeeDeductions){
            EmployeeDeductionResponseDto response = commons.GenerateEmployeeDeductionResponse(e);
            responseDtos.add(response);
        }

        GenericResponse<List<EmployeeDeductionResponseDto>> e = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        e.setTotalItems(total);
        e.setTotalPages(generics.GetTotalNumberOfPages(total));
        e.setData(responseDtos);
        return ResponseEntity.ok(e);
    }

    @Override
    public ResponseEntity<?> Update(EmployeeDeductionRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<EmployeeDeduction> employeeDeduction = myService.GetById(id);
        Optional<Employee> employee = employeeService.GetById(request.getEmployeeId());
        Optional<Deduction> deduction = deductionService.GetById(request.getDeductionId());

        if(!employeeDeduction.isPresent()){
            throw  new ResourceNotFoundException("Employee Deduction with provided ID [" + id + "] does not exist.");
        }else if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee deduction with employee ID [" + id + "] does not exist.");
        }else if(!deduction.isPresent()){
            throw  new ResourceNotFoundException("Employee deduction with employee ID [" + request.getDeductionId() + "] does not exist.");
        }

        EmployeeDeduction deduction2 = employeeDeduction.get();
        deduction2.setEmployee(employee.get());
        deduction2.setLastModifiedBy(request.getCreatedBy());
        deduction2.setDeduction(deduction.get());
        deduction2.setLastModifiedDate(LocalDate.now());
        myService.Save(deduction2);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Registered new Employee Deduction with the ID " + deduction2.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        EmployeeDeductionResponseDto response = commons.GenerateEmployeeDeductionResponse(deduction2);
        return ResponseEntity.ok(response);
    }
}
