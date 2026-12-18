package com.ironsource;

import android.os.Handler;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qe {

    public static final class a implements pe.a {
        public final /* synthetic */ Handler a;

        public a(Handler handler) {
            this.a = handler;
        }

        public void a(Runnable runnable, long j) {
            wh.p.g(runnable, "runnable");
            this.a.postDelayed(runnable, j);
        }
    }

    public static final pe.a a(Handler handler) {
        wh.p.g(handler, "<this>");
        return new a(handler);
    }
}
