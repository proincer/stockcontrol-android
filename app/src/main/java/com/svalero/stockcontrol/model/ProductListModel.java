package com.svalero.stockcontrol.model;

import com.svalero.stockcontrol.api.StockControlApi;
import com.svalero.stockcontrol.api.StockControlApiInterface;
import com.svalero.stockcontrol.contract.ProductListContract;
import com.svalero.stockcontrol.domain.Product;

import java.util.List;

import com.svalero.stockcontrol.util.ErrorUtils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductListModel implements ProductListContract.Model {

    @Override
    public void loadProducts(OnLoadProductsListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        Call<List<Product>> callProducts = api.getProducts();
        callProducts.enqueue(new Callback<List<Product>>() {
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
}
