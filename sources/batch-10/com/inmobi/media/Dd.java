package com.inmobi.media;

import android.webkit.WebResourceResponse;
import java.net.URLDecoder;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class Dd {
    public static WebResourceResponse a(String str, f5 f5Var) {
        String strDecode;
        wh.p.g(str, "urlRaw");
        if (f5Var != null) {
            ((g5) f5Var).c("IMResourceCacheManager", g0.a("shouldInterceptRequest ", str));
        }
        try {
            strDecode = URLDecoder.decode(fi.b0.e1(str).toString(), "UTF-8");
        } catch (Exception unused) {
            strDecode = null;
        }
        if (strDecode == null) {
            return null;
        }
        wh.p.g(strDecode, "url");
        if (fi.b0.U(strDecode, "inmobicache=true", false, 2, null)) {
            return Fd.a.a(strDecode, f5Var);
        }
        if (f5Var != null) {
            ((g5) f5Var).a("IMResourceCacheManager", "Cache is not enabled for URL: ".concat(strDecode));
        }
        return null;
    }
}
