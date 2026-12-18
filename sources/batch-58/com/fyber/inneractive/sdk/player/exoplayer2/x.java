package com.fyber.inneractive.sdk.player.exoplayer2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class x {
    public static final u a = new u();

    public abstract int a();

    public abstract int a(Object obj);

    public abstract v a(int i, v vVar, boolean z);

    public abstract w a(int i, w wVar, long j);

    public abstract int b();

    public final w a(int i, w wVar) {
        return a(i, wVar, 0L);
    }

    public final boolean c() {
        if (b() == 0) {
            return true;
        }
        return false;
    }
}
