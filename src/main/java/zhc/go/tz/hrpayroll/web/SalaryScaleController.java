package zhc.go.tz.hrpayroll.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import zhc.go.tz.hrpayroll.dto.employee.EmployeeResponseDto;
import zhc.go.tz.hrpayroll.dto.salary_scale.SalaryScaleRequestDto;
import zhc.go.tz.hrpayroll.dto.salary_scale.SalaryScaleResponseDto;
import zhc.go.tz.hrpayroll.exceptions.ResourceNotFoundException;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.SalaryScale;
import zhc.go.tz.hrpayroll.services.EmployeeService;
import zhc.go.tz.hrpayroll.services.SalaryScaleService;
import zhc.go.tz.hrpayroll.services.UserLogService;
import zhc.go.tz.hrpayroll.utils.Commons;
import zhc.go.tz.hrpayroll.utils.GenericResponse;
import zhc.go.tz.hrpayroll.utils.Generics;
import zhc.go.tz.hrpayroll.utils.Mapper;
import zhc.go.tz.hrpayroll.web.api.SalaryScaleApi;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class SalaryScaleController implements SalaryScaleApi {

    @Autowired
    private SalaryScaleService myService;

    @Autowired
    private Mapper mapper;

    @Autowired
    private Generics generics;

    @Autowired
    private Commons commons;



    @Override
    public ResponseEntity<SalaryScaleResponseDto> Create(SalaryScaleRequestDto request) {
        SalaryScale s = new SalaryScale();
        s.setScale(request.getScale());
        s.setAmount(request.getAmount());
        myService.Save(s);

        SalaryScaleResponseDto response = commons.GenerateSalaryScaleResponse(s);
        return  ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericResponse<List<SalaryScaleResponseDto>>> GetAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        List<SalaryScale> salaryScales = myService.GetAll(pageRequest);
        List<SalaryScaleResponseDto> response = new ArrayList<>();
        for(SalaryScale s : salaryScales){
            SalaryScaleResponseDto resp = commons.GenerateSalaryScaleResponse(s);
            response.add(resp);
        }

        GenericResponse<List<SalaryScaleResponseDto>> s = new GenericResponse<>();
        Integer total = myService.GetTotal().intValue();
        s.setTotalItems(total);
        s.setTotalPages(generics.GetTotalNumberOfPages(total));
        s.setData(response);
        return ResponseEntity.ok(s);
    }

    @Override
    public ResponseEntity<SalaryScaleResponseDto> GetById(Long id) throws ResourceNotFoundException {
        Optional<SalaryScale> salaryScale = myService.GetById(id);

        if(!salaryScale.isPresent()){
            throw  new ResourceNotFoundException("Salary Scale with provided ID [" + id + "] does not exist.");
        }

        SalaryScale s = salaryScale.get();
        SalaryScaleResponseDto response = commons.GenerateSalaryScaleResponse(s);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<?> Update(SalaryScaleRequestDto request, Long id) throws ResourceNotFoundException {
        Optional<SalaryScale> salaryScale = myService.GetById(id);

        if(!salaryScale.isPresent()){
            throw  new ResourceNotFoundException("Salary Scale with provided ID [" + id + "] does not exist.");
        }

        SalaryScale s = salaryScale.get();
        s.setScale(request.getScale());
        s.setAmount(request.getAmount());
        myService.Save(s);

        SalaryScaleResponseDto response = commons.GenerateSalaryScaleResponse(s);
        return  ResponseEntity.ok(response);
    }
}
