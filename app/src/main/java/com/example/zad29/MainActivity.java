package com.example.zad29;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText nameInput, quantityInput;
    Button addBtn, clearBtn;
    RecyclerView recyclerView;

    DatabaseHelper db;
    ProductAdapter adapter;
    List<Product> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.productNameInput);
        quantityInput = findViewById(R.id.quantityInput);
        addBtn = findViewById(R.id.addButton);
        clearBtn = findViewById(R.id.clearButton);
        recyclerView = findViewById(R.id.recyclerView);

        db = new DatabaseHelper(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadData();

        addBtn.setOnClickListener(v -> {
            String name = nameInput.getText().toString();
            String qtyStr = quantityInput.getText().toString();

            if (name.isEmpty()) {
                Toast.makeText(this, "Nazwa produktu nie może być pusta", Toast.LENGTH_SHORT).show();
                return;
            }

            if (qtyStr.isEmpty() || Integer.parseInt(qtyStr) <= 0) {
                Toast.makeText(this, "Ilość musi być > 0", Toast.LENGTH_SHORT).show();
                return;
            }

            db.addProduct(name, Integer.parseInt(qtyStr));
            nameInput.setText("");
            quantityInput.setText("");
            loadData();
        });

        clearBtn.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Uwaga")
                    .setMessage("Czy na pewno chcesz usunąć wszystkie produkty?")
                    .setPositiveButton("TAK", (d, i) -> {
                        db.deleteAll();
                        loadData();
                    })
                    .setNegativeButton("ANULUJ", null)
                    .show();
        });
    }

    private void loadData() {
        list = db.getAllProducts();
        adapter = new ProductAdapter(list);
        recyclerView.setAdapter(adapter);
    }
}