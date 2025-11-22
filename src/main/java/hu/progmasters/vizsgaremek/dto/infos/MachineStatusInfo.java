package hu.progmasters.vizsgaremek.dto.infos;

import hu.progmasters.vizsgaremek.domain.enums.StatusType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MachineStatusInfo {

    private Integer id;

    private Integer machineId;

    private StatusType statusType;

    private Timestamp startTime;

    private String description;

    private Boolean active;
}