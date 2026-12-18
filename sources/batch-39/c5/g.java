package c5;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DataSourceInputStream.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g extends InputStream {
    public final f a;
    public final h b;
    public long f;
    public boolean d = false;
    public boolean e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f15c = new byte[1];

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f15c) == -1) {
            return -1;
        }
        return this.f15c[0] & 255;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.e) {
            return;
        }
        this.a.close();
        this.e = true;
    }

    public final void d() throws IOException {
        if (this.d) {
            return;
        }
        this.a.b(this.b);
        this.d = true;
    }

    public g(f fVar, h hVar) {
        this.a = fVar;
        this.b = hVar;
    }

    public void h() throws IOException {
        d();
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        e5.a.f(!this.e);
        d();
        int i3 = this.a.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        this.f += (long) i3;
        return i3;
    }
}
