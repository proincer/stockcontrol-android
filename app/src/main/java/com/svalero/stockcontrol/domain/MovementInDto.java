package com.svalero.stockcontrol.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MovementInDto {

    private String type;
    private Integer quantity;
    private Float unitPrice;
    private String reason;
    private Boolean confirmed;
    private Long materialCode;
    private Long employeeId;
}
