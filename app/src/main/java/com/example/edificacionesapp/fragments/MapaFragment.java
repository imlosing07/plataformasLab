package com.example.edificacionesapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.edificacionesapp.R;

public class MapaFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mapa, container, false);

        // TODO: Integrar Google Maps o OpenStreetMap
        TextView txtMapa = view.findViewById(R.id.txtMapa);
        txtMapa.setText("Mapa de Edificaciones\n(Google Maps próximamente)");

        return view;
    }
}