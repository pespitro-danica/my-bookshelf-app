package com.example.recylerview;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.TextView;
import android.widget.Button;

public class BookDetailsActivity extends AppCompatActivity {

    TextView titleTextView;
    TextView authorTextView;
    TextView genreTextView;
    TextView statusTextView;

    private Button homeButtom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.book_details_activity);
        titleTextView = findViewById(R.id.bookTitleTextView);
        authorTextView = findViewById(R.id.bookAuthorTextView);
        genreTextView = findViewById(R.id.bookGenreTextView);
        statusTextView = findViewById(R.id.bookStatusTextView);

        Intent intent = getIntent();

        String title = intent.getStringExtra("title");
        String author = intent.getStringExtra("author");
        String genre = intent.getStringExtra("genre");
        String status = intent.getStringExtra("status");

        titleTextView.setText(title);
        authorTextView.setText(getString(R.string.author_format, author));
        genreTextView.setText(getString(R.string.genre_format, genre));
        statusTextView.setText(getString(R.string.status_format, status));

        homeButtom = findViewById(R.id.homeButton);
        homeButtom.setOnClickListener(v -> {
            Intent homeIntent = new Intent(
                    BookDetailsActivity.this,
                    MainActivity.class
            );

            startActivity(homeIntent);
        });
        //ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
        //    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        //    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
        //    return insets;
        // });
    }
}