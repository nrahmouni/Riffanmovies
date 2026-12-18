package com.bytedance.adsdk.ugeno.tV.IlO;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class MY implements EO {
    private List<tV> IlO = new CopyOnWriteArrayList();

    public void IlO(tV tVVar) {
        this.IlO.add(tVVar);
    }

    public void IlO(String str) {
        if (this.IlO.isEmpty()) {
            return;
        }
        Iterator<tV> it = this.IlO.iterator();
        while (it.hasNext()) {
            it.next().IlO(str);
        }
    }
}
