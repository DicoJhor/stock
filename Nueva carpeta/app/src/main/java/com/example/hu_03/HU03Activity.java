package com.example.hu_03;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.SearchView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HU03Activity extends AppCompatActivity {

    RecyclerView rvProductos;
    ProductoAdapter adapter;
    List<Producto> listaProductos = new ArrayList<>();
    SearchView searchView;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hu03);

        rvProductos = findViewById(R.id.rvProductos);
        searchView = findViewById(R.id.searchView);


        db = openOrCreateDatabase("miBD", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS productos(id INTEGER PRIMARY KEY, nombre TEXT, stock INTEGER);");


        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM productos", null);
        cursor.moveToFirst();
        if(cursor.getInt(0) == 0){
            db.execSQL("INSERT INTO productos(nombre, stock) VALUES('Cerveza', 25);");
            db.execSQL("INSERT INTO productos(nombre, stock) VALUES('Ron', 10);");
            db.execSQL("INSERT INTO productos(nombre, stock) VALUES('Vodka', 5);");
        }
        cursor.close();


        Cursor c = db.rawQuery("SELECT nombre, stock FROM productos", null);
        while(c.moveToNext()){
            listaProductos.add(new Producto(c.getString(0), c.getInt(1)));
        }
        c.close();
        adapter = new ProductoAdapter(listaProductos);
        rvProductos.setLayoutManager(new GridLayoutManager(this, 2));
        rvProductos.setAdapter(adapter);


        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.filtrar(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.filtrar(newText);
                return false;
            }
        });
    }
}
