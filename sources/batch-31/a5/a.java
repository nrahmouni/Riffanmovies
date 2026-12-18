package a5;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import e5.h0;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import k4.l;

/* JADX INFO: compiled from: BaseTrackSelection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class a implements com.google.android.exoplayer2.trackselection.c {
    public final TrackGroup a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f7c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Format[] f8d;
    public final long[] e;
    public int f;

    /* JADX INFO: compiled from: BaseTrackSelection.java */
    public static final class b implements Comparator<Format> {
        public b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public int compare(Format format, Format format2) {
            return format2.e - format.e;
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public final int b(Format format) {
        for (int i = 0; i < this.b; i++) {
            if (this.f8d[i] == format) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public void disable() {
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public void enable() {
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && Arrays.equals(this.f7c, aVar.f7c);
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public final int indexOf(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.f7c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public void onPlaybackSpeed(float f) {
    }

    public final boolean c(int i, long j) {
        return this.e[i] > j;
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public final Format getFormat(int i) {
        return this.f8d[i];
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public final int getIndexInTrackGroup(int i) {
        return this.f7c[i];
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public final Format getSelectedFormat() {
        return this.f8d[getSelectedIndex()];
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public final int getSelectedIndexInTrackGroup() {
        return this.f7c[getSelectedIndex()];
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public final TrackGroup getTrackGroup() {
        return this.a;
    }

    public int hashCode() {
        if (this.f == 0) {
            this.f = (System.identityHashCode(this.a) * 31) + Arrays.hashCode(this.f7c);
        }
        return this.f;
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public final int length() {
        return this.f7c.length;
    }

    public a(TrackGroup trackGroup, int... iArr) {
        boolean z;
        int i = 0;
        if (iArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        e5.a.f(z);
        this.a = (TrackGroup) e5.a.e(trackGroup);
        int length = iArr.length;
        this.b = length;
        this.f8d = new Format[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f8d[i2] = trackGroup.a(iArr[i2]);
        }
        Arrays.sort(this.f8d, new b());
        this.f7c = new int[this.b];
        while (true) {
            int i3 = this.b;
            if (i < i3) {
                this.f7c[i] = trackGroup.b(this.f8d[i]);
                i++;
            } else {
                this.e = new long[i3];
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public final boolean blacklist(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zC = c(i, jElapsedRealtime);
        for (int i2 = 0; i2 < this.b && !zC; i2++) {
            if (i2 != i && !c(i2, jElapsedRealtime)) {
                zC = true;
            } else {
                zC = false;
            }
        }
        if (!zC) {
            return false;
        }
        long[] jArr = this.e;
        jArr[i] = Math.max(jArr[i], h0.b(jElapsedRealtime, j, Long.MAX_VALUE));
        return true;
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public int evaluateQueueSize(long j, List<? extends l> list) {
        return list.size();
    }
}
