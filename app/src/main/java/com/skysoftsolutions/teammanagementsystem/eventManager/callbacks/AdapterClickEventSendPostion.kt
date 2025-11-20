package com.skysoftsolutions.teammanagementsystem.eventManager.callbacks

import com.skysoftsolutions.teammanagementsystem.eventManager.entity.EventReminder

interface AdapterClickEventSendPostion {

    fun onClickListenerEventReminder(distributor: EventReminder)
    fun onSwitchStatusChanged(distributor: EventReminder, isActive: Boolean)

}