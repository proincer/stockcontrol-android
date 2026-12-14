package com.svalero.stockcontrol.model;

import com.svalero.stockcontrol.api.StockControlApi;
import com.svalero.stockcontrol.api.StockControlApiInterface;
import com.svalero.stockcontrol.contract.ProductDetailContract;
import com.svalero.stockcontrol.domain.Product;

import com.svalero.stockcontrol.util.ErrorUtils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductDetailModel implements ProductDetailContract.Model {

    @Override
    public void loadProduct(long id, OnLoadProductListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        Call<Product> callProduct = api.getProduct(id);
        callProduct.enqueue(new Callback<Product>() {
            @Override
            public void onResponse(Call<Product> call, Response<Product> response) {
                if (response.isSuccessful()) {
                    listener.onLoadProductSuccess(response.body());
                } else {
                    listener.onLoadProductError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<Product> call, Throwable t) {
                listener.onLoadProductError(t.getMessage());
            }
        });
    }

    @Override
    public void deleteProduct(long id, OnDeleteProductListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        Call<Void> callDelete = api.deleteProduct(id);
        callDelete.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    listener.onDeleteProductSuccess();
                } else {
                    listener.onDeleteProductError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                listener.onDeleteProductError(t.getMessage());
            }
        });
    }
}
