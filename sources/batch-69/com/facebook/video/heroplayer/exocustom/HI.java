package com.facebook.video.heroplayer.exocustom;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class HI {
    public final H1 A00;

    public abstract boolean A0B(C4J c4j) throws C00572i;

    public abstract boolean A0C(C4J c4j, long j) throws C00572i;

    public HI(H1 h1) {
        this.A00 = h1;
    }

    public final boolean A00(C4J c4j, long j) throws C00572i {
        return A0B(c4j) && A0C(c4j, j);
    }
}
