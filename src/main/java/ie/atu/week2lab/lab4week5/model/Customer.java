package ie.atu.week2lab.lab4week5.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Customer {
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;
    @NotBlank(message = "Customer name is required")
    private String name;

    @NotBlank(message = "Email is required")
    private String email;
}