package i4;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IcyDataSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class n implements c5.f {
    public final c5.f a;
    public final int b;
    public final a c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f64e;

    /* JADX INFO: compiled from: IcyDataSource.java */
    public interface a {
        void a(e5.r rVar);
    }

    public void a(c5.q qVar) {
        this.a.a(qVar);
    }

    public long b(c5.h hVar) throws IOException {
        throw new UnsupportedOperationException();
    }

    public final boolean c() throws IOException {
        if (this.a.read(this.d, 0, 1) == -1) {
            return false;
        }
        int i = (this.d[0] & 255) << 4;
        if (i == 0) {
            return true;
        }
        byte[] bArr = new byte[i];
        int i2 = i;
        int i3 = 0;
        while (i2 > 0) {
            int i5 = this.a.read(bArr, i3, i2);
            if (i5 == -1) {
                return false;
            }
            i3 += i5;
            i2 -= i5;
        }
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        if (i > 0) {
            this.c.a(new e5.r(bArr, i));
        }
        return true;
    }

    public void close() throws IOException {
        throw new UnsupportedOperationException();
    }

    public Map<String, List<String>> getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Nullable
    public Uri getUri() {
        return this.a.getUri();
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f64e == 0) {
            if (!c()) {
                return -1;
            }
            this.f64e = this.b;
        }
        int i3 = this.a.read(bArr, i, Math.min(this.f64e, i2));
        if (i3 != -1) {
            this.f64e -= i3;
        }
        return i3;
    }

    public n(c5.f fVar, int i, a aVar) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        e5.a.a(z);
        this.a = fVar;
        this.b = i;
        this.c = aVar;
        this.d = new byte[1];
        this.f64e = i;
    }
}
