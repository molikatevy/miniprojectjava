package Model.dto;

import Model.entities.Student;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record StudentResponseDto(
        Long id,
        String fullName,
        String gender,
        LocalDate dateofbirth

) {

}



