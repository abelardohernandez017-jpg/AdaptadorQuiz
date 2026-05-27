package com.example.adaptadorapp.adaptadores;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.adaptadorapp.Clases.Jugador;
import com.example.adaptadorapp.R;
import com.squareup.picasso.Picasso;

import java.util.List;

public class JugadorAdaptador extends RecyclerView.Adapter<JugadorAdaptador.ViewHolder> {

    private List<Jugador> datos;

    public JugadorAdaptador(List<Jugador> datos) {
        this.datos = datos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_jugador, parent, false);

        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        holder.txtNombre.setText(datos.get(position).getNombre());
        holder.txtEquipo.setText(datos.get(position).getEquipo());

        Picasso.get()
                .load(datos.get(position).getImagen())
                .into(holder.imgJugador);
    }

    @Override
    public int getItemCount() {
        return datos.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgJugador;
        TextView txtNombre, txtEquipo;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgJugador = itemView.findViewById(R.id.imgJugador);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtEquipo = itemView.findViewById(R.id.txtEquipo);
        }
    }
}