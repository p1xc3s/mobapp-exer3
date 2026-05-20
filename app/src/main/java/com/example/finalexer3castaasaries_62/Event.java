package com.example.finalexer3castaasaries_62;

public class Event {
    private String title;
    private boolean isComplete;

    public Event(String title) {
        this.title = title;
        this.isComplete = false;
    }

    public String getTitle() { return title; }
    public boolean isComplete() { return isComplete; }
    public void setComplete(boolean complete) { isComplete = complete; }
}