package com.example.zakatassigement;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.textfield.TextInputLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    private EditText etWeight, etPrice;
    private MaterialButtonToggleGroup toggleGroup;
    private Button btnCalculate;
    private TextInputLayout tilWeight, tilPrice;
    private TextView tvTotalValue, tvZakatPayable, tvWeightAfter, tvZakat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        etWeight = findViewById(R.id.etWeight);
        etPrice = findViewById(R.id.etPrice);
        toggleGroup = findViewById(R.id.toggleGroup);
        btnCalculate = findViewById(R.id.btnCalculate);
        
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvZakatPayable = findViewById(R.id.tvZakatPayable);
        tvWeightAfter = findViewById(R.id.tvWeightAfter);
        tvZakat = findViewById(R.id.tvZakat);

        tilWeight = findViewById(R.id.tilWeight);
        tilPrice = findViewById(R.id.tilPrice);
        if (tilWeight != null) tilWeight.setStartIconTintList(null);
        if (tilPrice != null) tilPrice.setStartIconTintList(null);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateZakat();
            }
        });
    }

    private void calculateZakat() {
        String weightStr = etWeight.getText().toString();
        String priceStr = etPrice.getText().toString();

        if (weightStr.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, R.string.error_fill_fields, Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double weight = Double.parseDouble(weightStr);
            double price = Double.parseDouble(priceStr);
            
            int checkedId = toggleGroup.getCheckedButtonId();
            String type = (checkedId == R.id.btnWear) ? "Wear" : "Keep";

            double totalValue = weight * price;

            double weightAfter = 0;
            if (type.equals("Keep")) {
                if (weight >= 85) {
                    weightAfter = weight - 85;
                }
            } else {
                if (weight > 200) {
                    weightAfter = weight - 200;
                }
            }

            double zakatPayable = weightAfter * price;
            double zakat = zakatPayable * 0.025;

            tvTotalValue.setText(getString(R.string.result_total_value, totalValue));
            tvZakatPayable.setText(getString(R.string.result_zakat_payable, zakatPayable));
            tvWeightAfter.setText(getString(R.string.result_weight_after, weightAfter));
            tvZakat.setText(getString(R.string.result_total_zakat, zakat));

        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.error_invalid_input, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_about) {
            Intent intent = new Intent(this, AboutActivity.class);
            startActivity(intent);
            return true;
        }

        if (id == R.id.menu_share) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_text));
            startActivity(Intent.createChooser(shareIntent, "Share via"));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
