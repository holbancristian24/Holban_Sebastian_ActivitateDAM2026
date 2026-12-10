package ro.ase.dam.laborator11;

import android.content.Intent;
import android.content.SharedPreferences;
import org.json.JSONObject;
import org.json.JSONException;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ListActivity extends ActivitateBaza {
    ListView lista;
    ArrayList<HusaSmartphone> huse = new ArrayList<>();
    ArrayAdapter<HusaSmartphone> adapter;
    ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);
        lista = findViewById(R.id.listaHuse);
        adapter = new AdaptorHuse(this, huse);
        lista.setAdapter(adapter);

        lista.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, EditActivity.class);
            intent.putExtra("id", huse.get(position).id);
            startActivity(intent);
        });

        lista.setOnItemLongClickListener((parent, view, position, id) -> {
            HusaSmartphone husa = huse.get(position);
            salveazaFavorit(husa);
            return true;
        });
    }

    public void salveazaFavorit(HusaSmartphone husa) {
        SharedPreferences sp = getSharedPreferences("favorite", MODE_PRIVATE);
        try {
            JSONObject obiect = new JSONObject();
            obiect.put("id", husa.id);
            obiect.put("model", husa.model);
            obiect.put("material", husa.material);
            obiect.put("culoare", husa.culoare);
            obiect.put("pret", husa.pret);
            SharedPreferences.Editor editor = sp.edit();
            editor.remove("husa_" + husa.id);
            editor.putString(String.valueOf(husa.id), obiect.toString());
            editor.apply();
            Toast.makeText(this, "Favorite: " + sp.getAll().size(), Toast.LENGTH_SHORT).show();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        executor.execute(() -> {
            try {
                java.util.List<HusaSmartphone> date = AplicatieDatabase.get(getApplicationContext()).husaDao().toate();
                runOnUiThread(() -> {
                    huse.clear();
                    huse.addAll(date);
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
