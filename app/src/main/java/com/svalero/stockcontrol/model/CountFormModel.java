package com.svalero.stockcontrol.model;

import android.content.Context;

import com.svalero.stockcontrol.api.StockControlApi;
import com.svalero.stockcontrol.api.StockControlApiInterface;
import com.svalero.stockcontrol.contract.CountFormContract;
import com.svalero.stockcontrol.db.AppDatabase;
import com.svalero.stockcontrol.domain.InventoryCount;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.util.ErrorUtils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CountFormModel implements CountFormContract.Model {

    private final AppDatabase db;

    public CountFormModel(Context context) {
        db = AppDatabase.getInstance(context);
    }

    @Override
    public void loadProducts(OnLoadProductsListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        api.getProducts().enqueue(new Callback<List<Product>>() {
            @Override
            public void onResponse(Call<List<Product>> call, Response<List<Product>> response) {
                if (response.isSuccessful()) {
                    listener.onLoadProductsSuccess(response.body());
                } else {
                    listener.onLoadProductsError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<List<Product>> call, Throwable t) {
                listener.onLoadProductsError(t.getMessage());
            }
        });
    }

    @Override
    public InventoryCount loadCount(long id) {
        return db.inventoryCountDao().getById(id);
    }

    @Override
    public void addCount(InventoryCount inventoryCount) {
        db.inventoryCountDao().insert(inventoryCount);
    }

    @Override
    public void modifyCount(InventoryCount inventoryCount) {
        db.inventoryCountDao().update(inventoryCount);
    }

    @Override
    public void deleteCount(InventoryCount inventoryCount) {
        db.inventoryCountDao().delete(inventoryCount);
    }
}
