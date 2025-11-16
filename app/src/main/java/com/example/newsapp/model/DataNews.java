package com.example.newsapp.model;

public class DataNews {
    private String title_news;
    private String link_news;
    private String image_link;

    public DataNews(String title_news, String link_news, String image_link) {
        this.title_news = title_news;
        this.link_news = link_news;
        this.image_link = image_link;
    }

    public String getTitle_news() {
        return title_news;
    }

    public String getLink_news() {
        return link_news;
    }

    public String getImage_link() {
        return image_link;
    }
}
