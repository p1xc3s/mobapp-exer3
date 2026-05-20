package com.example.finalexer3castaasaries_62;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static List<Event> eventList = new ArrayList<>();

    static {
        eventList.add(new Event("Welcome to My Events!"));
        eventList.add(new Event("Tap + to add more"));
    }
}