package com.example.recylerview;

import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import java.util.ArrayList;

public class MyListAdapter extends RecyclerView.Adapter<MyListAdapter.ViewHolder>{
    private ArrayList<MyBookData> listdata;

    // RecyclerView recyclerView;
    public MyListAdapter(ArrayList<MyBookData> listdata) {
        this.listdata = listdata;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View listItem= layoutInflater.inflate(R.layout.list_item, parent, false);
        ViewHolder viewHolder = new ViewHolder(listItem);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        final MyBookData myBookData = listdata.get(position);
        holder.titleTextView.setText(myBookData.getTitle());
        holder.authorTextView.setText(myBookData.getAuthor());
        holder.detailsTextView.setText(myBookData.getGenre() + " • " + myBookData.getStatus());
        holder.relativeLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(
                        view.getContext(),
                        BookDetailsActivity.class
                );

                intent.putExtra("title", myBookData.getTitle());
                intent.putExtra("author", myBookData.getAuthor());
                intent.putExtra("genre", myBookData.getGenre());
                intent.putExtra("status", myBookData.getStatus());

                view.getContext().startActivity(intent);
            }
        });
    }


    @Override
    public int getItemCount() {
        return listdata.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView titleTextView;
        public TextView authorTextView;
        public TextView detailsTextView;
        public RelativeLayout relativeLayout;
        public ViewHolder(View itemView) {
            super(itemView);
            this.titleTextView = (TextView) itemView.findViewById(R.id.titleTextView);
            this.authorTextView = (TextView) itemView.findViewById(R.id.authorTextView);
            this.detailsTextView = (TextView) itemView.findViewById(R.id.detailsTextView);
            relativeLayout = (RelativeLayout)itemView.findViewById(R.id.relativeLayout);
        }
    }
}

