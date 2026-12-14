package com.svalero.stockcontrol.util;

public class Constants {
    public static final String BASE_URL = "http://10.0.2.2:8080/";
    public static final String DATABASE_NAME = "stockcontrol";
    public static final String PRODUCT_ID = "productId";
    public static final String SUPPLIER_ID = "supplierId";
    public static final String COUNT_ID = "countId";

    // Values the API expects for the movement type (same order as the movement_types array)
    public static final String[] MOVEMENT_TYPES = {"ENTRY", "EXIT", "ADJUSTMENT"};
}
