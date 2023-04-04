package zhc.go.tz.hrpayroll.repository;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import zhc.go.tz.hrpayroll.model.Allowance;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.EmployeeAllowance;

import java.util.List;

@Repository
public interface EmployeeAllowanceRepository extends JpaRepository<EmployeeAllowance,Long> {
    List<EmployeeAllowance> findByEmployee(Employee e);
}
