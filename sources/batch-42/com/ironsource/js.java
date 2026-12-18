package com.ironsource;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class js implements is {
    private final ci a;

    public static final class a {
        public static final a a = new a();
        public static final String b = "sessionNumber";
        public static final String c = "firstSessionTimestamp";

        private a() {
        }
    }

    public js() {
        this(null, 1, null);
    }

    public js(ci ciVar) {
        wh.p.g(ciVar, "sdkSharedPref");
        this.a = ciVar;
    }

    public /* synthetic */ js(ci ciVar, int i, wh.i iVar) {
        this((i & 1) != 0 ? new ls() : ciVar);
    }

    @Override // com.ironsource.rr
    public long a(Context context, long j) {
        wh.p.g(context, "context");
        return this.a.b(context, a.c, j);
    }

    @Override // com.ironsource.ks
    public void a(Context context, int i) {
        wh.p.g(context, "context");
        this.a.a(context, a.b, i);
    }

    @Override // com.ironsource.ks
    public int b(Context context, int i) {
        wh.p.g(context, "context");
        return this.a.b(context, a.b, i);
    }

    @Override // com.ironsource.rr
    public void b(Context context, long j) {
        wh.p.g(context, "context");
        this.a.a(context, a.c, j);
    }
}
