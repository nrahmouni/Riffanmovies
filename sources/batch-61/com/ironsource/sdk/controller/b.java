package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
import com.ironsource.sdk.utils.Logger;
import java.lang.reflect.Method;
import java.security.AccessControlException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
class b {
    private static final String b = "b";
    private final v.r a;

    public b(v.r rVar) {
        this.a = rVar;
    }

    public void a(String str) {
        v.r rVar = this.a;
        if (rVar != null) {
            rVar.c(str);
        }
    }

    public synchronized void a(String str, String str2) throws Exception {
        if (this.a == null) {
            Logger.e(b, "!!! nativeAPI == null !!!");
            return;
        }
        Method declaredMethod = v.r.class.getDeclaredMethod(str, String.class);
        if (declaredMethod.isAnnotationPresent(JavascriptInterface.class)) {
            declaredMethod.invoke(this.a, str2);
            return;
        }
        throw new AccessControlException("Trying to access a private function: " + str);
    }

    public void b(String str) {
        v.r rVar = this.a;
        if (rVar != null) {
            rVar.d(str);
        }
    }
}
