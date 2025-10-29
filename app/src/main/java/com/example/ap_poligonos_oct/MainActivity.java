package com.example.ap_poligonos_oct;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.PolygonOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap myMap;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //cargar el fragmento del mapa
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady (GoogleMap googleMap){
        myMap = googleMap;
        LatLng miCasa=new LatLng(-17.715139133386796, -63.175946759898714);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(miCasa,20));

        //Coordenadas del poligono
        LatLng punto1 = new LatLng(-17.755905126627074, -63.199985138863305);
        LatLng punto2 = new LatLng(-17.763077013835076, -63.14701451249978);
        LatLng punto3 = new LatLng(-17.80889736353721, -63.157863917899526);
        LatLng punto4 = new LatLng(-17.79540771252579, -63.21594014680413);

        //Dibujar el poligono
        PolygonOptions polygonOptions = new PolygonOptions()
                .add(punto1,punto2,punto3,punto4)
                .strokeColor(0xFFFF0000)
                .fillColor(0x44ff0000)
                .strokeWidth(5);
        myMap.addPolygon(polygonOptions);

        //agregar
        agregarMarcador(punto1,"ubicación 1");
        agregarMarcador(punto2, "ubicación 2");
        agregarMarcador(punto3, "ubicacion 3");
        agregarMarcador(punto4, "ubicacion 4");
        //myMap.addMarker(new MarkerOptions().position(santacCruz).title("Mi casita"));
        MarkerOptions markerOptions = new MarkerOptions()
                .position(miCasa)
                .title("Mi Casa");

        MarkerOptions options = new MarkerOptions().position(miCasa).title("Mi Casita");
        options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE));
        myMap.addMarker(options);
    }
    private void agregarMarcador(LatLng posicion, String titulo) {
        myMap.addMarker(new MarkerOptions()
                .position(posicion)
                .title(titulo)
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));
    }
    @Override
    public void onPointerCaptureChanged(boolean hasCapture){
        super.onPointerCaptureChanged(hasCapture);
    }
}