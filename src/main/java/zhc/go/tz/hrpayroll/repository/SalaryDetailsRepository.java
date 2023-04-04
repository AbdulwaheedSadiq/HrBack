package zhc.go.tz.hrpayroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.SalaryDetails;

import java.util.List;

@Repository
public interface SalaryDetailsRepository extends JpaRepository<SalaryDetails,Long> {
    List<SalaryDetails> findByEmployee(Employee e);
}
