package com.skysoftsolutions.teammanagementsystem.teamModule.callbacks

import com.skysoftsolutions.teammanagementsystem.teamModule.entity.Distributor

interface AdapterClickSendPostion {

    fun onClickListenerDistributor(distributor: Distributor)
    fun onSwitchStatusChanged(distributor: Distributor, isActive: Boolean)

}