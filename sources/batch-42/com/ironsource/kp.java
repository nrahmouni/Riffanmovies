package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class kp {
    private lp a;
    private long b;
    private boolean c;

    public kp() {
        this(false, 1, null);
    }

    public kp(boolean z) {
        this.c = z;
    }

    public /* synthetic */ kp(boolean z, int i, wh.i iVar) {
        this((i & 1) != 0 ? false : z);
    }

    public final lp a() {
        return this.a;
    }

    public final void a(lp lpVar) {
        this.a = lpVar;
    }

    public final void a(boolean z) {
        this.c = z;
        if (!z) {
            lp lpVar = this.a;
            if (lpVar != null) {
                lpVar.b(this);
                return;
            }
            return;
        }
        this.b = System.currentTimeMillis();
        lp lpVar2 = this.a;
        if (lpVar2 != null) {
            lpVar2.a(this);
        }
    }

    public abstract String b();

    public final long c() {
        return this.b;
    }

    public final boolean d() {
        return this.c;
    }
}
