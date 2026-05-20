package com.example.finalexer3castaasaries_62;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class AddEventActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event);

        EditText etEventTitle = findViewById(R.id.etEventTitle);
        Button btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String title = etEventTitle.getText().toString().trim();
            if (!title.isEmpty()) {
                DataStore.eventList.add(new Event(title));
                finish(); // Close activity and return to MainActivity
            }
        });
    }
}