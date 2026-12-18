package com.applovin.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class l1 {
    private final long a;
    private final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f50c;
    private String d;

    public Object a() {
        return this.b;
    }

    public long b() {
        return this.a;
    }

    public String c() {
        String str = this.f50c;
        return str != null ? str : "Unknown";
    }

    public String d() {
        String str = this.d;
        return str != null ? str : "Unknown";
    }

    public l1(Object obj, long j) {
        String label;
        this.b = obj;
        this.a = j;
        if (obj instanceof com.applovin.impl.sdk.ad.b) {
            com.applovin.impl.sdk.ad.b bVar = (com.applovin.impl.sdk.ad.b) obj;
            if (bVar.getAdZone().d() != null) {
                label = bVar.getAdZone().d().getLabel();
            } else {
                label = null;
            }
            this.f50c = label;
            this.d = "AppLovin";
            return;
        }
        if (obj instanceof q2) {
            q2 q2Var = (q2) obj;
            this.f50c = q2Var.getFormat().getLabel();
            this.d = q2Var.getNetworkName();
        }
    }
}
