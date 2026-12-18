package com.bytedance.sdk.component.Bc.EO;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class EO {
    private IlO IlO;
    private MY MY;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Bc.EO.EO$EO, reason: collision with other inner class name */
    public static class C0007EO {
        private static final EO IlO = new EO();
    }

    public enum IlO {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    public interface MY {
    }

    private EO() {
        this.IlO = IlO.OFF;
        this.MY = new com.bytedance.sdk.component.Bc.EO.MY();
    }

    public static void IlO(IlO ilO) {
        synchronized (EO.class) {
            C0007EO.IlO.IlO = ilO;
        }
    }
}
