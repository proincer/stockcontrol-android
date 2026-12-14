package com.svalero.stockcontrol.model;

import com.svalero.stockcontrol.api.StockControlApi;
import com.svalero.stockcontrol.api.StockControlApiInterface;
import com.svalero.stockcontrol.contract.SupplierListContract;
import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.util.ErrorUtils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SupplierListModel implements SupplierListContract.Model {

    @Override
    public void loadSuppliers(OnLoadSuppliersListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        api.getSuppliers().enqueue(new Callback<List<Supplier>>() {
            @Override
            public void onResponse(Call<List<Supplier>> call, Response<List<Supplier>> response) {
                if (response.isSuccessful()) {
                    listener.onLoadSuppliersSuccess(response.body());
                } else {
                    listener.onLoadSuppliersError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<List<Supplier>> call, Throwable t) {
                listener.onLoadSuppliersError(t.getMessage());
            }
        });
    }
}
