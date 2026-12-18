package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.inmobi.media.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class C0026k {
    public int a;
    public int b;
    public String c;
    public final WeakReference d;
    public final HashSet e;
    public final String f;
    public final ArrayList g;
    public final Set h;

    public C0026k(String str, Set set, s1 s1Var, String str2, int i) {
        str2 = (i & 16) != 0 ? null : str2;
        wh.p.g(str, "batchId");
        wh.p.g(set, "rawAssets");
        wh.p.g(s1Var, "listener");
        this.d = new WeakReference(s1Var);
        this.g = new ArrayList();
        this.e = new HashSet();
        this.h = set;
        this.f = str2;
    }

    public final String toString() {
        return "AdAssetBatch{rawAssets=" + this.h + ", batchDownloadSuccessCount=" + this.a + ", batchDownloadFailureCount=" + this.b + '}';
    }
}
