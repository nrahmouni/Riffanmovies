package com.bytedance.adsdk.IlO;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class DmF {
    public static Object IlO(com.bytedance.adsdk.IlO.MY.IlO.IlO ilO) {
        vCE vceIlO;
        if (ilO == null || (vceIlO = IlO(ilO.IlO())) == null) {
            return null;
        }
        return vceIlO.IlO(null, ilO.MY());
    }

    public static vCE IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.hashCode();
        switch (str) {
            case "modArray":
                return new Bc();
            case "find":
                return new tV();
            case "chunk":
                return new IlO();
            case "exist":
                return new EO();
            case "translate":
                return new lEW();
            case "isDigit":
                return new Cc();
            default:
                return null;
        }
    }
}
