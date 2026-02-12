package Model.dto;

import java.time.LocalDate;

public record StudentUpdateDto(
        Long id,
        String fullName,
        String gender,
        LocalDate dateOfBirth
) {

}
