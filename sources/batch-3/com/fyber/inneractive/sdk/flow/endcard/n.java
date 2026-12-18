package com.fyber.inneractive.sdk.flow.endcard;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.network.E;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n implements E {
    public final p a;
    public final /* synthetic */ o b;

    public n(o oVar, p pVar) {
        this.b = oVar;
        this.a = pVar;
    }

    public final void a(Object obj, Exception exc, boolean z) {
        String str = (String) obj;
        if (str == null || exc != null) {
            if (exc == null || (exc instanceof com.fyber.inneractive.sdk.network.g) || z) {
                return;
            }
            this.b.a((Throwable) exc, false);
            return;
        }
        String strConcat = str.concat("<style>body {margin: 0px; background-color: rgba(0, 0, 0, 0.0);}</style>");
        p pVar = this.a;
        pVar.e = strConcat;
        pVar.k = z;
        this.b.getClass();
        if (TextUtils.isEmpty(pVar.e) || TextUtils.isEmpty(pVar.j) || pVar.f) {
            return;
        }
        pVar.e();
    }
}
