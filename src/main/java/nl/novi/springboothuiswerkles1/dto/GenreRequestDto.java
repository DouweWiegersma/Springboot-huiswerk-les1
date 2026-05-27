package nl.novi.springboothuiswerkles1.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GenreRequestDto(

        @NotBlank(message = ("name cannot be blank"))
        @Size(min = 2, max = 100, message = ("name must be between 2 and 100 characters"))
        String name,
        @Size(max = 255, message = ("description cannot have more than 255 characters"))
        String description
) {
}
