package jk;

import ik.d;
import ik.k;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: StreamEndPoint.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class b implements k {
    public InputStream a;
    public OutputStream b;
    public int c;
    public boolean d;
    public boolean e;

    @Override // ik.k
    public int c() {
        return 0;
    }

    @Override // ik.k
    public String f() {
        return null;
    }

    @Override // ik.k
    public boolean g() {
        return true;
    }

    @Override // ik.k
    public String h() {
        return null;
    }

    @Override // ik.k
    public boolean i(long j2) throws IOException {
        return true;
    }

    @Override // ik.k
    public void l() throws IOException {
        InputStream inputStream;
        this.d = true;
        if (!this.e || (inputStream = this.a) == null) {
            return;
        }
        inputStream.close();
    }

    @Override // ik.k
    public boolean m(long j2) throws IOException {
        return true;
    }

    @Override // ik.k
    public void o() throws IOException {
        OutputStream outputStream;
        this.e = true;
        if (!this.d || (outputStream = this.b) == null) {
            return;
        }
        outputStream.close();
    }

    @Override // ik.k
    public String s() {
        return null;
    }

    @Override // ik.k
    public int A(d dVar, d dVar2, d dVar3) throws IOException {
        int iU;
        int length;
        int length2;
        if (dVar == null || (length2 = dVar.length()) <= 0) {
            iU = 0;
        } else {
            iU = u(dVar);
            if (iU < length2) {
                return iU;
            }
        }
        if (dVar2 != null && (length = dVar2.length()) > 0) {
            int iU2 = u(dVar2);
            if (iU2 < 0) {
                return iU > 0 ? iU : iU2;
            }
            iU += iU2;
            if (iU2 < length) {
                return iU;
            }
        }
        if (dVar3 == null || dVar3.length() <= 0) {
            return iU;
        }
        int iU3 = u(dVar3);
        if (iU3 < 0) {
            return iU > 0 ? iU : iU3;
        }
        return iU + iU3;
    }

    public InputStream B() {
        return this.a;
    }

    public void D() throws IOException {
        InputStream inputStream = this.a;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // ik.k
    public void close() throws IOException {
        InputStream inputStream = this.a;
        if (inputStream != null) {
            inputStream.close();
        }
        this.a = null;
        OutputStream outputStream = this.b;
        if (outputStream != null) {
            outputStream.close();
        }
        this.b = null;
    }

    @Override // ik.k
    public int e() {
        return this.c;
    }

    @Override // ik.k
    public void flush() throws IOException {
        OutputStream outputStream = this.b;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    @Override // ik.k
    public boolean isOpen() {
        return this.a != null;
    }

    @Override // ik.k
    public void r(int i) throws IOException {
        this.c = i;
    }

    @Override // ik.k
    public int u(d dVar) throws IOException {
        if (this.e) {
            return -1;
        }
        if (this.b == null) {
            return 0;
        }
        int length = dVar.length();
        if (length > 0) {
            dVar.writeTo(this.b);
        }
        if (!dVar.V()) {
            dVar.clear();
        }
        return length;
    }

    @Override // ik.k
    public int v(d dVar) throws IOException {
        if (this.d) {
            return -1;
        }
        if (this.a == null) {
            return 0;
        }
        int iH = dVar.H();
        if (iH <= 0) {
            if (dVar.hasContent()) {
                return 0;
            }
            throw new IOException("FULL");
        }
        try {
            int iG = dVar.G(this.a, iH);
            if (iG < 0) {
                l();
            }
            return iG;
        } catch (SocketTimeoutException unused) {
            D();
            return -1;
        }
    }

    @Override // ik.k
    public boolean w() {
        return this.e;
    }

    @Override // ik.k
    public boolean z() {
        return this.d;
    }

    public b(InputStream inputStream, OutputStream outputStream) {
        this.a = inputStream;
        this.b = outputStream;
    }

    public final boolean E() {
        return !isOpen();
    }
}
