package com.svalero.stockcontrol.db;

import static com.svalero.stockcontrol.util.Constants.DATABASE_NAME;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.svalero.stockcontrol.domain.InventoryCount;

@Database(entities = {InventoryCount.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract InventoryCountDao inventoryCountDao();

    // Singleton: the database is built only once and then reused
    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(), AppDatabase.class, DATABASE_NAME)
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
    }
}
