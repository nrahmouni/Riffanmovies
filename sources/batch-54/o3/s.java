package o3;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: SeekMap.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface s {

    /* JADX INFO: compiled from: SeekMap.java */
    public static final class a {
        public final t a;
        public final t b;

        public a(t tVar) {
            this(tVar, tVar);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.a.equals(aVar.a) && this.b.equals(aVar.b);
        }

        public a(t tVar, t tVar2) {
            this.a = (t) e5.a.e(tVar);
            this.b = (t) e5.a.e(tVar2);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.a);
            if (this.a.equals(this.b)) {
                str = "";
            } else {
                str = ", " + this.b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: SeekMap.java */
    public static class b implements s {
        public final long a;
        public final a b;

        public b(long j4) {
            this(j4, 0L);
        }

        @Override // o3.s
        public boolean isSeekable() {
            return false;
        }

        public b(long j4, long j5) {
            this.a = j4;
            this.b = new a(j5 == 0 ? t.c : new t(0L, j5));
        }

        @Override // o3.s
        public long getDurationUs() {
            return this.a;
        }

        @Override // o3.s
        public a getSeekPoints(long j4) {
            return this.b;
        }
    }

    long getDurationUs();

    a getSeekPoints(long j4);

    boolean isSeekable();
}
