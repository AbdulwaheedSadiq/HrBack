package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.EmployeeAllowance;
import zhc.go.tz.hrpayroll.model.EmployeeDeduction;
import zhc.go.tz.hrpayroll.repository.EmployeeAllowanceRepository;
import zhc.go.tz.hrpayroll.repository.EmployeeDeductionRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeDeductionService {
    @Autowired
    private EmployeeDeductionRepository repo;

    public EmployeeDeduction Save(EmployeeDeduction a) {
        return repo.save(a);
    }

    public List<EmployeeDeduction> GetAll(Pageable pagerequest) {
        return repo.findAll(pagerequest).getContent();
    }

    public Optional<EmployeeDeduction> GetById(Long id) {
        return repo.findById(id);
    }

    public List<EmployeeDeduction> GetByEmployeeId(Employee e) {
        return repo.findByEmployee(e);
    }

    public Long GetTotal(){
        return repo.count();
    }
}
