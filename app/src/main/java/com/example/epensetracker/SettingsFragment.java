package com.example.epensetracker;

import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;

public class SettingsFragment extends Fragment {

    private static final String CHANNEL_ID = "expense_tracker_channel";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_settings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Switch switchNotifications = view.findViewById(R.id.switchNotifications);
        CheckBox cbShowCents = view.findViewById(R.id.cbShowCents);
        Spinner spinnerCurrency = view.findViewById(R.id.spinnerCurrency);
        SeekBar seekBarLimit = view.findViewById(R.id.seekBarLimit);
        TextView tvLimitValue = view.findViewById(R.id.tvLimitValue);
        RatingBar ratingBar = view.findViewById(R.id.ratingBar);
        ToggleButton toggleButton = view.findViewById(R.id.toggleButton);
        Button btnTestToast = view.findViewById(R.id.btnTestToast);
        Button btnTestDialog = view.findViewById(R.id.btnTestDialog);
        Button btnTestNotification = view.findViewById(R.id.btnTestNotification);


        String[] currencies = {"INR (₹)", "USD ($)", "EUR (€)", "GBP (£)"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, currencies);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCurrency.setAdapter(adapter);


        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String status = isChecked ? "enabled" : "disabled";
            Toast.makeText(getContext(), "Notifications " + status, Toast.LENGTH_SHORT).show();
        });


        cbShowCents.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Toast.makeText(getContext(), "Show Cents: " + isChecked, Toast.LENGTH_SHORT).show();
        });


        seekBarLimit.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvLimitValue.setText("₹" + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });


        ratingBar.setOnRatingBarChangeListener((ratingBar1, rating, fromUser) -> {
            Toast.makeText(getContext(), "You rated: " + rating + " stars", Toast.LENGTH_SHORT).show();
        });


        toggleButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Toast.makeText(getContext(), "Sound " + (isChecked ? "ON" : "OFF"), Toast.LENGTH_SHORT).show();
        });


        btnTestToast.setOnClickListener(v -> Toast.makeText(getContext(), "This is a Toast message!", Toast.LENGTH_SHORT).show());

        btnTestDialog.setOnClickListener(v -> showDialog());

        btnTestNotification.setOnClickListener(v -> showNotification());
        
        createNotificationChannel();
    }

    private void showDialog() {
        new AlertDialog.Builder(getContext())
                .setTitle("Test Dialog")
                .setMessage("This is a sample dialog box.")
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showNotification() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(requireContext(), CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Expense Tracker")
                .setContentText("This is a test notification.")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        NotificationManager manager = (NotificationManager) requireContext().getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager != null) {
            manager.notify(1, builder.build());
        }
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "ExpenseTrackerChannel";
            String description = "Channel for Expense Tracker notifications";
            int importance = NotificationManager.IMPORTANCE_DEFAULT;
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);
            
            NotificationManager notificationManager = requireContext().getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(channel);
            }
        }
    }
}
