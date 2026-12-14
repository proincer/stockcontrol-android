package com.svalero.stockcontrol.model;

import com.svalero.stockcontrol.api.StockControlApi;
import com.svalero.stockcontrol.api.StockControlApiInterface;
import com.svalero.stockcontrol.contract.ProductFormContract;
import com.svalero.stockcontrol.domain.Category;
import com.svalero.stockcontrol.domain.Location;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.domain.ProductInDto;
import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.util.ErrorUtils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductFormModel implements ProductFormContract.Model {

    @Override
    public void loadOptions(OnLoadOptionsListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();

        api.getCategories().enqueue(new Callback<List<Category>>() {
            @Override
            public void onResponse(Call<List<Category>> call, Response<List<Category>> response) {
                if (response.isSuccessful()) {
                    listener.onLoadCategoriesSuccess(response.body());
                } else {
                    listener.onLoadOptionsError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<List<Category>> call, Throwable t) {
                listener.onLoadOptionsError(t.getMessage());
            }
        });

        api.getSuppliers().enqueue(new Callback<List<Supplier>>() {
            @Override
            public void onResponse(Call<List<Supplier>> call, Response<List<Supplier>> response) {
                if (response.isSuccessful()) {
                    listener.onLoadSuppliersSuccess(response.body());
                } else {
                    listener.onLoadOptionsError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<List<Supplier>> call, Throwable t) {
                listener.onLoadOptionsError(t.getMessage());
            }
        });

        api.getLocations().enqueue(new Callback<List<Location>>() {
            @Override
            public void onResponse(Call<List<Location>> call, Response<List<Location>> response) {
                if (response.isSuccessful()) {
                    listener.onLoadLocationsSuccess(response.body());
                } else {
                    listener.onLoadOptionsError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<List<Location>> call, Throwable t) {
                listener.onLoadOptionsError(t.getMessage());
            }
        });
    }

    @Override
    public void loadProduct(long id, OnLoadProductListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        api.getProduct(id).enqueue(new Callback<Product>() {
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
    public void addProduct(ProductInDto productInDto, OnSaveProductListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        api.addProduct(productInDto).enqueue(new Callback<Product>() {
            @Override
            public void onResponse(Call<Product> call, Response<Product> response) {
                if (response.isSuccessful()) {
                    listener.onSaveProductSuccess(response.body());
                } else {
                    listener.onSaveProductError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<Product> call, Throwable t) {
                listener.onSaveProductError(t.getMessage());
            }
        });
    }

    @Override
    public void modifyProduct(long id, ProductInDto productInDto, OnSaveProductListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        api.modifyProduct(id, productInDto).enqueue(new Callback<Product>() {
            @Override
            public void onResponse(Call<Product> call, Response<Product> response) {
                if (response.isSuccessful()) {
                    listener.onSaveProductSuccess(response.body());
                } else {
                    listener.onSaveProductError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<Product> call, Throwable t) {
                listener.onSaveProductError(t.getMessage());
            }
        });
    }
}
