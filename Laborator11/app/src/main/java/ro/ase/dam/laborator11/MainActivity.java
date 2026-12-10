package ro.ase.dam.laborator11;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends ActivitateBaza {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void adaugaHusa(View view) {
        startActivity(new Intent(this, AddActivity.class));
    }

    public void afiseazaHuse(View view) {
        startActivity(new Intent(this, ListActivity.class));
    }

    public void cautaHusa(View view) {
        startActivity(new Intent(this, SearchActivity.class));
    }

    public void afiseazaFisier(View view) {
        startActivity(new Intent(this, FisierActivity.class));
    }

    public void afiseazaFavorite(View view) {
        startActivity(new Intent(this, FavoriteActivity.class));
    }

    public void deschideSetari(View view) {
        startActivity(new Intent(this, SetariActivity.class));
    }
}
