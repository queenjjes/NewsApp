package com.example.newsapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.webkit.WebView;
import android.widget.ImageView;
import android.webkit.WebSettings;

import com.bumptech.glide.Glide;

public class NewsActivity extends AppCompatActivity {

    ImageView imageDetail;
    WebView webViewDetail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_news);

        imageDetail = findViewById(R.id.imageDetail);
        webViewDetail = findViewById(R.id.webViewDetail);

        String title = getIntent().getStringExtra("title");
        String link = getIntent().getStringExtra("link");
        String image = getIntent().getStringExtra("image");

        Glide.with(this).load(image).into(imageDetail);

        WebSettings webSettings = webViewDetail.getSettings();
        webSettings.setDefaultTextEncodingName("utf-8");
        webViewDetail.loadDataWithBaseURL(null, link, "text/html", "utf-8", null);

        setTitle(title);
    }
}
