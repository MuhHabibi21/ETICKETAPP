package com.example.eticketapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rvPesawat;
    FloatingActionButton fabAdd;
    Button btnLogout;
    DatabaseHelper dbHelper;
    List<PesawatModel> pesawatList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        rvPesawat = findViewById(R.id.rvPesawat);
        fabAdd = findViewById(R.id.fabAdd);
        btnLogout = findViewById(R.id.btnLogout);

        rvPesawat.setLayoutManager(new LinearLayoutManager(this));
        loadData();

        fabAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddPesawatActivity.class));
        });

        btnLogout.setOnClickListener(v -> {
            // Hapus SharedPreferences untuk logout
            SharedPreferences sp = getSharedPreferences("login_prefs", MODE_PRIVATE);
            sp.edit().clear().apply();

            // Kembali ke LoginActivity
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void loadData() {
        pesawatList = new ArrayList<>();
        Cursor cursor = dbHelper.getAllPesawat();
        if (cursor.moveToFirst()) {
            do {
                pesawatList.add(new PesawatModel(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_ID_PESAWAT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_MASKAPAI)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_ASAL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_TUJUAN)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_TGL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_JAM)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_HARGA))
                ));
            } while(cursor.moveToNext());
        }
        cursor.close();

        PesawatAdapter adapter = new PesawatAdapter(pesawatList, new OnItemClickListener() {
            @Override
            public void onViewClick(int position) {
                PesawatModel p = pesawatList.get(position);
                String msg = "Maskapai: " + p.getMaskapai() +
                        "\nRute: " + p.getAsal() + " - " + p.getTujuan() +
                        "\nTanggal: " + p.getTanggal() +
                        "\nJam: " + p.getJam() +
                        "\nHarga: Rp " + p.getHarga();
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Detail Pesawat")
                        .setMessage(msg)
                        .setPositiveButton("OK", null)
                        .show();
            }

            @Override
            public void onEditClick(int position) {
                PesawatModel p = pesawatList.get(position);
                Intent i = new Intent(MainActivity.this, AddPesawatActivity.class);
                i.putExtra("edit_id", p.getId());
                startActivity(i);
            }

            @Override
            public void onDeleteClick(int position) {
                PesawatModel p = pesawatList.get(position);
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Hapus Pesawat")
                        .setMessage("Yakin ingin hapus " + p.getMaskapai() + "?")
                        .setPositiveButton("Ya", (dialog, which) -> {
                            boolean deleted = dbHelper.deletePesawat(p.getId());
                            Toast.makeText(MainActivity.this, deleted ? "Data dihapus" : "Gagal menghapus", Toast.LENGTH_SHORT).show();
                            loadData();
                        })
                        .setNegativeButton("Batal", null)
                        .show();
            }

            @Override
            public void onBookClick(int position) {
                PesawatModel p = pesawatList.get(position);
                String ticketInfo = p.getMaskapai() + "\n" + p.getAsal() + " - " + p.getTujuan() + "\n" + p.getTanggal() + " " + p.getJam();
                Intent i = new Intent(MainActivity.this, PaymentActivity.class);
                i.putExtra("ticket_info", ticketInfo);
                i.putExtra("price", p.getHarga());
                startActivity(i);
            }
        });

        rvPesawat.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }
}
