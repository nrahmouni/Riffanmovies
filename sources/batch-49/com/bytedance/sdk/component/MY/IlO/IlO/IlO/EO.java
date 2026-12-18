package com.bytedance.sdk.component.MY.IlO.IlO.IlO;

import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.rp;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EO implements com.bytedance.sdk.component.MY.IlO.lEW.IlO {
    public int EO = 0;
    public List<com.bytedance.sdk.component.MY.IlO.lEW> IlO;
    public rp MY;

    @Override // com.bytedance.sdk.component.MY.IlO.lEW.IlO
    public rp IlO() {
        return this.MY;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.lEW.IlO
    public bWL IlO(rp rpVar) throws IOException {
        this.MY = rpVar;
        int i = this.EO + 1;
        this.EO = i;
        if (i >= this.IlO.size()) {
            return null;
        }
        return this.IlO.get(this.EO).IlO(this);
    }

    public EO(List<com.bytedance.sdk.component.MY.IlO.lEW> list, rp rpVar) {
        this.IlO = list;
        this.MY = rpVar;
    }
}
