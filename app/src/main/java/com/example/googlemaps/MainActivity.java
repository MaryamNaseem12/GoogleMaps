package com.example.googlemaps;

import androidx.fragment.app.FragmentActivity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.Toast;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Map fragment
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Initial position (Karachi)
        LatLng initialLatLng = new LatLng(24.8607, 67.0011);

        // Move camera initially
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(initialLatLng, 12f));

        // Optional: add initial overlay, marker, circle
        addOverlayMarkerCircle(initialLatLng);

        // ===== Set click listener =====
        mMap.setOnMapClickListener(latLng -> {
            // Remove previous markers if needed, or just add new ones
            mMap.clear();

            // Add marker, circle, overlay at clicked location
            addOverlayMarkerCircle(latLng);

            // Move and zoom camera
            mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 15f));
        });
    }

    // Helper function to add overlay, marker, and circle
    private void addOverlayMarkerCircle(LatLng latLng) {
        // Add marker
        mMap.addMarker(new MarkerOptions()
                .position(latLng)
                .title("Selected Location"));

        // Add circle
        mMap.addCircle(new CircleOptions()
                .center(latLng)
                .radius(300) // meters
                .strokeColor(0xFFFF0000)
                .fillColor(0x44FF0000)
                .strokeWidth(4f));

        // Add overlay
        Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.andriod); // your drawable
        if (bitmap != null) {
            GroundOverlayOptions overlayOptions = new GroundOverlayOptions()
                    .image(BitmapDescriptorFactory.fromBitmap(bitmap))
                    .position(latLng, 200f, 200f); // width & height in meters
            mMap.addGroundOverlay(overlayOptions);
        } else {
            Toast.makeText(this, "Bitmap failed to load!", Toast.LENGTH_SHORT).show();
        }
    }
}
