package com.svalero.stockcontrol.view;

import static com.svalero.stockcontrol.util.Constants.COUNT_ID;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.svalero.stockcontrol.R;
import com.svalero.stockcontrol.contract.CountFormContract;
import com.svalero.stockcontrol.domain.InventoryCount;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.presenter.CountFormPresenter;

import java.time.LocalDate;
import java.util.List;

public class CountFormActivity extends AppCompatActivity implements CountFormContract.View {

    private CountFormPresenter presenter;
    private long countId;                 // 0 = new count, other = count being edited
    private InventoryCount inventoryCount; // count being edited (null when adding)

    private Spinner spProduct;
    private EditText etCountedQuantity;
    private EditText etNotes;
    private CheckBox cbReviewed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_count_form);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spProduct = findViewById(R.id.sp_product);
        etCountedQuantity = findViewById(R.id.et_counted_quantity);
        etNotes = findViewById(R.id.et_notes);
        cbReviewed = findViewById(R.id.cb_reviewed);

        countId = getIntent().getLongExtra(COUNT_ID, 0);
        setTitle(countId == 0 ? R.string.new_count : R.string.edit_count);

        presenter = new CountFormPresenter(this, this);
        if (countId != 0) {
            presenter.loadCount(countId);
        }
        presenter.loadProducts();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        if (countId != 0) {
            getMenuInflater().inflate(R.menu.actionbar_count_form, menu);
        }
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_delete) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.delete_count_title)
                    .setMessage(R.string.delete_count_message)
                    .setPositiveButton(R.string.yes, (dialog, which) -> presenter.deleteCount(inventoryCount))
                    .setNegativeButton(R.string.no, (dialog, which) -> dialog.dismiss())
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // Called from the Save button (android:onClick in the layout)
    public void saveCount(View view) {
        if (spProduct.getSelectedItem() == null) {
            Toast.makeText(this, R.string.products_not_loaded, Toast.LENGTH_LONG).show();
            return;
        }
        String quantityText = etCountedQuantity.getText().toString().trim();
        if (quantityText.isEmpty()) {
            etCountedQuantity.setError(getString(R.string.required_field));
            return;
        }
        int countedQuantity;
        try {
            countedQuantity = Integer.parseInt(quantityText);
        } catch (NumberFormatException e) {
            etCountedQuantity.setError(getString(R.string.invalid_number));
            return;
        }

        Product product = (Product) spProduct.getSelectedItem();
        InventoryCount count = InventoryCount.builder()
                .id(countId)   // 0 -> Room generates a new id when inserting
                .materialCode(product.getMaterialCode())
                .productDescription(product.getDescription())
                .countedQuantity(countedQuantity)
                .notes(etNotes.getText().toString().trim())
                .countDate(inventoryCount == null ? LocalDate.now().toString() : inventoryCount.getCountDate())
                .reviewed(cbReviewed.isChecked())
                .photo(inventoryCount == null ? null : inventoryCount.getPhoto())
                .build();

        presenter.saveCount(count);
    }

    @Override
    public void showProducts(List<Product> products) {
        ArrayAdapter<Product> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, products);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spProduct.setAdapter(adapter);
        selectCountProduct();
    }

    @Override
    public void showCount(InventoryCount inventoryCount) {
        this.inventoryCount = inventoryCount;
        etCountedQuantity.setText(String.valueOf(inventoryCount.getCountedQuantity()));
        etNotes.setText(inventoryCount.getNotes());
        cbReviewed.setChecked(inventoryCount.isReviewed());
        selectCountProduct();
    }

    // Select in the drop-down the product of the count being edited
    private void selectCountProduct() {
        if (inventoryCount == null || spProduct.getAdapter() == null) {
            return;
        }
        for (int i = 0; i < spProduct.getAdapter().getCount(); i++) {
            Product product = (Product) spProduct.getAdapter().getItem(i);
            if (product.getMaterialCode() == inventoryCount.getMaterialCode()) {
                spProduct.setSelection(i);
                return;
            }
        }
    }

    @Override
    public void showSaveSuccess() {
        Toast.makeText(this, R.string.count_saved, Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public void showDeleteSuccess() {
        Toast.makeText(this, R.string.count_deleted, Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public void showErrorMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
