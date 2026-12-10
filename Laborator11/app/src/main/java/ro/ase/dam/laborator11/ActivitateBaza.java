package ro.ase.dam.laborator11;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class ActivitateBaza extends AppCompatActivity {
    @Override
    protected void onResume() {
        super.onResume();
        aplicaSetari();
    }

    public void aplicaSetari() {
        SharedPreferences sp = getSharedPreferences("setari", MODE_PRIVATE);
        int dimensiune = sp.getInt("dimensiune", 16);
        int culoare = sp.getInt("culoare", Color.BLACK);
        aplicaText(findViewById(android.R.id.content), dimensiune, culoare);
    }

    public void aplicaText(View view, int dimensiune, int culoare) {
        if (view instanceof TextView) {
            TextView text = (TextView) view;
            text.setTextSize(dimensiune);
            text.setTextColor(culoare);
            text.setHintTextColor(culoare);
        }
        if (view instanceof ViewGroup) {
            ViewGroup grup = (ViewGroup) view;
            for (int i = 0; i < grup.getChildCount(); i++) {
                aplicaText(grup.getChildAt(i), dimensiune, culoare);
            }
        }
    }
}
