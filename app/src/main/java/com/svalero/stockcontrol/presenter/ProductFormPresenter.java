package com.svalero.stockcontrol.presenter;

import com.svalero.stockcontrol.contract.ProductFormContract;
import com.svalero.stockcontrol.domain.Category;
import com.svalero.stockcontrol.domain.Location;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.domain.ProductInDto;
import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.model.ProductFormModel;

import java.util.List;

public class ProductFormPresenter implements ProductFormContract.Presenter,
        ProductFormContract.Model.OnLoadOptionsListener,
        ProductFormContract.Model.OnLoadProductListener,
        ProductFormContract.Model.OnSaveProductListener {

    private ProductFormContract.Model model;
    private ProductFormContract.View view;

    public ProductFormPresenter(ProductFormContract.View view) {
        this.view = view;
        this.model = new ProductFormModel();
    }

    @Override
    public void loadOptions() {
        model.loadOptions(this);
    }

    @Override
    public void loadProduct(long id) {
        model.loadProduct(id, this);
    }

    @Override
    public void saveProduct(long id, ProductInDto productInDto) {
        if (id == 0) {
            model.addProduct(productInDto, this);         // new product -> POST
        } else {
            model.modifyProduct(id, productInDto, this);  // existing product -> PUT
        }
    }

    @Override
    public void onLoadCategoriesSuccess(List<Category> categories) {
        view.showCategories(categories);
    }

    @Override
    public void onLoadSuppliersSuccess(List<Supplier> suppliers) {
        view.showSuppliers(suppliers);
    }

    @Override
    public void onLoadLocationsSuccess(List<Location> locations) {
        view.showLocations(locations);
    }

    @Override
    public void onLoadOptionsError(String message) {
        view.showErrorMessage(message);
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
    public void onSaveProductSuccess(Product product) {
        view.showSaveSuccess();
    }

    @Override
    public void onSaveProductError(String message) {
        view.showErrorMessage(message);
    }
}
