package ro.ase.dam.laborator10;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ListActivity extends Activity {
    ListView lista;
    TextView numarHuse;
    ArrayList<HusaSmartphone> huse = new ArrayList<>();
    ArrayAdapter<HusaSmartphone> adapter;
    ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);
        lista = findViewById(R.id.listaHuse);
        numarHuse = findViewById(R.id.numarHuse);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, huse);
        lista.setAdapter(adapter);

        lista.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, EditActivity.class);
            intent.putExtra("id", huse.get(position).id);
            startActivity(intent);
        });

        lista.setOnItemLongClickListener((parent, view, position, id) -> {
            HusaSmartphone husa = huse.get(position);
            executor.execute(() -> {
                try {
                    HusaDao dao = AplicatieDatabase.get(getApplicationContext()).husaDao();
                    dao.sterge(husa);
                    int numar = dao.numara();
                    runOnUiThread(() -> {
                        huse.remove(husa);
                        numarHuse.setText("Total huse: " + numar);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(this, "Sters", Toast.LENGTH_SHORT).show();
                    });
                } catch (Exception e) {
                    runOnUiThread(() -> Toast.makeText(this, "Eroare la stergere", Toast.LENGTH_SHORT).show());
                }
            });
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        executor.execute(() -> {
            try {
                HusaDao dao = AplicatieDatabase.get(getApplicationContext()).husaDao();
                java.util.List<HusaSmartphone> date = dao.toate();
                int numar = dao.numara();
                runOnUiThread(() -> {
                    huse.clear();
                    huse.addAll(date);
                    numarHuse.setText("Total huse: " + numar);
                    adapter.notifyDataSetChanged();
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Eroare la incarcare", Toast.LENGTH_SHORT).show());
            }
        });
    }

    @Override
    protected void onDestroy() {
        executor.shutdown();
        super.onDestroy();
    }
}
