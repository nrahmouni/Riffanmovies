package j3;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: SeekParameters.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class s0 {
    public static final s0 c;
    public static final s0 d;
    public static final s0 e;
    public static final s0 f;
    public static final s0 g;
    public final long a;
    public final long b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s0.class != obj.getClass()) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.a == s0Var.a && this.b == s0Var.b;
    }

    static {
        s0 s0Var = new s0(0L, 0L);
        c = s0Var;
        d = new s0(Long.MAX_VALUE, Long.MAX_VALUE);
        e = new s0(Long.MAX_VALUE, 0L);
        f = new s0(0L, Long.MAX_VALUE);
        g = s0Var;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }

    public s0(long j2, long j4) {
        boolean z;
        if (j2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        e5.a.a(z);
        e5.a.a(j4 >= 0);
        this.a = j2;
        this.b = j4;
    }
}
