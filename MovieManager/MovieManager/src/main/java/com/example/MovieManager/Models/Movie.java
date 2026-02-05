package com.example.MovieManager.Models;

public class Movie {

    private String title;
    private int rating;
    private String description;
    private String comments;
    private String suggestions;

    public Movie(String title, int rating, String description, String comments, String suggestions){
        this.title = title;
        this.rating = rating;
        this.description = description;
        this.comments = comments;
        this.suggestions = suggestions;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getSuggestions() {
        return suggestions;
    }

    public void setSuggestions(String suggestions) {
        this.suggestions = suggestions;
    }
}
