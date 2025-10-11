package com.example.edificacionesapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.edificacionesapp.R;
import com.example.edificacionesapp.adapters.EdificacionesAdapter;
import com.example.edificacionesapp.models.Edificacion;
import java.util.ArrayList;
import java.util.List;

public class EdificacionesListFragment extends Fragment {

    private RecyclerView recyclerView;
    private SearchView searchView;
    private EdificacionesAdapter adapter;
    private List<Edificacion> edificacionesList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_edificaciones_list, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewEdificaciones);
        searchView = view.findViewById(R.id.searchView);

        // Configurar RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Cargar datos
        cargarEdificaciones();

        adapter = new EdificacionesAdapter(edificacionesList, getContext());
        recyclerView.setAdapter(adapter);

        // Configurar búsqueda
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.filtrar(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.filtrar(newText);
                return false;
            }
        });

        return view;
    }

    private void cargarEdificaciones() {
        edificacionesList = new ArrayList<>();
        // TODO: Cargar desde base de datos
        edificacionesList.add(new Edificacion(1, "Catedral de Lima",
                "Hermosa catedral colonial", "Plaza Mayor", 1535,
                -12.046374, -77.030003, "catedral.jpg"));
        edificacionesList.add(new Edificacion(2, "Palacio de Gobierno",
                "Sede del poder ejecutivo", "Jr. de la Unión", 1535,
                -12.047404, -77.030520, "palacio.jpg"));
        // Agregar más edificaciones...
    }
}