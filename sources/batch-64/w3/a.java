package w3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import e5.r;
import java.io.IOException;
import o3.g;
import o3.h;
import o3.i;
import o3.s;
import o3.u;

/* JADX INFO: compiled from: RawCcExtractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a implements g {
    public final Format a;
    public u c;
    public int e;
    public long f;
    public int g;
    public int h;
    public final r b = new r(9);
    public int d = 0;

    public void release() {
    }

    public void seek(long j, long j2) {
        this.d = 0;
    }

    public boolean a(h hVar) throws InterruptedException, IOException {
        this.b.G();
        hVar.peekFully(this.b.a, 0, 8);
        return this.b.j() == 1380139777;
    }

    public int b(h hVar, o3.r rVar) throws InterruptedException, IOException {
        while (true) {
            int i = this.d;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    e(hVar);
                    this.d = 1;
                    return 0;
                }
                if (!f(hVar)) {
                    this.d = 0;
                    return -1;
                }
                this.d = 2;
            } else {
                if (!d(hVar)) {
                    return -1;
                }
                this.d = 1;
            }
        }
    }

    public void c(i iVar) {
        iVar.c(new s.b(-9223372036854775807L));
        this.c = iVar.track(0, 3);
        iVar.endTracks();
        this.c.a(this.a);
    }

    public final boolean d(h hVar) throws InterruptedException, IOException {
        this.b.G();
        if (!hVar.readFully(this.b.a, 0, 8, true)) {
            return false;
        }
        if (this.b.j() != 1380139777) {
            throw new IOException("Input not RawCC");
        }
        this.e = this.b.y();
        return true;
    }

    public final void e(h hVar) throws InterruptedException, IOException {
        while (this.g > 0) {
            this.b.G();
            hVar.readFully(this.b.a, 0, 3);
            this.c.d(this.b, 3);
            this.h += 3;
            this.g--;
        }
        int i = this.h;
        if (i > 0) {
            this.c.c(this.f, 1, i, 0, null);
        }
    }

    public final boolean f(h hVar) throws InterruptedException, IOException {
        this.b.G();
        int i = this.e;
        if (i == 0) {
            if (!hVar.readFully(this.b.a, 0, 5, true)) {
                return false;
            }
            this.f = (this.b.A() * 1000) / 45;
        } else {
            if (i != 1) {
                throw new ParserException("Unsupported version number: " + this.e);
            }
            if (!hVar.readFully(this.b.a, 0, 9, true)) {
                return false;
            }
            this.f = this.b.r();
        }
        this.g = this.b.y();
        this.h = 0;
        return true;
    }

    public a(Format format) {
        this.a = format;
    }
}
