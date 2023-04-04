package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.model.Deduction;
import zhc.go.tz.hrpayroll.model.EducationDetails;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.repository.DeductionRepository;
import zhc.go.tz.hrpayroll.repository.EducationDetailsRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EducationDetailsService {

    @Autowired
    private EducationDetailsRepository repo;

    public EducationDetails Save(EducationDetails a) {
        return repo.save(a);
    }

    public List<EducationDetails> GetAll(Pageable pagerequest) {
        return repo.findAll(pagerequest).getContent();
    }

    public Optional<EducationDetails> GetById(Long id) {
        return repo.findById(id);
    }

    public List<EducationDetails> GetByEmployee(Employee e) {
        return repo.findByEmployee(e);
    }

    public Long GetTotal(){
        return repo.count();
    }
}
