package com.example.edificacionesapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.edificacionesapp.R;
import com.example.edificacionesapp.models.Usuario;
import com.example.edificacionesapp.utils.PreferencesManager;

public class LoginActivity extends AppCompatActivity {

    private EditText edtUsername, edtPassword;
    private Button btnLogin;
    private TextView txtRegistrarse, txtRecuperarPassword;
    private PreferencesManager preferencesManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        preferencesManager = new PreferencesManager(this);

        // Verificar si ya está logueado
        if (preferencesManager.isLoggedIn()) {
            irAHome();
        }

        btnLogin.setOnClickListener(v -> realizarLogin());

        txtRegistrarse.setOnClickListener(v -> {
            // TODO: Ir a Activity de Registro
            Toast.makeText(this, "Registro próximamente", Toast.LENGTH_SHORT).show();
        });
    }

    private void initViews() {
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        txtRegistrarse = findViewById(R.id.txtRegistrarse);
        txtRecuperarPassword = findViewById(R.id.txtRecuperarPassword);
    }

    private void realizarLogin() {
        String username = edtUsername.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // TODO: Validar con base de datos
        if (username.equals("admin") && password.equals("admin")) {
            preferencesManager.saveLoginData(username);
            irAHome();
        } else {
            Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
        }
    }

    private void irAHome() {
        Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
        startActivity(intent);
        finish();
    }
}