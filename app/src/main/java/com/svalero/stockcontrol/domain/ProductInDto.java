package com.svalero.stockcontrol.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductInDto {

    private Long materialCode;
    private String description;
    private String unitOfMeasure;
    private Float price;
    private Integer stock;
    private Integer minStock;
    private Boolean active;
    private Long categoryId;
    private Long supplierId;
    private Long locationId;
}
