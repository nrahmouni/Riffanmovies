package j3;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: PlaybackParameters.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class k0 {
    public static final k0 e = new k0(1.0f);
    public final float a;
    public final float b;
    public final boolean c;
    public final int d;

    public k0(float f) {
        this(f, 1.0f, false);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k0.class != obj.getClass()) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.a == k0Var.a && this.b == k0Var.b && this.c == k0Var.c;
    }

    public k0(float f, float f2) {
        this(f, f2, false);
    }

    public long a(long j2) {
        return j2 * ((long) this.d);
    }

    public int hashCode() {
        return ((((527 + Float.floatToRawIntBits(this.a)) * 31) + Float.floatToRawIntBits(this.b)) * 31) + (this.c ? 1 : 0);
    }

    public k0(float f, float f2, boolean z) {
        e5.a.a(f > 0.0f);
        e5.a.a(f2 > 0.0f);
        this.a = f;
        this.b = f2;
        this.c = z;
        this.d = Math.round(f * 1000.0f);
    }
}
