package ro.ase.dam.husesmartphone;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.ListView;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ImaginiActivity extends Activity {
    ArrayList<ImagineDomeniu> lista = new ArrayList<>();
    ImagineAdapter adapter;
    ExecutorService executor = Executors.newSingleThreadExecutor();
    Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_imagini);
        ListView listView = findViewById(R.id.imagini);
        adaugaImagini();
        adapter = new ImagineAdapter(this, lista);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, WebViewActivity.class);
            intent.putExtra("link", lista.get(position).link);
            startActivity(intent);
        });
        executor.execute(() -> {
            for (ImagineDomeniu obiect : lista) {
                if (Thread.currentThread().isInterrupted()) {
                    return;
                }
                Bitmap bitmap = descarca(obiect.urlImagine);
                handler.post(() -> {
                    if (!isFinishing() && !isDestroyed()) {
                        obiect.imagine = bitmap;
                        obiect.eroare = bitmap == null;
                        adapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }

    void adaugaImagini() {
        lista.add(new ImagineDomeniu("Popcorn simplu, servit intr-un bol",
                "https://upload.wikimedia.org/wikipedia/commons/c/c0/Popcorn_in_a_bowl.jpg",
                "https://commons.wikimedia.org/wiki/File:Popcorn_in_a_bowl.jpg",
                "Ziongarage - CC0"));
        lista.add(new ImagineDomeniu("Popcorn cu caramel",
                "https://upload.wikimedia.org/wikipedia/commons/3/31/Popcorn_Confection.jpg",
                "https://commons.wikimedia.org/wiki/File:Popcorn_Confection.jpg",
                "Jerry Stratton / hoboes.com/Mimsy - CC BY 4.0"));
        lista.add(new ImagineDomeniu("Popcorn cu sare, preparat cu aer cald",
                "https://upload.wikimedia.org/wikipedia/commons/d/d2/Popcorn_up_close_salted_and_air_popped.jpg",
                "https://commons.wikimedia.org/wiki/File:Popcorn_up_close_salted_and_air_popped.jpg",
                "HeatherLion - CC BY-SA 3.0"));
        lista.add(new ImagineDomeniu("Popcorn la cinema",
                "https://upload.wikimedia.org/wikipedia/commons/e/e2/Cinema_popcorn_bucket.jpg",
                "https://commons.wikimedia.org/wiki/File:Cinema_popcorn_bucket.jpg",
                "\u0645\u0627\u0646\u0641\u06cc - CC BY-SA 4.0"));
        lista.add(new ImagineDomeniu("Popcorn auriu, intr-un bol de sticla",
                "https://upload.wikimedia.org/wikipedia/commons/b/bb/Popcornbowl.jpg",
                "https://commons.wikimedia.org/wiki/File:Popcornbowl.jpg",
                "Jessica Driver - CC BY-SA 2.0"));
    }

    Bitmap descarca(String link) {
        HttpURLConnection conexiune = null;
        try {
            conexiune = (HttpURLConnection) new URL(link).openConnection();
            conexiune.setConnectTimeout(12000);
            conexiune.setReadTimeout(12000);
            conexiune.setRequestProperty("User-Agent", "DAMLab08/1.0 Android educational app");
            BitmapFactory.Options optiuni = new BitmapFactory.Options();
            optiuni.inSampleSize = 2;
            try (InputStream input = conexiune.getInputStream()) {
                return BitmapFactory.decodeStream(input, null, optiuni);
            }
        } catch (Exception e) {
            Log.e("Imagini", "Descarcare esuata", e);
            return null;
        } finally {
            if (conexiune != null) {
                conexiune.disconnect();
            }
        }
    }

    @Override
    protected void onDestroy() {
        executor.shutdownNow();
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
