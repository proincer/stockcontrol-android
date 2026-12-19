package com.svalero.stockcontrol.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Movement {

    private long id;
    private String type;
    private int quantity;
    private float unitPrice;
    private String reason;
    private boolean confirmed;
    private String date;
    private long productId;
    private long materialCode;
    private String productDescription;
    private int productStock;
    private long employeeId;
    private String employeeName;
}
