package com.bytedance.sdk.component.MY.IlO.MY;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class vCE {
    public static Cc IlO;
    public static long MY;

    public static Cc IlO() {
        synchronized (vCE.class) {
            Cc cc = IlO;
            if (cc == null) {
                return new Cc();
            }
            IlO = cc.vCE;
            cc.vCE = null;
            MY -= 8192;
            return cc;
        }
    }

    private vCE() {
    }

    public static void IlO(Cc cc) {
        if (cc.vCE == null && cc.Bc == null) {
            if (cc.tV) {
                return;
            }
            synchronized (vCE.class) {
                long j = MY;
                if (j + 8192 > 65536) {
                    return;
                }
                MY = j + 8192;
                cc.vCE = IlO;
                cc.EO = 0;
                cc.MY = 0;
                IlO = cc;
                return;
            }
        }
        throw new IllegalArgumentException();
    }
}
