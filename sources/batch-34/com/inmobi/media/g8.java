package com.inmobi.media;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g8 extends MediaPlayer {
    public static final Object d = new Object();
    public static g8 e;
    public static int f;
    public int a;
    public int b;
    public g8 c;

    public final void a() {
        if (3 == this.a) {
            return;
        }
        synchronized (d) {
            int i = f;
            if (i < 5) {
                this.c = e;
                e = this;
                f = i + 1;
            }
            ih.s sVar = ih.s.a;
        }
    }
}
