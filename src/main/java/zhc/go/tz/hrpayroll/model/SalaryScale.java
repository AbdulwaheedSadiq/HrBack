package zhc.go.tz.hrpayroll.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;


@Table(name = "salary_scale")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SalaryScale {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "salary_scale_id_seq")
    @SequenceGenerator(name = "salary_scale_id_seq", sequenceName = "SALARY_SCALE_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "salary_scale_id")
    private Long id;

    @Column(name = "scale", nullable = false)
    private String scale;

    @Column(name = "amount", nullable = false)
    private Double amount;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,mappedBy = "salaryScale")
    @JsonManagedReference(value = "salary-scale")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    @JsonIgnore
    private List<SalaryDetails> salaryDetails;



}
