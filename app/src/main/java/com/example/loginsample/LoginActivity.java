package com.example.loginsample;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.loginsample.databinding.ActivityMainBinding;
import com.google.gson.Gson;

public class LoginActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private String accountEntityString;

    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        EditText usernameEditText = binding.editTextText;
        EditText passwordEditText = binding.editTextTextPassword;

        Button loginButton = binding.button;
        Button createAccountButton = binding.btnAddCount;

        loginButton.setOnClickListener(new View.OnClickListener() {

                                           @Override
                                           public void onClick(View v) {
                                               String username = usernameEditText.getText().toString();
                                               String password = passwordEditText.getText().toString();
                                               if (username.equals("admin") && password.equals("admin")) {
                                                   Toast.makeText(LoginActivity.this, "Login successful", Toast.LENGTH_SHORT).show();

                                                   Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                                                   intent.putExtra("ACCOUNT", accountEntityString);
                                                   startActivity(intent);

                                               } else {
                                                   Toast.makeText(LoginActivity.this, "Login failed", Toast.LENGTH_SHORT).show();
                                                   Log.d("MainActivity", "Login failed");
                                               }
                                           }
                                       }
        );

        createAccountButton.setOnClickListener(new View.OnClickListener() {
                                                   @Override
                                                   public void onClick(View v) {
                                                       Intent intent = new Intent(LoginActivity.this, AccountActivity.class);
                                                       createAccountLauncher.launch(intent);
                                                   }
                                               }
        );

    }

    ActivityResultLauncher<Intent> createAccountLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    int resultCode = result.getResultCode();
                    if (resultCode == AccountActivity.ACCOUNT_CODE_ACEPTAR) {
                        Intent data = result.getData();
                        accountEntityString  = data.getStringExtra(AccountActivity.ACCOUNT_RECORD);
                        Gson gson = new Gson();
                        AccountEntity accountEntity = gson.fromJson(accountEntityString, AccountEntity.class);
                        Toast.makeText(LoginActivity.this, "Datos: " + accountEntity.toString(), Toast.LENGTH_SHORT).show();
                        Log.d("CreateAccountActivity", "Datos: " + accountEntity.toString());
                    } else if (resultCode == AccountActivity.ACCOUNT_CODE_CANCELAR) {
                        Toast.makeText(LoginActivity.this, "CANCELADO", Toast.LENGTH_SHORT).show();
                        Log.d("CreateAccountActivity", "Se cancelo el registro");
                    }
                }
            }
    );

}