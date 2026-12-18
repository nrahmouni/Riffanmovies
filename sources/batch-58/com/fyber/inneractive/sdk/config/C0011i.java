package com.fyber.inneractive.sdk.config;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0011i {
    public final Context a;
    public WeakReference b;

    public final Context a() {
        Context context = (Context) com.fyber.inneractive.sdk.util.t.a(this.b);
        return context != null ? context : this.a;
    }

    public C0011i(Context context, Context context2) {
        C0010h c0010h = new C0010h(this);
        this.a = context2;
        if (context instanceof Activity) {
            this.b = new WeakReference(context);
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(c0010h);
        }
    }
}
