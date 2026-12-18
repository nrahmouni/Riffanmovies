package j3;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: MediaPeriodInfo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class h0 {
    public final i4.r.a a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f92g;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h0.class != obj.getClass()) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.b == h0Var.b && this.c == h0Var.c && this.d == h0Var.d && this.e == h0Var.e && this.f == h0Var.f && this.f92g == h0Var.f92g && e5.h0.c(this.a, h0Var.a);
    }

    public h0 a(long j2) {
        return j2 == this.c ? this : new h0(this.a, this.b, j2, this.d, this.e, this.f, this.f92g);
    }

    public h0 b(long j2) {
        return j2 == this.b ? this : new h0(this.a, j2, this.c, this.d, this.e, this.f, this.f92g);
    }

    public int hashCode() {
        return ((((((((((((527 + this.a.hashCode()) * 31) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.f92g ? 1 : 0);
    }

    public h0(i4.r.a aVar, long j2, long j4, long j5, long j6, boolean z, boolean z2) {
        this.a = aVar;
        this.b = j2;
        this.c = j4;
        this.d = j5;
        this.e = j6;
        this.f = z;
        this.f92g = z2;
    }
}
