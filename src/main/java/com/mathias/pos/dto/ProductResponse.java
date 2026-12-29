package com.mathias.pos.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
public class ProductResponse {

    private Long id;
    private String name;
    private BigDecimal price;
    private Integer currentStock;
    private Integer minStock;
    private boolean active;
    private List<String> codes;

}
