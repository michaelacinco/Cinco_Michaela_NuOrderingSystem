package com244cinco.nuorderingsystem;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;

public class RegistrationActivity extends Activity {
    public static final String EXTRA_FULL_NAME = "extra_full_name";
    public static final String EXTRA_ADDRESS = "extra_address";
    public static final String EXTRA_EMAIL = "extra_email";
    public static final String EXTRA_CONTACT_NO = "extra_contact_no";
    public static final String EXTRA_PASSWORD = "extra_password";

    private EditText fullNameInput;
    private EditText addressInput;
    private EditText emailInput;
    private EditText contactNoInput;
    private EditText passwordInput;
    private EditText confirmPasswordInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        fullNameInput = findViewById(R.id.fullNameInput);
        addressInput = findViewById(R.id.addressInput);
        emailInput = findViewById(R.id.emailInput);
        contactNoInput = findViewById(R.id.contactNoInput);
        passwordInput = findViewById(R.id.passwordInput);
        confirmPasswordInput = findViewById(R.id.confirmPasswordInput);
        Button registerButton = findViewById(R.id.registerButton);

        registerButton.setOnClickListener(view -> submitRegistration());
    }

    private void submitRegistration() {
        String fullName = fullNameInput.getText().toString().trim();
        String address = addressInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        String contactNo = contactNoInput.getText().toString().trim();
        String password = passwordInput.getText().toString();
        String confirmPassword = confirmPasswordInput.getText().toString();

        if (fullName.isEmpty()) {
            fullNameInput.setError("Please enter your full name");
            fullNameInput.requestFocus();
            return;
        }

        if (address.isEmpty()) {
            addressInput.setError("Please enter your address");
            addressInput.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            emailInput.setError("Please enter your email");
            emailInput.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.setError("Please enter a valid email address");
            emailInput.requestFocus();
            return;
        }

        if (contactNo.isEmpty()) {
            contactNoInput.setError("Please enter your contact number");
            contactNoInput.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            passwordInput.setError("Please enter a password");
            passwordInput.requestFocus();
            return;
        }

        if (confirmPassword.isEmpty()) {
            confirmPasswordInput.setError("Please confirm your password");
            confirmPasswordInput.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            confirmPasswordInput.setError("Passwords do not match");
            confirmPasswordInput.requestFocus();
            return;
        }

        Intent intent = new Intent(RegistrationActivity.this, ProfileActivity.class);
        intent.putExtra(EXTRA_FULL_NAME, fullName);
        intent.putExtra(EXTRA_ADDRESS, address);
        intent.putExtra(EXTRA_EMAIL, email);
        intent.putExtra(EXTRA_CONTACT_NO, contactNo);
        intent.putExtra(EXTRA_PASSWORD, password);
        startActivity(intent);
    }
}
