package com.svalero.stockcontrol.contract;

import com.svalero.stockcontrol.domain.Category;
import com.svalero.stockcontrol.domain.Location;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.domain.ProductInDto;
import com.svalero.stockcontrol.domain.Supplier;

import java.util.List;

public interface ProductFormContract {

    interface Model {
        interface OnLoadOptionsListener {
            void onLoadCategoriesSuccess(List<Category> categories);
            void onLoadSuppliersSuccess(List<Supplier> suppliers);
            void onLoadLocationsSuccess(List<Location> locations);
            void onLoadOptionsError(String message);
        }

        interface OnLoadProductListener {
            void onLoadProductSuccess(Product product);
            void onLoadProductError(String message);
        }

        interface OnSaveProductListener {
            void onSaveProductSuccess(Product product);
            void onSaveProductError(String message);
        }

        void loadOptions(OnLoadOptionsListener listener);
        void loadProduct(long id, OnLoadProductListener listener);
        void addProduct(ProductInDto productInDto, OnSaveProductListener listener);
        void modifyProduct(long id, ProductInDto productInDto, OnSaveProductListener listener);
    }

    interface View {
        void showCategories(List<Category> categories);
        void showSuppliers(List<Supplier> suppliers);
        void showLocations(List<Location> locations);
        void showProduct(Product product);
        void showSaveSuccess();
        void showErrorMessage(String message);
    }

    interface Presenter {
        void loadOptions();
        void loadProduct(long id);
        void saveProduct(long id, ProductInDto productInDto);
    }
}
