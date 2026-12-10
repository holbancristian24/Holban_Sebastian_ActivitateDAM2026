package ro.ase.dam.laborator11;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import org.json.JSONObject;
import org.json.JSONException;
import java.util.ArrayList;
import java.util.Map;

public class FavoriteActivity extends ActivitateBaza {
    ListView lista;
    ArrayList<HusaSmartphone> huse = new ArrayList<>();
    ArrayAdapter<HusaSmartphone> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);
        lista = findViewById(R.id.listaFavorite);
        lista.setEmptyView(findViewById(R.id.faraFavorite));
        adapter = new AdaptorHuse(this, huse);
        lista.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        citesteFavorite();
    }

    public void citesteFavorite() {
        SharedPreferences sp = getSharedPreferences("favorite", MODE_PRIVATE);
        Map<String, ?> date = sp.getAll();
        huse.clear();
        for (String cheie : date.keySet()) {
            Object valoare = date.get(cheie);
            if (!(valoare instanceof String)) {
                continue;
            }
            try {
                JSONObject obiect = new JSONObject((String) valoare);
                HusaSmartphone husa = new HusaSmartphone();
                husa.id = obiect.getInt("id");
                husa.model = obiect.getString("model");
                husa.material = obiect.getString("material");
                husa.culoare = obiect.getString("culoare");
                husa.pret = obiect.getDouble("pret");
                huse.add(husa);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        huse.sort((a, b) -> Integer.compare(a.id, b.id));
        adapter.notifyDataSetChanged();
    }
}
