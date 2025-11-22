package hu.progmasters.vizsgaremek.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecipeModifyCommand {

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
}
