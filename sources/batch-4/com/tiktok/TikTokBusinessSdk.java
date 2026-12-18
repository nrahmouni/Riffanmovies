package com.tiktok;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class TikTokBusinessSdk {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static Boolean b = Boolean.TRUE;
    public static String c = "v1.2";
    public static String d = "analytics.us.tiktok.com";
    public static LogLevel e = LogLevel.INFO;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static AtomicBoolean f16f = new AtomicBoolean(false);
    public static AtomicBoolean g = new AtomicBoolean(false);
    public static AtomicBoolean h = new AtomicBoolean(false);
    public static String i = "";
    public static final String j = UUID.randomUUID().toString();

    public enum LogLevel {
        NONE,
        INFO,
        WARN,
        DEBUG;

        public boolean log() {
            return this != NONE;
        }
    }

    public static LogLevel a() {
        return e;
    }
}
