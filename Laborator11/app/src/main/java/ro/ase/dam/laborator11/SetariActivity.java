package ro.ase.dam.laborator11;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

public class SetariActivity extends ActivitateBaza {
    EditText dimensiune;
    RadioGroup culori;
    SharedPreferences sp;
    int verde = Color.rgb(0, 100, 0);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setari);
        dimensiune = findViewById(R.id.dimensiune);
        culori = findViewById(R.id.culori);
        sp = getSharedPreferences("setari", MODE_PRIVATE);
        dimensiune.setText(String.valueOf(sp.getInt("dimensiune", 16)));
        int culoare = sp.getInt("culoare", Color.BLACK);
        if (culoare == Color.RED) {
            culori.check(R.id.rosu);
        } else if (culoare == Color.BLUE) {
            culori.check(R.id.albastru);
        } else if (culoare == verde) {
            culori.check(R.id.verde);
        } else {
            culori.check(R.id.negru);
        }
    }

    public void salveazaSetari(View view) {
        int marime;
        try {
            marime = Integer.parseInt(dimensiune.getText().toString().trim());
        } catch (NumberFormatException e) {
            dimensiune.setError("Dimensiune invalida");
            return;
        }
        if (marime < 12 || marime > 32) {
            dimensiune.setError("Introdu o valoare intre 12 si 32");
            return;
        }
        int culoare = Color.BLACK;
        int selectat = culori.getCheckedRadioButtonId();
        if (selectat == R.id.rosu) {
            culoare = Color.RED;
        } else if (selectat == R.id.albastru) {
            culoare = Color.BLUE;
        } else if (selectat == R.id.verde) {
            culoare = verde;
        }
        SharedPreferences.Editor editor = sp.edit();
        editor.putInt("dimensiune", marime);
        editor.putInt("culoare", culoare);
        editor.apply();
        aplicaSetari();
        Toast.makeText(this, "Setari salvate", Toast.LENGTH_SHORT).show();
        finish();
    }
}
