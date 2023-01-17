package zhc.go.tz.hrpayroll.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import zhc.go.tz.hrpayroll.enums.UserRoleEnum;
import zhc.go.tz.hrpayroll.enums.UserStatusEnum;
import zhc.go.tz.hrpayroll.enums.ZoneEnum;
import zhc.go.tz.hrpayroll.utils.Auditable;


import javax.persistence.*;
import javax.validation.constraints.Email;
import java.io.Serializable;

@Table(name = "users")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ApplicationUser extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_id_seq")
    @SequenceGenerator(name = "user_id_seq", sequenceName = "USER_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "user_id")
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullname;

    @Email
    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "employee_number", nullable = false)
    private String employeeNumber;

    @Column(name = "mobile", nullable = false)
    private String mobile;

    @Column(name = "user_role", nullable = false)
    @Enumerated(EnumType.STRING)
    private UserRoleEnum userRole;

    @Column(name = "zone", nullable = false)
    @Enumerated(EnumType.STRING)
    private ZoneEnum zone;

    @Column(name = "user_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private UserStatusEnum userStatus;

    @Column(name = "otp", nullable = false)
    private String otp;

    @Column(name = "password", nullable = true)
    private String password;

    @Column(name = "password_key", nullable = true)
    private String passwordKey;

}
