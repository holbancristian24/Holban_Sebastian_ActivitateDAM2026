package ro.ase.dam.laborator11;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "huse")
public class HusaSmartphone {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String model;
    public String material;
    public String culoare;
    public double pret;

    @Override
    public String toString() {
        return model + " - " + material + " - " + culoare + " - " + pret + " lei";
    }
}
