package com.example.ticketbooking.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.ticketbooking.data.entity.Event
import kotlinx.coroutines.flow.Flow

@Dao
interface EventDao {

    @Insert
    suspend fun insertEvent(event: Event)

    @Query("SELECT * FROM events")
    fun getAllEvents(): Flow<List<Event>>
}
