package zhc.go.tz.hrpayroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import zhc.go.tz.hrpayroll.model.Allowance;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.EmployeeDeduction;

import java.util.List;

@Repository
public interface EmployeeDeductionRepository extends JpaRepository<EmployeeDeduction,Long> {
    List<EmployeeDeduction> findByEmployee(Employee e);
}
