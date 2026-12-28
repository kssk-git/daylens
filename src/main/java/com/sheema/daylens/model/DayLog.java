package com.sheema.daylens.model;

import java.util.List;

public record DayLog(int screenMinutes, int aiMinutes, List<Task> tasks) {

    public record Task(String title, boolean done, String doneBy) {}
}