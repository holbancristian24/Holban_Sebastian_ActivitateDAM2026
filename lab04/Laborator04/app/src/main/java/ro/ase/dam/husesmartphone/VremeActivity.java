
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VremeActivity extends AppCompatActivity {

    EditText oras;
    Spinner zile;
    Button cauta;
    TextView rezultat;

    ExecutorService executor = Executors.newSingleThreadExecutor();
    Handler handler = new Handler(Looper.getMainLooper());

    String apiKey = BuildConfig.ACCUWEATHER_KEY;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vreme);

        oras = findViewById(R.id.oras);
        zile = findViewById(R.id.zile);
        cauta = findViewById(R.id.cauta);
        rezultat = findViewById(R.id.rezultat);

        String[] optiuni = {"1 zi", "5 zile"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                optiuni
        );

        zile.setAdapter(adapter);

        cauta.setOnClickListener(v -> cautaOras());
    }

    void cautaOras() {

        String nume = oras.getText().toString().trim();

        if (nume.isEmpty()) {
            oras.setError("Introdu un oras");
            return;
        }

        cauta.setEnabled(false);
        rezultat.setText("Se cauta...");

        executor.execute(() -> {
            try {
                String link = "https://dataservice.accuweather.com/locations/v1/cities/search"
                        + "?apikey=" + apiKey
                        + "&q=" + URLEncoder.encode(nume, "UTF-8");

                String raspuns = citeste(link);

                JSONArray vector = new JSONArray(raspuns);

                if (vector.length() == 0) {
                    handler.post(() -> {
                        rezultat.setText("Orasul nu a fost gasit");
                        cauta.setEnabled(true);
                    });
                    return;
                }

                JSONObject obiect = vector.getJSONObject(0);

                String cod = obiect.getString("Key");
                String orasGasit = obiect.getString("LocalizedName");

                String nrZile = zile.getSelectedItemPosition() == 0
                        ? "1day" : "5day";

                String linkVreme = "https://dataservice.accuweather.com/forecasts/v1/daily/"
                        + nrZile + "/" + cod
                        + "?apikey=" + apiKey
                        + "&metric=true";

                String raspunsVreme = citeste(linkVreme);

                JSONObject json = new JSONObject(raspunsVreme);
                JSONArray prognoze = json.getJSONArray("DailyForecasts");

                StringBuilder text = new StringBuilder();

                text.append(orasGasit).append("\n");
                text.append("Cod: ").append(cod).append("\n\n");

                for (int i = 0; i < prognoze.length(); i++) {

                    JSONObject zi = prognoze.getJSONObject(i);
                    JSONObject temperaturi = zi.getJSONObject("Temperature");

                    double minim = temperaturi
                            .getJSONObject("Minimum")
                            .getDouble("Value");

                    double maxim = temperaturi
                            .getJSONObject("Maximum")
                            .getDouble("Value");

                    String data = zi.getString("Date");

                    text.append(data.substring(0, 10)).append("\n");
                    text.append("Min: ").append(minim).append(" C\n");
                    text.append("Max: ").append(maxim).append(" C\n\n");
                }

                handler.post(() -> {
                    rezultat.setText(text.toString());
                    cauta.setEnabled(true);
                });

            } catch (Exception e) {
                handler.post(() -> {
                    rezultat.setText("Eroare: " + e.getMessage());
                    cauta.setEnabled(true);
                });
            }
        });
    }

    String citeste(String link) throws Exception {

        HttpURLConnection con = (HttpURLConnection)
                new URL(link).openConnection();

        con.setRequestMethod("GET");
        con.setConnectTimeout(10000);
        con.setReadTimeout(10000);

        int cod = con.getResponseCode();

        if (cod != 200) {
            con.disconnect();
            throw new Exception("HTTP " + cod);
        }

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(con.getInputStream())
        );

        StringBuilder text = new StringBuilder();
        String linie;

        while ((linie = reader.readLine()) != null) {
            text.append(linie);
        }

        reader.close();
        con.disconnect();

        return text.toString();
    }

    @Override
    protected void onDestroy() {
        executor.shutdown();
        super.onDestroy();
    }
}
