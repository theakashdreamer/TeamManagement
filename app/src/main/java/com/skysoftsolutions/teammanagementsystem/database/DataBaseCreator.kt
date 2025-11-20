package com.skysoftsolutions.teammanagementsystem.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.skysoftsolutions.teammanagementsystem.dashBoard.entity.Converters
import com.skysoftsolutions.teammanagementsystem.eventManager.entity.EventReminder
import com.skysoftsolutions.teammanagementsystem.teamModule.entity.Distributor

@Database(
    entities = [
        Distributor::class,
        EventReminder::class,
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class DataBaseCreator : RoomDatabase() {
    abstract val dataAccessObj: DataAccessObj
    companion object {
        private var INSTANCE: DataBaseCreator? = null

        fun getInstance(context: Context): DataBaseCreator {
            synchronized(this) {
                var instance = INSTANCE
                if (instance == null) {
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        DataBaseCreator::class.java,
                        "BasicToAdvanced"
                    ).fallbackToDestructiveMigration().build()
                    INSTANCE = instance
                }
                return instance
            }
        }
    }
}
