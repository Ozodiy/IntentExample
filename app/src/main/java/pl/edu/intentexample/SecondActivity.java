package pl.edu.intentexample;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Read the extra sent by MainActivity and show it.
        Intent intent = getIntent();
        String message = intent.getStringExtra("MESSAGE");
        TextView textMessage = findViewById(R.id.textMessage);
        textMessage.setText(message != null ? message : getString(R.string.no_message));

        // Return to MainActivity by closing this one (MainActivity is still on the back stack).
        Button buttonBack = findViewById(R.id.buttonBack);
        buttonBack.setOnClickListener(v -> finish());
    }
}
