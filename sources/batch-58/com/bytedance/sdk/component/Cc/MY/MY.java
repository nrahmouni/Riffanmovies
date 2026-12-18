package com.bytedance.sdk.component.Cc.MY;

import com.bytedance.sdk.component.Cc.Cc;
import com.bytedance.sdk.component.Cc.bWL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MY implements Cc {
    private boolean EO;
    private String IlO;
    private boolean MY;
    private bWL tV;

    @Override // com.bytedance.sdk.component.Cc.Cc
    public boolean EO() {
        return this.EO;
    }

    @Override // com.bytedance.sdk.component.Cc.Cc
    public String IlO() {
        return this.IlO;
    }

    @Override // com.bytedance.sdk.component.Cc.Cc
    public boolean MY() {
        return this.MY;
    }

    public MY(String str, boolean z, boolean z2, bWL bwl) {
        this.IlO = str;
        this.MY = z;
        this.EO = z2;
        this.tV = bwl;
    }
}
