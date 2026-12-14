package com.svalero.stockcontrol.view;

import static com.svalero.stockcontrol.util.Constants.SUPPLIER_ID;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.svalero.stockcontrol.R;
import com.svalero.stockcontrol.contract.SupplierFormContract;
import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.domain.SupplierInDto;
import com.svalero.stockcontrol.presenter.SupplierFormPresenter;

public class SupplierFormActivity extends AppCompatActivity implements SupplierFormContract.View {

    private SupplierFormPresenter presenter;
    private long supplierId;      // 0 = new supplier, other = supplier being edited

    private EditText etSupplierCode;
    private EditText etName;
    private EditText etEmail;
    private EditText etPhone;
    private EditText etRating;
    private EditText etDeliveryDays;
    private CheckBox cbActive;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_supplier_form);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etSupplierCode = findViewById(R.id.et_supplier_code);
        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email);
        etPhone = findViewById(R.id.et_phone);
        etRating = findViewById(R.id.et_rating);
        etDeliveryDays = findViewById(R.id.et_delivery_days);
        cbActive = findViewById(R.id.cb_active);

        supplierId = getIntent().getLongExtra(SUPPLIER_ID, 0);
        setTitle(supplierId == 0 ? R.string.new_supplier : R.string.edit_supplier);

        presenter = new SupplierFormPresenter(this);
        if (supplierId != 0) {
            presenter.loadSupplier(supplierId);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // The delete option only makes sense when editing an existing supplier
        if (supplierId != 0) {
            getMenuInflater().inflate(R.menu.actionbar_supplier_form, menu);
        }
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_delete) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.delete_supplier_title)
                    .setMessage(R.string.delete_supplier_message)
                    .setPositiveButton(R.string.yes, (dialog, which) -> presenter.deleteSupplier(supplierId))
                    .setNegativeButton(R.string.no, (dialog, which) -> dialog.dismiss())
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // Called from the Save button (android:onClick in the layout)
    public void saveSupplier(View view) {
        String supplierCode = etSupplierCode.getText().toString().trim();
        String name = etName.getText().toString().trim();

        if (supplierCode.isEmpty()) {
            etSupplierCode.setError(getString(R.string.required_field));
            return;
        }
        if (name.isEmpty()) {
            etName.setError(getString(R.string.required_field));
            return;
        }

        SupplierInDto supplierInDto;
        try {
            supplierInDto = SupplierInDto.builder()
                    .supplierCode(supplierCode)
                    .name(name)
                    .email(textOrNull(etEmail))
                    .phone(textOrNull(etPhone))
                    .rating(parseFloatOrNull(etRating))
                    .deliveryDays(parseIntegerOrNull(etDeliveryDays))
                    .active(cbActive.isChecked())
                    .build();
        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.invalid_number, Toast.LENGTH_LONG).show();
            return;
        }

        presenter.saveSupplier(supplierId, supplierInDto);
    }

    // Empty optional field -> null (an empty text would fail the API validation)
    private String textOrNull(EditText editText) {
        String text = editText.getText().toString().trim();
        return text.isEmpty() ? null : text;
    }

    private Float parseFloatOrNull(EditText editText) {
        String text = textOrNull(editText);
        return text == null ? null : Float.parseFloat(text);
    }

    private Integer parseIntegerOrNull(EditText editText) {
        String text = textOrNull(editText);
        return text == null ? null : Integer.parseInt(text);
    }

    @Override
    public void showSupplier(Supplier supplier) {
        etSupplierCode.setText(supplier.getSupplierCode());
        etName.setText(supplier.getName());
        etEmail.setText(supplier.getEmail());
        etPhone.setText(supplier.getPhone());
        etRating.setText(String.valueOf(supplier.getRating()));
        etDeliveryDays.setText(String.valueOf(supplier.getDeliveryDays()));
        cbActive.setChecked(supplier.isActive());
    }

    @Override
    public void showSaveSuccess() {
        Toast.makeText(this, R.string.supplier_saved, Toast.LENGTH_SHORT).show();
        if (supplierId == 0) {
            clearForm();   // new supplier: leave the form ready for the next one
        } else {
            finish();      // edited supplier: go back to the list
        }
    }

    private void clearForm() {
        etSupplierCode.setText("");
        etName.setText("");
        etEmail.setText("");
        etPhone.setText("");
        etRating.setText("");
        etDeliveryDays.setText("");
        cbActive.setChecked(true);
        etSupplierCode.requestFocus();
    }

    @Override
    public void showDeleteSuccess() {
        Toast.makeText(this, R.string.supplier_deleted, Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public void showErrorMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
