package com.svalero.stockcontrol.presenter;

import android.content.Context;

import com.svalero.stockcontrol.contract.CountFormContract;
import com.svalero.stockcontrol.domain.InventoryCount;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.model.CountFormModel;

import java.util.List;

public class CountFormPresenter implements CountFormContract.Presenter,
        CountFormContract.Model.OnLoadProductsListener {

    private CountFormContract.Model model;
    private CountFormContract.View view;

    public CountFormPresenter(CountFormContract.View view, Context context) {
        this.view = view;
        this.model = new CountFormModel(context);
    }

    @Override
    public void loadProducts() {
        model.loadProducts(this);
    }

    @Override
    public void loadCount(long id) {
        InventoryCount inventoryCount = model.loadCount(id);
        if (inventoryCount != null) {
            view.showCount(inventoryCount);
        }
    }

    @Override
    public void saveCount(InventoryCount inventoryCount) {
        if (inventoryCount.getId() == 0) {
            model.addCount(inventoryCount);      // new count -> INSERT
        } else {
            model.modifyCount(inventoryCount);   // existing count -> UPDATE
        }
        view.showSaveSuccess();
    }

    @Override
    public void deleteCount(InventoryCount inventoryCount) {
        model.deleteCount(inventoryCount);
        view.showDeleteSuccess();
    }

    @Override
    public void onLoadProductsSuccess(List<Product> products) {
        view.showProducts(products);
    }

    @Override
    public void onLoadProductsError(String message) {
        view.showErrorMessage(message);
    }
}
