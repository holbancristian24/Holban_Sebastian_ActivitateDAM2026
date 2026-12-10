package ro.ase.dam.husesmartphone;
import android.os.Parcel;
import android.os.Parcelable;
public class HusaSmartphone implements Parcelable {
    private String model, tip, culoare;
    private double pret;
    private boolean rezistentaApa, garantie;
    private float rating;
    public HusaSmartphone(String model, String tip, String culoare, double pret, boolean rezistentaApa, boolean garantie, float rating) {
        this.model=model; this.tip=tip; this.culoare=culoare; this.pret=pret;
        this.rezistentaApa=rezistentaApa; this.garantie=garantie; this.rating=rating;
    }
    protected HusaSmartphone(Parcel in) {
        model=in.readString(); tip=in.readString(); culoare=in.readString(); pret=in.readDouble();
        rezistentaApa=in.readByte()!=0; garantie=in.readByte()!=0; rating=in.readFloat();
    }
    public String getModel(){return model;}
    public String getTip(){return tip;}
    public String getCuloare(){return culoare;}
    public double getPret(){return pret;}
    public boolean isRezistentaApa(){return rezistentaApa;}
    public boolean isGarantie(){return garantie;}
    public float getRating(){return rating;}
    @Override public String toString() {return model + " • " + tip + " • " + culoare + " • " + pret + " lei • " + rating + "★";}
    @Override public int describeContents(){return 0;}
    @Override public void writeToParcel(Parcel out,int flags){
        out.writeString(model);out.writeString(tip);out.writeString(culoare);out.writeDouble(pret);
        out.writeByte((byte)(rezistentaApa?1:0));out.writeByte((byte)(garantie?1:0));out.writeFloat(rating);
    }
    public static final Creator<HusaSmartphone> CREATOR=new Creator<HusaSmartphone>(){
        @Override public HusaSmartphone createFromParcel(Parcel in){return new HusaSmartphone(in);}
        @Override public HusaSmartphone[] newArray(int size){return new HusaSmartphone[size];}
    };
}
