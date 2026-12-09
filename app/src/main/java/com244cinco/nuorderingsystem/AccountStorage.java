package com244cinco.nuorderingsystem;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class AccountStorage {
    private static final String PREFS_NAME = "nu_ordering_accounts";
    private static final String KEY_ACCOUNTS = "accounts_json";

    private AccountStorage() {
    }

    public static final class Account {
        public final String fullName;
        public final String address;
        public final String email;
        public final String contactNo;
        public final String password;

        public Account(String fullName, String address, String email, String contactNo, String password) {
            this.fullName = fullName;
            this.address = address;
            this.email = email;
            this.contactNo = contactNo;
            this.password = password;
        }
    }

    public static void saveAccount(Context context, String fullName, String address, String email, String contactNo, String password) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        JSONArray accounts = readAccountsArray(prefs);
        JSONArray updated = new JSONArray();

        for (int i = 0; i < accounts.length(); i++) {
            JSONObject existing = accounts.optJSONObject(i);
            if (existing != null && !existing.optString("email", "").equalsIgnoreCase(email)) {
                updated.put(existing);
            }
        }

        JSONObject newAccount = new JSONObject();
        try {
            newAccount.put("fullName", fullName);
            newAccount.put("address", address);
            newAccount.put("email", email);
            newAccount.put("contactNo", contactNo);
            newAccount.put("password", password);
            updated.put(newAccount);
        } catch (JSONException ignored) {
            return;
        }

        prefs.edit().putString(KEY_ACCOUNTS, updated.toString()).apply();
    }

    public static Account authenticate(Context context, String identifier, String password) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        JSONArray accounts = readAccountsArray(prefs);
        String trimmedIdentifier = identifier.trim();

        for (int i = accounts.length() - 1; i >= 0; i--) {
            JSONObject item = accounts.optJSONObject(i);
            if (item == null) {
                continue;
            }
            String fullName = item.optString("fullName", "");
            String email = item.optString("email", "");
            String savedPassword = item.optString("password", "");

            boolean matchesIdentifier = email.equalsIgnoreCase(trimmedIdentifier)
                    || fullName.equalsIgnoreCase(trimmedIdentifier);
            if (matchesIdentifier && savedPassword.equals(password)) {
                return new Account(
                        fullName,
                        item.optString("address", ""),
                        email,
                        item.optString("contactNo", ""),
                        savedPassword
                );
            }
        }
        return null;
    }

    public static boolean hasAccounts(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return readAccountsArray(prefs).length() > 0;
    }

    private static JSONArray readAccountsArray(SharedPreferences prefs) {
        String raw = prefs.getString(KEY_ACCOUNTS, "[]");
        try {
            return new JSONArray(raw);
        } catch (JSONException e) {
            return new JSONArray();
        }
    }
}
