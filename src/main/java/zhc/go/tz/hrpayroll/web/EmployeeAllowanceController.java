package zhc.go.tz.hrpayroll.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.employee_allowance.EmployeeAllowanceRequestDto;
import zhc.go.tz.hrpayroll.dto.employee_allowance.EmployeeAllowanceResponceDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.*;
import zhc.go.tz.hrpayroll.services.AllowanceService;
import zhc.go.tz.hrpayroll.services.EmployeeAllowanceService;
import zhc.go.tz.hrpayroll.services.EmployeeService;
import zhc.go.tz.hrpayroll.services.UserLogService;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.EmployeeAllowanceApi;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class EmployeeAllowanceController implements EmployeeAllowanceApi {

    @Autowired
    private EmployeeAllowanceService myService;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private AllowanceService allowanceService;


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
    public ResponseEntity<EmployeeAllowanceResponceDto> Create(EmployeeAllowanceRequestDto request) throws ResourceNotFoundException {
        Optional<Employee> employee = employeeService.GetById(request.getEmployeeId());
        Optional<Allowance> allowance = allowanceService.GetById(request.getAllowanceId());
        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee Details with provided ID [" + request.getEmployeeId() + "] does not exist.");
        } else if (!allowance.isPresent()) {
            throw  new ResourceNotFoundException("Allowance with provided ID [" + request.getAllowanceId() + "] does not exist.");
        }

        Allowance allowance1 = allowance.get();
        Employee employee1 = employee.get();

        EmployeeAllowance employeeAllowance = new EmployeeAllowance();
        employeeAllowance.setCreatedBy(request.getCreatedBy());
        employeeAllowance.setCreatedDate(LocalDate.now());
        employeeAllowance.setEmployee(employee1);
        employeeAllowance.setAllowance(allowance1);
        myService.Save(employeeAllowance);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Registered new Employee Allowance Details with the ID " + employeeAllowance.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        EmployeeAllowanceResponceDto responce = commons.GenerateEmployeeAllowanceResponse(employeeAllowance);
        return ResponseEntity.ok(responce);
    }

    @Override
    public ResponseEntity<GenericResponse<List<EmployeeAllowanceResponceDto>>> GetAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<EmployeeAllowance> employeeAllowances = myService.GetAll(pageRequest);
        List<EmployeeAllowanceResponceDto> response = new ArrayList<>();
        for (EmployeeAllowance e : employeeAllowances) {
        EmployeeAllowanceResponceDto resp = commons.GenerateEmployeeAllowanceResponse(e);
        response.add(resp);
        }

        GenericResponse<List<EmployeeAllowanceResponceDto>> e = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        e.setTotalItems(total);
        e.setTotalPages(generics.GetTotalNumberOfPages(total));
        e.setData(response);
        return ResponseEntity.ok(e);
    }

    @Override
    public ResponseEntity<EmployeeAllowanceResponceDto> GetById(Long id) throws ResourceNotFoundException {
        Optional<EmployeeAllowance> employeeAllowance = myService.GetById(id);

        if(!employeeAllowance.isPresent()){
            throw  new ResourceNotFoundException("Employee Allowance with provided ID [" + id + "] does not exist.");
        }

        EmployeeAllowance e = employeeAllowance.get();
        EmployeeAllowanceResponceDto response = commons.GenerateEmployeeAllowanceResponse(e);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<GenericResponse<List<EmployeeAllowanceResponceDto>>> GetByEmployeeId(Long id) throws ResourceNotFoundException {
        Optional<Employee> employee = employeeService.GetById(id);

        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee Allowance with provided ID [" + id + "] does not exist.");
        }

        List<EmployeeAllowance> employeeAllowances = myService.GetByEmployeeId(employee.get());
        List<EmployeeAllowanceResponceDto> responceDtos = new ArrayList<>();
        for(EmployeeAllowance e : employeeAllowances){
            EmployeeAllowanceResponceDto resp = commons.GenerateEmployeeAllowanceResponse(e);
            responceDtos.add(resp);
        }


        GenericResponse<List<EmployeeAllowanceResponceDto>> e = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        e.setTotalItems(total);
        e.setTotalPages(generics.GetTotalNumberOfPages(total));
        e.setData(responceDtos);
        return ResponseEntity.ok(e);

    }

    @Override
    public ResponseEntity<?> Update(EmployeeAllowanceRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<EmployeeAllowance> employeeAllowance = myService.GetById(id);
        Optional<Allowance> allowance = allowanceService.GetById(request.getAllowanceId());
        Optional<Employee> employee = employeeService.GetById(request.getEmployeeId());
        if(!employeeAllowance.isPresent()){
            throw  new ResourceNotFoundException("Employee Allowance with provided ID [" + id + "] does not exist.");
        }
        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee Allowance with employee ID [" + id + "] does not exist.");
        }
        if(!allowance.isPresent()){
            throw  new ResourceNotFoundException("Employee Allowance with allowance ID [" + id + "] does not exist.");
        }



        EmployeeAllowance employeeAllowance1 = employeeAllowance.get();
        employeeAllowance1.setEmployee(employee.get());
        employeeAllowance1.setAllowance(allowance.get());
        employeeAllowance1.setLastModifiedBy(request.getCreatedBy());
        employeeAllowance1.setLastModifiedDate(LocalDate.now());
        myService.Save(employeeAllowance1);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Updated Employee Allowance Details with the ID " + employeeAllowance1.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        EmployeeAllowanceResponceDto responce = commons.GenerateEmployeeAllowanceResponse(employeeAllowance1);
        return ResponseEntity.ok(responce);
    }
}
