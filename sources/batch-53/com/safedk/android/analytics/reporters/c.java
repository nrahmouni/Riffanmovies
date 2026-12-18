package com.safedk.android.analytics.reporters;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c {
    public static final String a = "application";
    private StackTraceElement b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f18d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19e;

    public c(StackTraceElement stackTraceElement, String str) {
        this.b = stackTraceElement;
        this.c = str;
    }

    public c(StackTraceElement stackTraceElement) {
        this.b = stackTraceElement;
        this.c = "application";
    }

    public StackTraceElement a() {
        return this.b;
    }

    public String b() {
        return this.c;
    }

    public int c() {
        return this.f19e;
    }

    public void a(int i) {
        this.f19e = i;
    }
}
