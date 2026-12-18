package com.mbridge.msdk.dycreator.error;

/* JADX INFO: compiled from: DyError.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a {
    private int a;
    private String b;

    public a(b bVar) {
        if (bVar != null) {
            this.a = bVar.b();
            this.b = bVar.c();
        }
    }

    public String toString() {
        return "DyError{errorCode=" + this.a + '}';
    }

    public a(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
