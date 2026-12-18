package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hs implements bi, bi.a {
    private final is a;
    private final zr b;
    private final p9 c;
    private int d;
    private long e;

    public static final class a {
        public static final a a = new a();
        public static final int b = -1;
        public static final int c = 0;
        public static final long d = -1;

        private a() {
        }
    }

    public hs(is isVar, zr zrVar, p9 p9Var) {
        wh.p.g(isVar, "storage");
        wh.p.g(zrVar, "initResponseStorage");
        wh.p.g(p9Var, "currentTimeProvider");
        this.a = isVar;
        this.b = zrVar;
        this.c = p9Var;
        this.d = -1;
        this.e = -1L;
    }

    public /* synthetic */ hs(is isVar, zr zrVar, p9 p9Var, int i, wh.i iVar) {
        this(isVar, (i & 2) != 0 ? new as() : zrVar, (i & 4) != 0 ? new p9.a() : p9Var);
    }

    private final long a(Context context, is isVar) {
        long jA = isVar.a(context, -1L);
        if (this.b.a(context) || jA != -1) {
            return jA;
        }
        long jA2 = this.c.a();
        IronLog.INTERNAL.verbose("set first session timestamp = " + jA2);
        isVar.b(context, jA2);
        return jA2;
    }

    private final int b(Context context, is isVar) {
        int iB = isVar.b(context, 0) + 1;
        isVar.a(context, iB);
        return iB;
    }

    public long a() {
        return this.e;
    }

    public void a(Context context) {
        wh.p.g(context, "context");
        this.d = b(context, this.a);
        this.e = a(context, this.a);
    }

    public String b() {
        String sessionId = IronSourceUtils.getSessionId();
        wh.p.f(sessionId, "getSessionId()");
        return sessionId;
    }

    public int c() {
        return this.d;
    }
}
