package hu.progmasters.vizsgaremek.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToMany(mappedBy = "machine", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<MachineStatus> statuses;

    private String machineNumber;

    private String machineType;

    public void addStatus(MachineStatus machineStatus) {

        if (statuses == null) {
            statuses = new ArrayList<>();
        }

        statuses.add(machineStatus);
        machineStatus.setMachine(this);
    }
}
