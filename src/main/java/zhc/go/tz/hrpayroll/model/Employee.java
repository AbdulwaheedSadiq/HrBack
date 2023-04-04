package zhc.go.tz.hrpayroll.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import zhc.go.tz.hrpayroll.enums.EmployeeStatusEnum;
import zhc.go.tz.hrpayroll.enums.GenderEnum;
import zhc.go.tz.hrpayroll.enums.UserRoleEnum;
import zhc.go.tz.hrpayroll.utils.Auditable;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Table(name = "employees")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Employee extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "employee_id_seq")
    @SequenceGenerator(name = "employee_id_seq", sequenceName = "EMPLOYEE_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "employee_id")
    private Long id;

    @Column(name = "employee_number", nullable = false)
    private String employeeNumber;

    @Column(name = "full_name", nullable = false)
    private String fullname;

    @Column(name = "gender", nullable = false)
    @Enumerated(EnumType.STRING)
    private GenderEnum gender;

    @Column(name = "mobile", nullable = false)
    private String mobile;

    @Column(name = "email", nullable = true)
    private String email;

    @Column(name = "is_declared", nullable = false)
    private Boolean isDeclared = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "employee_status", nullable = false)
    private EmployeeStatusEnum employeeStatus;


    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,mappedBy = "employee")
    @JsonManagedReference(value = "employee-salary")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    @JsonIgnore
    private List<SalaryDetails> salaryDetails;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,mappedBy = "employee")
    @JsonManagedReference(value = "employee-education")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    @JsonIgnore
    private List<EducationDetails> educationDetails;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,mappedBy = "employee")
    @JsonManagedReference(value = "employee-employment")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    @JsonIgnore
    private List<EmploymentDetails> employmentDetails;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,mappedBy = "employee")
    @JsonManagedReference(value = "employee-allowances")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    @JsonIgnore
    private List<EmployeeAllowance> employeeAllowances;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,mappedBy = "employee")
    @JsonManagedReference(value = "employee-deductions")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    @JsonIgnore
    private List<EmployeeDeduction> employeeDeductions;


}
