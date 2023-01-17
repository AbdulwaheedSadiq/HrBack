package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.model.Allowance;
import zhc.go.tz.hrpayroll.model.Bank;
import zhc.go.tz.hrpayroll.repository.AllowanceRepository;
import zhc.go.tz.hrpayroll.repository.BankRepository;

import java.util.List;
import java.util.Optional;

@Service
public class BankService {

    @Autowired
    private BankRepository repo;

    public Bank Save(Bank a) {
        return repo.save(a);
    }

    public List<Bank> GetAll(Pageable pagerequest) {
        return repo.findAll(pagerequest).getContent();
    }

    public Optional<Bank> GetById(Long id) {
        return repo.findById(id);
    }

    public Long GetTotal(){
        return repo.count();
    }
}
