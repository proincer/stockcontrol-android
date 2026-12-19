package com.svalero.stockcontrol.model;

import com.svalero.stockcontrol.api.StockControlApi;
import com.svalero.stockcontrol.api.StockControlApiInterface;
import com.svalero.stockcontrol.contract.SupplierFormContract;
import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.domain.SupplierInDto;
import com.svalero.stockcontrol.util.ErrorUtils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SupplierFormModel implements SupplierFormContract.Model {

    @Override
    public void loadSupplier(long id, OnLoadSupplierListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        api.getSupplier(id).enqueue(new Callback<Supplier>() {
            @Override
            public void onResponse(Call<Supplier> call, Response<Supplier> response) {
                if (response.isSuccessful()) {
                    listener.onLoadSupplierSuccess(response.body());
                } else {
                    listener.onLoadSupplierError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<Supplier> call, Throwable t) {
                listener.onLoadSupplierError(t.getMessage());
            }
        });
    }

    @Override
    public void addSupplier(SupplierInDto supplierInDto, OnSaveSupplierListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        api.addSupplier(supplierInDto).enqueue(new Callback<Supplier>() {
            @Override
            public void onResponse(Call<Supplier> call, Response<Supplier> response) {
                if (response.isSuccessful()) {
                    listener.onSaveSupplierSuccess(response.body());
                } else {
                    listener.onSaveSupplierError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<Supplier> call, Throwable t) {
                listener.onSaveSupplierError(t.getMessage());
            }
        });
    }

    @Override
    public void modifySupplier(long id, SupplierInDto supplierInDto, OnSaveSupplierListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        api.modifySupplier(id, supplierInDto).enqueue(new Callback<Supplier>() {
            @Override
            public void onResponse(Call<Supplier> call, Response<Supplier> response) {
                if (response.isSuccessful()) {
                    listener.onSaveSupplierSuccess(response.body());
                } else {
                    listener.onSaveSupplierError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<Supplier> call, Throwable t) {
                listener.onSaveSupplierError(t.getMessage());
            }
        });
    }

    @Override
    public void deleteSupplier(long id, OnDeleteSupplierListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        api.deleteSupplier(id).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    listener.onDeleteSupplierSuccess();
                } else {
                    listener.onDeleteSupplierError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                listener.onDeleteSupplierError(t.getMessage());
            }
        });
    }
}
