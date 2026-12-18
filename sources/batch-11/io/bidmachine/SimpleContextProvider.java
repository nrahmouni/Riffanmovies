package io.bidmachine;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: compiled from: SimpleContextProvider.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SimpleContextProvider implements ContextProvider {
    private final Context applicationContext;

    public SimpleContextProvider(Context context) {
        wh.p.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        wh.p.f(applicationContext, "context.applicationContext");
        this.applicationContext = applicationContext;
    }

    public Context getApplicationContext() {
        return this.applicationContext;
    }

    public Context getContext() {
        return this.applicationContext;
    }

    public Activity getActivity() {
        return n1.getTopActivity();
    }
}
