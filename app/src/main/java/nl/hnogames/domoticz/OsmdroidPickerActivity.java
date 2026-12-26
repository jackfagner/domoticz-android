package nl.hnogames.domoticz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import org.osmdroid.events.MapEventsReceiver;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.MapEventsOverlay;
import org.osmdroid.views.overlay.Marker;

/**
 * Google Play Services-free replacement for leku's LocationPickerActivity.
 * Uses OpenStreetMap tiles via osmdroid. No geocoding: the calling activity
 * receives only latitude/longitude and prompts the user for a location name.
 */
public class OsmdroidPickerActivity extends AppCompatActivity {

    // Same extra keys leku's LocationPickerActivity used, so GeoSettingsActivity
    // can read the results without changes.
    public static final String EXTRA_LATITUDE = "latitude";
    public static final String EXTRA_LONGITUDE = "longitude";

    private MapView mapView;
    private Marker marker;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_osmdroid_picker);

        mapView = findViewById(R.id.picker_map);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);

        // Start at the edited location if provided, otherwise a world view
        double startLat = getIntent().getDoubleExtra(EXTRA_LATITUDE, Double.NaN);
        double startLng = getIntent().getDoubleExtra(EXTRA_LONGITUDE, Double.NaN);
        boolean hasStart = !Double.isNaN(startLat) && !Double.isNaN(startLng);
        GeoPoint center = hasStart ? new GeoPoint(startLat, startLng) : new GeoPoint(0.0, 0.0);
        mapView.getController().setZoom(hasStart ? 15.0 : 2.0);
        mapView.getController().setCenter(center);

        // Marker at the currently selected point
        marker = new Marker(mapView);
        marker.setPosition(center);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        mapView.getOverlays().add(marker);

        // Tapping the map moves the marker to the tapped point
        MapEventsReceiver tapReceiver = new MapEventsReceiver() {
            @Override
            public boolean singleTapConfirmedHelper(GeoPoint p) {
                marker.setPosition(p);
                mapView.getController().animateTo(p);
                return true;
            }

            @Override
            public boolean longPressHelper(GeoPoint p) {
                return false;
            }
        };
        mapView.getOverlays().add(new MapEventsOverlay(tapReceiver));

        Button confirm = findViewById(R.id.picker_confirm);
        confirm.setOnClickListener(v -> confirmSelection());
    }

    private void confirmSelection() {
        GeoPoint selected = marker.getPosition();
        Intent result = new Intent();
        result.putExtra(EXTRA_LATITUDE, selected.getLatitude());
        result.putExtra(EXTRA_LONGITUDE, selected.getLongitude());
        setResult(RESULT_OK, result);
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        mapView.onResume();
    }

    @Override
    protected void onPause() {
        mapView.onPause();
        super.onPause();
    }
}