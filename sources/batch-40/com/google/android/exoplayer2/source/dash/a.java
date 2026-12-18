package com.google.android.exoplayer2.source.dash;

import androidx.annotation.Nullable;
import c5.o;
import c5.q;
import com.google.android.exoplayer2.Format;
import java.util.List;
import k4.h;

/* JADX INFO: compiled from: DashChunkSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface a extends h {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.dash.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DashChunkSource.java */
    public interface InterfaceC0005a {
        a a(o oVar, m4.b bVar, int i, int[] iArr, com.google.android.exoplayer2.trackselection.c cVar, int i2, long j, boolean z, List<Format> list, @Nullable d.c cVar2, @Nullable q qVar);
    }

    void b(com.google.android.exoplayer2.trackselection.c cVar);

    void c(m4.b bVar, int i);
}
