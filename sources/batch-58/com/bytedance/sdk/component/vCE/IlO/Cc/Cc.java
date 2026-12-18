package com.bytedance.sdk.component.vCE.IlO.Cc;

import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class Cc implements Comparable<Cc>, Runnable {
    private String EO;
    private int IlO = 5;
    private String MY = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    public void IlO(int i) {
        this.IlO = i;
    }

    public int IlO() {
        return this.IlO;
    }

    public Cc(String str) {
        this.EO = str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public int compareTo(Cc cc) {
        if (IlO() < cc.IlO()) {
            return 1;
        }
        return IlO() >= cc.IlO() ? -1 : 0;
    }
}
