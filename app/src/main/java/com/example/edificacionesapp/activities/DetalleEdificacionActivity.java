package com.example.edificacionesapp.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.edificacionesapp.R;
import com.example.edificacionesapp.models.Edificacion;

public class DetalleEdificacionActivity extends AppCompatActivity {

    private ImageView imgEdificacion;
    private TextView txtNombre, txtDescripcion, txtDireccion, txtAnoConstruccion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_edificacion);

        initViews();

        // Obtener datos del intent
        if (getIntent() != null) {
            String nombre = getIntent().getStringExtra("NOMBRE");
            String descripcion = getIntent().getStringExtra("DESCRIPCION");
            String direccion = getIntent().getStringExtra("DIRECCION");
            int ano = getIntent().getIntExtra("ANO", 0);

            // Mostrar datos
            txtNombre.setText(nombre);
            txtDescripcion.setText(descripcion);
            txtDireccion.setText(direccion);
            txtAnoConstruccion.setText("Año: " + ano);
        }
    }

    private void initViews() {
        imgEdificacion = findViewById(R.id.imgEdificacion);
        txtNombre = findViewById(R.id.txtNombre);
        txtDescripcion = findViewById(R.id.txtDescripcion);
        txtDireccion = findViewById(R.id.txtDireccion);
        txtAnoConstruccion = findViewById(R.id.txtAnoConstruccion);
    }
}