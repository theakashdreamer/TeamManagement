package com.skysoftsolutions.teammanagementsystem.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.skysoftsolutions.teammanagementsystem.eventManager.entity.EventReminder
import com.skysoftsolutions.teammanagementsystem.teamModule.entity.Distributor

@Dao
interface DataAccessObj {
    @Insert
    fun insert(distributor: Distributor)

    @Query("SELECT * FROM distributor_table WHERE status = '1'")
    fun getAllDistributors(): LiveData<List<Distributor>>

    @Query("SELECT * FROM distributor_table WHERE name LIKE :query")
    fun searchDistributors(query: String): List<Distributor>

    @Query("SELECT * FROM distributor_table WHERE status = '1'")
    fun getActiveDistributors(): List<Distributor>

    @Query("SELECT * FROM distributor_table WHERE status = '0'")
    fun getInactiveDistributors(): List<Distributor>

    @Query("DELETE FROM distributor_table")
    fun deleteAllDistributors()


    @Update
    fun updateDistributorStatus(distributor: Distributor)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertReminder(reminder: EventReminder): Long

    @Query("DELETE FROM event_reminders")
    fun deleteAllEventReminder()

    @Update
    fun updateReminder(reminder: EventReminder)

    @Delete
    fun deleteReminder(reminder: EventReminder)

    @Query("SELECT * FROM event_reminders ORDER BY eventTime DESC")
    fun getAllReminders(): LiveData<List<EventReminder>>

    @Query(
        """
SELECT * FROM event_reminders
ORDER BY 
    CASE 
        WHEN eventTime >= :currentDateTime THEN 0
        ELSE 1
    END,
    ABS(strftime('%s', eventTime) - strftime('%s', :currentDateTime))
"""
    )
    fun getRemindersSortedByNearest(currentDateTime: String): LiveData<List<EventReminder>>

    /*    @Query("SELECT * FROM event_reminders WHERE eventTime >= DATE('now') ORDER BY eventTime asc")
        fun getAllUpComingReminders(): LiveData<List<EventReminder>>*/

    @Query("SELECT * FROM event_reminders  ORDER BY eventTime asc")
    fun getAllUpComingReminders(): LiveData<List<EventReminder>>

    @Query("SELECT * FROM event_reminders WHERE id = :id")
    fun getReminderById(id: Int): EventReminder?

    @Query("SELECT * FROM event_reminders WHERE isRecurring = '1'")
    fun getActiveEventReminder(): List<EventReminder>

    @Query("SELECT * FROM event_reminders WHERE isRecurring = '0'")
    fun getInactiveEventReminder(): List<EventReminder>

    @Query("SELECT * FROM event_reminders WHERE title LIKE :query")
    fun searchsEventReminder(query: String): List<EventReminder>

    @Update
    fun updateEventReminderStatus(distributor: EventReminder)


}