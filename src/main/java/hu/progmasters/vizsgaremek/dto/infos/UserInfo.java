package hu.progmasters.vizsgaremek.dto.infos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserInfo {

    private Integer id;

    private String name;

    private String taxNumber;

    private String placeOfBirth;

    private LocalDate dateOfBirth;

    private boolean deleted;
}
