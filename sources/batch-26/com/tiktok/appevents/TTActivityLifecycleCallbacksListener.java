package com.tiktok.appevents;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import com.tiktok.TikTokBusinessSdk;
import sb.a;
import sb.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
class TTActivityLifecycleCallbacksListener extends TTLifeCycleCallbacksAdapter {
    public static final a d = new a(TTActivityLifecycleCallbacksListener.class.getCanonicalName(), TikTokBusinessSdk.a());
    public boolean a;
    public long b;
    public long c;

    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        throw null;
    }

    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        throw null;
    }

    public void onPause(@NonNull LifecycleOwner lifecycleOwner) {
        b(this.b);
        this.c = System.currentTimeMillis();
        throw null;
    }

    public void onResume(@NonNull LifecycleOwner lifecycleOwner) {
        if (this.a) {
            a(this.c);
            this.b = System.currentTimeMillis();
            throw null;
        }
    }

    public final void a(@NonNull long j) {
        try {
            b.a(Long.valueOf(j)).put("latency", System.currentTimeMillis() - j);
            throw null;
        } catch (Exception unused) {
        }
    }

    public final void b(@NonNull long j) {
        try {
            b.a(Long.valueOf(j)).put("latency", System.currentTimeMillis() - j);
            throw null;
        } catch (Exception unused) {
        }
    }
}
