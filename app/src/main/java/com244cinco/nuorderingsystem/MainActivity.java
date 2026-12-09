package com244cinco.nuorderingsystem;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private EditText usernameInput;
    private EditText passwordInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        usernameInput = findViewById(R.id.usernameInput);
        passwordInput = findViewById(R.id.passwordInput);
        Button loginButton = findViewById(R.id.loginButton);
        TextView registerLink = findViewById(R.id.registerLink);

        loginButton.setOnClickListener(view -> validateLogin());
        registerLink.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, RegistrationActivity.class);
            startActivity(intent);
        });
    }

    private void validateLogin() {
        String username = usernameInput.getText().toString().trim();
        String password = passwordInput.getText().toString();

        if (username.isEmpty()) {
            usernameInput.setError("Enter your email or full name");
            usernameInput.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            passwordInput.setError("Enter your password");
            passwordInput.requestFocus();
            return;
        }

        if (!AccountStorage.hasAccounts(this)) {
            Toast.makeText(this, "No registered account yet. Please register first.", Toast.LENGTH_SHORT).show();
            return;
        }

        AccountStorage.Account account = AccountStorage.authenticate(this, username, password);
        if (account == null) {
            passwordInput.setError("Incorrect email/name or password");
            passwordInput.requestFocus();
            Toast.makeText(this, "Invalid credentials. Please try again.", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent homeIntent = new Intent(MainActivity.this, HomeActivity.class);
        homeIntent.putExtra(RegistrationActivity.EXTRA_FULL_NAME, account.fullName);
        homeIntent.putExtra(RegistrationActivity.EXTRA_ADDRESS, account.address);
        homeIntent.putExtra(RegistrationActivity.EXTRA_EMAIL, account.email);
        homeIntent.putExtra(RegistrationActivity.EXTRA_CONTACT_NO, account.contactNo);
        startActivity(homeIntent);
        finish();
    }
}