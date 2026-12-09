package ro.ase.dam.husesmartphone;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import java.util.ArrayList;
public class MainActivity extends Activity {
    public static ArrayList<HusaSmartphone> huse = new ArrayList<>();
    @Override public void onCreate(Bundle state){super.onCreate(state);setContentView(R.layout.activity_main);
        findViewById(R.id.btnStandard).setOnClickListener(v->startActivityForResult(new Intent(this,AdaugaHusaActivity.class),1));
        findViewById(R.id.btnAi).setOnClickListener(v->startActivityForResult(new Intent(this,AdaugaHusaAiActivity.class),1));
        findViewById(R.id.btnLista).setOnClickListener(v->startActivity(new Intent(this,ListaHuseActivity.class)));
        findViewById(R.id.btnImagini).setOnClickListener(v->startActivity(new Intent(this,ImaginiActivity.class)));
    }
    @Override protected void onActivityResult(int req,int code,Intent data){super.onActivityResult(req,code,data);
        if(req==1&&code==RESULT_OK&&data!=null){HusaSmartphone h=data.getParcelableExtra("husa");
            if(h!=null){huse.add(h);Toast.makeText(this,"Husa adaugata: "+h,Toast.LENGTH_SHORT).show();}}
    }
}
