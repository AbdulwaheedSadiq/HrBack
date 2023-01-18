package zhc.go.tz.hrpayroll.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.bank_details.BankDetailsResponseDto;
import zhc.go.tz.hrpayroll.dto.salary_details.SalaryDetailsRequestDto;
import zhc.go.tz.hrpayroll.dto.salary_details.SalaryDetailsResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.BankDetails;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.SalaryDetails;
import zhc.go.tz.hrpayroll.model.SalaryScale;
import zhc.go.tz.hrpayroll.services.EmployeeService;
import zhc.go.tz.hrpayroll.services.SalaryDetailsService;
import zhc.go.tz.hrpayroll.services.SalaryScaleService;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.SalaryDetailsApi;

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


    @Override
    public ResponseEntity<SalaryDetailsResponseDto> Create(SalaryDetailsRequestDto request) throws ResourceNotFoundException {
        Optional<SalaryScale> salaryScale = salaryScaleService.GetById(request.getEmployeeId());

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
        // salaryDetails.setCreatedBy(r);

        myService.Save(salaryDetails);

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
    public ResponseEntity<?> Update(SalaryDetailsRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<SalaryDetails> s = myService.GetById(id);

        if(!s.isPresent()){
            throw  new ResourceNotFoundException("Salary Details with provided ID [" + id + "] does not exist.");
        }

        SalaryDetails salaryDetails = s.get();
        salaryDetails.setIsTaxable(request.getIsTaxable());
        salaryDetails.setIsPensionable(request.getIsPensionable());
        myService.Save(salaryDetails);

        SalaryDetailsResponseDto response = commons.GenerateSalaryDetailsResponse(salaryDetails);
        return ResponseEntity.ok(response);
    }
}
