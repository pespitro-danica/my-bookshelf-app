package com.example.recylerview;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.sql.Array;
import java.util.ArrayList;
import java.lang.reflect.Type;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddBookActivity extends AppCompatActivity {

    private EditText bookTitleEditText;
    private EditText authorEditText;
    private EditText genreEditText;
    private EditText dateStartedEditText;
    private EditText dateFinishedEditText;
    private Button saveBookButton;
    private RadioGroup statusRadioGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.add_book_activity);

        bookTitleEditText = findViewById(R.id.bookTitleEditText);
        authorEditText = findViewById(R.id.authorEditText);
        genreEditText = findViewById(R.id.genreEditText);
        dateStartedEditText = findViewById(R.id.dateStartedEditText);
        dateFinishedEditText = findViewById(R.id.dateFinishedEditText);

        statusRadioGroup = findViewById(R.id.statusRadioGroup);

        saveBookButton = findViewById(R.id.saveBookButton);

        saveBookButton.setOnClickListener(v -> {
            String title = bookTitleEditText.getText().toString();
            String author = authorEditText.getText().toString();
            String genre = genreEditText.getText().toString();
            String dateStarted = dateStartedEditText.getText().toString();
            String dateFinished = dateFinishedEditText.getText().toString();

            int selectedId = statusRadioGroup.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(AddBookActivity.this, "Please select a reading status", Toast.LENGTH_SHORT).show();
            }

            RadioButton selectedRadioButton = findViewById(selectedId);
            String status = selectedRadioButton.getText().toString();

            ArrayList<MyBookData> bookList = loadData();

            bookList.add(new MyBookData(
                    title,
                    author,
                    genre,
                    status
            ));

            saveData(bookList);

            Toast.makeText(
                    AddBookActivity.this,
                    "Book Saved",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
        });

//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
    }

    private ArrayList<MyBookData> loadData() {
        SharedPreferences sharedPreferences =
                getSharedPreferences("shared preferences", MODE_PRIVATE);

        SharedPreferences.Editor editor = sharedPreferences.edit();

        Gson gson = new Gson();

        String json = sharedPreferences.getString("books", null);

        Type type = new TypeToken<ArrayList<MyBookData>>() {}.getType();

        ArrayList<MyBookData> bookList = gson.fromJson(json, type);

        if (bookList == null) {
            bookList = new ArrayList<>();
        }

        return bookList;
    }

    private void saveData(ArrayList<MyBookData> bookList) {
        SharedPreferences sharedPreferences =
                getSharedPreferences("shared preferences", MODE_PRIVATE);

        SharedPreferences.Editor editor = sharedPreferences.edit();

        Gson gson = new Gson();

        String json = gson.toJson(bookList);

        editor.putString("books", json);

        editor.apply();
    }

//    private void saveBookData(String key, String value) {
//        SharedPreferences sharedPreferences =
//            getSharedPreferences("book_preferences", MODE_PRIVATE);
//        SharedPreferences.Editor editor = sharedPreferences.edit();
//
//        editor.putString(key, value);
//
//        editor.commit();
//    }
}