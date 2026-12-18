package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class yo {
    private final boolean a;
    private final int b;

    public yo() {
        this(false, 0, 3, null);
    }

    public yo(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    public /* synthetic */ yo(boolean z, int i, int i2, wh.i iVar) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 805306368 : i);
    }

    public static /* synthetic */ yo a(yo yoVar, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = yoVar.a;
        }
        if ((i2 & 2) != 0) {
            i = yoVar.b;
        }
        return yoVar.a(z, i);
    }

    public final yo a(boolean z, int i) {
        return new yo(z, i);
    }

    public final boolean a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.b;
    }

    public final boolean d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yo)) {
            return false;
        }
        yo yoVar = (yo) obj;
        return this.a == yoVar.a && this.b == yoVar.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + Integer.hashCode(this.b);
    }

    public String toString() {
        return "OpenUrlConfigurations(isImmersive=" + this.a + ", flags=" + this.b + ')';
    }
}
