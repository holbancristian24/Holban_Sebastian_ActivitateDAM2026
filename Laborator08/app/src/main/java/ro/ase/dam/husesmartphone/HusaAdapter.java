package ro.ase.dam.husesmartphone;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;

public class HusaAdapter extends BaseAdapter {

    Context context;
    ArrayList<HusaSmartphone> huse;

    public HusaAdapter(Context context, ArrayList<HusaSmartphone> huse) {
        this.context = context;
        this.huse = huse;
    }

    @Override
    public int getCount() {
        return huse.size();
    }

    @Override
    public Object getItem(int position) {
        return huse.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_husa, parent, false);
        }

        HusaSmartphone husa = huse.get(position);
        TextView model = convertView.findViewById(R.id.modelHusa);
        TextView detalii = convertView.findViewById(R.id.detaliiHusa);

        model.setText(husa.getModel());
        detalii.setText(husa.getTip() + " - " + husa.getCuloare() + " - "
                + husa.getPret() + " lei - " + husa.getRating() + "/5");

        return convertView;
    }
}
