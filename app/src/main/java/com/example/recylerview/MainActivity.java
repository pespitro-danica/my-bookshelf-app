package com.example.recylerview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;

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
    }
}
