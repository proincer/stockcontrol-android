package com.svalero.stockcontrol.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {

    private long id;
    private long materialCode;
    private String description;
    private String unitOfMeasure;
    private float price;
    private int stock;
    private int minStock;
    private boolean active;
    private String registrationDate;
    private long categoryId;
    private String categoryName;
    private long supplierId;
    private String supplierName;
    private long locationId;
    private String locationCode;

    @Override
    public String toString() {
        return description + " (" + materialCode + ")";
    }
}
