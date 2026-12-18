package nk;

import java.io.IOException;
import java.io.Writer;
import org.eclipse.jetty.io.EofException;

/* JADX INFO: compiled from: HttpOutput.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class l extends gh.n {
    public final b b;
    public final hk.a c;
    public boolean d;
    public ik.h e;
    public String f;
    public Writer g;
    public char[] h;
    public tk.g i;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.d = true;
    }

    public void h() {
        this.d = false;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        i(new ik.h(bArr, i, i2));
    }

    public int d() {
        return this.b.s();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.c.e(d());
    }

    public final void i(ik.d dVar) throws IOException {
        if (this.d) {
            throw new IOException("Closed");
        }
        if (!this.c.i()) {
            throw new EofException();
        }
        while (this.c.h()) {
            this.c.c(d());
            if (this.d) {
                throw new IOException("Closed");
            }
            if (!this.c.i()) {
                throw new EofException();
            }
        }
        this.c.w(dVar, false);
        if (this.c.y()) {
            flush();
            close();
        } else if (this.c.h()) {
            this.b.i(false);
        }
        while (dVar.length() > 0 && this.c.i()) {
            this.c.c(d());
        }
    }

    public boolean isClosed() {
        return this.d;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        i(new ik.h(bArr));
    }

    public l(b bVar) {
        this.b = bVar;
        this.c = (hk.a) bVar.q();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        ik.h hVar = this.e;
        if (hVar == null) {
            this.e = new ik.h(1);
        } else {
            hVar.clear();
        }
        this.e.put((byte) i);
        i(this.e);
    }
}
