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
import com.svalero.stockcontrol.adapter.ProductAdapter;
import com.svalero.stockcontrol.contract.ProductListContract;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.presenter.ProductListPresenter;

import java.util.ArrayList;
import java.util.List;

public class ProductListActivity extends AppCompatActivity implements ProductListContract.View {

    private ProductAdapter productAdapter;
    private ProductListPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recyclerView = findViewById(R.id.product_list);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        productAdapter = new ProductAdapter(new ArrayList<>());
        recyclerView.setAdapter(productAdapter);

        presenter = new ProductListPresenter(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.loadProducts();
    }

    @Override
    public void listProducts(List<Product> products) {
        productAdapter.setProducts(products);
    }

    @Override
    public void showErrorMessage(String message) {
        Toast.makeText(this, getString(R.string.error_loading_products) + ": " + message,
                Toast.LENGTH_LONG).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.actionbar_product_list, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_add) {
            startActivity(new Intent(this, ProductFormActivity.class));
            return true;
        }
        if (item.getItemId() == R.id.action_refresh) {
            presenter.loadProducts();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}