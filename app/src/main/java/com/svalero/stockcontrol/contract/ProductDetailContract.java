package com.svalero.stockcontrol.contract;

import com.svalero.stockcontrol.domain.Product;

public interface ProductDetailContract {

    interface Model {
        interface OnLoadProductListener {
            void onLoadProductSuccess(Product product);
            void onLoadProductError(String message);
        }

        interface OnDeleteProductListener {
            void onDeleteProductSuccess();
            void onDeleteProductError(String message);
        }

        void loadProduct(long id, OnLoadProductListener listener);
        void deleteProduct(long id, OnDeleteProductListener listener);
    }

    interface View {
        void showProduct(Product product);
        void showDeleteSuccess();
        void showErrorMessage(String message);
    }

    interface Presenter {
        void loadProduct(long id);
        void deleteProduct(long id);
    }
}