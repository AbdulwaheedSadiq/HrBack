package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.EmployeeAllowance;
import zhc.go.tz.hrpayroll.repository.EmployeeAllowanceRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeAllowanceService {
    @Autowired
    private EmployeeAllowanceRepository repo;

    public EmployeeAllowance Save(EmployeeAllowance a) {
        return repo.save(a);
    }

    public List<EmployeeAllowance> GetAll(Pageable pagerequest) {
        return repo.findAll(pagerequest).getContent();
    }

    public Optional<EmployeeAllowance> GetById(Long id) {
        return repo.findById(id);
    }

    public List<EmployeeAllowance> GetByEmployeeId(Employee e) {
        return repo.findByEmployee(e);
    }

    public Long GetTotal(){
        return repo.count();
    }
}
