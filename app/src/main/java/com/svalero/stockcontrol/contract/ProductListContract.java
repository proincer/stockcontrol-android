package com.svalero.stockcontrol.contract;

import com.svalero.stockcontrol.domain.Product;

import java.util.List;

public interface ProductListContract {

    interface Model {
        interface OnLoadProductsListener {
            void onLoadProductsSuccess(List<Product> products);
            void onLoadProductsError(String message);
        }
        void loadProducts(OnLoadProductsListener listener);
    }

    interface View {
        void listProducts(List<Product> products);
        void showErrorMessage(String message);
    }

    interface Presenter {
        void loadProducts();
    }
}
