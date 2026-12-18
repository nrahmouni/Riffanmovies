package com.bytedance.sdk.component.adexpress.MY;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class rp implements NV.IlO {
    private DmF EO;
    public ea IlO;

    @NonNull
    private List<NV> MY;
    private AtomicBoolean tV = new AtomicBoolean(false);

    public void IlO() {
        this.EO.tV();
        Iterator<NV> it = this.MY.iterator();
        while (it.hasNext() && !it.next().IlO(this)) {
        }
    }

    public boolean MY(NV nv) {
        int iIndexOf = this.MY.indexOf(nv);
        return iIndexOf < this.MY.size() - 1 && iIndexOf >= 0;
    }

    public boolean EO() {
        return this.tV.get();
    }

    public rp(List<NV> list, DmF dmF) {
        this.MY = list;
        this.EO = dmF;
    }

    public ea MY() {
        return this.IlO;
    }

    public void IlO(NV nv) {
        int iIndexOf = this.MY.indexOf(nv);
        if (iIndexOf < 0) {
            return;
        }
        do {
            iIndexOf++;
            if (iIndexOf >= this.MY.size()) {
                return;
            }
        } while (!this.MY.get(iIndexOf).IlO(this));
    }

    public void IlO(ea eaVar) {
        this.IlO = eaVar;
    }

    public void IlO(boolean z) {
        this.tV.getAndSet(z);
    }
}
