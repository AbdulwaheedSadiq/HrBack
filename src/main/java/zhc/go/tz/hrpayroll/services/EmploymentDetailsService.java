package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.EmployeeDeduction;
import zhc.go.tz.hrpayroll.model.EmploymentDetails;
import zhc.go.tz.hrpayroll.repository.EmployeeDeductionRepository;
import zhc.go.tz.hrpayroll.repository.EmploymentDetailsRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EmploymentDetailsService {
    @Autowired
    private EmploymentDetailsRepository repo;

    public EmploymentDetails Save(EmploymentDetails a) {
        return repo.save(a);
    }

    public List<EmploymentDetails> GetAll(Pageable pagerequest) {
        return repo.findAll(pagerequest).getContent();
    }

    public Optional<EmploymentDetails> GetById(Long id) {
        return repo.findById(id);
    }
    public List<EmploymentDetails> GetByEmployee(Employee e) {
        return repo.findByEmployee(e);
    }

    public Long GetTotal(){
        return repo.count();
    }
}
