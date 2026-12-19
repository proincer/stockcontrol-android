package com.svalero.stockcontrol.presenter;

import com.svalero.stockcontrol.contract.MovementContract;
import com.svalero.stockcontrol.domain.Employee;
import com.svalero.stockcontrol.domain.Movement;
import com.svalero.stockcontrol.domain.MovementInDto;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.model.MovementModel;

import java.util.List;

public class MovementPresenter implements MovementContract.Presenter,
        MovementContract.Model.OnLoadOptionsListener,
        MovementContract.Model.OnAddMovementListener {

    private MovementContract.Model model;
    private MovementContract.View view;

    public MovementPresenter(MovementContract.View view) {
        this.view = view;
        this.model = new MovementModel();
    }

    @Override
    public void loadOptions() {
        model.loadOptions(this);
    }

    @Override
    public void addMovement(MovementInDto movementInDto) {
        model.addMovement(movementInDto, this);
    }

    @Override
    public void onLoadProductsSuccess(List<Product> products) {
        view.showProducts(products);
    }

    @Override
    public void onLoadEmployeesSuccess(List<Employee> employees) {
        view.showEmployees(employees);
    }

    @Override
    public void onLoadOptionsError(String message) {
        view.showErrorMessage(message);
    }

    @Override
    public void onAddMovementSuccess(Movement movement) {
        view.showMovementSuccess(movement);
    }

    @Override
    public void onAddMovementError(String message) {
        view.showErrorMessage(message);
    }
}
