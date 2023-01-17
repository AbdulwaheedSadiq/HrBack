package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.model.Allowance;
import zhc.go.tz.hrpayroll.repository.AllowanceRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AllowanceService {

    @Autowired
    private AllowanceRepository repo;

    public Allowance Save(Allowance a) {
        return repo.save(a);
    }

    public List<Allowance> GetAll(Pageable pagerequest) {
        return repo.findAll(pagerequest).getContent();
    }

    public Optional<Allowance> GetById(Long id) {
        return repo.findById(id);
    }

    public Long GetTotal(){
        return repo.count();
    }
}
