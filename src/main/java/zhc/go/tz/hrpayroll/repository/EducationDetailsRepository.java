package zhc.go.tz.hrpayroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import zhc.go.tz.hrpayroll.model.Allowance;
import zhc.go.tz.hrpayroll.model.EducationDetails;
import zhc.go.tz.hrpayroll.model.Employee;

import java.util.List;

@Repository
public interface EducationDetailsRepository extends JpaRepository<EducationDetails,Long> {
    List<EducationDetails> findByEmployee(Employee e);
}
