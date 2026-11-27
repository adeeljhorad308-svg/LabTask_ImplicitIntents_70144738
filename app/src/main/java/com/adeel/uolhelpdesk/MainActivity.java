package com.adeel.uolhelpdesk;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Scenario 1 - Home screen activity for UOL Help Desk.
 * Handles implicit intents for browser, phone dialer, and maps,
 * as well as an explicit intent to launch RequestActivity.
 */
public class MainActivity extends AppCompatActivity {

    // Public key constant used to pass student name to RequestActivity
    public static final String EXTRA_NAME = "com.adeel.uolhelpdesk.EXTRA_NAME";

    // UI elements
    private EditText etName;
    private Button btnWebsite, btnCall, btnMap, btnRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind layout views to Java variables
        etName     = findViewById(R.id.etName);
        btnWebsite = findViewById(R.id.btnWebsite);
        btnCall    = findViewById(R.id.btnCall);
        btnMap     = findViewById(R.id.btnMap);
        btnRequest = findViewById(R.id.btnRequest);

        // Step 2: Open university website in browser using implicit intent
        btnWebsite.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.uol.edu.pk"));
            openIntent(this, intent);
        });

        // Step 3: Open dialer with help desk number using implicit ACTION_DIAL intent (no call placed directly)
        btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:04212345678"));
            openIntent(this, intent);
        });

        // Step 4: Open map application with university location using implicit intent
        btnMap.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=University+of+Lahore"));
            openIntent(this, intent);
        });

        // Step 6: Validate student name and open RequestActivity using explicit intent
        btnRequest.setOnClickListener(v -> {
            // Trim input name
            String name = etName.getText().toString().trim();

            // Validate if name field is empty
            if (name.isEmpty()) {
                etName.setError("Please enter your name");
                etName.requestFocus();
                return;
            }

            // Create explicit intent, attach name extra, and start RequestActivity
            Intent intent = new Intent(MainActivity.this, RequestActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            startActivity(intent);
        });
    }

    /**
     * Step 5: Helper method to execute intents safely using try-catch.
     * Displays a Toast if no app is found to handle the intent action.
     *
     * @param context Context from which to start the activity
     * @param intent  Intent to be launched
     */
    public static void openIntent(Context context, Intent intent) {
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(context, "No app found for this action", Toast.LENGTH_SHORT).show();
        }
    }
}
