package ro.ase.dam.laborator11;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

public class AdaptorHuse extends ArrayAdapter<HusaSmartphone> {
    public AdaptorHuse(Context context, List<HusaSmartphone> huse) {
        super(context, android.R.layout.simple_list_item_1, huse);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        TextView text = (TextView) super.getView(position, convertView, parent);
        SharedPreferences sp = getContext().getSharedPreferences("setari", Context.MODE_PRIVATE);
        text.setTextSize(sp.getInt("dimensiune", 16));
        text.setTextColor(sp.getInt("culoare", Color.BLACK));
        return text;
    }
}
