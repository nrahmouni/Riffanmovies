package pe;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.y1;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.text.CuesWithTiming;
import java.util.ArrayList;

/* JADX INFO: compiled from: ReplacingCuesResolver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f implements a {
    private final ArrayList<CuesWithTiming> cuesWithTimingList = new ArrayList<>();

    private int getIndexOfCuesStartingAfter(long j2) {
        for (int i = 0; i < this.cuesWithTimingList.size(); i++) {
            if (j2 < this.cuesWithTimingList.get(i).startTimeUs) {
                return i;
            }
        }
        return this.cuesWithTimingList.size();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025 */
    @Override // pe.a
    public boolean addCues(CuesWithTiming cuesWithTiming, long j2) {
        boolean z;
        Assertions.checkArgument(cuesWithTiming.startTimeUs != -9223372036854775807L);
        if (cuesWithTiming.startTimeUs <= j2) {
            long j4 = cuesWithTiming.endTimeUs;
            if (j4 == -9223372036854775807L || j2 < j4) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        for (int size = this.cuesWithTimingList.size() - 1; size >= 0; size--) {
            if (cuesWithTiming.startTimeUs >= this.cuesWithTimingList.get(size).startTimeUs) {
                this.cuesWithTimingList.add(size + 1, cuesWithTiming);
                return z;
            }
            if (this.cuesWithTimingList.get(size).startTimeUs <= j2) {
                z = false;
            }
        }
        this.cuesWithTimingList.add(0, cuesWithTiming);
        return z;
    }

    @Override // pe.a
    public void clear() {
        this.cuesWithTimingList.clear();
    }

    @Override // pe.a
    public long getNextCueChangeTimeUs(long j2) {
        if (this.cuesWithTimingList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j2 < this.cuesWithTimingList.get(0).startTimeUs) {
            return this.cuesWithTimingList.get(0).startTimeUs;
        }
        for (int i = 1; i < this.cuesWithTimingList.size(); i++) {
            CuesWithTiming cuesWithTiming = this.cuesWithTimingList.get(i);
            if (j2 < cuesWithTiming.startTimeUs) {
                long j4 = this.cuesWithTimingList.get(i - 1).endTimeUs;
                return (j4 == -9223372036854775807L || j4 <= j2 || j4 >= cuesWithTiming.startTimeUs) ? cuesWithTiming.startTimeUs : j4;
            }
        }
        long j5 = ((CuesWithTiming) y1.f(this.cuesWithTimingList)).endTimeUs;
        if (j5 == -9223372036854775807L || j2 >= j5) {
            return Long.MIN_VALUE;
        }
        return j5;
    }

    @Override // pe.a
    public long getPreviousCueChangeTimeUs(long j2) {
        if (this.cuesWithTimingList.isEmpty() || j2 < this.cuesWithTimingList.get(0).startTimeUs) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < this.cuesWithTimingList.size(); i++) {
            long j4 = this.cuesWithTimingList.get(i).startTimeUs;
            if (j2 == j4) {
                return j4;
            }
            if (j2 < j4) {
                CuesWithTiming cuesWithTiming = this.cuesWithTimingList.get(i - 1);
                long j5 = cuesWithTiming.endTimeUs;
                return (j5 == -9223372036854775807L || j5 > j2) ? cuesWithTiming.startTimeUs : j5;
            }
        }
        CuesWithTiming cuesWithTiming2 = (CuesWithTiming) y1.f(this.cuesWithTimingList);
        long j8 = cuesWithTiming2.endTimeUs;
        return (j8 == -9223372036854775807L || j2 < j8) ? cuesWithTiming2.startTimeUs : j8;
    }

    @Override // pe.a
    public void discardCuesBeforeTimeUs(long j2) {
        int indexOfCuesStartingAfter = getIndexOfCuesStartingAfter(j2);
        if (indexOfCuesStartingAfter > 0) {
            this.cuesWithTimingList.subList(0, indexOfCuesStartingAfter).clear();
        }
    }

    @Override // pe.a
    public ImmutableList<Cue> getCuesAtTimeUs(long j2) {
        int indexOfCuesStartingAfter = getIndexOfCuesStartingAfter(j2);
        if (indexOfCuesStartingAfter == 0) {
            return ImmutableList.of();
        }
        CuesWithTiming cuesWithTiming = this.cuesWithTimingList.get(indexOfCuesStartingAfter - 1);
        long j4 = cuesWithTiming.endTimeUs;
        if (j4 != -9223372036854775807L && j2 >= j4) {
            return ImmutableList.of();
        }
        return cuesWithTiming.cues;
    }
}
