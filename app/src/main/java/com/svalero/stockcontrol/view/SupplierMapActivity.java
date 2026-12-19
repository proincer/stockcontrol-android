package com.svalero.stockcontrol.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.Style;
import com.mapbox.maps.plugin.annotation.AnnotationConfig;
import com.mapbox.maps.plugin.annotation.AnnotationPlugin;
import com.mapbox.maps.plugin.Plugin;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManager;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManagerKt;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationOptions;
import com.svalero.stockcontrol.R;
import com.svalero.stockcontrol.contract.SupplierListContract;
import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.presenter.SupplierListPresenter;

import java.util.List;

// The map shows the same data as the supplier list, so it reuses its Contract and Presenter
public class SupplierMapActivity extends AppCompatActivity implements SupplierListContract.View {

    private MapView mapView;
    private PointAnnotationManager pointAnnotationManager;
    private SupplierListPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_supplier_map);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mapView = findViewById(R.id.map_view);
        initializeMap();

        presenter = new SupplierListPresenter(this);
        presenter.loadSuppliers();
    }

    private void initializeMap() {
        // Initial camera: centred on Aragon
        mapView.getMapboxMap().setCamera(new CameraOptions.Builder()
                .center(Point.fromLngLat(-0.8891, 41.6488))
                .zoom(6.0)
                .build());
        mapView.getMapboxMap().loadStyle(Style.MAPBOX_STREETS);

        // The annotation manager draws the markers (pins) on the map
        AnnotationPlugin annotationPlugin = mapView.getPlugin(Plugin.MAPBOX_ANNOTATION_PLUGIN_ID);
        pointAnnotationManager = PointAnnotationManagerKt.createPointAnnotationManager(
                annotationPlugin, new AnnotationConfig());
    }

    @Override
    public void listSuppliers(List<Supplier> suppliers) {
        pointAnnotationManager.deleteAll();
        Bitmap markerIcon = getBitmapFromDrawable(R.drawable.ic_marker);

        for (Supplier supplier : suppliers) {
            // Suppliers without coordinates cannot be placed on the map
            if (supplier.getLatitude() == null || supplier.getLongitude() == null) {
                continue;
            }
            PointAnnotationOptions marker = new PointAnnotationOptions()
                    .withPoint(Point.fromLngLat(supplier.getLongitude(), supplier.getLatitude()))
                    .withIconImage(markerIcon)
                    .withTextField(supplier.getName())
                    .withTextOffset(java.util.Arrays.asList(0.0, 1.8));
            pointAnnotationManager.create(marker);
        }
    }

    // Mapbox needs a Bitmap for the marker; our icon is a vector drawable, so we draw it into one
    private Bitmap getBitmapFromDrawable(int drawableId) {
        Drawable drawable = ContextCompat.getDrawable(this, drawableId);
        Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(),
                drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmap;
    }

    @Override
    public void showErrorMessage(String message) {
        Toast.makeText(this, getString(R.string.error_loading_suppliers) + ": " + message,
                Toast.LENGTH_LONG).show();
    }
}
