package com.example.proyecto;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class ComparacionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.comparacion_jugadores);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_comparaciones);

        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.nav_inicio) {
                    startActivity(new Intent(ComparacionActivity.this, InicioActivity.class));
                    return true;
                } else if (id == R.id.nav_jugadores) {
                    startActivity(new Intent(ComparacionActivity.this, PerfilActivity.class));
                    return true;
                } else if (id == R.id.nav_equipos) {
                    startActivity(new Intent(ComparacionActivity.this, AnalisisEquipoActivity.class));
                    return true;
                } else if (id == R.id.nav_comparaciones) {
                    return true;
                } else if (id == R.id.nav_perfil) {
                    startActivity(new Intent(ComparacionActivity.this, AdminActivity.class));
                    return true;
                }
                return false;
            }
        });
    }
}