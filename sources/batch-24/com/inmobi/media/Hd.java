package com.inmobi.media;

import android.content.Context;
import com.safedk.android.internal.partials.InMobiNetworkBridge;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Hd {
    public final l9 a;
    public final n2 b;
    public Gd c;

    public Hd(l9 l9Var, n2 n2Var) {
        wh.p.g(l9Var, "mNetworkRequest");
        wh.p.g(n2Var, "mWebViewClient");
        this.a = l9Var;
        this.b = n2Var;
    }

    public final void a() {
        try {
            Context contextD = Kb.d();
            if (contextD != null) {
                Gd gd = new Gd(contextD);
                gd.setWebViewClient(this.b);
                gd.getSettings().setJavaScriptEnabled(true);
                gd.getSettings().setCacheMode(2);
                this.c = gd;
            }
            Gd gd2 = this.c;
            if (gd2 != null) {
                String strD = this.a.d();
                l9 l9Var = this.a;
                boolean z = p9.a;
                p9.a(l9Var.i);
                InMobiNetworkBridge.webviewLoadUrl(gd2, strD, l9Var.i);
            }
        } catch (Exception unused) {
            wh.p.f("Hd", "TAG");
        }
    }
}
