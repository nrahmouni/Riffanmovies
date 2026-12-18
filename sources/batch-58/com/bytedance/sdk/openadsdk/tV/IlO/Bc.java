package com.bytedance.sdk.openadsdk.tV.IlO;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
class Bc implements com.bytedance.sdk.component.vCE.IlO.Cc.EO {
    private final com.bytedance.sdk.component.Bc.MY.MY IlO;

    @Override // com.bytedance.sdk.component.vCE.IlO.Cc.EO
    public void IlO(String str) {
        this.IlO.MY(str);
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.Cc.EO
    public void IlO(String str, String str2) {
        this.IlO.MY(str, str2);
    }

    public Bc() {
        com.bytedance.sdk.component.Bc.MY.MY myEO = com.bytedance.sdk.openadsdk.cL.Bc.IlO().MY().EO();
        this.IlO = myEO;
        myEO.IlO(7);
        myEO.IlO("track_url");
    }

    @Override // com.bytedance.sdk.component.vCE.IlO.Cc.EO
    public com.bytedance.sdk.component.vCE.IlO.Cc.tV IlO() {
        return new DmF(this.IlO.IlO());
    }
}
