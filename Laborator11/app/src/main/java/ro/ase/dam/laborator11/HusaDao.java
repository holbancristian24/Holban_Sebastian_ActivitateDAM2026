package ro.ase.dam.laborator11;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface HusaDao {
    @Insert
    long adauga(HusaSmartphone husa);

    @Query("SELECT * FROM huse ORDER BY id DESC")
    List<HusaSmartphone> toate();

    @Query("SELECT * FROM huse WHERE model LIKE '%' || :text || '%' ORDER BY id DESC")
    List<HusaSmartphone> cauta(String text);

    @Query("SELECT * FROM huse WHERE id = :id LIMIT 1")
    HusaSmartphone dupaId(int id);

    @Update
    void modifica(HusaSmartphone husa);

    @Delete
    void sterge(HusaSmartphone husa);
}
