package com.svalero.stockcontrol.view;

import static com.svalero.stockcontrol.util.Constants.PRODUCT_ID;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.svalero.stockcontrol.R;
import com.svalero.stockcontrol.contract.ProductFormContract;
import com.svalero.stockcontrol.domain.Category;
import com.svalero.stockcontrol.domain.Location;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.domain.ProductInDto;
import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.presenter.ProductFormPresenter;

import java.util.List;
import java.util.function.Predicate;

public class ProductFormActivity extends AppCompatActivity implements ProductFormContract.View {

    private ProductFormPresenter presenter;
    private long productId;      // 0 = new product, other = product being edited
    private Product product;     // product being edited (null when adding)

    private EditText etMaterialCode;
    private EditText etDescription;
    private EditText etPrice;
    private EditText etStock;
    private EditText etMinStock;
    private Spinner spUnit;
    private Spinner spCategory;
    private Spinner spSupplier;
    private Spinner spLocation;
    private CheckBox cbActive;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_form);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etMaterialCode = findViewById(R.id.et_material_code);
        etDescription = findViewById(R.id.et_description);
        etPrice = findViewById(R.id.et_price);
        etStock = findViewById(R.id.et_stock);
        etMinStock = findViewById(R.id.et_min_stock);
        spUnit = findViewById(R.id.sp_unit);
        spCategory = findViewById(R.id.sp_category);
        spSupplier = findViewById(R.id.sp_supplier);
        spLocation = findViewById(R.id.sp_location);
        cbActive = findViewById(R.id.cb_active);

        // Units of measure: fixed list taken from strings.xml
        ArrayAdapter<CharSequence> unitAdapter = ArrayAdapter.createFromResource(this,
                R.array.units_of_measure, android.R.layout.simple_spinner_item);
        unitAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spUnit.setAdapter(unitAdapter);

        productId = getIntent().getLongExtra(PRODUCT_ID, 0);
        setTitle(productId == 0 ? R.string.new_product : R.string.edit_product);

        presenter = new ProductFormPresenter(this);
        presenter.loadOptions();
        if (productId != 0) {
            presenter.loadProduct(productId);
        }
    }

    // Called from the Save button (android:onClick in the layout)
    public void saveProduct(View view) {
        String materialCodeText = etMaterialCode.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        if (materialCodeText.isEmpty()) {
            etMaterialCode.setError(getString(R.string.required_field));
            return;
        }
        if (description.isEmpty()) {
            etDescription.setError(getString(R.string.required_field));
            return;
        }
        if (spCategory.getSelectedItem() == null || spSupplier.getSelectedItem() == null
                || spLocation.getSelectedItem() == null) {
            Toast.makeText(this, R.string.options_not_loaded, Toast.LENGTH_LONG).show();
            return;
        }

        ProductInDto productInDto;
        try {
            productInDto = ProductInDto.builder()
                    .materialCode(Long.parseLong(materialCodeText))
                    .description(description)
                    .unitOfMeasure(spUnit.getSelectedItem().toString())
                    .price(parseFloatOrNull(etPrice))
                    .stock(parseIntegerOrNull(etStock))
                    .minStock(parseIntegerOrNull(etMinStock))
                    .active(cbActive.isChecked())
                    .categoryId(((Category) spCategory.getSelectedItem()).getId())
                    .supplierId(((Supplier) spSupplier.getSelectedItem()).getId())
                    .locationId(((Location) spLocation.getSelectedItem()).getId())
                    .build();
        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.invalid_number, Toast.LENGTH_LONG).show();
            return;
        }

        presenter.saveProduct(productId, productInDto);
    }

    // Empty optional field -> null (the API then uses its default value)
    private Float parseFloatOrNull(EditText editText) {
        String text = editText.getText().toString().trim();
        return text.isEmpty() ? null : Float.parseFloat(text);
    }

    private Integer parseIntegerOrNull(EditText editText) {
        String text = editText.getText().toString().trim();
        return text.isEmpty() ? null : Integer.parseInt(text);
    }

    @Override
    public void showCategories(List<Category> categories) {
        spCategory.setAdapter(createAdapter(categories));
        selectProductValues();
    }

    @Override
    public void showSuppliers(List<Supplier> suppliers) {
        spSupplier.setAdapter(createAdapter(suppliers));
        selectProductValues();
    }

    @Override
    public void showLocations(List<Location> locations) {
        spLocation.setAdapter(createAdapter(locations));
        selectProductValues();
    }

    // The Spinner shows each object using its toString() (name or code)
    private <T> ArrayAdapter<T> createAdapter(List<T> items) {
        ArrayAdapter<T> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return adapter;
    }

    @Override
    public void showProduct(Product product) {
        this.product = product;
        etMaterialCode.setText(String.valueOf(product.getMaterialCode()));
        etDescription.setText(product.getDescription());
        etPrice.setText(String.valueOf(product.getPrice()));
        etStock.setText(String.valueOf(product.getStock()));
        etMinStock.setText(String.valueOf(product.getMinStock()));
        cbActive.setChecked(product.isActive());
        selectProductValues();
    }

    // The lists and the product arrive in any order (asynchronous calls),
    // so every time something arrives we try to select the product's values
    private void selectProductValues() {
        if (product == null) {
            return;
        }
        selectItem(spUnit, (CharSequence unit) -> unit.toString().equals(product.getUnitOfMeasure()));
        selectItem(spCategory, (Category category) -> category.getId() == product.getCategoryId());
        selectItem(spSupplier, (Supplier supplier) -> supplier.getId() == product.getSupplierId());
        selectItem(spLocation, (Location location) -> location.getId() == product.getLocationId());
    }

    @SuppressWarnings("unchecked")
    private <T> void selectItem(Spinner spinner, Predicate<T> matches) {
        ArrayAdapter<T> adapter = (ArrayAdapter<T>) spinner.getAdapter();
        if (adapter == null) {
            return;   // this list has not arrived yet
        }
        for (int i = 0; i < adapter.getCount(); i++) {
            if (matches.test(adapter.getItem(i))) {
                spinner.setSelection(i);
                return;
            }
        }
    }

    @Override
    public void showSaveSuccess() {
        Toast.makeText(this, R.string.product_saved, Toast.LENGTH_SHORT).show();
        if (productId == 0) {
            clearForm();   // new product: leave the form ready for the next one
        } else {
            finish();      // edited product: go back to the detail screen
        }
    }

    private void clearForm() {
        etMaterialCode.setText("");
        etDescription.setText("");
        etPrice.setText("");
        etStock.setText("");
        etMinStock.setText("");
        spUnit.setSelection(0);
        spCategory.setSelection(0);
        spSupplier.setSelection(0);
        spLocation.setSelection(0);
        cbActive.setChecked(true);
        etMaterialCode.requestFocus();
    }

    @Override
    public void showErrorMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
