package com.inmobi.media;

import java.util.TimerTask;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class xc extends TimerTask {
    public final /* synthetic */ yc a;
    public final /* synthetic */ byte b;

    public xc(yc ycVar, byte b) {
        this.a = ycVar;
        this.b = b;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.a.a(this.b);
    }
}
