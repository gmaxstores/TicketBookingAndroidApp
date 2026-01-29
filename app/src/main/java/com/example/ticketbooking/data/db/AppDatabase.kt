package com.example.ticketbooking.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.ticketbooking.data.dao.EventDao
import com.example.ticketbooking.data.entity.Event
import com.example.ticketbooking.data.entity.User

@Database(
    entities = [User::class, Event::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun eventDao(): EventDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ticket_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
