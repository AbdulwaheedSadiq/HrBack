package zhc.go.tz.hrpayroll.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.salary_details.SalaryDetailsRequestDto;
import zhc.go.tz.hrpayroll.dto.salary_details.SalaryDetailsResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.*;
import zhc.go.tz.hrpayroll.services.EmployeeService;
import zhc.go.tz.hrpayroll.services.SalaryDetailsService;
import zhc.go.tz.hrpayroll.services.SalaryScaleService;
import zhc.go.tz.hrpayroll.services.UserLogService;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.SalaryDetailsApi;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class SalaryDetailsController implements SalaryDetailsApi {

    @Autowired
    private SalaryDetailsService myService;

    @Autowired
    private SalaryScaleService salaryScaleService;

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
    public ResponseEntity<SalaryDetailsResponseDto> Create(SalaryDetailsRequestDto request) throws ResourceNotFoundException {
        Optional<SalaryScale> salaryScale = salaryScaleService.GetById(request.getSalaryScaleId());

        Optional<Employee> employee = employeeService.GetById(request.getEmployeeId());

        if(!salaryScale.isPresent()){
            throw  new ResourceNotFoundException("Salary Scale with provided ID [" + request.getSalaryScaleId() + "] does not exist.");
        }else if (!employee.isPresent()) {
            throw  new ResourceNotFoundException("Employee with provided ID [" + request.getEmployeeId() + "] does not exist.");
        }

        Employee emp = employee.get();
        SalaryScale salaryScale1 = salaryScale.get();


        SalaryDetails salaryDetails = new SalaryDetails();
        salaryDetails.setEmployee(emp);
        salaryDetails.setSalaryScale(salaryScale1);
        salaryDetails.setIsTaxable(request.getIsTaxable());
        salaryDetails.setIsPensionable(request.getIsPensionable());
        salaryDetails.setCreatedBy(request.getCreatedBy());
        salaryDetails.setCreatedDate(LocalDate.now());
        myService.Save(salaryDetails);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Registered new Salary Details with the ID " + salaryDetails.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        SalaryDetailsResponseDto response = commons.GenerateSalaryDetailsResponse(salaryDetails);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<SalaryDetailsResponseDto>>> GetAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page,size);
        List<SalaryDetails> salaryDetails = myService.GetAll(pageRequest);
        List<SalaryDetailsResponseDto> response = new ArrayList<>();
        for (SalaryDetails s : salaryDetails){
            SalaryDetailsResponseDto resp = commons.GenerateSalaryDetailsResponse(s);
            response.add(resp);
        }

        GenericResponse<List<SalaryDetailsResponseDto>> r = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        r.setTotalItems(total);
        r.setTotalPages(generics.GetTotalNumberOfPages(total));
        r.setData(response);
        return ResponseEntity.ok(r);
    }

    @Override
    public ResponseEntity<SalaryDetailsResponseDto> GetById(Long id) throws ResourceNotFoundException {
        Optional<SalaryDetails> salaryDetails = myService.GetById(id);

        if(!salaryDetails.isPresent()){
            throw  new ResourceNotFoundException("Salary Details with provided ID [" + id + "] does not exist.");
        }

        SalaryDetails s = salaryDetails.get();
        SalaryDetailsResponseDto response = commons.GenerateSalaryDetailsResponse(s);
        return  ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<SalaryDetailsResponseDto>>> GetSalaryByEmployeeId(Long id) throws ResourceNotFoundException {

        Optional<Employee> employee = employeeService.GetById(id);

        if(!employee.isPresent()){
            throw  new ResourceNotFoundException(" Employee with ID [" + id + "] does not exist.");
        }

        List<SalaryDetails> salaries = myService.GetByEmployeeId(employee.get());

        List<SalaryDetailsResponseDto> response = new ArrayList<>();
        for (SalaryDetails s : salaries){
            SalaryDetailsResponseDto resp = commons.GenerateSalaryDetailsResponse(s);
            response.add(resp);
        }

        GenericResponse<List<SalaryDetailsResponseDto>> r = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        r.setTotalItems(total);
        r.setTotalPages(generics.GetTotalNumberOfPages(total));
        r.setData(response);
        return ResponseEntity.ok(r);
    }


    @Override
    public ResponseEntity<?> Update(SalaryDetailsRequestDto request,Long id) throws ResourceNotFoundException {
        Optional<SalaryDetails> s = myService.GetById(id);
        Optional<SalaryScale> salaryScale = salaryScaleService.GetById(request.getSalaryScaleId());
        Optional<Employee> employee = employeeService.GetById(request.getEmployeeId());

        if(!s.isPresent()){
            throw  new ResourceNotFoundException("Salary Details with provided ID [" + id + "] does not exist.");
        }
         if(!salaryScale.isPresent()){
            throw  new ResourceNotFoundException("Salary Scale with provided ID [" + request.getSalaryScaleId() + "] does not exist.");
        }
         if (!employee.isPresent()) {
            throw  new ResourceNotFoundException("Employee with provided ID [" + request.getEmployeeId() + "] does not exist.");
        }

        Employee emp = employee.get();
        SalaryScale salaryScale1 = salaryScale.get();

        SalaryDetails salaryDetails = s.get();
        salaryDetails.setEmployee(emp);
        salaryDetails.setSalaryScale(salaryScale1);
        salaryDetails.setIsTaxable(request.getIsTaxable());
        salaryDetails.setIsPensionable(request.getIsPensionable());
        salaryDetails.setLastModifiedBy(request.getCreatedBy());
        salaryDetails.setLastModifiedDate(LocalDate.now());
        myService.Save(salaryDetails);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Updated Salary Details with the ID " + salaryDetails.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        SalaryDetailsResponseDto response = commons.GenerateSalaryDetailsResponse(salaryDetails);
        return ResponseEntity.ok(response);
    }
}
