package com.fyber.inneractive.sdk.config;

import android.content.Context;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class M implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ C0024w b;

    public M(Context context, C0024w c0024w) {
        this.a = context;
        this.b = c0024w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        if (InneractiveAdManager.isCurrentUserAChild()) {
            return;
        }
        try {
            N.a(this.a, this.b);
            C0023v c0023v = AbstractC0022u.a.b;
            if (c0023v != null) {
                str = c0023v.a;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                AbstractC0016n.a(this.a, this.b);
            }
        } catch (Throwable th) {
            IAlog.b("SDK internal error: Make sure that Google Play Services for Mobile Ads is added to the compile dependencies of your project" + th.toString(), new Object[0]);
        }
    }
}
