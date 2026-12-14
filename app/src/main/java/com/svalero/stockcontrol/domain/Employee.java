package com.svalero.stockcontrol.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Employee {

    private long id;
    private String name;
    private String dni;
    private String email;
    private String position;
    private float salary;
    private int accessLevel;
    private boolean active;
    private String hireDate;

    @Override
    public String toString() {
        return name;
    }
}
