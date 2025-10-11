package com.example.edificacionesapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.edificacionesapp.R;
import com.example.edificacionesapp.activities.LoginActivity;
import com.example.edificacionesapp.utils.PreferencesManager;

public class PerfilFragment extends Fragment {

    private TextView txtUsername, txtEmail;
    private Button btnCerrarSesion;
    private PreferencesManager preferencesManager;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_perfil, container, false);

        preferencesManager = new PreferencesManager(requireContext());

        txtUsername = view.findViewById(R.id.txtUsername);
        txtEmail = view.findViewById(R.id.txtEmail);
        btnCerrarSesion = view.findViewById(R.id.btnCerrarSesion);

        txtUsername.setText(preferencesManager.getUsername());
        txtEmail.setText("usuario@ejemplo.com"); // TODO: Cargar de BD

        btnCerrarSesion.setOnClickListener(v -> cerrarSesion());

        return view;
    }

    private void cerrarSesion() {
        preferencesManager.clearLoginData();
        Intent intent = new Intent(getActivity(), LoginActivity.class);
        startActivity(intent);
        requireActivity().finish();
    }
}