package com.example.edificacionesapp.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.edificacionesapp.R;
import com.example.edificacionesapp.activities.DetalleEdificacionActivity;
import com.example.edificacionesapp.models.Edificacion;
import java.util.ArrayList;
import java.util.List;

public class EdificacionesAdapter extends RecyclerView.Adapter<EdificacionesAdapter.ViewHolder> {

    private List<Edificacion> edificaciones;
    private List<Edificacion> edificacionesFiltradas;
    private Context context;

    public EdificacionesAdapter(List<Edificacion> edificaciones, Context context) {
        this.edificaciones = edificaciones;
        this.edificacionesFiltradas = new ArrayList<>(edificaciones);
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_edificacion, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Edificacion edificacion = edificacionesFiltradas.get(position);

        holder.txtNombre.setText(edificacion.getNombre());
        holder.txtDireccion.setText(edificacion.getDireccion());
        holder.txtAno.setText("Año: " + edificacion.getAnoConstruccion());

        // TODO: Cargar imagen con Glide o Picasso
        // Glide.with(context).load(edificacion.getImagenUrl()).into(holder.imgEdificacion);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetalleEdificacionActivity.class);
            intent.putExtra("NOMBRE", edificacion.getNombre());
            intent.putExtra("DESCRIPCION", edificacion.getDescripcion());
            intent.putExtra("DIRECCION", edificacion.getDireccion());
            intent.putExtra("ANO", edificacion.getAnoConstruccion());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return edificacionesFiltradas.size();
    }

    public void filtrar(String texto) {
        edificacionesFiltradas.clear();
        if (texto.isEmpty()) {
            edificacionesFiltradas.addAll(edificaciones);
        } else {
            texto = texto.toLowerCase();
            for (Edificacion edificacion : edificaciones) {
                if (edificacion.getNombre().toLowerCase().contains(texto) ||
                        edificacion.getDireccion().toLowerCase().contains(texto)) {
                    edificacionesFiltradas.add(edificacion);
                }
            }
        }
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgEdificacion;
        TextView txtNombre, txtDireccion, txtAno;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgEdificacion = itemView.findViewById(R.id.imgEdificacion);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtDireccion = itemView.findViewById(R.id.txtDireccion);
            txtAno = itemView.findViewById(R.id.txtAno);
        }
    }
}