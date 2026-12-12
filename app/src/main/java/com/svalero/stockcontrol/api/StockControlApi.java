package com.svalero.stockcontrol.api;

import static com.svalero.stockcontrol.util.Constants.BASE_URL;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class StockControlApi {

    public static StockControlApiInterface buildInstance() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        return retrofit.create(StockControlApiInterface.class);
    }
}
