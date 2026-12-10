package ro.ase.dam.laborator11;

import android.os.Bundle;
import android.widget.TextView;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;

public class FisierActivity extends ActivitateBaza {
    TextView rezultat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fisier);
        rezultat = findViewById(R.id.rezultat);
        citesteDinFisier();
    }

    public void citesteDinFisier() {
        try {
            FileInputStream fis = openFileInput("fisier");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader reader = new BufferedReader(isr);
            String mesaj;
            String text = "";
            while ((mesaj = reader.readLine()) != null) {
                text = text + mesaj + "\n";
            }
            reader.close();
            rezultat.setText(text.isEmpty() ? "Fisier gol" : text);
        } catch (FileNotFoundException e) {
            rezultat.setText("Fisier gol");
            e.printStackTrace();
        } catch (IOException e) {
            rezultat.setText("Eroare la citire");
            e.printStackTrace();
        }
    }
}
