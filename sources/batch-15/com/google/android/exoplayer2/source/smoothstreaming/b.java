package com.google.android.exoplayer2.source.smoothstreaming;

import androidx.annotation.Nullable;
import c5.o;
import c5.q;
import k4.h;

/* JADX INFO: compiled from: SsChunkSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface b extends h {

    /* JADX INFO: compiled from: SsChunkSource.java */
    public interface a {
        b a(o oVar, com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, int i, com.google.android.exoplayer2.trackselection.c cVar, @Nullable q qVar);
    }

    void b(com.google.android.exoplayer2.trackselection.c cVar);

    void e(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar);
}
