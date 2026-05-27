package com.example.adaptadorapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.adaptadorapp.Clases.Jugador;
import com.example.adaptadorapp.adaptadores.JugadorAdaptador;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rcvJugadores;
    List<Jugador> listaJugadores = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rcvJugadores = findViewById(R.id.rcvJugadores);

        listaJugadores.add(new Jugador(
                "https://i.pinimg.com/736x/c6/80/b9/c680b9ed3a19f06b9ec5f4c6c2dfad9c.jpg",
                "Lionel Messi",
                "Inter Miami"
        ));

        listaJugadores.add(new Jugador(
                "https://i.pinimg.com/control1/1200x/48/49/ba/4849ba2ea6517f805785071120cccc08.jpg",
                "Cristiano Ronaldo",
                "Al Nassr"
        ));

        listaJugadores.add(new Jugador(
                "https://i.pinimg.com/1200x/ba/e8/f0/bae8f0cc7cef5cd7ae8f82e311ec728c.jpg",
                "Neymar Jr",
                "Santos"
        ));

        listaJugadores.add(new Jugador(
                "https://i.pinimg.com/736x/44/a6/86/44a6866c6d5d9a5d381a6ee711e0bf1d.jpg",
                "Kylian Mbappe",
                "Real Madrid"
        ));

        listaJugadores.add(new Jugador(
                "https://i.pinimg.com/736x/27/d9/c9/27d9c9001fc75d142277df8b60b4eff0.jpg",
                "Erling Haaland",
                "Manchester City"
        ));

        listaJugadores.add(new Jugador(
                "https://i.pinimg.com/736x/19/51/48/1951486ac69de75dc0c94428f7b734e3.jpg",
                "Vinicius Jr",
                "Real Madrid"
        ));


        JugadorAdaptador adaptador = new JugadorAdaptador(listaJugadores);

        rcvJugadores.setLayoutManager(new LinearLayoutManager(this));
        rcvJugadores.setAdapter(adaptador);
    }
}