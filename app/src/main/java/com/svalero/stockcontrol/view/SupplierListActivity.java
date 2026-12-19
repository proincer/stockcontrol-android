package com.svalero.stockcontrol.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.svalero.stockcontrol.R;
import com.svalero.stockcontrol.adapter.SupplierAdapter;
import com.svalero.stockcontrol.contract.SupplierListContract;
import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.presenter.SupplierListPresenter;

import java.util.ArrayList;
import java.util.List;

public class SupplierListActivity extends AppCompatActivity implements SupplierListContract.View {

    private SupplierAdapter supplierAdapter;
    private SupplierListPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_supplier_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recyclerView = findViewById(R.id.supplier_list);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        supplierAdapter = new SupplierAdapter(new ArrayList<>());
        recyclerView.setAdapter(supplierAdapter);

        presenter = new SupplierListPresenter(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.loadSuppliers();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.actionbar_supplier_list, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_add) {
            startActivity(new Intent(this, SupplierFormActivity.class));
            return true;
        }
        if (item.getItemId() == R.id.action_map) {
            startActivity(new Intent(this, SupplierMapActivity.class));
            return true;
        }
        if (item.getItemId() == R.id.action_refresh) {
            presenter.loadSuppliers();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void listSuppliers(List<Supplier> suppliers) {
        supplierAdapter.setSuppliers(suppliers);
    }

    @Override
    public void showErrorMessage(String message) {
        Toast.makeText(this, getString(R.string.error_loading_suppliers) + ": " + message,
                Toast.LENGTH_LONG).show();
    }
}
