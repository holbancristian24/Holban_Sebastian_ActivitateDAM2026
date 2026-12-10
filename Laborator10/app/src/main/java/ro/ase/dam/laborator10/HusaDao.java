package ro.ase.dam.laborator10;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface HusaDao {
    @Insert
    void adauga(HusaSmartphone husa);

    @Query("SELECT * FROM huse ORDER BY id DESC")
    List<HusaSmartphone> toate();

    @Query("SELECT * FROM huse WHERE model LIKE '%' || :text || '%' ORDER BY id DESC")
    List<HusaSmartphone> cauta(String text);

    @Query("SELECT * FROM huse WHERE id = :id LIMIT 1")
    HusaSmartphone dupaId(int id);

    @Query("SELECT * FROM huse WHERE pret <= :pretMaxim ORDER BY pret ASC")
    List<HusaSmartphone> dupaPret(double pretMaxim);

    @Query("SELECT COUNT(*) FROM huse")
    int numara();

    @Update
    void modifica(HusaSmartphone husa);

    @Delete
    void sterge(HusaSmartphone husa);
}
