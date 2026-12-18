package com.bytedance.sdk.component.Cc.Cc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class tV extends IlO {
    public String IlO() {
        return "cache_policy";
    }

    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        com.bytedance.sdk.component.Cc.MY myEs = eo.es();
        if (myEs != null) {
            if (myEs.Cc()) {
                eo.IlO(new NV());
                return;
            } else if (myEs.Bc()) {
                eo.IlO(new vCE());
                return;
            }
        }
        eo.IlO(new EV());
    }
}
