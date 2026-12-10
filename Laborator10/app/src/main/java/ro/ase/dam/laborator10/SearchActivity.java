package ro.ase.dam.laborator10;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SearchActivity extends Activity {
    ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);
        EditText text = findViewById(R.id.textCautare);
        Button cauta = findViewById(R.id.butonCautare);
        EditText pretMaxim = findViewById(R.id.pretMaxim);
        Button cautaPret = findViewById(R.id.cautaPret);
        ListView lista = findViewById(R.id.rezultate);
        ArrayList<HusaSmartphone> huse = new ArrayList<>();
        ArrayAdapter<HusaSmartphone> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, huse);
        lista.setAdapter(adapter);

        cautaPret.setOnClickListener(v -> {
            double pret;
            try {
                pret = Double.parseDouble(pretMaxim.getText().toString().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                pretMaxim.setError("Pret invalid");
                return;
            }
            if (!Double.isFinite(pret) || pret < 0) {
                pretMaxim.setError("Pret invalid");
                return;
            }
            executor.execute(() -> {
                try {
                    java.util.List<HusaSmartphone> gasite = AplicatieDatabase.get(getApplicationContext())
                            .husaDao().dupaPret(pret);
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
