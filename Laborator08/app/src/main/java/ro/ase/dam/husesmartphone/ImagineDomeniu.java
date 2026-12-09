package ro.ase.dam.husesmartphone;

import android.graphics.Bitmap;

public class ImagineDomeniu {
    String descriere;
    String urlImagine;
    String link;
    String autor;
    Bitmap imagine;
    boolean eroare;

    public ImagineDomeniu(String descriere, String urlImagine, String link, String autor) {
        this.descriere = descriere;
        this.urlImagine = urlImagine;
        this.link = link;
        this.autor = autor;
    }
}
