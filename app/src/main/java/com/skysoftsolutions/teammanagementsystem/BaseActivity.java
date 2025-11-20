package com.skysoftsolutions.teammanagementsystem;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {
    private BroadcastReceiver syncReceiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
      //  setContentView(R.layout.activity_main);

        setupSyncReceiver();

        // Access application components
      //  AppDatabaseHelper dbHelper = MyApplication.getInstance().getDatabaseHelper();
      //  AppSyncManager syncManager = MyApplication.getInstance().getSyncManager();
    }

    private void setupSyncReceiver() {
        syncReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                boolean success = intent.getBooleanExtra("success", false);
                String message = intent.getStringExtra("message");

                runOnUiThread(() -> {
                    if (success) {
                        Toast.makeText(BaseActivity.this, "Sync completed!", Toast.LENGTH_SHORT).show();
                        refreshUI();
                    } else {
                        Toast.makeText(BaseActivity.this, "Sync failed: " + message,
                                Toast.LENGTH_LONG).show();
                    }
                });
            }
        };

       // LocalBroadcastManager.getInstance(this).registerReceiver(syncReceiver, new IntentFilter("APP_SYNC_COMPLETED"));
    }

    private void refreshUI() {
        // Update your UI with fresh data
    }

    public void onManualSyncClick(View view) {
      //  MyApplication.getInstance().getSyncManager().triggerManualSync();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (syncReceiver != null) {
        //    LocalBroadcastManager.getInstance(this).unregisterReceiver(syncReceiver);
        }
    }
}