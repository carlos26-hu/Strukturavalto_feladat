
package hu.progmasters.vizsgaremek.dto.infos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MachineInfo {

    private Integer id;

    private String machineNumber;

    private String machineType;
}

