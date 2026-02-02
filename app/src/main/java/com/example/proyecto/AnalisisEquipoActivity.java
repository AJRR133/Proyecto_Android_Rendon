package com.example.proyecto;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class AnalisisEquipoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.analisis_equipo);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_equipos);

        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.nav_inicio) {
                    startActivity(new Intent(AnalisisEquipoActivity.this, InicioActivity.class));
                    return true;
                } else if (id == R.id.nav_jugadores) {
                    startActivity(new Intent(AnalisisEquipoActivity.this, PerfilActivity.class));
                    return true;
                } else if (id == R.id.nav_equipos) {
                    return true;
                } else if (id == R.id.nav_comparaciones) {
                    startActivity(new Intent(AnalisisEquipoActivity.this, ComparacionActivity.class));
                    return true;
                } else if (id == R.id.nav_perfil) {
                    startActivity(new Intent(AnalisisEquipoActivity.this, AdminActivity.class));
                    return true;
                }
                return false;
            }
        });
    }
}