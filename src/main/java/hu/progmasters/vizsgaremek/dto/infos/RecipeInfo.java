package hu.progmasters.vizsgaremek.dto.infos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecipeInfo {

    private Integer id;

    private String productCode;

    private String panelCode;

    private String coverCode;

    private String cableCode;

    private String cableLength;

    private String cableLengthTolerance;

    private boolean deleted;

    private String machineType;
}
