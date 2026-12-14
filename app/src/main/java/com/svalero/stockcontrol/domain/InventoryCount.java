package com.svalero.stockcontrol.domain;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity(tableName = "inventory_counts")
public class InventoryCount {

    @PrimaryKey(autoGenerate = true)
    private long id;
    @ColumnInfo(name = "material_code")
    private long materialCode;
    @ColumnInfo(name = "product_description")
    private String productDescription;
    @ColumnInfo(name = "counted_quantity")
    private int countedQuantity;
    @ColumnInfo
    private String notes;
    @ColumnInfo(name = "count_date")
    private String countDate;
    @ColumnInfo
    private boolean reviewed;
    @ColumnInfo(typeAffinity = ColumnInfo.BLOB)
    private byte[] photo;   // will be used with the camera feature
}
