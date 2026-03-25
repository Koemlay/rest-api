package co.istad.lay.springwebmvc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateProductRequest (
        @NotBlank(message = "Name is required")
        @Size(max = 150)
        String name,

        String description,

        @NotNull
        @Positive
        BigDecimal price,

        @Size(max = 250)
        String picture,

        @NotBlank(message = "Category ID is required")
        @Size(max = 250)
        String categoryId

)
{
}
