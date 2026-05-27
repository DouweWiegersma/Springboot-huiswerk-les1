package nl.novi.springboothuiswerkles1.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PublisherRequestDto(

        @NotBlank(message = "name cannot be blank")
        @Size(max = 50, message = ("name cannot have more than 50 characters"))
        String name,
        String address,
        String contactDetails
) {
}
