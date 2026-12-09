package com244cinco.nuorderingsystem;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class HomeActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        TextView welcomeText = findViewById(R.id.welcomeText);
        TextView emailText = findViewById(R.id.emailText);
        TextView addressText = findViewById(R.id.addressText);
        TextView contactNoText = findViewById(R.id.contactNoText);
        Button logoutButton = findViewById(R.id.logoutButton);

        Intent incoming = getIntent();
        String fullName = safeExtra(incoming, RegistrationActivity.EXTRA_FULL_NAME);
        String email = safeExtra(incoming, RegistrationActivity.EXTRA_EMAIL);
        String address = safeExtra(incoming, RegistrationActivity.EXTRA_ADDRESS);
        String contactNo = safeExtra(incoming, RegistrationActivity.EXTRA_CONTACT_NO);

        welcomeText.setText("Welcome, " + fullName + "!");
        emailText.setText("Email: " + email);
        addressText.setText("Address: " + address);
        contactNoText.setText("Contact No.: " + contactNo);

        logoutButton.setOnClickListener(view -> {
            Intent loginIntent = new Intent(HomeActivity.this, MainActivity.class);
            loginIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(loginIntent);
            finish();
        });
    }

    private String safeExtra(Intent intent, String key) {
        String value = intent.getStringExtra(key);
        return value != null ? value : "";
    }
}
