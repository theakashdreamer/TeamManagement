package com.skysoftsolutions.teammanagementsystem.repository

import androidx.lifecycle.LiveData
import com.skysoftsolutions.teammanagementsystem.database.DataAccessObj
import com.skysoftsolutions.teammanagementsystem.eventManager.entity.EventReminder
import com.skysoftsolutions.teammanagementsystem.teamModule.entity.Distributor

import java.util.Calendar

class MainRepository() {
    var dataAccessObj: DataAccessObj? = null

    constructor(dataAccessObj: DataAccessObj) : this() {
        this.dataAccessObj = dataAccessObj
    }

     fun getAllDistributors() = dataAccessObj?.getAllDistributors()
    suspend fun insertDistributor(distributor: Distributor) {
        dataAccessObj?.insert(distributor) // Insert operation
    }


     fun getActiveDistributors(): List<Distributor> {
        return dataAccessObj!!.getActiveDistributors()
    }

     fun getInactiveDistributors(): List<Distributor> {
        return dataAccessObj!!.getInactiveDistributors()
    }

     fun searchDistributors(query: String): List<Distributor> {
        return dataAccessObj!!.searchDistributors("%$query%")
    }

     fun updateDistributorStatus(distributor: Distributor) {
        try {
            // Update distributor status in the database
            dataAccessObj!!.updateDistributorStatus(distributor)
        } catch (e: Exception) {
            throw Exception("Error updating distributor status: ${e.message}")
        }
    }
    fun deleteAllDistributors() {
        dataAccessObj?.deleteAllDistributors()
    }

    /*TODO Event Work*/
    fun getAllEventReminder() = dataAccessObj?.getAllReminders()

    fun getRemindersSortedByNearest(query: String) = dataAccessObj?.getRemindersSortedByNearest(query)

    fun getAllUpComingReminders() = dataAccessObj?.getAllUpComingReminders()


    suspend fun insertEventReminder(distributor: EventReminder) {
        dataAccessObj?.insertReminder(distributor) // Insert operation
    }

    fun deleteAllEventReminder() {
        dataAccessObj?.deleteAllEventReminder()
    }
    fun getActiveEventReminder(): List<EventReminder> {
        return dataAccessObj!!.getActiveEventReminder()
    }

    fun getInactiveEventReminder(): List<EventReminder> {
        return dataAccessObj!!.getInactiveEventReminder()
    }

    fun searchEventReminder(query: String): List<EventReminder> {
        return dataAccessObj!!.searchsEventReminder("%$query%")
    }

    fun updateEventReminderStatus(distributor: EventReminder) {
        try {
            // Update distributor status in the database
            dataAccessObj!!.updateEventReminderStatus(distributor)
        } catch (e: Exception) {
            throw Exception("Error updating distributor status: ${e.message}")
        }
    }
    /*TODO Event Work*/



}