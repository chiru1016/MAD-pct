package com.example.intetent;

import android.os.Bundle;
import android.widget.*;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText name, email, password;
    RadioGroup genderGroup;
    CheckBox check;
    Switch switch1;
    Spinner spinner;
    SeekBar seekBar;
    TextView seekText;
    RatingBar ratingBar;
    ToggleButton toggleBtn;
    ProgressBar progressBar;
    Button submit, reset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize
        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        genderGroup = findViewById(R.id.genderGroup);
        check = findViewById(R.id.check);
        switch1 = findViewById(R.id.switch1);
        spinner = findViewById(R.id.spinner);
        seekBar = findViewById(R.id.seekBar);
        seekText = findViewById(R.id.seekText);
        ratingBar = findViewById(R.id.ratingBar);
        toggleBtn = findViewById(R.id.toggleBtn);
        progressBar = findViewById(R.id.progressBar);
        submit = findViewById(R.id.b1);
        reset = findViewById(R.id.reset);

        // Spinner data
        String[] data = {"Select", "MCA", "BCA", "BTech"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, data);
        spinner.setAdapter(adapter);

        // SeekBar
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                seekText.setText("Progress: " + progress);
                progressBar.setProgress(progress);
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Submit
        submit.setOnClickListener(v -> {
            String msg = "Name: " + name.getText().toString() +
                    "\nEmail: " + email.getText().toString() +
                    "\nRating: " + ratingBar.getRating() +
                    "\nSwitch: " + switch1.isChecked();

            Toast.makeText(MainActivity.this, msg, Toast.LENGTH_LONG).show();
        });

        // Reset
        reset.setOnClickListener(v -> {
            name.setText("");
            email.setText("");
            password.setText("");
            genderGroup.clearCheck();
            check.setChecked(false);
            switch1.setChecked(false);
            seekBar.setProgress(0);
            ratingBar.setRating(0);
            toggleBtn.setChecked(false);
            progressBar.setProgress(0);

            Toast.makeText(MainActivity.this, "Reset Done", Toast.LENGTH_SHORT).show();
        });
    }
}