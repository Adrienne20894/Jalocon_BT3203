package com.bobis.ycompassbt3203;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button computeButton;
    Button clearButton;
    EditText prelim, midterm, prefinal, finals;
    TextView average;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        computeButton = findViewById(R.id.computeButton);
        clearButton = findViewById(R.id.clearButton);

        prelim = findViewById(R.id.prelim);
        midterm = findViewById(R.id.midterm);
        prefinal = findViewById(R.id.prefinal);
        finals = findViewById(R.id.finals);

        average = findViewById(R.id.average);

        computeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (prelim.getText().toString().isEmpty() ||
                        midterm.getText().toString().isEmpty() ||
                        prefinal.getText().toString().isEmpty() ||
                        finals.getText().toString().isEmpty()) {

                    average.setText("Please enter all grades");
                    return;
                }

                double prelimGrade = Double.parseDouble(prelim.getText().toString());
                double midtermGrade = Double.parseDouble(midterm.getText().toString());
                double prefinalGrade = Double.parseDouble(prefinal.getText().toString());
                double finalGrade = Double.parseDouble(finals.getText().toString());

                // Weighted Average
                double finalAverage =
                        (prelimGrade * 0.20) +
                                (midtermGrade * 0.20) +
                                (prefinalGrade * 0.20) +
                                (finalGrade * 0.40);

                average.setText(String.format("%.2f", finalAverage));
            }
        });

        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                prelim.setText("");
                midterm.setText("");
                prefinal.setText("");
                finals.setText("");
                average.setText("");
            }
        });
    }
}