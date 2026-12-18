package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class A5 {
    private final boolean GPID;

    public A5() {
        this(false, 1, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A5) && this.GPID == ((A5) obj).GPID;
    }

    public A5(boolean z) {
        this.GPID = z;
    }

    public final boolean a() {
        return this.GPID;
    }

    public final int hashCode() {
        boolean z = this.GPID;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public final String toString() {
        return "IncludeIdParams(GPID=" + this.GPID + ')';
    }

    public /* synthetic */ A5(boolean z, int i, wh.i iVar) {
        this((i & 1) != 0 ? true : z);
    }
}
