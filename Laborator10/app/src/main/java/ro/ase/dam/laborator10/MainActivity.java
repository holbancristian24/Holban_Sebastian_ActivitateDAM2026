package ro.ase.dam.laborator10;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button adauga = findViewById(R.id.adauga);
        Button lista = findViewById(R.id.lista);
        Button cauta = findViewById(R.id.cauta);

        adauga.setOnClickListener(v -> startActivity(new Intent(this, AddActivity.class)));
        lista.setOnClickListener(v -> startActivity(new Intent(this, ListActivity.class)));
        cauta.setOnClickListener(v -> startActivity(new Intent(this, SearchActivity.class)));
    }
}
