package ro.ase.dam.husesmartphone;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class ImagineAdapter extends BaseAdapter {
    Context context;
    ArrayList<ImagineDomeniu> lista;

    public ImagineAdapter(Context context, ArrayList<ImagineDomeniu> lista) {
        this.context = context;
        this.lista = lista;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View view, ViewGroup parent) {
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_imagine, parent, false);
        }
        ImagineDomeniu obiect = lista.get(position);
        ImageView imagine = view.findViewById(R.id.imagineIv);
        TextView text = view.findViewById(R.id.textImagine);
        TextView autor = view.findViewById(R.id.autorImagine);
        text.setText(obiect.descriere);
        autor.setText(obiect.autor);
        imagine.setContentDescription(obiect.descriere);
        if (obiect.imagine != null) {
            imagine.setImageBitmap(obiect.imagine);
        } else {
            imagine.setImageResource(android.R.drawable.ic_menu_report_image);
            if (obiect.eroare) {
                text.setText(obiect.descriere + "\nImagine indisponibila");
            }
        }
        return view;
    }
}
