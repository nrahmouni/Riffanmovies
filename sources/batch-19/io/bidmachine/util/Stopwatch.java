package io.bidmachine.util;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import jh.b0;
import jh.w;

/* JADX INFO: compiled from: Stopwatch.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Stopwatch {
    private final List<Long> timeMsList = new CopyOnWriteArrayList();
    private final AtomicLong startTimeMs = new AtomicLong(System.currentTimeMillis());

    public final Long getLastTimeMsOrNull() {
        return (Long) b0.i0(this.timeMsList);
    }

    public final long getStartTimeMs() {
        return this.startTimeMs.get();
    }

    public final long getTimeMs(int i) {
        Long l2 = (Long) b0.Y(this.timeMsList, i);
        if (l2 != null) {
            return l2.longValue();
        }
        return 0L;
    }

    public final Long getTimeMsOrNull(int i) {
        return (Long) b0.Y(this.timeMsList, i);
    }

    public final int getTrackCount() {
        return this.timeMsList.size();
    }

    public final void start() {
        this.startTimeMs.set(System.currentTimeMillis());
        this.timeMsList.clear();
    }

    public final void track() {
        this.timeMsList.add(Long.valueOf(System.currentTimeMillis() - getStartTimeMs()));
        w.u(this.timeMsList);
    }

    public final long getLastTimeMs() {
        Long lastTimeMsOrNull = getLastTimeMsOrNull();
        if (lastTimeMsOrNull != null) {
            return lastTimeMsOrNull.longValue();
        }
        return 0L;
    }
}
