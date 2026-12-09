package ro.ase.dam.husesmartphone;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

public class ListaHuseActivity extends Activity {

    HusaAdapter adapter;
    int pozitie = -1;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_lista);

        if (state != null) {
            pozitie = state.getInt("pozitie", -1);
        }

        ListView lista = findViewById(R.id.listaHuse);
        adapter = new HusaAdapter(this, MainActivity.huse);
        lista.setAdapter(adapter);

        lista.setOnItemClickListener((parent, view, position, id) -> {
            pozitie = position;
            Intent intent = new Intent(this, AdaugaHusaActivity.class);
            intent.putExtra("husa", MainActivity.huse.get(position));
            startActivityForResult(intent, 1);
        });

        lista.setOnItemLongClickListener((parent, view, position, id) -> {
            MainActivity.huse.remove(position);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Husa stearsa", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            HusaSmartphone husa = data.getParcelableExtra("husa");
            if (husa != null && pozitie >= 0 && pozitie < MainActivity.huse.size()) {
                MainActivity.huse.set(pozitie, husa);
                adapter.notifyDataSetChanged();
            }
            pozitie = -1;
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putInt("pozitie", pozitie);
        super.onSaveInstanceState(state);
    }
}
