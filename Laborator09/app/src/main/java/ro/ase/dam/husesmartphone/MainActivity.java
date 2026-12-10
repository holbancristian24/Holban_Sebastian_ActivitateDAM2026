package ro.ase.dam.husesmartphone;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends Activity {
    public static ArrayList<HusaSmartphone> huse = new ArrayList<>();

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
    }

    public void deschideVreme(View view) {
        Intent intent = new Intent(this, VremeActivity.class);
        startActivity(intent);
    }

    public void deschideMeniu(View view) {
        PopupMenu meniu = new PopupMenu(this, view);
        meniu.getMenuInflater().inflate(R.menu.meniu_principal, meniu.getMenu());
        meniu.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.adauga) {
                startActivityForResult(new Intent(this, AdaugaHusaActivity.class), 1);
            } else if (id == R.id.adauga2) {
                startActivityForResult(new Intent(this, AdaugaHusaAiActivity.class), 1);
            } else if (id == R.id.lista) {
                startActivity(new Intent(this, ListaHuseActivity.class));
            } else if (id == R.id.popcorn) {
                startActivity(new Intent(this, ImaginiActivity.class));
            } else if (id == R.id.vreme) {
                startActivity(new Intent(this, VremeActivity.class));
            } else {
                return false;
            }
            return true;
        });
        meniu.show();
    }

    @Override
    protected void onActivityResult(int req, int code, Intent data) {
        super.onActivityResult(req, code, data);
        if (req == 1 && code == RESULT_OK && data != null) {
            HusaSmartphone h = data.getParcelableExtra("husa");
            if (h != null) {
                huse.add(h);
                Toast.makeText(this, "Husa adaugata: " + h, Toast.LENGTH_SHORT).show();
            }
        }
    }
}
