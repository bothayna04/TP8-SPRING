package ma.fst.studentapi.dto;

import jakarta.validation.constraints.*;

public record StudentRequestDTO(
        @NotBlank(message = "Le prénom est obligatoire") String firstName,
        @NotBlank(message = "Le nom est obligatoire") String lastName,
        @NotBlank @Email(message = "Format d'email invalide") String email,
        @NotBlank(message = "La filière est obligatoire") String major,
        @NotNull @Min(17) @Max(100) Integer age
) {}