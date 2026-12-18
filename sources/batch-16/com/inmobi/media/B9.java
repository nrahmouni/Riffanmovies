package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.internal.ads.zzbch$zzq;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class B9 {
    public static final void a(AdConfig.OmidConfig omidConfig, int i, l9 l9Var, int i2) {
        byte[] bArr;
        wh.p.g(omidConfig, "$omidConfig");
        wh.p.g(l9Var, "$mNetworkRequest");
        Context contextD = Kb.d();
        if (contextD == null) {
            return;
        }
        if ((System.currentTimeMillis() / ((long) zzbch$zzq.zzf)) - new U9(contextD, "omid_js_store").b() > omidConfig.getExpiry()) {
            int i3 = 0;
            while (i3 <= i) {
                wh.p.f("B9", "TAG");
                wh.p.g(l9Var, "mRequest");
                m9 m9VarB = l9Var.b();
                Context contextD2 = Kb.d();
                if (m9VarB.b()) {
                    wh.p.f("B9", "TAG");
                    i3++;
                    if (i3 > i) {
                        return;
                    } else {
                        try {
                            Thread.sleep(((long) i2) * 1000);
                        } catch (InterruptedException unused) {
                        }
                    }
                } else if (contextD2 != null) {
                    U9 u9 = new U9(contextD2, "omid_js_store");
                    Map map = m9VarB.e;
                    String strA = null;
                    List list = map != null ? (List) map.get("Content-Encoding") : null;
                    if (wh.p.b(list != null ? (String) list.get(0) : null, "gzip")) {
                        wh.p.f("B9", "TAG");
                        boolean z = p9.a;
                        byte[] bArr2 = m9VarB.b;
                        if (bArr2 == null || bArr2.length == 0) {
                            bArr = new byte[0];
                        } else {
                            wh.p.d(bArr2);
                            bArr = new byte[bArr2.length];
                            byte[] bArr3 = m9VarB.b;
                            wh.p.d(bArr3);
                            System.arraycopy(bArr3, 0, bArr, 0, bArr3.length);
                        }
                        byte[] bArrA = p9.a(bArr);
                        if (bArrA != null) {
                            try {
                                String str = new String(bArrA, fi.c.b);
                                wh.p.f("B9", "TAG");
                                strA = str;
                            } catch (UnsupportedEncodingException unused2) {
                                wh.p.f("B9", "TAG");
                            }
                        }
                    } else {
                        wh.p.f("B9", "TAG");
                        strA = m9VarB.a();
                    }
                    if (strA != null) {
                        u9.b("omid_js_string", strA);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static void a(AdConfig.OmidConfig omidConfig) {
        wh.p.g(omidConfig, "omidConfig");
        String url = omidConfig.getUrl();
        int maxRetries = omidConfig.getMaxRetries();
        int retryInterval = omidConfig.getRetryInterval();
        if (url == null) {
            wh.p.f("B9", "TAG");
            return;
        }
        l9 l9Var = new l9(url, null);
        l9Var.x = false;
        l9Var.t = false;
        l9Var.u = false;
        ((ScheduledThreadPoolExecutor) m4.b.getValue()).submit(new z6.c(omidConfig, maxRetries, l9Var, retryInterval));
    }
}
