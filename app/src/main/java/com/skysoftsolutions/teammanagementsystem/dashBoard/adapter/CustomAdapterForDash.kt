package com.skysoftsolutions.teammanagementsystem.dashBoard.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.DrawableCompat
import com.skysoftsolutions.teammanagementsystem.R
import com.skysoftsolutions.teammanagementsystem.dashBoard.entity.DashBoardModule
import com.skysoftsolutions.teammanagementsystem.dashBoard.entity.ModuleForUse
class CustomAdapterForDash(
    private val context: Context,
    private val dataList: DashBoardModule,
    private val onItemClick: (ModuleForUse, View) -> Unit   // 👈 callback to Activity
) : BaseAdapter() {

    override fun getCount(): Int = dataList.userList.size

    override fun getItem(position: Int): Any = dataList.userList[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        var rowView = convertView
        val viewHolder: ViewHolder

        if (rowView == null) {
            rowView = LayoutInflater.from(context)
                .inflate(R.layout.custom_layout_for_gridview, parent, false)
            viewHolder = ViewHolder().apply {
                itemText = rowView.findViewById(R.id.textView3)
                icon = rowView.findViewById(R.id.bus)
            }
            rowView.tag = viewHolder
        } else {
            viewHolder = rowView.tag as ViewHolder
        }

        val item = dataList.userList[position]

        // Set text and icon
        viewHolder.itemText.text = item.Title

        // Get the drawable
        val drawable = ContextCompat.getDrawable(context, item.drawable)

        // Apply tint color if ID is 1
        if (item.id == 1 || item.id == 3 ) {
            // Set your desired tint color here
            val tintColor = ContextCompat.getColor(context, R.color.orange) // Replace with your color resource
            drawable?.let {
                val wrappedDrawable = DrawableCompat.wrap(it).mutate()
                DrawableCompat.setTint(wrappedDrawable, tintColor)
                viewHolder.icon.setImageDrawable(wrappedDrawable)
            }
        } else {
            // Set normal drawable without tint
            viewHolder.icon.setImageDrawable(drawable)

            // Optional: Clear any previous tint
            viewHolder.icon.clearColorFilter()
        }

        // Handle click events
        rowView?.setOnClickListener {
            onItemClick(item, rowView)   // 👈 send item + view back to Activity
        }

        return rowView!!
    }

    private class ViewHolder {
        lateinit var itemText: TextView
        lateinit var icon: ImageView
    }
}