package com.fyber.inneractive.sdk.flow.endcard;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.network.E;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m implements E {
    public final p a;
    public final /* synthetic */ o b;

    public m(o oVar, p pVar) {
        this.b = oVar;
        this.a = pVar;
    }

    public final void a(Object obj, Exception exc, boolean z) {
        String str = (String) obj;
        if (str == null || exc != null) {
            o oVar = this.b;
            p pVar = this.a;
            oVar.getClass();
            if (TextUtils.isEmpty(pVar.j)) {
                oVar.a(exc, z);
                return;
            }
            return;
        }
        o oVar2 = this.b;
        if (oVar2.i != null) {
            for (String str2 : oVar2.j) {
                oVar2.i.getClass();
            }
        }
        oVar2.j.clear();
        p pVar2 = this.a;
        pVar2.j = str;
        this.b.getClass();
        if (TextUtils.isEmpty(pVar2.e) || TextUtils.isEmpty(pVar2.j) || pVar2.f) {
            return;
        }
        pVar2.e();
    }
}
