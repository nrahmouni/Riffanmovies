package com.bytedance.sdk.openadsdk.kBB.IlO;

import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class EO {
    public static String EO = "engaged_view";
    public static boolean IlO = false;
    public static int MY = 6;

    public static void IlO(oeT oet) {
        MY myEO = EO(oet);
        if (myEO == null) {
            return;
        }
        myEO.IlO();
    }

    private static MY EO(oeT oet) {
        if (oet == null || !oet.CL()) {
            return null;
        }
        return oet.Yq();
    }

    public static void IlO(oeT oet, int i) {
        MY myEO = EO(oet);
        if (myEO == null || myEO.EO()) {
            return;
        }
        myEO.IlO(i);
    }

    public static void MY(oeT oet) {
        MY myEO = EO(oet);
        if (myEO == null) {
            return;
        }
        myEO.MY();
    }

    public static void IlO(oeT oet, boolean z) {
        MY myEO = EO(oet);
        if (myEO == null || myEO.EO()) {
            return;
        }
        myEO.IlO(z);
        myEO.IlO(z ? 4 : 8);
    }
}
