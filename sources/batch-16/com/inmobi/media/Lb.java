package com.inmobi.media;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Lb {
    public static final Lb a = new Lb();
    public static String b = null;
    public static String c = "dir";

    public static final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c = str;
    }

    public static /* synthetic */ void b() {
    }

    public static final void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        b = str;
    }

    @VisibleForTesting
    public static final String c() {
        return "10.8.3";
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void g() {
    }

    public static final String d() {
        return c;
    }

    public static final String f() {
        return b;
    }

    public static final String a() {
        return !TextUtils.isEmpty("") ? "pr-SAND-10.8.3-20250505-" : "pr-SAND-10.8.3-20250505";
    }

    public final boolean b(Context context) {
        wh.p.g(context, "context");
        ConcurrentHashMap concurrentHashMap = e6.b;
        e6 e6VarA = d6.a(context, "sdk_version_store");
        wh.p.g("db_deletion_failed", "key");
        return e6VarA.a.getBoolean("db_deletion_failed", false);
    }

    public final String a(Context context) {
        wh.p.g(context, "context");
        ConcurrentHashMap concurrentHashMap = e6.b;
        e6 e6VarA = d6.a(context, "sdk_version_store");
        wh.p.g("sdk_version", "key");
        return e6VarA.a.getString("sdk_version", null);
    }

    public final void a(Context context, String str) {
        wh.p.g(context, "context");
        ConcurrentHashMap concurrentHashMap = e6.b;
        e6.a(d6.a(context, "sdk_version_store"), "sdk_version", str, false, 4, null);
    }

    public final void a(Context context, boolean z) {
        wh.p.g(context, "context");
        ConcurrentHashMap concurrentHashMap = e6.b;
        e6.a(d6.a(context, "sdk_version_store"), "db_deletion_failed", z, false, 4, null);
    }
}
