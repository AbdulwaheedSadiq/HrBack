package zhc.go.tz.hrpayroll.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import zhc.go.tz.hrpayroll.utils.Auditable;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Table(name = "positions")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Position extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "position_id_seq")
    @SequenceGenerator(name = "position_id_seq", sequenceName = "POSITION_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "position_id")
    private Long id;

    @Column(name = "position_name", nullable = false)
    private String positionName;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,mappedBy = "position")
    @JsonManagedReference(value = "employment-positions")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    @JsonIgnore
    private List<EmploymentDetails> employmentDetails;
}
