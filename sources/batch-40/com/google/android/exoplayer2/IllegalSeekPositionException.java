package com.google.android.exoplayer2;

import j3.u0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final u0 timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(u0 u0Var, int i, long j) {
        this.timeline = u0Var;
        this.windowIndex = i;
        this.positionMs = j;
    }
}
