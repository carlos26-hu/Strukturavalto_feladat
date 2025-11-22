package hu.progmasters.vizsgaremek.domain;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String userName;

    private String taxNumber;

    private String placeOfBirth;

    private LocalDate dateOfBirth;

    private boolean deleted;

    public User(String userName, String taxNumber, String placeOfBirth, LocalDate dateOfBirth) {
        this.userName = userName;
        this.taxNumber = taxNumber;
        this.placeOfBirth = placeOfBirth;
        this.dateOfBirth = dateOfBirth;
        this.deleted = false;

    }
}
