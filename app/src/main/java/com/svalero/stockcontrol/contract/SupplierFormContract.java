package com.svalero.stockcontrol.contract;

import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.domain.SupplierInDto;

public interface SupplierFormContract {

    interface Model {
        interface OnLoadSupplierListener {
            void onLoadSupplierSuccess(Supplier supplier);
            void onLoadSupplierError(String message);
        }

        interface OnSaveSupplierListener {
            void onSaveSupplierSuccess(Supplier supplier);
            void onSaveSupplierError(String message);
        }

        interface OnDeleteSupplierListener {
            void onDeleteSupplierSuccess();
            void onDeleteSupplierError(String message);
        }

        void loadSupplier(long id, OnLoadSupplierListener listener);
        void addSupplier(SupplierInDto supplierInDto, OnSaveSupplierListener listener);
        void modifySupplier(long id, SupplierInDto supplierInDto, OnSaveSupplierListener listener);
        void deleteSupplier(long id, OnDeleteSupplierListener listener);
    }

    interface View {
        void showSupplier(Supplier supplier);
        void showSaveSuccess();
        void showDeleteSuccess();
        void showErrorMessage(String message);
    }

    interface Presenter {
        void loadSupplier(long id);
        void saveSupplier(long id, SupplierInDto supplierInDto);
        void deleteSupplier(long id);
    }
}
