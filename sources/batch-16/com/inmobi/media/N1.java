package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.inmobi.ads.InMobiBanner;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class N1 extends Handler {
    public final InMobiBanner a;

    /* JADX WARN: Illegal instructions before constructor call */
    public N1(InMobiBanner inMobiBanner) {
        wh.p.g(inMobiBanner, "mInmobiBanner");
        Looper mainLooper = Looper.getMainLooper();
        wh.p.f(mainLooper, "getMainLooper(...)");
        wh.p.g(inMobiBanner, "mInmobiBanner");
        wh.p.g(mainLooper, "looper");
        super(mainLooper);
        this.a = inMobiBanner;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        wh.p.g(message, "msg");
        if (message.what == 1) {
            this.a.refreshBanner$media_release();
        } else {
            wh.p.f("N1", "TAG");
        }
    }
}
