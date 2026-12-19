package com.svalero.stockcontrol.view;

import static com.svalero.stockcontrol.util.Constants.SUPPLIER_ID;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.Style;
import com.mapbox.maps.plugin.Plugin;
import com.mapbox.maps.plugin.annotation.AnnotationConfig;
import com.mapbox.maps.plugin.annotation.AnnotationPlugin;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManager;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManagerKt;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationOptions;
import com.mapbox.maps.plugin.gestures.GesturesPlugin;
import com.svalero.stockcontrol.R;
import com.svalero.stockcontrol.contract.SupplierFormContract;
import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.domain.SupplierInDto;
import com.svalero.stockcontrol.presenter.SupplierFormPresenter;
import com.svalero.stockcontrol.util.MapUtils;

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
    private TextView tvCoordinates;
    private MapView mapView;
    private PointAnnotationManager pointAnnotationManager;
    private Double latitude;     // location chosen on the map (null = none)
    private Double longitude;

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
        tvCoordinates = findViewById(R.id.tv_coordinates);
        mapView = findViewById(R.id.map_view);
        initializeMap();

        supplierId = getIntent().getLongExtra(SUPPLIER_ID, 0);
        setTitle(supplierId == 0 ? R.string.new_supplier : R.string.edit_supplier);

        presenter = new SupplierFormPresenter(this);
        if (supplierId != 0) {
            presenter.loadSupplier(supplierId);
        }
    }

    private void initializeMap() {
        mapView.getMapboxMap().setCamera(new CameraOptions.Builder()
                .center(Point.fromLngLat(-0.8891, 41.6488))
                .zoom(6.0)
                .build());
        mapView.getMapboxMap().loadStyle(Style.MAPBOX_STREETS);

        AnnotationPlugin annotationPlugin = mapView.getPlugin(Plugin.MAPBOX_ANNOTATION_PLUGIN_ID);
        pointAnnotationManager = PointAnnotationManagerKt.createPointAnnotationManager(
                annotationPlugin, new AnnotationConfig());

        // Tapping on the map selects the supplier location
        GesturesPlugin gesturesPlugin = mapView.getPlugin(Plugin.MAPBOX_GESTURES_PLUGIN_ID);
        gesturesPlugin.addOnMapClickListener(point -> {
            setLocation(point.latitude(), point.longitude());
            return true;
        });

        // The form is inside a ScrollView: while touching the map, the ScrollView must not
        // steal the gesture, so the map can be moved and zoomed
        mapView.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                v.getParent().requestDisallowInterceptTouchEvent(true);
            }
            return false;
        });
    }

    // Saves the chosen location, draws the marker and shows the coordinates
    private void setLocation(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
        pointAnnotationManager.deleteAll();
        pointAnnotationManager.create(new PointAnnotationOptions()
                .withPoint(Point.fromLngLat(longitude, latitude))
                .withIconImage(MapUtils.getBitmapFromDrawable(this, R.drawable.ic_marker)));
        tvCoordinates.setText(getString(R.string.coordinates_value, latitude, longitude));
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
                    .latitude(latitude)
                    .longitude(longitude)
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
        if (supplier.getLatitude() != null && supplier.getLongitude() != null) {
            setLocation(supplier.getLatitude(), supplier.getLongitude());
            // Centre the map on the supplier
            mapView.getMapboxMap().setCamera(new CameraOptions.Builder()
                    .center(Point.fromLngLat(supplier.getLongitude(), supplier.getLatitude()))
                    .zoom(12.0)
                    .build());
        }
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
        latitude = null;
        longitude = null;
        pointAnnotationManager.deleteAll();
        tvCoordinates.setText(R.string.no_location);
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
