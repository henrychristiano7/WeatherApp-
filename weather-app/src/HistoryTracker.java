package com.weather;

import java.util.ArrayList;
import java.util.List;

public class HistoryTracker {
    private List<String> history;

    public HistoryTracker() {
        history = new ArrayList<>();
    }

    public void addToHistory(String query) {
        history.add(query);
    }

    public List<String> getHistory() {
        return history;
    }
}
