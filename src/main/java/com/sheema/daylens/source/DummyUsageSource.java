package com.sheema.daylens.source;

import java.util.List;

import com.sheema.daylens.model.DayLog;
import org.springframework.stereotype.Component;

@Component
public class DummyUsageSource implements UsageSource {

    public boolean hasAccess() {
        return true;
    }

    public DayLog today() {
        return new DayLog(320, 90, List.of(
                new DayLog.Task("Set up DayLens", true, "me"),
                new DayLog.Task("Write README", true, "ai"),
                new DayLog.Task("Java revision", false, "me")));
    }
}
