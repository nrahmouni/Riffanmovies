package i4;

import j3.u0;

/* JADX INFO: compiled from: ForwardingTimeline.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class m extends u0 {
    public final u0 b;

    @Override // j3.u0
    public int a(boolean z) {
        return this.b.a(z);
    }

    @Override // j3.u0
    public int c(boolean z) {
        return this.b.c(z);
    }

    @Override // j3.u0
    public int e(int i, int i2, boolean z) {
        return this.b.e(i, i2, z);
    }

    @Override // j3.u0
    public int i() {
        return this.b.i();
    }

    @Override // j3.u0
    public int l(int i, int i2, boolean z) {
        return this.b.l(i, i2, z);
    }

    @Override // j3.u0
    public int p() {
        return this.b.p();
    }

    public m(u0 u0Var) {
        this.b = u0Var;
    }
}
