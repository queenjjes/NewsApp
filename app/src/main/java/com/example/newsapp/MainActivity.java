package com.example.newsapp;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.newsapp.adapter.NewsAdapter;
import com.example.newsapp.model.DataNews;

import org.json.JSONArray;
import org.json.JSONObject;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<DataNews> newsList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewNews);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadJSONFromAsset();

        NewsAdapter adapter = new NewsAdapter(this, newsList);
        recyclerView.setAdapter(adapter);
    }

    private void loadJSONFromAsset() {
        try {
            InputStream is = getAssets().open("news.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String json = new String(buffer, "UTF-8");
            JSONObject obj = new JSONObject(json);
            JSONArray arr = obj.getJSONArray("DATA_NEWS");

            for (int i = 0; i < arr.length(); i++) {
                JSONObject item = arr.getJSONObject(i);
                newsList.add(new DataNews(
                        item.getString("title_news"),
                        item.getString("link_news"),
                        item.getString("image_link")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
