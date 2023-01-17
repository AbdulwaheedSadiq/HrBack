package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.model.Allowance;
import zhc.go.tz.hrpayroll.model.Deduction;
import zhc.go.tz.hrpayroll.repository.AllowanceRepository;
import zhc.go.tz.hrpayroll.repository.DeductionRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DeductionService {

    @Autowired
    private DeductionRepository repo;

    public Deduction Save(Deduction a) {
        return repo.save(a);
    }

    public List<Deduction> GetAll(Pageable pagerequest) {
        return repo.findAll(pagerequest).getContent();
    }

    public Optional<Deduction> GetById(Long id) {
        return repo.findById(id);
    }

    public Long GetTotal(){
        return repo.count();
    }
}
