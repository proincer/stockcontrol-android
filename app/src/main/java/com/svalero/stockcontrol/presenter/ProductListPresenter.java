package com.svalero.stockcontrol.presenter;

import com.svalero.stockcontrol.contract.ProductListContract;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.model.ProductListModel;

import java.util.List;

public class ProductListPresenter implements ProductListContract.Presenter,
        ProductListContract.Model.OnLoadProductsListener {

    private ProductListContract.Model model;
    private ProductListContract.View view;

    public ProductListPresenter(ProductListContract.View view) {
        this.view = view;
        this.model = new ProductListModel();
    }

    @Override
    public void loadProducts() {
        model.loadProducts(this);
    }

    @Override
    public void onLoadProductsSuccess(List<Product> products) {
        view.listProducts(products);
    }

    @Override
    public void onLoadProductsError(String message) {
        view.showErrorMessage(message);
    }
}