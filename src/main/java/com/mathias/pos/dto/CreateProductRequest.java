package com.mathias.pos.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
public class CreateProductRequest {

    @NotBlank
    @Size(max = 255)
    private String name;

    @NotNull
    @Positive
    @Digits(integer = 10, fraction = 2)
    private BigDecimal price;

    @NotNull
    @PositiveOrZero
    private Integer currentStock;

    @NotNull
    @PositiveOrZero
    private Integer minStock;

    @NotNull
    private List<@NotBlank @Size(max = 255) String> codes;

}
