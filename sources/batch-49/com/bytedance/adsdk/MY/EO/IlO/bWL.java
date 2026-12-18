package com.bytedance.adsdk.MY.EO.IlO;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
abstract class bWL<V, O> implements hp<V, O> {
    public final List<com.bytedance.adsdk.MY.Bc.IlO<V>> IlO;

    @Override // com.bytedance.adsdk.MY.EO.IlO.hp
    public List<com.bytedance.adsdk.MY.Bc.IlO<V>> EO() {
        return this.IlO;
    }

    @Override // com.bytedance.adsdk.MY.EO.IlO.hp
    public boolean MY() {
        return this.IlO.isEmpty() || (this.IlO.size() == 1 && this.IlO.get(0).Cc());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.IlO.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.IlO.toArray()));
        }
        return sb.toString();
    }

    public bWL(List<com.bytedance.adsdk.MY.Bc.IlO<V>> list) {
        this.IlO = list;
    }
}
