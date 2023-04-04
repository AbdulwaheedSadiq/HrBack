package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.model.BankDetails;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.repository.BankDetailsRepository;

import java.util.List;
import java.util.Optional;

@Service
public class BankDetailsService {
    @Autowired
    private BankDetailsRepository repo;

    public BankDetails Save(BankDetails a) {
        return repo.save(a);
    }

    public List<BankDetails> GetAll(Pageable pagerequest) {
        return repo.findAll(pagerequest).getContent();
    }

    public Optional<BankDetails> GetById(Long id) {
        return repo.findById(id);
    }

    public List<BankDetails> GetByEmployee(Employee e) {

        return repo.findByEmployee(e);
    }

    public Long GetTotal(){
        return repo.count();
    }
}
