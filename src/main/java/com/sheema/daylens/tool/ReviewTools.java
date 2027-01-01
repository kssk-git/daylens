package com.sheema.daylens.tool;

import com.sheema.daylens.model.DayLog;
import com.sheema.daylens.source.UsageSource;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ReviewTools {

    private final UsageSource source;

    public ReviewTools(UsageSource source) {
        this.source = source;
    }

    @Tool(description = "Get today's screen time, AI usage time and tasks")
    public DayLog getToday() {
        if (!source.hasAccess()) {
            throw new IllegalStateException("No usage access");
        }
        return source.today();
    }

    @Tool(description = "Count finished tasks done by 'me' or by 'ai'")
    public long countDoneBy(String doneBy) {
        return source.today().tasks().stream()
                .filter(t -> t.done() && t.doneBy().equals(doneBy))
                .count();
    }

    @Tool(description = "Get the titles of unfinished tasks")
    public List<String> pendingTasks() {
        return source.today().tasks().stream()
                .filter(t -> !t.done())
                .map(DayLog.Task::title)
                .toList();
    }
}