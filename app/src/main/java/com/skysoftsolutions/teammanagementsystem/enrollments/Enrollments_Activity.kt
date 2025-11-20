package com.skysoftsolutions.teammanagementsystem.enrollments

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.skysoftsolutions.teammanagementsystem.R
import com.skysoftsolutions.teammanagementsystem.databinding.ActivityEnrollmentsBinding
import com.skysoftsolutions.teammanagementsystem.enrollments.adapter.RegistrationAdapter
import com.skysoftsolutions.teammanagementsystem.enrollments.model.Registration
import com.skysoftsolutions.teammanagementsystem.enrollments.viewModel.RegistrationViewModel

class Enrollments_Activity : AppCompatActivity() {

    private val viewModel: RegistrationViewModel by viewModels()
    private lateinit var adapter: RegistrationAdapter
    private lateinit var binding: ActivityEnrollmentsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEnrollmentsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupRecyclerView()
        setupClickListeners()
        setupObservers()

        // Load data from Firebase
        viewModel.loadRegistrations()
    }


    private fun setupRecyclerView() {
        adapter = RegistrationAdapter();
        binding.rvRegistrations.layoutManager = LinearLayoutManager(this)
        binding.rvRegistrations.adapter = adapter
    }

    private fun setupClickListeners() {


        binding.fabAddEnrollment.setOnClickListener {
            // Handle add enrollment action
            Toast.makeText(this, "Add Enrollment clicked", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupObservers() {
        viewModel.registrations.observe(this) { registrations ->
            adapter.submitList(registrations)
            updateStats(registrations)
            // Update UI state based on current loading state and data
            updateUIState(viewModel.loading.value ?: false, registrations)
        }

        viewModel.loading.observe(this) { isLoading ->
            // Update UI state based on loading state and current data
            updateUIState(isLoading, viewModel.registrations.value ?: emptyList())
        }

        viewModel.error.observe(this) { errorMessage ->
            errorMessage?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
                // Update UI state when error occurs (stop loading)
                updateUIState(false, viewModel.registrations.value ?: emptyList())
            }
        }
    }

    private fun updateUIState(isLoading: Boolean, registrations: List<Registration>) {
        when {
            isLoading -> {
                // Show loading, hide content and empty state
                binding.progressBar.visibility = View.VISIBLE
                binding.emptyState.visibility = View.GONE
                binding.rvRegistrations.visibility = View.GONE
                // Optionally hide stats section while loading
            //    binding.statsSection.visibility = View.GONE
            }
            registrations.isEmpty() -> {
                // Show empty state, hide loading and content
                binding.progressBar.visibility = View.GONE
                binding.emptyState.visibility = View.VISIBLE
                binding.rvRegistrations.visibility = View.GONE
                // Optionally hide stats section when empty
           //     binding.statsSection.visibility = View.GONE
            }
            else -> {
                // Show content, hide loading and empty state
                binding.progressBar.visibility = View.GONE
                binding.emptyState.visibility = View.GONE
                binding.rvRegistrations.visibility = View.VISIBLE
                // Show stats section when we have data
            //    binding.statsSection.visibility = View.VISIBLE
            }
        }
    }

    private fun updateStats(registrations: List<Registration>) {
        // Update statistics based on the data
        val total = registrations.size
        val active = registrations.count {
            it.status.equals("active", true) ||
                    it.status.equals("in_progress", true) ||
                    it.status.equals("enrolled", true)
        }
        val completed = registrations.count {
            it.status.equals("complete", true) ||
                    it.status.equals("finished", true) ||
                    it.status.equals("passed", true)
        }
        val pending = registrations.count {
            it.status.equals("pending", true) ||
                    it.status.equals("waiting", true) ||
                    it.status.equals("applied", true)
        }

        // Update the UI with calculated stats
        binding.tvTotalCourses.text = total.toString()
        binding.tvActiveCourses.text = "$active Active"
        binding.tvCompletedCount.text = completed.toString()
        binding.tvPendingCount.text = pending.toString()

        // Update card backgrounds based on counts (optional visual enhancement)
        updateCardAppearance(completed, pending)
    }

    private fun updateCardAppearance(completed: Int, pending: Int) {
        // Optional: Change card appearance based on data
        val completedCard = findViewById<View>(R.id.completedCard) // Add this ID to your completed card
        val pendingCard = findViewById<View>(R.id.pendingCard) // Add this ID to your pending card

        // Example: Highlight cards with higher counts
        if (completed > 0) {
            completedCard?.setBackgroundResource(R.drawable.card_success_background)
        }

        if (pending > 0) {
            pendingCard?.setBackgroundResource(R.drawable.card_warning_background)
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh data when activity resumes
        if (viewModel.registrations.value.isNullOrEmpty()) {
            viewModel.loadRegistrations()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // Clear references if needed
    }
}