package com.svalero.stockcontrol.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Category {

    private long id;
    private String name;
    private String code;
    private String description;
    private float maxTemperature;
    private int priority;
    private boolean active;
    private String creationDate;

    @Override
    public String toString() {
        return name;
    }
}
