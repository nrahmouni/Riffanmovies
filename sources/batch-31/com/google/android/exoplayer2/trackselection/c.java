package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import java.util.List;
import k4.l;
import k4.m;

/* JADX INFO: compiled from: TrackSelection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface c {

    /* JADX INFO: compiled from: TrackSelection.java */
    public static final class a {
        public final TrackGroup a;
        public final int[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Object f136d;

        public a(TrackGroup trackGroup, int... iArr) {
            this(trackGroup, iArr, 0, null);
        }

        public a(TrackGroup trackGroup, int[] iArr, int i, @Nullable Object obj) {
            this.a = trackGroup;
            this.b = iArr;
            this.f135c = i;
            this.f136d = obj;
        }
    }

    /* JADX INFO: compiled from: TrackSelection.java */
    public interface b {
        c[] a(a[] aVarArr, c5.c cVar);
    }

    void a(long j, long j2, long j3, List<? extends l> list, m[] mVarArr);

    int b(Format format);

    boolean blacklist(int i, long j);

    void disable();

    void enable();

    int evaluateQueueSize(long j, List<? extends l> list);

    Format getFormat(int i);

    int getIndexInTrackGroup(int i);

    Format getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    @Nullable
    Object getSelectionData();

    int getSelectionReason();

    TrackGroup getTrackGroup();

    int indexOf(int i);

    int length();

    default void onDiscontinuity() {
    }

    void onPlaybackSpeed(float f);
}
