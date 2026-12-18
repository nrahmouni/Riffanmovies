package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f1 extends Handler {
    public boolean a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(Looper looper) {
        super(looper);
        wh.p.g(looper, "looper");
        this.a = true;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        wh.p.g(message, "msg");
        if (i1.c) {
            return;
        }
        int i = message.what;
        if (i == 1001 && this.a) {
            this.a = false;
            i1.a(i1.a, false);
            wh.p.f(i1.b(), "access$getTAG$p(...)");
        } else {
            if (i != 1002 || this.a) {
                return;
            }
            this.a = true;
            i1.a(i1.a, true);
            wh.p.f(i1.b(), "access$getTAG$p(...)");
        }
    }
}
