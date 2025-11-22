package hu.progmasters.vizsgaremek.domain;

import hu.progmasters.vizsgaremek.domain.enums.StatusType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.sql.Timestamp;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MachineStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "machine_id")
    private Machine machine;

    @Enumerated(EnumType.STRING)
    private StatusType statusType;

    @OneToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private String stationNumber;

    private Timestamp startTime;

    private Timestamp endTime;

    private String description;

    private Boolean active;
}
