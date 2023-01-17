package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repo;

    public Employee Save(Employee a) {
        return repo.save(a);
    }

    public List<Employee> GetAll(Pageable pagerequest) {
        return repo.findAll(pagerequest).getContent();
    }

    public Optional<Employee> GetById(Long id) {
        return repo.findById(id);
    }

    public Long GetTotal(){
        return repo.count();
    }
}
