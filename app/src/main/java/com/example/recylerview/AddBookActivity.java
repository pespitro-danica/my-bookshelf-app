package com.example.recylerview;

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
            String author = bookTitleEditText.getText().toString();
            String genre = bookTitleEditText.getText().toString();
            String dateStarted = bookTitleEditText.getText().toString();
            String dateFinished = bookTitleEditText.getText().toString();

            int selectedId = statusRadioGroup.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(AddBookActivity.this, "Please select a reading status", Toast.LENGTH_SHORT).show();
            }
            RadioButton selectedRadioButton = findViewById(selectedId);
            String status = selectedRadioButton.getText().toString();

            saveBookData("title", title);
            saveBookData("author", author);
            saveBookData("genre", genre);
            saveBookData("dateStarted", dateStarted);
            saveBookData("dateFinished", dateFinished);
            saveBookData("status", status);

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

    private void saveBookData(String key, String value) {
        SharedPreferences sharedPreferences =
            getSharedPreferences("book_preferences", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        editor.putString(key, value);

        editor.commit();
    }
}