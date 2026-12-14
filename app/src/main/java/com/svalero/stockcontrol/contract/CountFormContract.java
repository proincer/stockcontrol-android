package com.svalero.stockcontrol.contract;

import com.svalero.stockcontrol.domain.InventoryCount;
import com.svalero.stockcontrol.domain.Product;

import java.util.List;

public interface CountFormContract {

    interface Model {
        // Products come from the API (asynchronous -> listener)
        interface OnLoadProductsListener {
            void onLoadProductsSuccess(List<Product> products);
            void onLoadProductsError(String message);
        }
        void loadProducts(OnLoadProductsListener listener);

        // Counts are stored in Room (local -> direct result)
        InventoryCount loadCount(long id);
        void addCount(InventoryCount inventoryCount);
        void modifyCount(InventoryCount inventoryCount);
        void deleteCount(InventoryCount inventoryCount);
    }

    interface View {
        void showProducts(List<Product> products);
        void showCount(InventoryCount inventoryCount);
        void showSaveSuccess();
        void showDeleteSuccess();
        void showErrorMessage(String message);
    }

    interface Presenter {
        void loadProducts();
        void loadCount(long id);
        void saveCount(InventoryCount inventoryCount);
        void deleteCount(InventoryCount inventoryCount);
    }
}
