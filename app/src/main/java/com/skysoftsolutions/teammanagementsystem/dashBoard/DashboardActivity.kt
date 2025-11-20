package com.skysoftsolutions.teammanagementsystem.dashBoard

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.app.AlertDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import com.skysoftsolutions.teammanagementsystem.R
import com.skysoftsolutions.teammanagementsystem.dashBoard.adapter.CustomAdapterForDash
import com.skysoftsolutions.teammanagementsystem.dashBoard.entity.DashBoardModule
import com.skysoftsolutions.teammanagementsystem.dashBoard.entity.DashBoardViewModel
import com.skysoftsolutions.teammanagementsystem.dashBoard.entity.ModuleForUse
import com.skysoftsolutions.teammanagementsystem.database.DataAccessObj
import com.skysoftsolutions.teammanagementsystem.database.DataBaseCreator
import com.skysoftsolutions.teammanagementsystem.databinding.ActivityDashboardBinding
import com.skysoftsolutions.teammanagementsystem.enrollments.Enrollments_Activity
import com.skysoftsolutions.teammanagementsystem.eventManager.EventManageMentActivity
import com.skysoftsolutions.teammanagementsystem.kidsWork.KidsWordsActivity
import com.skysoftsolutions.teammanagementsystem.kidswords.CategoriesActivity
import com.skysoftsolutions.teammanagementsystem.teamModule.TeamMyActivity
import com.skysoftsolutions.teammanagementsystem.utility.PermissionManager
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private lateinit var dataAccessObj: DataAccessObj
    private val viewModel: DashBoardViewModel = DashBoardViewModel()

    // ---- Activity Result Launchers ----

    // Notification permission (Android 13+)
    private val notificationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            Toast.makeText(this, "Notification permission granted", Toast.LENGTH_SHORT).show()
        } else {
            showPermissionRationale(
                "Notification Permission Required",
                "This app needs notification permission to send you important updates and alerts.",
                PermissionManager.NOTIFICATION_PERMISSION_REQUEST
            )
        }
    }

    // Location permissions
    private val locationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.all { it.value }
        if (allGranted) {
            Toast.makeText(this, "Location permission granted", Toast.LENGTH_SHORT).show()
        } else {
            showPermissionRationale(
                "Location Permission Required",
                "This app needs location permission to provide location-based services and team management features.",
                PermissionManager.LOCATION_PERMISSION_REQUEST
            )
        }
    }

    // Storage permissions
    private val storagePermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.all { it.value }
        if (allGranted) {
            Toast.makeText(this, "Storage permission granted", Toast.LENGTH_SHORT).show()
        } else {
            showPermissionRationale(
                "Storage Permission Required",
                "This app needs storage permission to save and access files, documents, and team resources.",
                PermissionManager.STORAGE_PERMISSION_REQUEST
            )
        }
    }

    // All runtime permissions at once (startup)
    private val allPermissionsLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val denied = permissions.filterValues { !it }.keys

        if (denied.isEmpty()) {
            Toast.makeText(this, "All permissions granted ✅", Toast.LENGTH_SHORT).show()
        } else {
        /*    Toast.makeText(
                this,
                "Some permissions were denied. Certain features may not work properly.",
                Toast.LENGTH_LONG
            ).show()*/
        }
    }

    // ---- Lifecycle ----

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        DateAndTimeWork()
        setupViewModel()

        // Request all important runtime permissions on first screen
        requestAllPermissions()

        // Observe modules
        viewModel.userList.observe(this@DashboardActivity, Observer { userList ->
            setAdapterData(userList)
        })

        // Dummy data for dashboard modules
        val newUser1 = ModuleForUse(1, "Enrollments", R.drawable.enroll)
        viewModel.addModule(newUser1)

        val newUser = ModuleForUse(2, "Teams", R.drawable.partners)
        viewModel.addModule(newUser)

        val newUser2 = ModuleForUse(3, "Events", R.drawable.event)
        viewModel.addModule(newUser2)

        val newUser3 = ModuleForUse(4, "Learning ", R.drawable.goalsetting)
        viewModel.addModule(newUser3)
    }

    // ---- Setup & UI ----

    private fun setupViewModel() {
        dataAccessObj = DataBaseCreator.getInstance(this).dataAccessObj
        // Initialize ViewModels if needed
    }

    private fun DateAndTimeWork() {
        binding.TimeCurrent.format12Hour = "hh:mm aa"
        val currentDate = System.currentTimeMillis()
        val sdf = SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault())
        val formattedDate = sdf.format(Date(currentDate))
        binding.monthCurrent.text = formattedDate
    }

    private fun setAdapterData(dashboardModule: DashBoardModule) {
        val adapter = CustomAdapterForDash(
            this@DashboardActivity,
            dashboardModule
        ) { module, view ->
            onDashItemClicked(module, view)
        }

        binding.gridLayout.adapter = adapter
    }

    private fun onDashItemClicked(module: ModuleForUse, view: View) {
        when (module.id) {
            1 -> { // Enrollments
                if (PermissionManager.hasStoragePermission(this)) {
                    startActivity(Intent(this, Enrollments_Activity::class.java))
                } else {
                    requestStoragePermission()
                }
            }
            2 -> { // Teams
                if (PermissionManager.hasLocationPermission(this)) {
                    startActivity(Intent(this, TeamMyActivity::class.java))
                } else {
                    requestLocationPermission()
                }
            }
            3 -> { // Training Schedule
                val intent = Intent(this, EventManageMentActivity::class.java)
                startActivity(intent)
            }
            4 -> { // Learning & Productivity
                val hasNotif = PermissionManager.hasNotificationPermission(this)
                val hasStorage = PermissionManager.hasStoragePermission(this)

                if (hasNotif && hasStorage) {
                    val intent = Intent(this, KidsWordsActivity::class.java)
                    startActivity(intent)
                } else {
                    if (!hasNotif) requestNotificationPermission()
                    if (!hasStorage) requestStoragePermission()
                }
            }
            else -> {
                // Default / future modules
            }
        }
    }

    // ---- Permissions: Combined Request ----

    private fun requestAllPermissions() {
        val permissionsToRequest = PermissionManager.buildAllRuntimePermissionsToRequest(this)

        if (permissionsToRequest.isEmpty()) return

        allPermissionsLauncher.launch(permissionsToRequest)
    }

    // ---- Individual Permission Requests ----

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val permission = android.Manifest.permission.POST_NOTIFICATIONS

            if (shouldShowRequestPermissionRationale(permission)) {
                showPermissionRationale(
                    "Notification Permission",
                    "This app needs notification permission to keep you updated with team activities and schedules.",
                    PermissionManager.NOTIFICATION_PERMISSION_REQUEST
                )
            } else {
                notificationPermissionLauncher.launch(permission)
            }
        }
    }

    private fun requestLocationPermission() {
        val locationPermissions = PermissionManager.LOCATION_PERMISSIONS

        if (locationPermissions.any { shouldShowRequestPermissionRationale(it) }) {
            showPermissionRationale(
                "Location Permission",
                "Location access is needed for team location tracking and nearby team member features.",
                PermissionManager.LOCATION_PERMISSION_REQUEST
            )
        } else {
            locationPermissionLauncher.launch(locationPermissions)
        }
    }

    private fun requestStoragePermission() {
        val storagePermissions = PermissionManager.STORAGE_PERMISSIONS

        if (storagePermissions.any { shouldShowRequestPermissionRationale(it) }) {
            showPermissionRationale(
                "Storage Permission",
                "Storage access is required to save team documents, images, and other important files.",
                PermissionManager.STORAGE_PERMISSION_REQUEST
            )
        } else {
            storagePermissionLauncher.launch(storagePermissions)
        }
    }

    private fun requestNearbySharePermission() {
        val nearbyPermissions = mutableListOf<String>().apply {
            addAll(PermissionManager.LOCATION_PERMISSIONS)
            add(android.Manifest.permission.BLUETOOTH)
            add(android.Manifest.permission.BLUETOOTH_ADMIN)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                add(android.Manifest.permission.BLUETOOTH_ADVERTISE)
                add(android.Manifest.permission.BLUETOOTH_CONNECT)
                add(android.Manifest.permission.BLUETOOTH_SCAN)
            }
        }.toTypedArray()

        if (nearbyPermissions.any { shouldShowRequestPermissionRationale(it) }) {
            showPermissionRationale(
                "Nearby Share Permissions",
                "These permissions are needed for sharing files and resources with nearby team members.",
                PermissionManager.NEARBY_SHARE_PERMISSION_REQUEST
            )
        } else {
            ActivityCompat.requestPermissions(
                this,
                nearbyPermissions,
                PermissionManager.NEARBY_SHARE_PERMISSION_REQUEST
            )
        }
    }

    // ---- Permission Rationale Dialog ----

    private fun showPermissionRationale(title: String, message: String, requestCode: Int) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("Grant Permission") { _, _ ->
                when (requestCode) {
                    PermissionManager.NOTIFICATION_PERMISSION_REQUEST -> requestNotificationPermission()
                    PermissionManager.LOCATION_PERMISSION_REQUEST -> requestLocationPermission()
                    PermissionManager.STORAGE_PERMISSION_REQUEST -> requestStoragePermission()
                    PermissionManager.ALARM_PERMISSION_REQUEST ->
                        PermissionManager.requestAlarmPermissionIfNeeded(this)
                    PermissionManager.NEARBY_SHARE_PERMISSION_REQUEST -> requestNearbySharePermission()
                }
            }
            .setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
                Toast.makeText(
                    this,
                    "Permission denied. Some features may not work properly.",
                    Toast.LENGTH_LONG
                ).show()
            }
            .show()
    }

    // ---- App Settings ----

    private fun openAppSettings() {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.fromParts("package", packageName, null)
        }
        startActivity(intent)
    }

    // ---- Legacy onRequestPermissionsResult (for Nearby etc.) ----

    @Deprecated("Deprecated in Java")
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        when (requestCode) {
            PermissionManager.NOTIFICATION_PERMISSION_REQUEST -> {
                if (grantResults.isNotEmpty() &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED
                ) {
                    Toast.makeText(this, "Notification permission granted", Toast.LENGTH_SHORT).show()
                }
            }

            PermissionManager.LOCATION_PERMISSION_REQUEST -> {
                if (grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
                    Toast.makeText(this, "Location permission granted", Toast.LENGTH_SHORT).show()
                }
            }

            PermissionManager.STORAGE_PERMISSION_REQUEST -> {
                if (grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
                    Toast.makeText(this, "Storage permission granted", Toast.LENGTH_SHORT).show()
                }
            }

            PermissionManager.NEARBY_SHARE_PERMISSION_REQUEST -> {
                if (grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
                    Toast.makeText(this, "Nearby share permissions granted", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    // ---- Animations ----

    private fun waveGlowAnimation(borderView: View) {
        val rotate = ObjectAnimator.ofFloat(borderView, "rotation", 0f, -360f)
        val alpha = ObjectAnimator.ofFloat(borderView, "alpha", 0f, 1f, 0.3f, 0f)
        val scaleX = ObjectAnimator.ofFloat(borderView, "scaleX", 1f, 1.05f, 1f)
        val scaleY = ObjectAnimator.ofFloat(borderView, "scaleY", 1f, 1.05f, 1f)

        AnimatorSet().apply {
            playTogether(rotate, alpha, scaleX, scaleY)
            duration = 1000L
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}
