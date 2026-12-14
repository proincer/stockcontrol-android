package com.svalero.stockcontrol.view;

import static com.svalero.stockcontrol.util.Constants.MOVEMENT_TYPES;
import static com.svalero.stockcontrol.util.Constants.PRODUCT_ID;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.svalero.stockcontrol.R;
import com.svalero.stockcontrol.contract.MovementContract;
import com.svalero.stockcontrol.domain.Employee;
import com.svalero.stockcontrol.domain.Movement;
import com.svalero.stockcontrol.domain.MovementInDto;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.presenter.MovementPresenter;

import java.util.List;

public class MovementActivity extends AppCompatActivity implements MovementContract.View {

    private MovementPresenter presenter;
    private long preselectedProductId;   // 0 = opened from the main screen, other = from a product detail

    private Spinner spProduct;
    private Spinner spEmployee;
    private Spinner spType;
    private EditText etQuantity;
    private EditText etReason;
    private TextView tvLastMovement;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_movement);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spProduct = findViewById(R.id.sp_product);
        spEmployee = findViewById(R.id.sp_employee);
        spType = findViewById(R.id.sp_type);
        etQuantity = findViewById(R.id.et_quantity);
        etReason = findViewById(R.id.et_reason);
        tvLastMovement = findViewById(R.id.tv_last_movement);

        // Movement types: translated texts from strings.xml (Entry/Entrada...)
        ArrayAdapter<CharSequence> typeAdapter = ArrayAdapter.createFromResource(this,
                R.array.movement_types, android.R.layout.simple_spinner_item);
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spType.setAdapter(typeAdapter);

        preselectedProductId = getIntent().getLongExtra(PRODUCT_ID, 0);

        presenter = new MovementPresenter(this);
        presenter.loadOptions();
    }

    // Called from the Register button (android:onClick in the layout)
    public void registerMovement(View view) {
        if (spProduct.getSelectedItem() == null || spEmployee.getSelectedItem() == null) {
            Toast.makeText(this, R.string.movement_options_not_loaded, Toast.LENGTH_LONG).show();
            return;
        }
        String quantityText = etQuantity.getText().toString().trim();
        if (quantityText.isEmpty()) {
            etQuantity.setError(getString(R.string.required_field));
            return;
        }

        int quantity;
        try {
            quantity = Integer.parseInt(quantityText);
        } catch (NumberFormatException e) {
            etQuantity.setError(getString(R.string.invalid_number));
            return;
        }

        String reason = etReason.getText().toString().trim();
        Product product = (Product) spProduct.getSelectedItem();
        Employee employee = (Employee) spEmployee.getSelectedItem();

        MovementInDto movementInDto = MovementInDto.builder()
                // The spinner shows the translated text; the API needs ENTRY/EXIT/ADJUSTMENT
                .type(MOVEMENT_TYPES[spType.getSelectedItemPosition()])
                .quantity(quantity)
                .reason(reason.isEmpty() ? null : reason)
                .materialCode(product.getMaterialCode())
                .employeeId(employee.getId())
                .build();

        presenter.addMovement(movementInDto);
    }

    @Override
    public void showProducts(List<Product> products) {
        ArrayAdapter<Product> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, products);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spProduct.setAdapter(adapter);

        // If we came from a product detail, select that product
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == preselectedProductId) {
                spProduct.setSelection(i);
                break;
            }
        }
    }

    @Override
    public void showEmployees(List<Employee> employees) {
        ArrayAdapter<Employee> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, employees);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEmployee.setAdapter(adapter);
    }

    @Override
    public void showMovementSuccess(Movement movement) {
        String text = getString(R.string.movement_saved_value,
                movement.getProductDescription(), movement.getProductStock());
        tvLastMovement.setText(text);
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
        etQuantity.setText("");
        etReason.setText("");
        etQuantity.requestFocus();
    }

    @Override
    public void showErrorMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
