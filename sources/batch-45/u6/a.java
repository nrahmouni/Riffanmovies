package u6;

import w5.j;

/* JADX INFO: compiled from: AlignmentPattern.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a extends j {
    public final float c;

    public a(float f, float f2, float f3) {
        super(f, f2);
        this.c = f3;
    }

    public boolean f(float f, float f2, float f3) {
        if (Math.abs(f2 - d()) > f || Math.abs(f3 - c()) > f) {
            return false;
        }
        float fAbs = Math.abs(f - this.c);
        if (fAbs > 1.0f && fAbs > this.c) {
            return false;
        }
        return true;
    }

    public a g(float f, float f2, float f3) {
        return new a((c() + f2) / 2.0f, (d() + f) / 2.0f, (this.c + f3) / 2.0f);
    }
}
