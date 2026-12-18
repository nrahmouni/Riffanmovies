package com.bytedance.sdk.component.Cc.MY;

import com.bytedance.sdk.component.Cc.Bc;
import com.bytedance.sdk.component.Cc.vCE;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EO<T> implements vCE {
    private Bc Cc;
    private T EO;
    public Map<String, String> IlO;
    private int MY;
    private String tV;

    public EO(int i, T t, String str) {
        this.MY = i;
        this.EO = t;
        this.tV = str;
    }

    @Override // com.bytedance.sdk.component.Cc.vCE
    public Bc IlO() {
        return this.Cc;
    }

    @Override // com.bytedance.sdk.component.Cc.vCE
    public Map<String, String> Cc() {
        return this.IlO;
    }

    @Override // com.bytedance.sdk.component.Cc.vCE
    public T EO() {
        return this.EO;
    }

    public void IlO(Bc bc) {
        this.Cc = bc;
    }

    @Override // com.bytedance.sdk.component.Cc.vCE
    public int MY() {
        return this.MY;
    }

    @Override // com.bytedance.sdk.component.Cc.vCE
    public String tV() {
        return this.tV;
    }

    public EO(int i, T t, String str, Map<String, String> map) {
        this(i, t, str);
        this.IlO = map;
    }
}
