package com.example.mortgagealculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextPrincipal, editTextInterestRate;
    private TextView textViewPayment5Years, textViewPayment7Years, textViewPayment10Years;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextPrincipal = findViewById(R.id.editTextPrincipal);
        editTextInterestRate = findViewById(R.id.editTextInterestRate);
        textViewPayment5Years = findViewById(R.id.textViewPayment5Years);
        textViewPayment7Years = findViewById(R.id.textViewPayment7Years);
        textViewPayment10Years = findViewById(R.id.textViewPayment10Years);

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculatePayments();
            }

            @Override
            public void afterTextChanged(Editable s) { }
        };

        editTextPrincipal.addTextChangedListener(textWatcher);
        editTextInterestRate.addTextChangedListener(textWatcher);
    }

    private void calculatePayments() {
        String principalStr = editTextPrincipal.getText().toString();
        String interestRateStr = editTextInterestRate.getText().toString();

        if (!principalStr.isEmpty() && !interestRateStr.isEmpty()) {
            double principal = Double.parseDouble(principalStr);
            double annualInterestRate = Double.parseDouble(interestRateStr) / 100;
            double monthlyInterestRate = annualInterestRate / 12;

            int[] years = {5, 7, 10};
            TextView[] paymentViews = {textViewPayment5Years, textViewPayment7Years, textViewPayment10Years};

            for (int i = 0; i < years.length; i++) {
                int months = years[i] * 12;
                double monthlyPayment = (principal * monthlyInterestRate) / (1 - Math.pow(1 + monthlyInterestRate, -months));
                paymentViews[i].setText(String.format("%.2f", monthlyPayment));
            }
        }
    }
}
