package com.svalero.stockcontrol.model;

import android.content.Context;

import com.svalero.stockcontrol.contract.CountListContract;
import com.svalero.stockcontrol.db.AppDatabase;
import com.svalero.stockcontrol.domain.InventoryCount;

import java.util.List;

public class CountListModel implements CountListContract.Model {

    private final AppDatabase db;

    public CountListModel(Context context) {
        db = AppDatabase.getInstance(context);
    }

    @Override
    public List<InventoryCount> loadCounts() {
        return db.inventoryCountDao().getAll();
    }
}
