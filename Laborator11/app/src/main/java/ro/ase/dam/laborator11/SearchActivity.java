package ro.ase.dam.laborator11;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SearchActivity extends ActivitateBaza {
    ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);
        EditText text = findViewById(R.id.textCautare);
        Button cauta = findViewById(R.id.butonCautare);
        ListView lista = findViewById(R.id.rezultate);
        ArrayList<HusaSmartphone> huse = new ArrayList<>();
        ArrayAdapter<HusaSmartphone> adapter = new AdaptorHuse(this, huse);
        lista.setAdapter(adapter);

        cauta.setOnClickListener(v -> {
            String nume = text.getText().toString().trim();
            executor.execute(() -> {
            try {
                java.util.List<HusaSmartphone> gasite = AplicatieDatabase.get(getApplicationContext())
                        .husaDao().cauta(nume);
                runOnUiThread(() -> {
                    huse.clear();
                    huse.addAll(gasite);
                    adapter.notifyDataSetChanged();
                    if (gasite.isEmpty()) Toast.makeText(this, "Niciun rezultat", Toast.LENGTH_SHORT).show();
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Eroare la cautare", Toast.LENGTH_SHORT).show());
            }
            });
        });
    }

    @Override
    protected void onDestroy() {
        executor.shutdown();
        super.onDestroy();
    }
}
