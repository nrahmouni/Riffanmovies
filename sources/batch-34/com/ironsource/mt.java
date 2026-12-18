package com.ironsource;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class mt implements f8 {
    public static final a d = new a(null);
    public static final int e = -1;
    public static final long f = -1;
    private final Context a;
    private final String b;
    private final ci c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public mt(Context context, String str, ci ciVar) {
        wh.p.g(context, "context");
        wh.p.g(str, "baseName");
        wh.p.g(ciVar, "sdkSharedPref");
        this.a = context;
        this.b = str;
        this.c = ciVar;
    }

    public /* synthetic */ mt(Context context, String str, ci ciVar, int i, wh.i iVar) {
        this(context, str, (i & 4) != 0 ? new ls() : ciVar);
    }

    private final Integer a(Integer num) {
        if (num != null && num.intValue() == -1) {
            return null;
        }
        return num;
    }

    private final Long a(Long l) {
        if (l != null && l.longValue() == -1) {
            return null;
        }
        return l;
    }

    public Long a(String str) {
        wh.p.g(str, "identifier");
        return a(Long.valueOf(this.c.b(this.a, new nt(str, this.b + ".show_count_threshold").a(), -1L)));
    }

    public void a(String str, int i) {
        wh.p.g(str, "identifier");
        this.c.a(this.a, new nt(str, this.b + ".show_count_show_counter").a(), i);
    }

    public void a(String str, long j) {
        wh.p.g(str, "identifier");
        this.c.a(this.a, new nt(str, this.b + ".show_count_threshold").a(), j);
    }

    public Long b(String str) {
        wh.p.g(str, "identifier");
        return a(Long.valueOf(this.c.b(this.a, new nt(str, this.b + ".pacing_last_show_time").a(), -1L)));
    }

    public void b(String str, long j) {
        wh.p.g(str, "identifier");
        this.c.a(this.a, new nt(str, this.b + ".pacing_last_show_time").a(), j);
    }

    public Integer c(String str) {
        wh.p.g(str, "identifier");
        return a(Integer.valueOf(this.c.b(this.a, new nt(str, this.b + ".show_count_show_counter").a(), -1)));
    }
}
