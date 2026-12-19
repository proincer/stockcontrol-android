package com.svalero.stockcontrol.presenter;

import android.content.Context;

import com.svalero.stockcontrol.contract.CountListContract;
import com.svalero.stockcontrol.model.CountListModel;

public class CountListPresenter implements CountListContract.Presenter {

    private CountListContract.Model model;
    private CountListContract.View view;

    public CountListPresenter(CountListContract.View view, Context context) {
        this.view = view;
        this.model = new CountListModel(context);
    }

    @Override
    public void loadCounts() {
        // Room is local and fast: the result comes back directly, no listener needed
        view.listCounts(model.loadCounts());
    }
}
