package pe;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.text.CuesWithTiming;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MergingCuesResolver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e implements a {
    private static final Ordering<CuesWithTiming> CUES_DISPLAY_PRIORITY_COMPARATOR = Ordering.natural().onResultOf(new k5.e() { // from class: pe.c
        public final Object apply(Object obj) {
            return e.lambda$static$0((CuesWithTiming) obj);
        }
    }).compound(Ordering.natural().reverse().onResultOf(new k5.e() { // from class: pe.d
        public final Object apply(Object obj) {
            return e.lambda$static$1((CuesWithTiming) obj);
        }
    }));
    private final List<CuesWithTiming> cuesWithTimingList = new ArrayList();

    @Override // pe.a
    public void discardCuesBeforeTimeUs(long j2) {
        int i = 0;
        while (i < this.cuesWithTimingList.size()) {
            long j4 = this.cuesWithTimingList.get(i).startTimeUs;
            if (j2 > j4 && j2 > this.cuesWithTimingList.get(i).endTimeUs) {
                this.cuesWithTimingList.remove(i);
                i--;
            } else if (j2 < j4) {
                return;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$static$0(CuesWithTiming cuesWithTiming) {
        return Long.valueOf(cuesWithTiming.startTimeUs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$static$1(CuesWithTiming cuesWithTiming) {
        return Long.valueOf(cuesWithTiming.durationUs);
    }

    @Override // pe.a
    public boolean addCues(CuesWithTiming cuesWithTiming, long j2) {
        Assertions.checkArgument(cuesWithTiming.startTimeUs != -9223372036854775807L);
        Assertions.checkArgument(cuesWithTiming.durationUs != -9223372036854775807L);
        boolean z = cuesWithTiming.startTimeUs <= j2 && j2 < cuesWithTiming.endTimeUs;
        for (int size = this.cuesWithTimingList.size() - 1; size >= 0; size--) {
            if (cuesWithTiming.startTimeUs >= this.cuesWithTimingList.get(size).startTimeUs) {
                this.cuesWithTimingList.add(size + 1, cuesWithTiming);
                return z;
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
    public ImmutableList<Cue> getCuesAtTimeUs(long j2) {
        if (!this.cuesWithTimingList.isEmpty()) {
            if (j2 >= this.cuesWithTimingList.get(0).startTimeUs) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.cuesWithTimingList.size(); i++) {
                    CuesWithTiming cuesWithTiming = this.cuesWithTimingList.get(i);
                    if (j2 >= cuesWithTiming.startTimeUs && j2 < cuesWithTiming.endTimeUs) {
                        arrayList.add(cuesWithTiming);
                    }
                    if (j2 < cuesWithTiming.startTimeUs) {
                        break;
                    }
                }
                ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(CUES_DISPLAY_PRIORITY_COMPARATOR, arrayList);
                ImmutableList.a aVarBuilder = ImmutableList.builder();
                for (int i2 = 0; i2 < immutableListSortedCopyOf.size(); i2++) {
                    aVarBuilder.k(((CuesWithTiming) immutableListSortedCopyOf.get(i2)).cues);
                }
                return aVarBuilder.m();
            }
        }
        return ImmutableList.of();
    }

    @Override // pe.a
    public long getPreviousCueChangeTimeUs(long j2) {
        if (this.cuesWithTimingList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j2 < this.cuesWithTimingList.get(0).startTimeUs) {
            return -9223372036854775807L;
        }
        long jMax = this.cuesWithTimingList.get(0).startTimeUs;
        for (int i = 0; i < this.cuesWithTimingList.size(); i++) {
            long j4 = this.cuesWithTimingList.get(i).startTimeUs;
            long j5 = this.cuesWithTimingList.get(i).endTimeUs;
            if (j5 > j2) {
                if (j4 > j2) {
                    break;
                }
                jMax = Math.max(jMax, j4);
            } else {
                jMax = Math.max(jMax, j5);
            }
        }
        return jMax;
    }

    @Override // pe.a
    public long getNextCueChangeTimeUs(long j2) {
        long jMin = -9223372036854775807L;
        for (int i = 0; i < this.cuesWithTimingList.size(); i++) {
            long j4 = this.cuesWithTimingList.get(i).startTimeUs;
            long j5 = this.cuesWithTimingList.get(i).endTimeUs;
            if (j2 < j4) {
                if (jMin == -9223372036854775807L) {
                    jMin = j4;
                    break;
                }
                jMin = Math.min(jMin, j4);
                break;
            }
            if (j2 < j5) {
                if (jMin == -9223372036854775807L) {
                    jMin = j5;
                } else {
                    jMin = Math.min(jMin, j5);
                }
            }
        }
        if (jMin == -9223372036854775807L) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }
}
