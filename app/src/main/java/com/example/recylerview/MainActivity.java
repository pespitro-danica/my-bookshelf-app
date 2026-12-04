package com.example.recylerview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        MyBookData[] myBookData = new MyBookData[] {
                new MyBookData("The Alchemist", "Paulo Coelho", "Fiction", "To Be Read"),
                new MyBookData("The Silent Patient", "Alex Michaelides", "Psychological Thriller", "Read"),
                new MyBookData("Maybe Someday", "Colleen Hoover", "Contemporary Romance", "Currently Reading"),

        };

        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        MyListAdapter adapter = new MyListAdapter(myBookData);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        Button addBookButton = findViewById(R.id.addBookButton);

        addBookButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddBookActivity.class);
            startActivity(intent);
        });

        SharedPreferences sharedPreferences =
                getSharedPreferences("book_preferences", MODE_PRIVATE);

        String title = sharedPreferences.getString("title", "");
        String author = sharedPreferences.getString("author", "");
        String genre = sharedPreferences.getString("genre", "");
        String status = sharedPreferences.getString("status", "");
    }
}
