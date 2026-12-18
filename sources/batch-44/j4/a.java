package j4;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: compiled from: AdPlaybackState.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a {
    public static final a f = new a(new long[0]);
    public final int a;
    public final long[] b;
    public final C0004a[] c;
    public final long d;
    public final long e;

    /* JADX INFO: renamed from: j4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdPlaybackState.java */
    public static final class C0004a {
        public final int a;
        public final Uri[] b;
        public final int[] c;
        public final long[] d;

        public C0004a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        public int a() {
            return b(-1);
        }

        public int b(int i) {
            int i2;
            int i3 = i + 1;
            while (true) {
                int[] iArr = this.c;
                if (i3 >= iArr.length || (i2 = iArr[i3]) == 0 || i2 == 1) {
                    break;
                }
                i3++;
            }
            return i3;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0004a.class != obj.getClass()) {
                return false;
            }
            C0004a c0004a = (C0004a) obj;
            return this.a == c0004a.a && Arrays.equals(this.b, c0004a.b) && Arrays.equals(this.c, c0004a.c) && Arrays.equals(this.d, c0004a.d);
        }

        public C0004a(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            e5.a.a(iArr.length == uriArr.length);
            this.a = i;
            this.c = iArr;
            this.b = uriArr;
            this.d = jArr;
        }

        public boolean c() {
            return this.a == -1 || a() < this.a;
        }

        public int hashCode() {
            return (((((this.a * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c)) * 31) + Arrays.hashCode(this.d);
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.d == aVar.d && this.e == aVar.e && Arrays.equals(this.b, aVar.b) && Arrays.equals(this.c, aVar.c);
    }

    public int a(long j2, long j5) {
        if (j2 == Long.MIN_VALUE) {
            return -1;
        }
        if (j5 != -9223372036854775807L && j2 >= j5) {
            return -1;
        }
        int i = 0;
        while (true) {
            long[] jArr = this.b;
            if (i >= jArr.length) {
                break;
            }
            long j6 = jArr[i];
            if (j6 == Long.MIN_VALUE || (j2 < j6 && this.c[i].c())) {
                break;
            }
            i++;
        }
        if (i < this.b.length) {
            return i;
        }
        return -1;
    }

    public int b(long j2, long j5) {
        int length = this.b.length - 1;
        while (length >= 0 && c(j2, j5, length)) {
            length--;
        }
        if (length < 0 || !this.c[length].c()) {
            return -1;
        }
        return length;
    }

    public final boolean c(long j2, long j5, int i) {
        if (j2 == Long.MIN_VALUE) {
            return false;
        }
        long j6 = this.b[i];
        if (j6 == Long.MIN_VALUE) {
            return j5 == -9223372036854775807L || j2 < j5;
        }
        return j2 < j6;
    }

    public int hashCode() {
        return (((((((this.a * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("AdPlaybackState(adResumePositionUs=");
        sb2.append(this.d);
        sb2.append(", adGroups=[");
        for (int i = 0; i < this.c.length; i++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.b[i]);
            sb2.append(", ads=[");
            for (int i2 = 0; i2 < this.c[i].c.length; i2++) {
                sb2.append("ad(state=");
                int i3 = this.c[i].c[i2];
                if (i3 == 0) {
                    sb2.append('_');
                } else if (i3 == 1) {
                    sb2.append('R');
                } else if (i3 == 2) {
                    sb2.append('S');
                } else if (i3 == 3) {
                    sb2.append('P');
                } else if (i3 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(this.c[i].d[i2]);
                sb2.append(')');
                if (i2 < this.c[i].c.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i < this.c.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }

    public a(long... jArr) {
        int length = jArr.length;
        this.a = length;
        this.b = Arrays.copyOf(jArr, length);
        this.c = new C0004a[length];
        for (int i = 0; i < length; i++) {
            this.c[i] = new C0004a();
        }
        this.d = 0L;
        this.e = -9223372036854775807L;
    }
}
