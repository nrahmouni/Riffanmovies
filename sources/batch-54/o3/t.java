package o3;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: SeekPoint.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class t {
    public static final t c = new t(0L, 0L);
    public final long a;
    public final long b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        return this.a == tVar.a && this.b == tVar.b;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }

    public String toString() {
        return "[timeUs=" + this.a + ", position=" + this.b + "]";
    }

    public t(long j4, long j5) {
        this.a = j4;
        this.b = j5;
    }
}
