package com.svalero.stockcontrol.presenter;

import com.svalero.stockcontrol.contract.SupplierListContract;
import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.model.SupplierListModel;

import java.util.List;

public class SupplierListPresenter implements SupplierListContract.Presenter,
        SupplierListContract.Model.OnLoadSuppliersListener {

    private SupplierListContract.Model model;
    private SupplierListContract.View view;

    public SupplierListPresenter(SupplierListContract.View view) {
        this.view = view;
        this.model = new SupplierListModel();
    }

    @Override
    public void loadSuppliers() {
        model.loadSuppliers(this);
    }

    @Override
    public void onLoadSuppliersSuccess(List<Supplier> suppliers) {
        view.listSuppliers(suppliers);
    }

    @Override
    public void onLoadSuppliersError(String message) {
        view.showErrorMessage(message);
    }
}
