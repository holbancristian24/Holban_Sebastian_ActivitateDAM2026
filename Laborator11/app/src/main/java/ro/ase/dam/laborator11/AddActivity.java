package ro.ase.dam.laborator11;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AddActivity extends ActivitateBaza {
    EditText model, material, culoare, pret;
    ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        model = findViewById(R.id.model);
        material = findViewById(R.id.material);
        culoare = findViewById(R.id.culoare);
        pret = findViewById(R.id.pret);
        Button salveaza = findViewById(R.id.salveaza);

        salveaza.setOnClickListener(v -> {
            String m = model.getText().toString().trim();
            String mat = material.getText().toString().trim();
            String c = culoare.getText().toString().trim();
            String p = pret.getText().toString().trim();

            if (m.isEmpty() || mat.isEmpty() || c.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Completeaza toate campurile", Toast.LENGTH_SHORT).show();
                return;
            }

            double suma;
            try {
                suma = Double.parseDouble(p.replace(',', '.'));
            } catch (NumberFormatException e) {
                pret.setError("Pret invalid");
                return;
            }
            if (!Double.isFinite(suma) || suma < 0) {
                pret.setError("Pret invalid");
                return;
            }

            HusaSmartphone husa = new HusaSmartphone();
            husa.model = m;
            husa.material = mat;
            husa.culoare = c;
            husa.pret = suma;
            salveaza.setEnabled(false);
            executor.execute(() -> {
                try {
                    long id = AplicatieDatabase.get(getApplicationContext()).husaDao().adauga(husa);
                    husa.id = (int) id;
                    boolean rezultatFisier = salveazaInFisier(husa);
                    String rezultat = rezultatFisier ? "Salvat" : "Salvat in baza de date, eroare la fisier";
                    runOnUiThread(() -> {
                        Toast.makeText(this, rezultat, Toast.LENGTH_SHORT).show();
                        finish();
                    });
                } catch (Exception e) {
                    runOnUiThread(() -> {
                        salveaza.setEnabled(true);
                        Toast.makeText(this, "Eroare la salvare", Toast.LENGTH_SHORT).show();
                    });
                }
            });
        });
    }

    public boolean salveazaInFisier(HusaSmartphone husa) {
        try {
            FileOutputStream fos;
            fos = openFileOutput("fisier", MODE_APPEND);
            fos.write((husa.toString() + "\n").getBytes());
            fos.close();
            return true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    protected void onDestroy() {
        executor.shutdown();
        super.onDestroy();
    }
}
