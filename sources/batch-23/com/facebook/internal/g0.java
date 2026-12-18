package com.facebook.internal;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: ServerProtocol.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class g0 {
    public static final g0 a = new g0();
    public static final String b = g0.class.getName();

    public static final String a() {
        return "v15.0";
    }

    public static final String c() {
        return "CONNECTION_FAILURE";
    }

    public static final String b() {
        wh.v vVar = wh.v.a;
        String str = String.format("m.%s", Arrays.copyOf(new Object[]{o1.t.u()}, 1));
        wh.p.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public static final Collection<String> d() {
        return jh.s.k(new String[]{"service_disabled", "AndroidAuthKillSwitchException"});
    }

    public static final Collection<String> e() {
        return jh.s.k(new String[]{"access_denied", "OAuthAccessDeniedException"});
    }

    public static final String f() {
        wh.v vVar = wh.v.a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{o1.t.u()}, 1));
        wh.p.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public static final String g() {
        wh.v vVar = wh.v.a;
        String str = String.format("%s", Arrays.copyOf(new Object[]{o1.t.v()}, 1));
        wh.p.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public static final String h() {
        wh.v vVar = wh.v.a;
        String str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{o1.t.x()}, 1));
        wh.p.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public static final String i(String str) {
        wh.p.g(str, "subdomain");
        wh.v vVar = wh.v.a;
        String str2 = String.format("https://graph.%s", Arrays.copyOf(new Object[]{str}, 1));
        wh.p.f(str2, "java.lang.String.format(format, *args)");
        return str2;
    }

    public static final String j() {
        wh.v vVar = wh.v.a;
        String str = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{o1.t.x()}, 1));
        wh.p.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public static final String k() {
        wh.v vVar = wh.v.a;
        String str = String.format("m.%s", Arrays.copyOf(new Object[]{o1.t.y()}, 1));
        wh.p.f(str, "java.lang.String.format(format, *args)");
        return str;
    }
}
