package com.fyber.inneractive.sdk.config;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InvalidAppIdException;
import com.fyber.inneractive.sdk.network.i0;
import com.fyber.inneractive.sdk.network.k0;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class B implements com.fyber.inneractive.sdk.network.E {
    public final /* synthetic */ IAConfigManager a;

    public B(IAConfigManager iAConfigManager) {
        this.a = iAConfigManager;
    }

    public final void a(Object obj, Exception exc, boolean z) {
        int i;
        H h = (H) obj;
        if (h != null) {
            if (z) {
                IAConfigManager iAConfigManager = this.a;
                IAConfigManager iAConfigManager2 = IAConfigManager.O;
                iAConfigManager.getClass();
                iAConfigManager.e = h.c;
                iAConfigManager.d = h.b;
                iAConfigManager.a = h.d;
                iAConfigManager.b = h.e;
            } else {
                IAConfigManager.P = System.currentTimeMillis();
                IAConfigManager iAConfigManager3 = this.a;
                iAConfigManager3.getClass();
                IAlog.a("Got new remote configuration from server:", new Object[0]);
                iAConfigManager3.e = h.c;
                iAConfigManager3.d = h.b;
                iAConfigManager3.a = h.d;
                iAConfigManager3.b = h.e;
            }
        } else if (exc instanceof com.fyber.inneractive.sdk.network.g) {
            IAConfigManager.P = System.currentTimeMillis();
        }
        if (z) {
            return;
        }
        IAConfigManager iAConfigManager4 = this.a;
        IAConfigManager iAConfigManager5 = IAConfigManager.O;
        if (iAConfigManager5.e != null) {
            iAConfigManager4.a(null);
        } else {
            iAConfigManager4.getClass();
            if ((exc instanceof InvalidAppIdException) || (exc instanceof FileNotFoundException) || (!(exc instanceof k0) ? !TextUtils.isEmpty(iAConfigManager4.c.trim()) : (i = ((k0) exc).a) < 400 || i >= 500)) {
                iAConfigManager4.a(new InvalidAppIdException());
            } else if (exc instanceof com.fyber.inneractive.sdk.network.b) {
                iAConfigManager4.a(exc);
            } else {
                iAConfigManager4.a(new I());
            }
        }
        if (iAConfigManager5.e != null) {
            IAConfigManager iAConfigManager6 = this.a;
            if (iAConfigManager6.C == null) {
                iAConfigManager6.C = new com.fyber.inneractive.sdk.network.V(new E(iAConfigManager6), iAConfigManager6.f, new com.fyber.inneractive.sdk.config.global.m());
            }
            i0 i0Var = ((com.fyber.inneractive.sdk.network.U) iAConfigManager6.C).f;
            if (i0Var == i0.RUNNING || i0Var == i0.QUEUED) {
                return;
            }
            iAConfigManager5.s.b(iAConfigManager6.C);
        }
    }
}
