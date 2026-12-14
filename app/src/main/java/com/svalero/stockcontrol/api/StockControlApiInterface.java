package com.svalero.stockcontrol.api;

import com.svalero.stockcontrol.domain.Product;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface StockControlApiInterface {

    @GET("products")
    Call<List<Product>> getProducts();

    @GET("products/{id}")
    Call<Product> getProduct(@Path("id") long id);

    @DELETE("products/{id}")
    Call<Void> deleteProduct(@Path("id") long id);
}