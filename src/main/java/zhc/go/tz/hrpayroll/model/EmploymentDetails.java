package zhc.go.tz.hrpayroll.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import zhc.go.tz.hrpayroll.enums.ZoneEnum;
import zhc.go.tz.hrpayroll.utils.Auditable;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Table(name = "employment_details")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmploymentDetails extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "employment_details_id_seq")
    @SequenceGenerator(name = "employment_details_id_seq", sequenceName = "EMPLOYMENT_DETAILS_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "employment_details_id")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "employee_id", referencedColumnName = "employee_id")
    @JsonBackReference(value = "employee-employment")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    private Employee employee;

    @ManyToOne(optional = false)
    @JoinColumn(name = "position_id", referencedColumnName = "position_id")
    @JsonBackReference(value = "employee-position")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    private Position position;

    @Column(name = "zone", nullable = false)
    @Enumerated(EnumType.STRING)
    private ZoneEnum zone;

    @Column(name = "employment_date")
    private Date employmentDate;

    @Column(name = "confirmation_date")
    private Date confirmationDate;

}
