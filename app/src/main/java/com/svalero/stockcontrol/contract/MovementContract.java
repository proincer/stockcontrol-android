package com.svalero.stockcontrol.contract;

import com.svalero.stockcontrol.domain.Employee;
import com.svalero.stockcontrol.domain.Movement;
import com.svalero.stockcontrol.domain.MovementInDto;
import com.svalero.stockcontrol.domain.Product;

import java.util.List;

public interface MovementContract {

    interface Model {
        interface OnLoadOptionsListener {
            void onLoadProductsSuccess(List<Product> products);
            void onLoadEmployeesSuccess(List<Employee> employees);
            void onLoadOptionsError(String message);
        }

        interface OnAddMovementListener {
            void onAddMovementSuccess(Movement movement);
            void onAddMovementError(String message);
        }

        void loadOptions(OnLoadOptionsListener listener);
        void addMovement(MovementInDto movementInDto, OnAddMovementListener listener);
    }

    interface View {
        void showProducts(List<Product> products);
        void showEmployees(List<Employee> employees);
        void showMovementSuccess(Movement movement);
        void showErrorMessage(String message);
    }

    interface Presenter {
        void loadOptions();
        void addMovement(MovementInDto movementInDto);
    }
}
