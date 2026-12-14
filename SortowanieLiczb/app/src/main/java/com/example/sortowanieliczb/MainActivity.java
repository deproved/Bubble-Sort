package com.example.sortowanieliczb;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final int[] numbers = new int[10];

    private EditText txtLiczby;
    private TextView txtWynik;
    private TextView txtBlad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtLiczby = findViewById(R.id.txtLiczby);
        txtWynik = findViewById(R.id.txtWynik);
        txtBlad = findViewById(R.id.txtBlad);
        Button btnSortuj = findViewById(R.id.btnSortuj);
        Button btnWyczysc = findViewById(R.id.btnWyczysc);

        btnSortuj.setOnClickListener(v -> sortNumbers());
        btnWyczysc.setOnClickListener(v -> clearFields());
    }

    private void sortNumbers() {
        txtBlad.setText("");
        txtWynik.setText("Wynik sortowania:");

        String input = txtLiczby.getText().toString().replaceAll("[,\\s]+", " ").trim();

        if (input.isEmpty()) {
            txtBlad.setText("Pole nie może być puste.");
            return;
        }

        String[] parts = input.split(" ");

        if (parts.length != numbers.length) {
            txtBlad.setText("Podaj dokładnie 10 liczb. Podano: " + parts.length + ".");
            return;
        }

        for (int i = 0; i < parts.length; i++) {
            try {
                numbers[i] = Integer.parseInt(parts[i]);
            } catch (NumberFormatException e) {
                txtBlad.setText("Niepoprawna liczba całkowita: " + parts[i]);
                return;
            }
        }

        bubbleSort();
        displayResult();
    }

    private void bubbleSort() {
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = 0; j < numbers.length - 1 - i; j++) {
                if (numbers[j] < numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }
    }

    private void displayResult() {
        StringBuilder result = new StringBuilder("Wynik sortowania:\n");
        for (int i = 0; i < numbers.length; i++) {
            if (i > 0) {
                result.append(", ");
            }
            result.append(numbers[i]);
        }
        txtWynik.setText(result.toString());
    }

    private void clearFields() {
        txtLiczby.setText("");
        txtWynik.setText("Wynik sortowania:");
        txtBlad.setText("");
    }
}
