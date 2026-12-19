package com.svalero.stockcontrol.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SupplierInDto {

    private String supplierCode;
    private String name;
    private String email;
    private String phone;
    private Float rating;
    private Integer deliveryDays;
    private Boolean active;
    private Double latitude;
    private Double longitude;
}
