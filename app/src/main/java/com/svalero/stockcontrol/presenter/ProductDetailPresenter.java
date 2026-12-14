package com.svalero.stockcontrol.presenter;

import com.svalero.stockcontrol.contract.ProductDetailContract;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.model.ProductDetailModel;

public class ProductDetailPresenter implements ProductDetailContract.Presenter,
        ProductDetailContract.Model.OnLoadProductListener,
        ProductDetailContract.Model.OnDeleteProductListener {

    private ProductDetailContract.Model model;
    private ProductDetailContract.View view;

    public ProductDetailPresenter(ProductDetailContract.View view) {
        this.view = view;
        this.model = new ProductDetailModel();
    }

    @Override
    public void loadProduct(long id) {
        model.loadProduct(id, this);
    }

    @Override
    public void deleteProduct(long id) {
        model.deleteProduct(id, this);
    }

    @Override
    public void onLoadProductSuccess(Product product) {
        view.showProduct(product);
    }

    @Override
    public void onLoadProductError(String message) {
        view.showErrorMessage(message);
    }

    @Override
    public void onDeleteProductSuccess() {
        view.showDeleteSuccess();
    }

    @Override
    public void onDeleteProductError(String message) {
        view.showErrorMessage(message);
    }
}