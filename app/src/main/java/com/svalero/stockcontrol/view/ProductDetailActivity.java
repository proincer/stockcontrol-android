package com.svalero.stockcontrol.view;

import static com.svalero.stockcontrol.util.Constants.PRODUCT_ID;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.svalero.stockcontrol.R;
import com.svalero.stockcontrol.contract.ProductDetailContract;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.presenter.ProductDetailPresenter;

public class ProductDetailActivity extends AppCompatActivity implements ProductDetailContract.View {

    private ProductDetailPresenter presenter;
    private long productId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        productId = getIntent().getLongExtra(PRODUCT_ID, 0);
        presenter = new ProductDetailPresenter(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.loadProduct(productId);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.actionbar_product_detail, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_movement) {
            Intent intent = new Intent(this, MovementActivity.class);
            intent.putExtra(PRODUCT_ID, productId);
            startActivity(intent);
            return true;
        }
        if (item.getItemId() == R.id.action_edit) {
            Intent intent = new Intent(this, ProductFormActivity.class);
            intent.putExtra(PRODUCT_ID, productId);
            startActivity(intent);
            return true;
        }
        if (item.getItemId() == R.id.action_delete) {
            showDeleteDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showDeleteDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_product_title)
                .setMessage(R.string.delete_product_message)
                .setPositiveButton(R.string.yes, (dialog, which) -> presenter.deleteProduct(productId))
                .setNegativeButton(R.string.no, (dialog, which) -> dialog.dismiss())
                .show();
    }

    @Override
    public void showProduct(Product product) {
        ((TextView) findViewById(R.id.tv_detail_description)).setText(product.getDescription());
        ((TextView) findViewById(R.id.tv_detail_code)).setText(getString(R.string.material_code_value, product.getMaterialCode()));
        ((TextView) findViewById(R.id.tv_detail_stock)).setText(getString(R.string.stock_value, product.getStock()));
        ((TextView) findViewById(R.id.tv_detail_min_stock)).setText(getString(R.string.min_stock_value, product.getMinStock()));
        ((TextView) findViewById(R.id.tv_detail_price)).setText(getString(R.string.price_value, product.getPrice()));
        ((TextView) findViewById(R.id.tv_detail_unit)).setText(getString(R.string.unit_value, product.getUnitOfMeasure()));
        ((TextView) findViewById(R.id.tv_detail_category)).setText(getString(R.string.category_value, product.getCategoryName()));
        ((TextView) findViewById(R.id.tv_detail_supplier)).setText(getString(R.string.supplier_value, product.getSupplierName()));
        ((TextView) findViewById(R.id.tv_detail_location)).setText(getString(R.string.location_value, product.getLocationCode()));
        ((CheckBox) findViewById(R.id.cb_detail_active)).setChecked(product.isActive());
    }

    @Override
    public void showDeleteSuccess() {
        Toast.makeText(this, R.string.product_deleted, Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public void showErrorMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
