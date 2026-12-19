package com.svalero.stockcontrol.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Supplier {

    private long id;
    private String supplierCode;
    private String name;
    private String email;
    private String phone;
    private float rating;
    private int deliveryDays;
    private boolean active;
    private String registrationDate;
    private Double latitude;
    private Double longitude;

    @Override
    public String toString() {
        return name;
    }
}
