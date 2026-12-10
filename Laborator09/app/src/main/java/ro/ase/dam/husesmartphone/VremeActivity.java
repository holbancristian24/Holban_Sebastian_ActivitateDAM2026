package ro.ase.dam.husesmartphone;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputType;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VremeActivity extends Activity {
    EditText oras;
    Spinner zile;
    TextView rezultat;
    Button cauta;
    SharedPreferences preferinte;
    ExecutorService executor = Executors.newSingleThreadExecutor();
    Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vreme);
        oras = findViewById(R.id.oras);
        zile = findViewById(R.id.zile);
        rezultat = findViewById(R.id.rezultat);
        cauta = findViewById(R.id.cauta);
        preferinte = getSharedPreferences("accuweather", MODE_PRIVATE);

        String[] valori = {"1 zi", "5 zile"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, valori);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        zile.setAdapter(adapter);
    }

    public void seteazaCheie(View view) {
        EditText camp = new EditText(this);
        camp.setSingleLine(true);
        camp.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        camp.setHint("API Key");
        new AlertDialog.Builder(this)
                .setTitle("AccuWeather")
                .setView(camp)
                .setPositiveButton("Salveaza", (dialog, which) -> {
                    String cheie = camp.getText().toString().trim();
                    if (!cheie.isEmpty()) {
                        preferinte.edit().putString("apikey", cheie).apply();
                    }
                })
                .setNegativeButton("Anuleaza", null)
                .show();
    }

    public void cautaVreme(View view) {
        String nume = oras.getText().toString().trim();
        String apiKey = preferinte.getString("apikey", "");
        String metoda = zile.getSelectedItemPosition() == 0 ? "1day" : "5day";

        if (nume.isEmpty()) {
            oras.setError("Introdu un oras");
            return;
        }
        if (apiKey.isEmpty()) {
            seteazaCheie(view);
            return;
        }

        cauta.setEnabled(false);
        rezultat.setText("");
        executor.execute(new Runnable() {
            @Override
            public void run() {
                StringBuilder text = new StringBuilder();
                try {
                    String link = "https://dataservice.accuweather.com/locations/v1/cities/search?q="
                            + URLEncoder.encode(nume, "UTF-8");
                    JSONArray vector = new JSONArray(citeste(link, apiKey));
                    if (vector.length() == 0) {
                        text.append("Orasul nu a fost gasit");
                    } else {
                        JSONObject obiect = vector.getJSONObject(0);
                        String cheieOras = obiect.getString("Key");
                        text.append(obiect.getString("LocalizedName"));
                        text.append("\nCod oras: ").append(cheieOras).append("\n");
                        String cod = text.toString();
                        handler.post(() -> afiseaza(cod));

                        String linkVreme = "https://dataservice.accuweather.com/forecasts/v1/daily/"
                                + metoda + "/" + cheieOras + "?metric=true";
                        JSONObject raspuns = new JSONObject(citeste(linkVreme, apiKey));
                        JSONArray prognoze = raspuns.getJSONArray("DailyForecasts");
                        for (int i = 0; i < prognoze.length(); i++) {
                            JSONObject zi = prognoze.getJSONObject(i);
                            JSONObject temperatura = zi.getJSONObject("Temperature");
                            JSONObject minima = temperatura.getJSONObject("Minimum");
                            JSONObject maxima = temperatura.getJSONObject("Maximum");
                            text.append("\n").append(zi.getString("Date").substring(0, 10));
                            text.append("\nMin: ").append(minima.getDouble("Value"));
                            text.append(" ").append(minima.getString("Unit"));
                            text.append("\nMax: ").append(maxima.getDouble("Value"));
                            text.append(" ").append(maxima.getString("Unit")).append("\n");
                        }
                    }
                } catch (IOException e) {
                    text.append("\n").append(e.getMessage());
                } catch (Exception e) {
                    text.append("\nRaspuns invalid");
                }
                String mesaj = text.toString();
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        if (!isFinishing() && !isDestroyed()) {
                            rezultat.setText(mesaj);
                            cauta.setEnabled(true);
                        }
                    }
                });
            }
        });
    }

    private void afiseaza(String mesaj) {
        if (!isFinishing() && !isDestroyed()) {
            rezultat.setText(mesaj);
        }
    }

    private String citeste(String link, String apiKey) throws IOException {
        URL url = new URL(link);
        HttpURLConnection conexiune = (HttpURLConnection) url.openConnection();
        try {
            conexiune.setRequestMethod("GET");
            conexiune.setRequestProperty("Authorization", "Bearer " + apiKey);
            conexiune.setRequestProperty("Accept", "application/json");
            conexiune.setConnectTimeout(15000);
            conexiune.setReadTimeout(15000);
            int cod = conexiune.getResponseCode();
            if (cod != 200) {
                throw new IOException("HTTP " + cod);
            }
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conexiune.getInputStream(), "UTF-8"))) {
                StringBuilder builder = new StringBuilder();
                String linie;
                while ((linie = reader.readLine()) != null) {
                    builder.append(linie);
                }
                return builder.toString();
            }
        } finally {
            conexiune.disconnect();
        }
    }

    @Override
    protected void onDestroy() {
        executor.shutdownNow();
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
