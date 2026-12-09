package com244cinco.nuorderingsystem;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class ProfileActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        TextView fullNameText = findViewById(R.id.fullNameText);
        TextView addressText = findViewById(R.id.addressText);
        TextView emailText = findViewById(R.id.emailText);
        TextView contactNoText = findViewById(R.id.contactNoText);
        Button confirmButton = findViewById(R.id.confirmButton);

        Intent incoming = getIntent();
        String fullName = safeExtra(incoming, RegistrationActivity.EXTRA_FULL_NAME);
        String address = safeExtra(incoming, RegistrationActivity.EXTRA_ADDRESS);
        String email = safeExtra(incoming, RegistrationActivity.EXTRA_EMAIL);
        String contactNo = safeExtra(incoming, RegistrationActivity.EXTRA_CONTACT_NO);
        String password = safeExtra(incoming, RegistrationActivity.EXTRA_PASSWORD);

        fullNameText.setText(fullName);
        addressText.setText(address);
        emailText.setText(email);
        contactNoText.setText(contactNo);

        confirmButton.setOnClickListener(view -> {
            AccountStorage.saveAccount(this, fullName, address, email, contactNo, password);

            Intent intent = new Intent(ProfileActivity.this, ConfirmationActivity.class);
            intent.putExtra(RegistrationActivity.EXTRA_FULL_NAME, fullName);
            intent.putExtra(RegistrationActivity.EXTRA_ADDRESS, address);
            intent.putExtra(RegistrationActivity.EXTRA_EMAIL, email);
            intent.putExtra(RegistrationActivity.EXTRA_CONTACT_NO, contactNo);
            startActivity(intent);
        });
    }

    private String safeExtra(Intent intent, String key) {
        String value = intent.getStringExtra(key);
        return value != null ? value : "";
    }
}
