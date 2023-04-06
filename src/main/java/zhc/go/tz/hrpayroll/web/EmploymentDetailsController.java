package zhc.go.tz.hrpayroll.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.employee_deduction.EmployeeDeductionResponseDto;
import zhc.go.tz.hrpayroll.dto.employment_details.EmploymentDetailsRequestDto;
import zhc.go.tz.hrpayroll.dto.employment_details.EmploymentDetailsResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.*;
import zhc.go.tz.hrpayroll.services.*;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.EmploymentDetailsApi;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class EmploymentDetailsController implements EmploymentDetailsApi {
    @Autowired
    private EmploymentDetailsService myService;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private PositionService positionService;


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
    public ResponseEntity<EmploymentDetailsResponseDto> Create(EmploymentDetailsRequestDto request) throws ResourceNotFoundException {
        Optional<Employee> employee = employeeService.GetById(request.getEmployeeId());
        Optional<Position> position = positionService.GetById(request.getPositionId());
        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee with provided ID [" + request.getEmployeeId() + "] does not exist.");
        } else if (!position.isPresent()) {
            throw  new ResourceNotFoundException("Position with provided ID [" + request.getPositionId() + "] does not exist.");
        }

        Position position1 = position.get();
        Employee employee1 = employee.get();

        EmploymentDetails e = new EmploymentDetails();
        e.setEmployee(employee1);
        e.setPosition(position1);
        e.setZone(request.getZone());
        e.setEmploymentDate(request.getEmploymentDate());
        e.setConfirmationDate(request.getConfirmationDate());
        e.setCreatedBy(request.getCreatedBy());
        e.setCreatedDate(LocalDate.now());
        myService.Save(e);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Registered new Employment Details with the ID " + e.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        EmploymentDetailsResponseDto response = commons.GenerateEmployeeDetailsResponse(e);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<EmploymentDetailsResponseDto>>> GetAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<EmploymentDetails> employmentDetails = myService.GetAll(pageRequest);
        List<EmploymentDetailsResponseDto> response = new ArrayList<>();
        for(EmploymentDetails e : employmentDetails){
            EmploymentDetailsResponseDto resp = commons.GenerateEmployeeDetailsResponse(e);
            response.add(resp);
        }

        GenericResponse<List<EmploymentDetailsResponseDto>> e = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        e.setTotalItems(total);
        e.setTotalPages(generics.GetTotalNumberOfPages(total));
        e.setData(response);
        return ResponseEntity.ok(e);
    }

    @Override
    public ResponseEntity<GenericResponse<List<EmploymentDetailsResponseDto>>> GetEmployeeEmploymentDetails(Long id) throws ResourceNotFoundException {
        Optional<Employee> employee = employeeService.GetById(id);
        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee with provided ID [" + id + "] does not exist.");
        }

        List<EmploymentDetails> employmentDetails = myService.GetByEmployee(employee.get());
        List<EmploymentDetailsResponseDto> response = new ArrayList<>();
        for(EmploymentDetails e : employmentDetails){
            EmploymentDetailsResponseDto resp = commons.GenerateEmployeeDetailsResponse(e);
            response.add(resp);
        }

        GenericResponse<List<EmploymentDetailsResponseDto>> e = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        e.setTotalItems(total);
        e.setTotalPages(generics.GetTotalNumberOfPages(total));
        e.setData(response);
        return ResponseEntity.ok(e);
    }

    @Override
    public ResponseEntity<EmploymentDetailsResponseDto> GetById(Long id) throws ResourceNotFoundException {
        Optional<EmploymentDetails> employmentDetails = myService.GetById(id);

        if(!employmentDetails.isPresent()){
            throw  new ResourceNotFoundException("Employee Details with provided ID [" + id + "] does not exist.");
        }

        EmploymentDetails employmentDetails1 = employmentDetails.get();
        EmploymentDetailsResponseDto response = commons.GenerateEmployeeDetailsResponse(employmentDetails1);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<?> Update(EmploymentDetailsRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<EmploymentDetails> employmentDetails = myService.GetById(id);
        Optional<Employee> employee = employeeService.GetById(request.getEmployeeId());
        Optional<Position> position = positionService.GetById(request.getPositionId());

        if(!employmentDetails.isPresent()){
            throw  new ResourceNotFoundException("Employee Details with provided ID [" + id + "] does not exist.");
        }  else
        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee with provided ID [" + request.getEmployeeId() + "] does not exist.");
        } else if (!position.isPresent()) {
            throw  new ResourceNotFoundException("Position with provided ID [" + request.getPositionId() + "] does not exist.");
        }

        Position position1 = position.get();
        Employee employee1 = employee.get();

        EmploymentDetails e = employmentDetails.get();
        e.setZone(request.getZone());
        e.setPosition(position1);
        e.setEmployee(employee1);
        e.setEmploymentDate(request.getEmploymentDate());
        e.setConfirmationDate(request.getConfirmationDate());
        e.setCreatedBy(request.getCreatedBy());
        e.setCreatedDate(LocalDate.now());
        myService.Save(e);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Updated Employment Details with the ID " + e.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        EmploymentDetailsResponseDto response = commons.GenerateEmployeeDetailsResponse(e);
        return ResponseEntity.ok(response);
    }
}
