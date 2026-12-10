package ro.ase.dam.laborator10;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {HusaSmartphone.class}, version = 1, exportSchema = false)
public abstract class AplicatieDatabase extends RoomDatabase {
    public abstract HusaDao husaDao();
    private static AplicatieDatabase db;

    public static synchronized AplicatieDatabase get(Context context) {
        if (db == null) {
            db = Room.databaseBuilder(context.getApplicationContext(),
                    AplicatieDatabase.class, "huse_database").build();
        }
        return db;
    }
}
