package com.safedk.android.analytics;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a extends Thread {
    private static final String a = "ANRDetector";
    private static final int b = 5000;
    private static final Set<String> c = new HashSet(Arrays.asList("com.android.internal.os.RuntimeInit$UncaughtHandler.uncaughtException", "com.android.internal.os.RuntimeInit$KillApplicationHandler.uncaughtException"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f8d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f9e;
    private int f;
    private Handler g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.safedk.android.analytics.reporters.a f10h;
    private String i;
    private boolean j;
    private final Runnable k;

    public a(Context context) {
        this(context, 5000, false);
    }

    public a(Context context, boolean z) {
        this(context, 5000, z);
    }

    public a(Context context, int i, boolean z) {
        this.f8d = 0;
        this.k = new Runnable() { // from class: com.safedk.android.analytics.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.f8d = (a.this.f8d + 1) % Integer.MAX_VALUE;
            }
        };
        this.f9e = context;
        this.f = i;
        this.j = z;
        this.g = new Handler(Looper.getMainLooper());
        this.f10h = new com.safedk.android.analytics.reporters.a(context);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
    }

    private StackTraceElement[] a() {
        return Looper.getMainLooper().getThread().getStackTrace();
    }

    private static String a(StackTraceElement[] stackTraceElementArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                messageDigest.update(stackTraceElement.toString().getBytes());
            }
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (NoSuchAlgorithmException e2) {
            return null;
        }
    }
}
