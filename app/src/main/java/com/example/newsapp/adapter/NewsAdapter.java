package com.example.newsapp.adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.newsapp.NewsActivity;
import com.example.newsapp.R;
import com.example.newsapp.model.DataNews;

import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.ViewHolder> {

    private Context context;
    private List<DataNews> newsList;

    public NewsAdapter(Context context, List<DataNews> newsList) {
        this.context = context;
        this.newsList = newsList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_news, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        DataNews news = newsList.get(position);
        holder.titleNews.setText(news.getTitle_news());

        if (URLUtil.isFileUrl(news.getImage_link())) {
            Uri uri = Uri.parse(news.getImage_link());
            holder.imageNews.setImageURI(uri);
        } else {
            Glide.with(context).load(news.getImage_link()).into(holder.imageNews);
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, NewsActivity.class);
            intent.putExtra("title", news.getTitle_news());
            intent.putExtra("link", news.getLink_news());
            intent.putExtra("image", news.getImage_link());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return newsList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageNews;
        TextView titleNews;

        public ViewHolder(View itemView) {
            super(itemView);
            imageNews = itemView.findViewById(R.id.imageNews);
            titleNews = itemView.findViewById(R.id.titleNews);
        }
    }
}

