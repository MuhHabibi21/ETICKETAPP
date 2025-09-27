package com.example.eticketapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddPesawatActivity extends AppCompatActivity {

    EditText etMaskapai, etAsal, etTujuan, etTanggal, etJam, etHarga;
    Button btnSave;
    DatabaseHelper dbHelper;
    int editId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_pesawat);

        dbHelper = new DatabaseHelper(this);

        etMaskapai = findViewById(R.id.etMaskapai);
        etAsal = findViewById(R.id.etAsal);
        etTujuan = findViewById(R.id.etTujuan);
        etTanggal = findViewById(R.id.etTanggal);
        etJam = findViewById(R.id.etJam);
        etHarga = findViewById(R.id.etHarga);
        btnSave = findViewById(R.id.btnSave);

        if (getIntent().hasExtra("edit_id")) {
            editId = getIntent().getIntExtra("edit_id", -1);
        }

        btnSave.setOnClickListener(v -> {
            String maskapai = etMaskapai.getText().toString().trim();
            String asal = etAsal.getText().toString().trim();
            String tujuan = etTujuan.getText().toString().trim();
            String tanggal = etTanggal.getText().toString().trim();
            String jam = etJam.getText().toString().trim();
            int harga = Integer.parseInt(etHarga.getText().toString().trim());

            boolean success;
            if (editId == -1) {
                success = dbHelper.insertPesawat(maskapai, asal, tujuan, tanggal, jam, harga);
            } else {
                success = dbHelper.updatePesawat(editId, maskapai, asal, tujuan, tanggal, jam, harga);
            }

            if (success) {
                Toast.makeText(this, "Data tersimpan", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Gagal menyimpan", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
