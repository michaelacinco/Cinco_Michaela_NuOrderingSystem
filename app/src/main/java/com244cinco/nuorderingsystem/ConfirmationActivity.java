package com244cinco.nuorderingsystem;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class ConfirmationActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        TextView fullNameText = findViewById(R.id.fullNameText);
        TextView summaryDetailsText = findViewById(R.id.summaryDetailsText);
        LinearLayout shareSummaryBox = findViewById(R.id.shareSummaryBox);
        Button homeButton = findViewById(R.id.homeButton);

        Intent incoming = getIntent();
        String fullName = safeExtra(incoming, RegistrationActivity.EXTRA_FULL_NAME);
        String address = safeExtra(incoming, RegistrationActivity.EXTRA_ADDRESS);
        String email = safeExtra(incoming, RegistrationActivity.EXTRA_EMAIL);
        String contactNo = safeExtra(incoming, RegistrationActivity.EXTRA_CONTACT_NO);

        fullNameText.setText(fullName);

        String detailsPreview = "Address: " + address
                + "\nEmail: " + email
                + "\nContact No.: " + contactNo;
        summaryDetailsText.setText(detailsPreview);

        String shareMessage = "NU Ordering System - Registration Complete\n"
                + "Full Name: " + fullName + "\n"
                + detailsPreview;

        shareSummaryBox.setOnClickListener(view -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Registration Summary");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            try {
                startActivity(Intent.createChooser(shareIntent, "Share summary"));
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "No app available to share summary.", Toast.LENGTH_SHORT).show();
            }
        });

        homeButton.setOnClickListener(view -> {
            Intent homeIntent = new Intent(ConfirmationActivity.this, HomeActivity.class);
            homeIntent.putExtra(RegistrationActivity.EXTRA_FULL_NAME, fullName);
            homeIntent.putExtra(RegistrationActivity.EXTRA_ADDRESS, address);
            homeIntent.putExtra(RegistrationActivity.EXTRA_EMAIL, email);
            homeIntent.putExtra(RegistrationActivity.EXTRA_CONTACT_NO, contactNo);
            homeIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(homeIntent);
            finish();
        });
    }

    private String safeExtra(Intent intent, String key) {
        String value = intent.getStringExtra(key);
        return value != null ? value : "";
    }
}
