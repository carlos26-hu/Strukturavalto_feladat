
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
public class MachineCreateCommand {

    @NotBlank(message = "must not be blank")
    @Schema(defaultValue = "ASSY01")
    private String machineNumber;

    @NotBlank(message = "must not be blank")
    @MachineType()
    @Schema(description = "See in application.properties file")
    private String machineType;
}

