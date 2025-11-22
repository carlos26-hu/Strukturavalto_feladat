package hu.progmasters.vizsgaremek.dto;


import hu.progmasters.vizsgaremek.exceptionhandling.MachineType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecipeCreateCommand {

    @NotBlank(message = "must not be blank")
    @Schema(defaultValue = "P0001")
    private String productCode;

    @NotBlank(message = "must not be blank")
    @Schema(defaultValue = "PP0001")
    private String panelCode;

    @NotBlank(message = "must not be blank")
    @Schema(defaultValue = "PC0001")
    private String coverCode;

    @NotBlank(message = "must not be blank")
    @Schema(defaultValue = "PK0001")
    private String cableCode;

    @NotBlank(message = "must not be blank")
    @Schema(defaultValue = "100")
    private String cableLength;

    @NotBlank(message = "must not be blank")
    @Schema(defaultValue = "5")
    private String cableLengthTolerance;

    @NotBlank(message = "must not be blank")
    @MachineType()
    @Schema(description = "See in application.properties file")
    private String machineType;
}
