package com.example.eticketapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PaymentActivity extends AppCompatActivity {

    TextView tvTicketInfo, tvPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        tvTicketInfo = findViewById(R.id.tvTicketInfo);
        tvPrice = findViewById(R.id.tvPrice);

        String info = getIntent().getStringExtra("ticket_info");
        int price = getIntent().getIntExtra("price", 0);

        tvTicketInfo.setText(info);
        tvPrice.setText("Harga: Rp " + price);
    }
}
