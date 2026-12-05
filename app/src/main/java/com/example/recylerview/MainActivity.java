package com.example.recylerview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import java.util.ArrayList;
import java.lang.reflect.Type;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class MainActivity extends AppCompatActivity {

    private ArrayList<MyBookData> bookList;
    private MyListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        loadData();

//        MyBookData[] myBookData = new MyBookData[] {
//                new MyBookData("The Alchemist", "Paulo Coelho", "Fiction", "To Be Read"),
//                new MyBookData("The Silent Patient", "Alex Michaelides", "Psychological Thriller", "Read"),
//                new MyBookData("Maybe Someday", "Colleen Hoover", "Contemporary Romance", "Currently Reading"),
//
//        };

        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        adapter = new MyListAdapter(bookList);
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

    private void loadData() {
        SharedPreferences sharedPreferences =
                getSharedPreferences("shared preferences", MODE_PRIVATE);

        Gson gson = new Gson();

        String json = sharedPreferences.getString("books", null);

        Type type = new TypeToken<ArrayList<MyBookData>>() {}.getType();

        bookList = gson.fromJson(json, type);

        if (bookList == null) {
            bookList = new ArrayList<>();

            bookList.add(new MyBookData(
                    "The Alchemist",
                    "Paulo Coelho",
                    "Fiction",
                    "To Be Read"
            ));

            bookList.add(new MyBookData(
                    "The Silent Patient",
                    "Alex Michaelides",
                    "Psychological Thriller",
                    "Read"
            ));

            bookList.add(new MyBookData(
                    "Maybe Someday",
                    "Colleen Hoover",
                    "Contemporary Romance",
                    "Currently Reading"
            ));

            bookList.add(new MyBookData(
                    "The Last Thing He Told Me",
                    "Laura Dave",
                    "Mystery",
                    "Read"
            ));

            bookList.add(new MyBookData(
                    "The Nightingale",
                    "Kristin Hannah",
                    "Historical Fiction",
                    "To Be Read"
            ));

            saveData();
        }
    }

    private void saveData() {
        SharedPreferences sharedPreferences =
                getSharedPreferences("shared preferences", MODE_PRIVATE);

        SharedPreferences.Editor editor = sharedPreferences.edit();

        Gson gson = new Gson();

        String json = gson.toJson(bookList);

        editor.putString("books", json);

        editor.apply();
    }

    @Override
    protected void onResume() {
        super.onResume();

        loadData();

        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        adapter = new MyListAdapter(bookList);
        recyclerView.setAdapter(adapter);
    }
}
