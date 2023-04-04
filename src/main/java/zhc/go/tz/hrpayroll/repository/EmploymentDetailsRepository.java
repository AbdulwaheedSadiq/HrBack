package zhc.go.tz.hrpayroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import zhc.go.tz.hrpayroll.model.Allowance;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.EmploymentDetails;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmploymentDetailsRepository extends JpaRepository<EmploymentDetails,Long> {
    List<EmploymentDetails> findByEmployee(Employee e);
}
