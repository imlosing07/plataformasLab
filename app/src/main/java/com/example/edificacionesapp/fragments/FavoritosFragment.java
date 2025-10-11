package com.example.edificacionesapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.edificacionesapp.R;
import com.example.edificacionesapp.adapters.EdificacionesAdapter;
import com.example.edificacionesapp.models.Edificacion;
import java.util.ArrayList;
import java.util.List;

public class FavoritosFragment extends Fragment {

    private RecyclerView recyclerView;
    private EdificacionesAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favoritos, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewFavoritos);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        // TODO: Cargar edificaciones favoritas
        List<Edificacion> favoritos = new ArrayList<>();
        adapter = new EdificacionesAdapter(favoritos, getContext());
        recyclerView.setAdapter(adapter);

        return view;
    }
}