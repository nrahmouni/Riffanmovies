package com.fyber.inneractive.sdk.web;

import android.os.Handler;
import android.os.Looper;
import com.fyber.inneractive.sdk.util.RunnableC0011d;
import com.fyber.inneractive.sdk.util.RunnableC0012e;
import com.fyber.inneractive.sdk.util.ThreadFactoryC0009b;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.web.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C0037e {
    public RunnableC0012e c;
    public RunnableC0011d d;
    public final /* synthetic */ String g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;
    public final /* synthetic */ AbstractC0041i l;
    public Handler b = null;
    public final Object e = new Object();
    public boolean f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f263a = Executors.newSingleThreadExecutor(new ThreadFactoryC0009b());

    public C0037e(j0 j0Var, String str, boolean z, String str2, String str3, String str4) {
        this.l = j0Var;
        this.g = str;
        this.h = z;
        this.i = str2;
        this.j = str3;
        this.k = str4;
    }

    public final Handler a() {
        if (this.b == null) {
            synchronized (this.e) {
                this.b = new Handler(Looper.getMainLooper());
            }
        }
        return this.b;
    }
}
