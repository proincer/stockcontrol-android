package com.svalero.stockcontrol.presenter;

import com.svalero.stockcontrol.contract.SupplierFormContract;
import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.domain.SupplierInDto;
import com.svalero.stockcontrol.model.SupplierFormModel;

public class SupplierFormPresenter implements SupplierFormContract.Presenter,
        SupplierFormContract.Model.OnLoadSupplierListener,
        SupplierFormContract.Model.OnSaveSupplierListener,
        SupplierFormContract.Model.OnDeleteSupplierListener {

    private SupplierFormContract.Model model;
    private SupplierFormContract.View view;

    public SupplierFormPresenter(SupplierFormContract.View view) {
        this.view = view;
        this.model = new SupplierFormModel();
    }

    @Override
    public void loadSupplier(long id) {
        model.loadSupplier(id, this);
    }

    @Override
    public void saveSupplier(long id, SupplierInDto supplierInDto) {
        if (id == 0) {
            model.addSupplier(supplierInDto, this);         // new supplier -> POST
        } else {
            model.modifySupplier(id, supplierInDto, this);  // existing supplier -> PUT
        }
    }

    @Override
    public void deleteSupplier(long id) {
        model.deleteSupplier(id, this);
    }

    @Override
    public void onLoadSupplierSuccess(Supplier supplier) {
        view.showSupplier(supplier);
    }

    @Override
    public void onLoadSupplierError(String message) {
        view.showErrorMessage(message);
    }

    @Override
    public void onSaveSupplierSuccess(Supplier supplier) {
        view.showSaveSuccess();
    }

    @Override
    public void onSaveSupplierError(String message) {
        view.showErrorMessage(message);
    }

    @Override
    public void onDeleteSupplierSuccess() {
        view.showDeleteSuccess();
    }

    @Override
    public void onDeleteSupplierError(String message) {
        view.showErrorMessage(message);
    }
}
