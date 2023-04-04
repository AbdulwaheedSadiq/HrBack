package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.EmployeeDeduction;
import zhc.go.tz.hrpayroll.model.SalaryDetails;
import zhc.go.tz.hrpayroll.repository.EmployeeDeductionRepository;
import zhc.go.tz.hrpayroll.repository.SalaryDetailsRepository;

import java.util.List;
import java.util.Optional;

@Service
public class SalaryDetailsService {
    @Autowired
    private SalaryDetailsRepository repo;

    public SalaryDetails Save(SalaryDetails a) {
        return repo.save(a);
    }

    public List<SalaryDetails> GetAll(Pageable pagerequest) {
        return repo.findAll(pagerequest).getContent();
    }

    public Optional<SalaryDetails> GetById(Long id) {
        return repo.findById(id);
    }

    public List<SalaryDetails> GetByEmployeeId(Employee e) {
        return repo.findByEmployee(e);
    }

    public Long GetTotal(){
        return repo.count();
    }
}
