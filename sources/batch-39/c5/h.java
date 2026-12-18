package c5;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DataSpec.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h {
    public final Uri a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final byte[] f16c;
    public final Map<String, String> d;
    public final long e;
    public final long f;
    public final long g;

    @Nullable
    public final String h;
    public final int i;

    public h(Uri uri, int i) {
        this(uri, 0L, -1L, null, i);
    }

    public static String b(int i) {
        if (i == 1) {
            return "GET";
        }
        if (i == 2) {
            return "POST";
        }
        if (i == 3) {
            return "HEAD";
        }
        throw new AssertionError(i);
    }

    public static int c(@Nullable byte[] bArr) {
        return bArr != null ? 2 : 1;
    }

    public h(Uri uri, long j2, long j3, @Nullable String str) {
        this(uri, j2, j2, j3, str, 0);
    }

    public final String a() {
        return b(this.b);
    }

    public boolean d(int i) {
        return (this.i & i) == i;
    }

    public h e(long j2) {
        long j3 = this.g;
        return f(j2, j3 != -1 ? j3 - j2 : -1L);
    }

    public h f(long j2, long j3) {
        return (j2 == 0 && this.g == j3) ? this : new h(this.a, this.b, this.f16c, this.e + j2, this.f + j2, j3, this.h, this.i, this.d);
    }

    public String toString() {
        return "DataSpec[" + a() + " " + this.a + ", " + Arrays.toString(this.f16c) + ", " + this.e + ", " + this.f + ", " + this.g + ", " + this.h + ", " + this.i + "]";
    }

    public h(Uri uri, long j2, long j3, @Nullable String str, int i) {
        this(uri, j2, j2, j3, str, i);
    }

    public h(Uri uri, long j2, long j3, @Nullable String str, int i, Map<String, String> map) {
        this(uri, c(null), null, j2, j2, j3, str, i, map);
    }

    public h(Uri uri, long j2, long j3, long j4, @Nullable String str, int i) {
        this(uri, null, j2, j3, j4, str, i);
    }

    public h(Uri uri, @Nullable byte[] bArr, long j2, long j3, long j4, @Nullable String str, int i) {
        this(uri, c(bArr), bArr, j2, j3, j4, str, i);
    }

    public h(Uri uri, int i, @Nullable byte[] bArr, long j2, long j3, long j4, @Nullable String str, int i2) {
        this(uri, i, bArr, j2, j3, j4, str, i2, Collections.emptyMap());
    }

    public h(Uri uri, int i, @Nullable byte[] bArr, long j2, long j3, long j4, @Nullable String str, int i2, Map<String, String> map) {
        byte[] bArr2 = bArr;
        boolean z = true;
        e5.a.a(j2 >= 0);
        e5.a.a(j3 >= 0);
        if (j4 <= 0 && j4 != -1) {
            z = false;
        }
        e5.a.a(z);
        this.a = uri;
        this.b = i;
        this.f16c = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = str;
        this.i = i2;
        this.d = Collections.unmodifiableMap(new HashMap(map));
    }
}
