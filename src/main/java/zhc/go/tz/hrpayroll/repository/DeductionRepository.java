package zhc.go.tz.hrpayroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import zhc.go.tz.hrpayroll.model.Allowance;
import zhc.go.tz.hrpayroll.model.Deduction;

@Repository
public interface DeductionRepository extends JpaRepository<Deduction,Long> {
}
