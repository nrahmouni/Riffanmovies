package com.mbridge.msdk.foundation.same.report.net;

import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.o0;

/* JADX INFO: compiled from: ReportResponseHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class b extends c<String> {
    private static final String a = "b";

    public abstract void a(String str);

    public abstract void b(String str);

    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        o0.b(a, "errorCode = " + aVar.a);
        a(com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    public void onSuccess(e<String> eVar) {
        if (eVar != null) {
            b((String) eVar.c);
        }
    }
}
