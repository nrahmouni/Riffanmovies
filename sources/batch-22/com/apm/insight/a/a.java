package com.apm.insight.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.b.i;
import com.apm.insight.runtime.m;

/* JADX INFO: compiled from: AlogUploadManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class a implements ICrashCallback {
    private static volatile a d;
    private volatile String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile i.a f18b;
    private volatile i.a c;
    private volatile boolean e = false;

    public static a a() {
        if (d == null) {
            synchronized (a.class) {
                if (d == null) {
                    d = new a();
                }
            }
        }
        return d;
    }

    public void onCrash(@NonNull CrashType crashType, @Nullable String str, @Nullable Thread thread) {
        crashType.equals(CrashType.NATIVE);
    }

    private a() {
    }

    public final void a(String str, i.a aVar, i.a aVar2) {
        this.a = str;
        this.f18b = aVar;
        this.c = aVar2;
        if (this.e) {
            return;
        }
        this.e = true;
        m.a().a(new Runnable() { // from class: com.apm.insight.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }
}
