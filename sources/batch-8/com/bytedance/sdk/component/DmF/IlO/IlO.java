package com.bytedance.sdk.component.DmF.IlO;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class IlO {
    private static volatile IlO MY;
    private volatile MY IlO;

    private IlO() {
    }

    public static IlO IlO() {
        if (MY == null) {
            synchronized (IlO.class) {
                if (MY == null) {
                    MY = new IlO();
                }
            }
        }
        return MY;
    }

    public MY MY() {
        return this.IlO;
    }

    public void IlO(MY my) {
        this.IlO = my;
    }
}
