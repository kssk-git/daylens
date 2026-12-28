package com.sheema.daylens.source;

import com.sheema.daylens.model.DayLog;

public interface UsageSource {
    boolean hasAccess();
    DayLog today();
}
