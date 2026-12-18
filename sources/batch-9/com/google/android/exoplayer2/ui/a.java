package com.google.android.exoplayer2.ui;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: TimeBar.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface a {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TimeBar.java */
    public interface InterfaceC0004a {
        void c(a aVar, long j, boolean z);

        void d(a aVar, long j);

        void e(a aVar, long j);
    }

    boolean a();

    void b(InterfaceC0004a interfaceC0004a);

    void setAdGroupTimesMs(@Nullable long[] jArr, @Nullable boolean[] zArr, int i);

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setPosition(long j);
}
