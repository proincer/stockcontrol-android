package com.svalero.stockcontrol.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.svalero.stockcontrol.domain.InventoryCount;

import java.util.List;

@Dao
public interface InventoryCountDao {

    @Query("SELECT * FROM inventory_counts ORDER BY id DESC")
    List<InventoryCount> getAll();

    @Query("SELECT * FROM inventory_counts WHERE id = :id")
    InventoryCount getById(long id);

    @Insert
    void insert(InventoryCount inventoryCount);

    @Update
    void update(InventoryCount inventoryCount);

    @Delete
    void delete(InventoryCount inventoryCount);
}
