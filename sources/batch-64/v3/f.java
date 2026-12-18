package v3;

import com.google.android.exoplayer2.ParserException;
import e5.r;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: OggPageHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f {
    public int a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final int[] j = new int[255];
    public final r k = new r(255);

    public void b() {
        this.a = 0;
        this.b = 0;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }

    public boolean a(o3.h hVar, boolean z) throws InterruptedException, IOException {
        this.k.G();
        b();
        if (!(hVar.getLength() == -1 || hVar.getLength() - hVar.getPeekPosition() >= 27) || !hVar.peekFully(this.k.a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        }
        if (this.k.A() != 1332176723) {
            if (z) {
                return false;
            }
            throw new ParserException("expected OggS capture pattern at begin of page");
        }
        int iY = this.k.y();
        this.a = iY;
        if (iY != 0) {
            if (z) {
                return false;
            }
            throw new ParserException("unsupported bit stream revision");
        }
        this.b = this.k.y();
        this.c = this.k.n();
        this.d = this.k.o();
        this.e = this.k.o();
        this.f = this.k.o();
        int iY2 = this.k.y();
        this.g = iY2;
        this.h = iY2 + 27;
        this.k.G();
        hVar.peekFully(this.k.a, 0, this.g);
        for (int i = 0; i < this.g; i++) {
            this.j[i] = this.k.y();
            this.i += this.j[i];
        }
        return true;
    }
}
