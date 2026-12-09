package ro.ase.dam.husesmartphone;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
public class AdaugaHusaAiActivity extends Activity {
    protected EditText inputModel, inputPret;
    protected RadioGroup grupTip;
    protected Spinner spinner;
    protected CheckBox apa;
    protected Switch garantie;
    protected RatingBar rating;
    
    @Override public void onCreate(Bundle state){
        super.onCreate(state);setContentView(R.layout.activity_form_ai);
        inputModel=findViewById(R.id.inputModel);inputPret=findViewById(R.id.inputPret);
        grupTip=findViewById(R.id.grupTip);spinner=findViewById(R.id.spinnerCuloare);
        apa=findViewById(R.id.checkApa);garantie=findViewById(R.id.switchGarantie);
        rating=findViewById(R.id.rating);
        Button save=findViewById(R.id.salveaza);
        HusaSmartphone existing = getIntent().getParcelableExtra("husa");
        if(existing!=null){
            inputModel.setText(existing.getModel());inputPret.setText(String.valueOf(existing.getPret()));
            grupTip.check(existing.getTip().equals("Piele")?R.id.radioPiele:R.id.radioSilicon);
            String[] colors=getResources().getStringArray(R.array.culori);
            for(int k=0;k<colors.length;k++)if(colors[k].equals(existing.getCuloare()))spinner.setSelection(k);
            apa.setChecked(existing.isRezistentaApa());garantie.setChecked(existing.isGarantie());rating.setRating(existing.getRating());
            save.setText("Salveaza modificarile");
        }
        save.setOnClickListener(v->salveaza());
    }
    private void salveaza(){
        String model=inputModel.getText().toString().trim();
        String pretText=inputPret.getText().toString().trim();
        if(model.isEmpty()){inputModel.setError("Completeaza modelul");return;}
        if(pretText.isEmpty()){inputPret.setError("Completeaza pretul");return;}
        double pret;
        try{pret=Double.parseDouble(pretText.replace(',','.'));}catch(NumberFormatException e){inputPret.setError("Pret invalid");return;}
        if(pret<0){inputPret.setError("Pretul nu poate fi negativ");return;}
        String tip=grupTip.getCheckedRadioButtonId()==R.id.radioPiele?"Piele":"Silicon";
        HusaSmartphone husa=new HusaSmartphone(model,tip,spinner.getSelectedItem().toString(),pret,apa.isChecked(),garantie.isChecked(),rating.getRating());
        Intent result=new Intent();result.putExtra("husa",husa);setResult(Activity.RESULT_OK,result);finish();
    }
}
