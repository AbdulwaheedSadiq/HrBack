package zhc.go.tz.hrpayroll.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.education_details.EducationDetailsRequestDto;
import zhc.go.tz.hrpayroll.dto.education_details.EducationDetailsResponseDto;
import zhc.go.tz.hrpayroll.dto.salary_details.SalaryDetailsResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.EducationDetails;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.UserLogs;
import zhc.go.tz.hrpayroll.services.EducationDetailsService;
import zhc.go.tz.hrpayroll.services.EmployeeService;
import zhc.go.tz.hrpayroll.services.UserLogService;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.EducationDetailsApi;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class EducationDetailsController implements EducationDetailsApi {

    @Autowired
    private EducationDetailsService myService;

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
    public ResponseEntity<EducationDetailsResponseDto> Create(EducationDetailsRequestDto request) throws ResourceNotFoundException {
        Optional<Employee> employee = employeeService.GetById(request.getEmployeeId());
        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee Details with provided ID [" + request.getEmployeeId() + "] does not exist.");
        }
         Employee employee1 = employee.get();

        EducationDetails e = new EducationDetails();
        e.setCountry(request.getCountry());
        e.setCertificate(request.getCertificate());
        e.setCreatedBy(request.getCreatedBy());
        e.setStartYear(request.getStartYear());
        e.setEndYear(request.getEndYear());
        e.setSchool(request.getSchool());
        e.setLevel(request.getLevel());
        e.setIsCurrent(request.getIsCurrent());
        e.setCreatedDate(LocalDate.now());
        e.setEmployee(employee1);
        myService.Save(e);
        System.out.println(e);
        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Registered new Education Details with the ID " + e.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        EducationDetailsResponseDto response = commons.GenerateEducationDetailsResponse(e);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<EducationDetailsResponseDto>>> GetAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<EducationDetails> educationDetails = myService.GetAll(pageRequest);

        List<EducationDetailsResponseDto> response = new ArrayList<>();
        for(EducationDetails e : educationDetails){
            EducationDetailsResponseDto resp = commons.GenerateEducationDetailsResponse(e);
            response.add(resp);
        }

        GenericResponse<List<EducationDetailsResponseDto>> e = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        e.setTotalItems(total);
        e.setTotalPages(generics.GetTotalNumberOfPages(total));
        e.setData(response);
        return ResponseEntity.ok(e);
    }

    @Override
    public ResponseEntity<EducationDetailsResponseDto> GetById(Long id) throws ResourceNotFoundException {
        Optional<EducationDetails> educationDetails = myService.GetById(id);

        if(!educationDetails.isPresent()){
            throw  new ResourceNotFoundException("Education Details with provided ID [" + id + "] does not exist.");
        }

        EducationDetails e = educationDetails.get();
        EducationDetailsResponseDto response = commons.GenerateEducationDetailsResponse(e);
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<List<EducationDetailsResponseDto>> GetByEmployeeId(Long id) throws ResourceNotFoundException {
        Optional<Employee> employee = employeeService.GetById(id);
        if(!employee.isPresent()){
            throw  new ResourceNotFoundException("Employee Details with provided ID [" + id + "] does not exist.");
        }

        List<EducationDetails> educationDetails = myService.GetByEmployee(employee.get());

        List<EducationDetailsResponseDto> responseDtos = new ArrayList<>();
        for(EducationDetails e : educationDetails){

            EducationDetailsResponseDto resp = commons.GenerateEducationDetailsResponse(e);
            responseDtos.add(resp);


        }
//        GenericResponse<List<EducationDetailsResponseDto>> res = new GenericResponse<>();
//        Integer total = myService.GetTotal().intValue();
//        res.setTotalItems(total);
//        res.setTotalPages(generics.GetTotalNumberOfPages(total));
//        res.setData(responseDtos);
        return ResponseEntity.ok(responseDtos);
    }

    @Override
    public ResponseEntity<?> Update(EducationDetailsRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<EducationDetails> educationDetails = myService.GetById(id);

        if(!educationDetails.isPresent()){
            throw  new ResourceNotFoundException("Education Details with provided ID [" + id + "] does not exist.");
        }

        EducationDetails e = educationDetails.get();
        e.setCountry(request.getCountry());
        e.setCertificate(request.getCertificate());
        e.setLastModifiedBy(request.getCreatedBy());
        e.setStartYear(request.getStartYear());
        e.setEndYear(request.getEndYear());
        e.setSchool(request.getSchool());
        e.setLevel(request.getLevel());
        e.setIsCurrent(request.getIsCurrent());
        e.setLastModifiedDate(LocalDate.now());
        myService.Save(e);

        UserLogs log = new UserLogs();
        log.setUserId(request.getCreatedBy());
        log.setAction("Updated Education Details with the ID " + e.getId());
        log.setCreatedDate(LocalDate.now());
        log.setHost(http.getRemoteHost());
        log.setCreatedTime(LocalTime.now().toString());
        logService.SaveLog(log);

        EducationDetailsResponseDto response = commons.GenerateEducationDetailsResponse(e);
        return ResponseEntity.ok(response);
    }
}
