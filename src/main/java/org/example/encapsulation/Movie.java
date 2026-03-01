package org.example.encapsulation;

public class Movie {
    private String title;
    private String director;
    private double duration; // duration in hours

    public Movie(String title, String director, double duration) {
        this.title = title;
        this.director = director;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public String getDirector() {
        return director;
    }

    public double getDuration() {
        return duration;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }


    public String getMovieDetails() {
        return "Title: " + title + "\nDirector: " + director + "\nDuration: " + duration + " hours";
    }
}
