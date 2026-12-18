package com.bytedance.sdk.component.lEW;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class lEW implements Comparable<lEW>, Runnable {
    private int IlO;
    private String MY;

    public lEW(String str, int i) {
        this.IlO = 0;
        this.IlO = i == 0 ? 5 : i;
        this.MY = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(lEW lew) {
        if (getPriority() < lew.getPriority()) {
            return 1;
        }
        return getPriority() >= lew.getPriority() ? -1 : 0;
    }

    public String getName() {
        return this.MY;
    }

    public int getPriority() {
        return this.IlO;
    }

    public void setPriority(int i) {
        this.IlO = i;
    }

    public lEW(String str) {
        this.IlO = 5;
        this.MY = str;
    }
}
