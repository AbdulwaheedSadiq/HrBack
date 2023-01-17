package zhc.go.tz.hrpayroll.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import zhc.go.tz.hrpayroll.model.SalaryScale;
import zhc.go.tz.hrpayroll.repository.SalaryScaleRepository;

import java.util.List;
import java.util.Optional;

@Service
public class SalaryScaleService {

    @Autowired
    private SalaryScaleRepository repo;

    public SalaryScale Save(SalaryScale a) {
        return repo.save(a);
    }

    public List<SalaryScale> GetAll(Pageable pagerequest) {
        return repo.findAll(pagerequest).getContent();
    }

    public Optional<SalaryScale> GetById(Long id) {
        return repo.findById(id);
    }

    public Long GetTotal(){
        return repo.count();
    }

    
}
