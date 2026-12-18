package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class K8 implements Comparable<K8> {
    public final int A00;
    public final C0051Jz A01;

    public K8(int i, C0051Jz c0051Jz) {
        this.A00 = i;
        this.A01 = c0051Jz;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final int compareTo(K8 k8) {
        return Integer.compare(this.A00, k8.A00);
    }
}
