package com.adeel.uolhelpdesk;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Scenario 2 - Second screen activity (opened with explicit intent from MainActivity).
 * Displays a greeting message and provides form fields to dial custom numbers or open web links.
 */
public class RequestActivity extends AppCompatActivity {

    // UI elements
    private TextView tvGreeting;
    private EditText etPhone, etLink;
    private Button btnCallNumber, btnOpenLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request);

        // Bind layout views to Java variables
        tvGreeting    = findViewById(R.id.tvGreeting);
        etPhone       = findViewById(R.id.etPhone);
        etLink        = findViewById(R.id.etLink);
        btnCallNumber = findViewById(R.id.btnCallNumber);
        btnOpenLink   = findViewById(R.id.btnOpenLink);

        // Step 1: Read student name from intent extra; default to "Student" if null or blank
        String name = getIntent().getStringExtra(MainActivity.EXTRA_NAME);
        if (name == null || name.trim().isEmpty()) {
            name = "Student";
        }

        // Step 2: Show greeting with name in tvGreeting TextView
        tvGreeting.setText(getString(R.string.greeting, name));

        // Step 3: Validate phone number format and open dialer
        btnCallNumber.setOnClickListener(v -> {
            String number = etPhone.getText().toString().trim();

            // Check if phone number is exactly 11 digits starting with 03
            if (!number.matches("^03[0-9]{9}$")) {
                etPhone.setError("Enter 11 digits starting with 03");
                etPhone.requestFocus();
                return;
            }

            // Create implicit ACTION_DIAL intent and launch via openIntent helper
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + number));
            MainActivity.openIntent(this, intent);
        });

        // Step 4: Validate web link and open in browser
        btnOpenLink.setOnClickListener(v -> {
            String link = etLink.getText().toString().trim();

            // Check if web link input is empty
            if (link.isEmpty()) {
                etLink.setError("Please enter a web link");
                etLink.requestFocus();
                return;
            }

            // Prepend https:// if web scheme is missing
            String lower = link.toLowerCase();
            if (!lower.startsWith("http://") && !lower.startsWith("https://")) {
                link = "https://" + link;
            }

            // Create implicit ACTION_VIEW intent and launch via openIntent helper
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(link));
            MainActivity.openIntent(this, intent);
        });
    }
}
