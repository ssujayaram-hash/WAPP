package com.example.mydet;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText eid, name, roll, dept, phone;
    Button insertBtn, readBtn, deleteBtn;

    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        eid = findViewById(R.id.eid);
        name = findViewById(R.id.name);
        roll = findViewById(R.id.Roll);
        dept = findViewById(R.id.Department);
        phone = findViewById(R.id.Phone);

        insertBtn = findViewById(R.id.btnn);
        readBtn = findViewById(R.id.btn);
        deleteBtn = findViewById(R.id.btun);

        // Create/Open Database
        db = openOrCreateDatabase("StudentDB", MODE_PRIVATE, null);

        // Create Table
        db.execSQL("CREATE TABLE IF NOT EXISTS Student (" +
                "id TEXT PRIMARY KEY, " +
                "name TEXT, " +
                "roll TEXT, " +
                "department TEXT, " +
                "phone TEXT)");

        // Insert Data
        insertBtn.setOnClickListener(v -> {

            String id = eid.getText().toString().trim();
            String sname = name.getText().toString().trim();
            String sroll = roll.getText().toString().trim();
            String sdept = dept.getText().toString().trim();
            String sphone = phone.getText().toString().trim();

            if (id.isEmpty() || sname.isEmpty()) {
                Toast.makeText(MainActivity.this,
                        "Enter Student ID and Name",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                db.execSQL("INSERT INTO Student VALUES('" +
                        id + "','" +
                        sname + "','" +
                        sroll + "','" +
                        sdept + "','" +
                        sphone + "')");

                Toast.makeText(MainActivity.this,
                        "Record Inserted",
                        Toast.LENGTH_SHORT).show();

                eid.setText("");
                name.setText("");
                roll.setText("");
                dept.setText("");
                phone.setText("");

            } catch (Exception e) {
                Toast.makeText(MainActivity.this,
                        "ID already exists!",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Read Data
        readBtn.setOnClickListener(v -> {

            Cursor c = db.rawQuery("SELECT * FROM Student", null);

            StringBuilder data = new StringBuilder();

            if (c.moveToFirst()) {
                do {
                    data.append("ID : ").append(c.getString(0)).append("\n");
                    data.append("Name : ").append(c.getString(1)).append("\n");
                    data.append("Roll : ").append(c.getString(2)).append("\n");
                    data.append("Department : ").append(c.getString(3)).append("\n");
                    data.append("Phone : ").append(c.getString(4)).append("\n\n");
                } while (c.moveToNext());
            }

            c.close();

            Toast.makeText(
                    MainActivity.this,
                    data.length() > 0 ? data.toString() : "No Records Found",
                    Toast.LENGTH_LONG
            ).show();
        });

        // Delete Data
        deleteBtn.setOnClickListener(v -> {

            String id = eid.getText().toString().trim();

            if (id.isEmpty()) {
                Toast.makeText(MainActivity.this,
                        "Enter Student ID",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            db.execSQL("DELETE FROM Student WHERE id='" + id + "'");

            Toast.makeText(MainActivity.this,
                    "Record Deleted",
                    Toast.LENGTH_SHORT).show();

            eid.setText("");
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (db != null) {
            db.close();
        }
    }
}