package com.svalero.stockcontrol.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Location {

    private long id;
    private String code;
    private int aisle;
    private int shelf;
    private int level;
    private float maxLoadKg;
    private float maxHeightCm;
    private boolean available;
    private String revisionDate;

    @Override
    public String toString() {
        return code;
    }
}
