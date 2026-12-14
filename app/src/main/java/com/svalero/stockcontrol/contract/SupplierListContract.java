package com.svalero.stockcontrol.contract;

import com.svalero.stockcontrol.domain.Supplier;

import java.util.List;

public interface SupplierListContract {

    interface Model {
        interface OnLoadSuppliersListener {
            void onLoadSuppliersSuccess(List<Supplier> suppliers);
            void onLoadSuppliersError(String message);
        }
        void loadSuppliers(OnLoadSuppliersListener listener);
    }

    interface View {
        void listSuppliers(List<Supplier> suppliers);
        void showErrorMessage(String message);
    }

    interface Presenter {
        void loadSuppliers();
    }
}
