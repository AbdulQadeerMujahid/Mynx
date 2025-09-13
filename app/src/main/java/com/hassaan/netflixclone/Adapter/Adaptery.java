package com.netflixclone.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.hassaan.netflixclone.Activity.MovieModel;
import com.hassaan.netflixclone.Activity.Beekeeper;
import com.hassaan.netflixclone.R;
import com.hassaan.netflixclone.Wonka;

import java.util.List;

public class Adaptery extends RecyclerView.Adapter<Adaptery.MyViewHolder> {

    public static Context mContext;
    public List<MovieModel> mData;

    public Adaptery(Context mContext, List<MovieModel> mData) {
        this.mContext = mContext;
        this.mData = mData;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v;
        LayoutInflater inflater = LayoutInflater.from(mContext);
        v = inflater.inflate(R.layout.viewholder_film,parent,false);

        return new MyViewHolder(v);

    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.id.setText(mData.get(position).getId());
        holder.name.setText(mData.get(position).getName());

        //https://image.tmdb.org/t/p/w500/A7EByudX0eOzlkQ2FIbogzyazm2.jpg

        //use of glider
        Glide.with(mContext)
                .load("https://image.tmdb.org/t/p/w500" + mData.get(position).getImg())
                .into(holder.img);


    }

    @Override
    public int getItemCount() {
        return mData.size();
    }


    public static class MyViewHolder extends RecyclerView.ViewHolder{
        TextView id;
        TextView name;
        ImageView img;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            id = itemView.findViewById(R.id.txt2);
            name = itemView.findViewById(R.id.txt1);
            img = itemView.findViewById(R.id.iv1);
           itemView.setOnClickListener(new View.OnClickListener() {
               @Override
               public void onClick(View v) {
                   if(name.getText().toString().equals("The Beekeeper")){
                       Intent intent;
                       intent = new Intent(mContext, Beekeeper.class);
                        mContext.startActivity(intent);
                   }
                   else if(name.getText().toString().equals("Wonka")){
                       Intent intent;
                       intent = new Intent(mContext, Wonka.class);
                       mContext.startActivity(intent);
                   }
               }
           });

        }
    }
}