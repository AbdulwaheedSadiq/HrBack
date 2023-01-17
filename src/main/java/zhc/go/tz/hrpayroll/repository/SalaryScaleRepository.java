package zhc.go.tz.hrpayroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import zhc.go.tz.hrpayroll.model.SalaryScale;

@Repository
public interface SalaryScaleRepository extends JpaRepository<SalaryScale,Long> {
}
