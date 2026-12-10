package ro.ase.dam.laborator10;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AddActivity extends Activity {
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
                    AplicatieDatabase.get(getApplicationContext()).husaDao().adauga(husa);
                    runOnUiThread(() -> {
                        Toast.makeText(this, "Salvat", Toast.LENGTH_SHORT).show();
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

    @Override
    protected void onDestroy() {
        executor.shutdown();
        super.onDestroy();
    }
}
