package com.svalero.stockcontrol.api;

import com.svalero.stockcontrol.domain.Product;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface StockControlApiInterface {

    @GET("products")
    Call<List<Product>> getProducts();
}