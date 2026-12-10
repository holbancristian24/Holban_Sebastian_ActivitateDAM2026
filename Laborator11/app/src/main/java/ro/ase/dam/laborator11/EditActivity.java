package ro.ase.dam.laborator11;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EditActivity extends ActivitateBaza {
    EditText model, material, culoare, pret;
    HusaSmartphone husa;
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
        salveaza.setText("Modifica");
        salveaza.setEnabled(false);
        Button sterge = findViewById(R.id.sterge);
        sterge.setVisibility(android.view.View.VISIBLE);
        sterge.setEnabled(false);
        int id = getIntent().getIntExtra("id", -1);
        if (id == -1) { finish(); return; }

        executor.execute(() -> {
            try {
                HusaSmartphone obiect = AplicatieDatabase.get(getApplicationContext()).husaDao().dupaId(id);
                runOnUiThread(() -> {
                    if (obiect == null) { finish(); return; }
                    husa = obiect;
                    model.setText(obiect.model);
                    material.setText(obiect.material);
                    culoare.setText(obiect.culoare);
                    pret.setText(String.valueOf(obiect.pret));
                    salveaza.setEnabled(true);
                    sterge.setEnabled(true);
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    Toast.makeText(this, "Eroare la incarcare", Toast.LENGTH_SHORT).show();
                    finish();
                });
            }
        });

        sterge.setOnClickListener(v -> {
            if (husa == null) return;
            salveaza.setEnabled(false);
            sterge.setEnabled(false);
            executor.execute(() -> {
                try {
                    AplicatieDatabase.get(getApplicationContext()).husaDao().sterge(husa);
                    runOnUiThread(() -> finish());
                } catch (Exception e) {
                    runOnUiThread(() -> {
                        salveaza.setEnabled(true);
                        sterge.setEnabled(true);
                        Toast.makeText(this, "Eroare la stergere", Toast.LENGTH_SHORT).show();
                    });
                }
            });
        });

        salveaza.setOnClickListener(v -> {
            if (husa == null) return;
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
            if (!Double.isFinite(suma) || suma < 0) { pret.setError("Pret invalid"); return; }
            husa.model = m;
            husa.material = mat;
            husa.culoare = c;
            husa.pret = suma;
            salveaza.setEnabled(false);
            sterge.setEnabled(false);
            executor.execute(() -> {
                try {
                    AplicatieDatabase.get(getApplicationContext()).husaDao().modifica(husa);
                    runOnUiThread(() -> finish());
                } catch (Exception e) {
                    runOnUiThread(() -> {
                        salveaza.setEnabled(true);
                        sterge.setEnabled(true);
                        Toast.makeText(this, "Eroare la modificare", Toast.LENGTH_SHORT).show();
                    });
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
