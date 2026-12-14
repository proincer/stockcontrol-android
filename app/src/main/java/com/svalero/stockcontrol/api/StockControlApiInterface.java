package com.svalero.stockcontrol.api;

import com.svalero.stockcontrol.domain.Category;
import com.svalero.stockcontrol.domain.Location;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.domain.ProductInDto;
import com.svalero.stockcontrol.domain.Supplier;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface StockControlApiInterface {

    // Products
    @GET("products")
    Call<List<Product>> getProducts();

    @GET("products/{id}")
    Call<Product> getProduct(@Path("id") long id);

    @POST("products")
    Call<Product> addProduct(@Body ProductInDto productInDto);

    @PUT("products/{id}")
    Call<Product> modifyProduct(@Path("id") long id, @Body ProductInDto productInDto);

    @DELETE("products/{id}")
    Call<Void> deleteProduct(@Path("id") long id);

    // Categories, suppliers and locations (for the drop-down lists)
    @GET("categories")
    Call<List<Category>> getCategories();

    @GET("suppliers")
    Call<List<Supplier>> getSuppliers();

    @GET("locations")
    Call<List<Location>> getLocations();
}
