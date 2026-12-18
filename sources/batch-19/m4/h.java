package m4;

import android.net.Uri;
import androidx.annotation.Nullable;
import e5.f0;

/* JADX INFO: compiled from: RangedUri.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class h {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && this.b == hVar.b && this.c.equals(hVar.c);
    }

    public Uri b(String str) {
        return f0.d(str, this.c);
    }

    public String c(String str) {
        return f0.c(str, this.c);
    }

    public int hashCode() {
        if (this.d == 0) {
            this.d = ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c.hashCode();
        }
        return this.d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.c + ", start=" + this.a + ", length=" + this.b + ")";
    }

    public h(@Nullable String str, long j2, long j4) {
        this.c = str == null ? "" : str;
        this.a = j2;
        this.b = j4;
    }

    @Nullable
    public h a(@Nullable h hVar, String str) {
        String strC = c(str);
        if (hVar != null && strC.equals(hVar.c(str))) {
            long j2 = this.b;
            long j4 = -1;
            if (j2 != -1) {
                long j5 = this.a;
                if (j5 + j2 == hVar.a) {
                    long j6 = hVar.b;
                    if (j6 != -1) {
                        j4 = j2 + j6;
                    }
                    return new h(strC, j5, j4);
                }
            }
            long j8 = hVar.b;
            if (j8 != -1) {
                long j10 = hVar.a;
                if (j10 + j8 == this.a) {
                    if (j2 != -1) {
                        j4 = j8 + j2;
                    }
                    return new h(strC, j10, j4);
                }
            }
        }
        return null;
    }
}
