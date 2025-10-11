package com.example.edificacionesapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.edificacionesapp.R;
import com.example.edificacionesapp.utils.PreferencesManager;

public class HomeFragment extends Fragment {

    private TextView txtBienvenida;
    private PreferencesManager preferencesManager;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        preferencesManager = new PreferencesManager(requireContext());
        txtBienvenida = view.findViewById(R.id.txtBienvenida);

        String username = preferencesManager.getUsername();
        txtBienvenida.setText("Bienvenido, " + username);

        return view;
    }
}