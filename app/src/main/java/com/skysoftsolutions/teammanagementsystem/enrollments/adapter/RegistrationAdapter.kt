package com.skysoftsolutions.teammanagementsystem.enrollments.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.skysoftsolutions.teammanagementsystem.R
import com.skysoftsolutions.teammanagementsystem.databinding.ItemRegistrationBinding
import com.skysoftsolutions.teammanagementsystem.enrollments.model.Registration
import java.text.SimpleDateFormat
import java.util.*

class RegistrationAdapter(
    private val onItemClick: (Registration) -> Unit = {}
) : RecyclerView.Adapter<RegistrationAdapter.RegistrationViewHolder>() {

    private val items = mutableListOf<Registration>()

    fun submitList(list: List<Registration>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    inner class RegistrationViewHolder(private val binding: ItemRegistrationBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                if (adapterPosition != RecyclerView.NO_POSITION) {
                    onItemClick(items[adapterPosition])
                }
            }
        }

        fun bind(item: Registration) {
            binding.apply {
                tvName.text = item.name
                tvEmail.text = item.email
                tvAmount.text = "₹${item.amountPayable}"
                tvPaymentMethod.text = item.paymentMethod
                tvCoupon.text = item.couponCode.ifEmpty { "No coupon" }
                tvTransactionId.text = item.transactionId
                tvTimestamp.text = formatDate(item.timestamp)

                // Set status with dynamic styling
                tvStatus.text = item.status
                setStatusStyle(item.status)
            }
        }

        private fun formatDate(timestamp: String): String {
            return try {
                val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
                inputFormat.timeZone = TimeZone.getTimeZone("UTC")
                val outputFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
                outputFormat.timeZone = TimeZone.getDefault()

                val date = inputFormat.parse(timestamp)
                outputFormat.format(date!!)
            } catch (e: Exception) {
                // Fallback: try parsing without milliseconds
                try {
                    val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
                    inputFormat.timeZone = TimeZone.getTimeZone("UTC")
                    val outputFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
                    outputFormat.timeZone = TimeZone.getDefault()

                    val date = inputFormat.parse(timestamp)
                    outputFormat.format(date!!)
                } catch (e2: Exception) {
                    timestamp // Return original if parsing fails
                }
            }
        }

        private fun setStatusStyle(status: String) {
            val context = binding.root.context
            when (status.lowercase()) {
                "complete", "success", "approved", "active" -> {
                   // binding.tvStatus.setBackgroundResource(R.drawable.status_background_success)
                    binding.tvStatus.setTextColor(context.getColor(android.R.color.holo_green_light))
                }
                "pending", "processing", "waiting" -> {
                 //   binding.tvStatus.setBackgroundResource(R.drawable.status_background_pending)
                    binding.tvStatus.setTextColor(context.getColor(android.R.color.holo_orange_dark))
                }
                "failed", "cancelled", "rejected", "expired" -> {
                  //  binding.tvStatus.setBackgroundResource(R.drawable.status_background_failed)
                    binding.tvStatus.setTextColor(context.getColor(android.R.color.holo_red_dark))
                }
                else -> {
                   // binding.tvStatus.setBackgroundResource(R.drawable.status_background_default)
                    binding.tvStatus.setTextColor(context.getColor(R.color.black))
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RegistrationViewHolder {
        val binding = ItemRegistrationBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return RegistrationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RegistrationViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}