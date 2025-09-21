package com.example.loginsample;

import android.icu.text.SimpleDateFormat;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.loginsample.databinding.ActivityMainBinding;
import com.google.android.material.textfield.TextInputEditText;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    // Declaración de variables para los elementos de la interfaz
    private TextInputEditText etNombres, etApellidos, etCorreo, etTelefono,
            etDocumento, etInstitucion, etCargo;
    private Spinner spinnerGrupoSanguineo;
    private Button btnRegistrar, btnMostrarDatos, btnLimpiar;

    // Nombre del archivo donde se guardarán los datos
    private static final String ARCHIVO_DATOS = "asistentes_conferencia.txt";
    private static final String TAG = "ConferenciaApp";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicialización de los componentes de la interfaz
        inicializarComponentes();

        // Configuración del Spinner para grupo sanguíneo
        configurarSpinnerGrupoSanguineo();

        // Configuración de los listeners de los botones
        configurarBotones();
    }

    /**
     * Inicializa todos los componentes de la interfaz de usuario
     */
    private void inicializarComponentes() {
        etNombres = findViewById(R.id.etNombres);
        etApellidos = findViewById(R.id.etApellidos);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        etDocumento = findViewById(R.id.etDocumento);
        etInstitucion = findViewById(R.id.etInstitucion);
        etCargo = findViewById(R.id.etCargo);

        spinnerGrupoSanguineo = findViewById(R.id.spinnerGrupoSanguineo);

        btnRegistrar = findViewById(R.id.btnRegistrar);
        btnMostrarDatos = findViewById(R.id.btnMostrarDatos);
        btnLimpiar = findViewById(R.id.btnLimpiar);
    }

    /**
     * Configura el Spinner con los tipos de grupos sanguíneos
     */
    private void configurarSpinnerGrupoSanguineo() {
        String[] gruposSanguineos = {
                "Seleccionar...", "A+", "A-", "B+", "B-",
                "AB+", "AB-", "O+", "O-"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                gruposSanguineos
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGrupoSanguineo.setAdapter(adapter);
    }

    /**
     * Configura los listeners de los botones
     */
    private void configurarBotones() {
        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registrarAsistente();
            }
        });

        btnMostrarDatos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mostrarDatosAlmacenados();
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                limpiarCampos();
            }
        });
    }

    /**
     * Registra un nuevo asistente en el archivo de texto
     */
    private void registrarAsistente() {
        // Validar que todos los campos estén llenos
        if (!validarCampos()) {
            return;
        }

        try {
            // Obtener los datos de los campos
            String nombres = etNombres.getText().toString().trim();
            String apellidos = etApellidos.getText().toString().trim();
            String correo = etCorreo.getText().toString().trim();
            String telefono = etTelefono.getText().toString().trim();
            String documento = etDocumento.getText().toString().trim();
            String institucion = etInstitucion.getText().toString().trim();
            String cargo = etCargo.getText().toString().trim();
            String grupoSanguineo = spinnerGrupoSanguineo.getSelectedItem().toString();

            // Obtener fecha y hora actual
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault());
            String fechaRegistro = sdf.format(new Date());

            // Crear el registro del asistente
            String registro = "=== ASISTENTE REGISTRADO ===" + "\n" +
                    "Fecha de registro: " + fechaRegistro + "\n" +
                    "Nombres: " + nombres + "\n" +
                    "Apellidos: " + apellidos + "\n" +
                    "Correo: " + correo + "\n" +
                    "Teléfono: " + telefono + "\n" +
                    "Documento: " + documento + "\n" +
                    "Institución: " + institucion + "\n" +
                    "Cargo: " + cargo + "\n" +
                    "Grupo Sanguíneo: " + grupoSanguineo + "\n" +
                    "============================\n\n";

            // Escribir en el archivo
            FileOutputStream fos = openFileOutput(ARCHIVO_DATOS, MODE_APPEND);
            fos.write(registro.getBytes());
            fos.close();

            // Mostrar mensaje de éxito
            Toast.makeText(this, "Asistente registrado exitosamente", Toast.LENGTH_SHORT).show();
            Log.i(TAG, "Asistente registrado: " + nombres + " " + apellidos);

            // Limpiar los campos después del registro
            limpiarCampos();

        } catch (IOException e) {
            Log.e(TAG, "Error al escribir archivo: " + e.getMessage());
            Toast.makeText(this, "Error al registrar asistente", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Valida que todos los campos obligatorios estén llenos
     * @return true si todos los campos son válidos, false en caso contrario
     */
    private boolean validarCampos() {
        if (etNombres.getText().toString().trim().isEmpty()) {
            etNombres.setError("Campo obligatorio");
            etNombres.requestFocus();
            return false;
        }

        if (etApellidos.getText().toString().trim().isEmpty()) {
            etApellidos.setError("Campo obligatorio");
            etApellidos.requestFocus();
            return false;
        }

        if (etCorreo.getText().toString().trim().isEmpty()) {
            etCorreo.setError("Campo obligatorio");
            etCorreo.requestFocus();
            return false;
        }

        String correo = etCorreo.getText().toString().trim();
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.setError("Correo inválido");
            etCorreo.requestFocus();
            return false;
        }

        if (etTelefono.getText().toString().trim().isEmpty()) {
            etTelefono.setError("Campo obligatorio");
            etTelefono.requestFocus();
            return false;
        }

        if (etDocumento.getText().toString().trim().isEmpty()) {
            etDocumento.setError("Campo obligatorio");
            etDocumento.requestFocus();
            return false;
        }

        if (spinnerGrupoSanguineo.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Por favor selecciona un grupo sanguíneo", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    /**
     * Lee el archivo y muestra todos los datos almacenados usando Log
     */
    private void mostrarDatosAlmacenados() {
        try {
            FileInputStream fis = openFileInput(ARCHIVO_DATOS);
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));

            String linea;
            StringBuilder contenido = new StringBuilder();
            int contadorAsistentes = 0;

            Log.i(TAG, "========================================");
            Log.i(TAG, "DATOS DE ASISTENTES REGISTRADOS");
            Log.i(TAG, "========================================");

            while ((linea = reader.readLine()) != null) {
                contenido.append(linea).append("\n");
                Log.i(TAG, linea);

                if (linea.contains("=== ASISTENTE REGISTRADO ===")) {
                    contadorAsistentes++;
                }
            }

            reader.close();
            fis.close();

            Log.i(TAG, "========================================");
            Log.i(TAG, "Total de asistentes registrados: " + contadorAsistentes);
            Log.i(TAG, "========================================");

            if (contadorAsistentes > 0) {
                Toast.makeText(this, "Datos mostrados en consola. Total: " +
                        contadorAsistentes + " asistentes", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "No hay asistentes registrados", Toast.LENGTH_SHORT).show();
                Log.i(TAG, "No hay datos para mostrar");
            }

        } catch (IOException e) {
            Log.e(TAG, "Error al leer archivo: " + e.getMessage());
            Toast.makeText(this, "No hay datos registrados o error al leer archivo",
                    Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Limpia todos los campos del formulario
     */
    private void limpiarCampos() {
        etNombres.setText("");
        etApellidos.setText("");
        etCorreo.setText("");
        etTelefono.setText("");
        etDocumento.setText("");
        etInstitucion.setText("");
        etCargo.setText("");
        spinnerGrupoSanguineo.setSelection(0);

        // Limpiar errores
        etNombres.setError(null);
        etApellidos.setError(null);
        etCorreo.setError(null);
        etTelefono.setError(null);
        etDocumento.setError(null);

        Toast.makeText(this, "Campos limpiados", Toast.LENGTH_SHORT).show();
    }
}

