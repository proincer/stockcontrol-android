package com.svalero.stockcontrol.contract;

import com.svalero.stockcontrol.domain.InventoryCount;

import java.util.List;

public interface CountListContract {

    interface Model {
        List<InventoryCount> loadCounts();
    }

    interface View {
        void listCounts(List<InventoryCount> counts);
    }

    interface Presenter {
        void loadCounts();
    }
}
