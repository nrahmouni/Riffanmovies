package nk;

import java.io.IOException;
import org.eclipse.jetty.io.EofException;

/* JADX INFO: compiled from: HttpInput.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class k extends gh.m {
    public final b a;
    public final hk.k b;

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) < 0) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.b.b();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        ik.d dVarC = this.b.c(this.a.s());
        if (dVarC != null) {
            return dVarC.X(bArr, i, i2);
        }
        if (this.a.H()) {
            throw new EofException("early EOF");
        }
        return -1;
    }

    public k(b bVar) {
        this.a = bVar;
        this.b = (hk.k) bVar.u();
    }
}
