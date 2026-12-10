package com.example.utilityhub.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.utilityhub.R;
import com.example.utilityhub.databinding.ActivityCurrencyBinding;
import java.text.NumberFormat;
import java.util.Locale;

public final class CurrencyActivity extends AppCompatActivity {
    private ActivityCurrencyBinding binding;
    private final String[] currencies = {"USD to EUR (0.92)", "EUR to USD (1.09)", "USD to UAH (41.50)"};
    private final double[] rates = {0.92, 1.09, 41.50};

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCurrencyBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, currencies);
        binding.spinnerCurrency.setAdapter(adapter);
        binding.buttonConvert.setOnClickListener(view -> performConversion());
    }

    private void performConversion() {
        String input = binding.editAmount.getText().toString().trim().replace(',', '.');
        if (input.isEmpty()) {
            Toast.makeText(this, R.string.enter_amount, Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double amount = Double.parseDouble(input);
            int selectedIndex = binding.spinnerCurrency.getSelectedItemPosition();
            double result = amount * rates[selectedIndex];
            NumberFormat format = NumberFormat.getNumberInstance(Locale.getDefault());
            format.setMinimumFractionDigits(2);
            format.setMaximumFractionDigits(2);
            binding.textResult.setText(getString(R.string.result_prefix) + " " + format.format(result));
        } catch (NumberFormatException exception) {
            Toast.makeText(this, R.string.invalid_number, Toast.LENGTH_SHORT).show();
        }
    }
}
