package com.svalero.stockcontrol.model;

import com.svalero.stockcontrol.api.StockControlApi;
import com.svalero.stockcontrol.api.StockControlApiInterface;
import com.svalero.stockcontrol.contract.MovementContract;
import com.svalero.stockcontrol.domain.Employee;
import com.svalero.stockcontrol.domain.Movement;
import com.svalero.stockcontrol.domain.MovementInDto;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.util.ErrorUtils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovementModel implements MovementContract.Model {

    @Override
    public void loadOptions(OnLoadOptionsListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();

        api.getProducts().enqueue(new Callback<List<Product>>() {
            @Override
            public void onResponse(Call<List<Product>> call, Response<List<Product>> response) {
                if (response.isSuccessful()) {
                    listener.onLoadProductsSuccess(response.body());
                } else {
                    listener.onLoadOptionsError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<List<Product>> call, Throwable t) {
                listener.onLoadOptionsError(t.getMessage());
            }
        });

        api.getEmployees().enqueue(new Callback<List<Employee>>() {
            @Override
            public void onResponse(Call<List<Employee>> call, Response<List<Employee>> response) {
                if (response.isSuccessful()) {
                    listener.onLoadEmployeesSuccess(response.body());
                } else {
                    listener.onLoadOptionsError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<List<Employee>> call, Throwable t) {
                listener.onLoadOptionsError(t.getMessage());
            }
        });
    }

    @Override
    public void addMovement(MovementInDto movementInDto, OnAddMovementListener listener) {
        StockControlApiInterface api = StockControlApi.buildInstance();
        api.addMovement(movementInDto).enqueue(new Callback<Movement>() {
            @Override
            public void onResponse(Call<Movement> call, Response<Movement> response) {
                if (response.isSuccessful()) {
                    listener.onAddMovementSuccess(response.body());
                } else {
                    listener.onAddMovementError(ErrorUtils.getErrorMessage(response));
                }
            }

            @Override
            public void onFailure(Call<Movement> call, Throwable t) {
                listener.onAddMovementError(t.getMessage());
            }
        });
    }
}
