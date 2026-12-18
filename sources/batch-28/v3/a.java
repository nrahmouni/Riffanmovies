package v3;

import androidx.annotation.VisibleForTesting;
import e5.h0;
import java.io.EOFException;
import java.io.IOException;
import o3.s;
import o3.t;

/* JADX INFO: compiled from: DefaultOggSeeker.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a implements g {
    public final f a = new f();
    public final long b;
    public final long c;
    public final i d;
    public int e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f59k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f60l;

    /* JADX INFO: compiled from: DefaultOggSeeker.java */
    public final class b implements s {
        public b() {
        }

        public boolean isSeekable() {
            return true;
        }

        public long getDurationUs() {
            return a.this.d.a(a.this.f);
        }

        public s.a getSeekPoints(long j) {
            return new s.a(new t(j, h0.r((a.this.b + ((a.this.d.b(j) * (a.this.c - a.this.b)) / a.this.f)) - 30000, a.this.b, a.this.c - 1)));
        }
    }

    public long a(o3.h hVar) throws InterruptedException, IOException {
        int i = this.e;
        if (i == 0) {
            long position = hVar.getPosition();
            this.g = position;
            this.e = 1;
            long j = this.c - 65307;
            if (j > position) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long jG = g(hVar);
                if (jG != -1) {
                    return jG;
                }
                this.e = 3;
            } else if (i != 3) {
                if (i == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            k(hVar);
            this.e = 4;
            return -(this.f59k + 2);
        }
        this.f = h(hVar);
        this.e = 4;
        return this.g;
    }

    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public b createSeekMap() {
        if (this.f != 0) {
            return new b();
        }
        return null;
    }

    public final long g(o3.h hVar) throws InterruptedException, IOException {
        if (this.i == this.j) {
            return -1L;
        }
        long position = hVar.getPosition();
        if (!j(hVar, this.j)) {
            long j = this.i;
            if (j != position) {
                return j;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.a.a(hVar, false);
        hVar.resetPeekPosition();
        long j2 = this.h;
        f fVar = this.a;
        long j3 = fVar.c;
        long j4 = j2 - j3;
        int i = fVar.h + fVar.i;
        if (0 <= j4 && j4 < 72000) {
            return -1L;
        }
        if (j4 < 0) {
            this.j = position;
            this.f60l = j3;
        } else {
            this.i = hVar.getPosition() + ((long) i);
            this.f59k = this.a.c;
        }
        long j6 = this.j;
        long j8 = this.i;
        if (j6 - j8 < 100000) {
            this.j = j8;
            return j8;
        }
        long position2 = hVar.getPosition() - (((long) i) * (j4 <= 0 ? 2L : 1L));
        long j9 = this.j;
        long j10 = this.i;
        return h0.r(position2 + ((j4 * (j9 - j10)) / (this.f60l - this.f59k)), j10, j9 - 1);
    }

    @VisibleForTesting
    public void i(o3.h hVar) throws InterruptedException, IOException {
        if (!j(hVar, this.c)) {
            throw new EOFException();
        }
    }

    public final boolean j(o3.h hVar, long j) throws InterruptedException, IOException {
        int i;
        long jMin = Math.min(j + 3, this.c);
        int position = 2048;
        byte[] bArr = new byte[2048];
        while (true) {
            int i2 = 0;
            if (hVar.getPosition() + ((long) position) > jMin && (position = (int) (jMin - hVar.getPosition())) < 4) {
                return false;
            }
            hVar.peekFully(bArr, 0, position, false);
            while (true) {
                i = position - 3;
                if (i2 < i) {
                    if (bArr[i2] == 79 && bArr[i2 + 1] == 103 && bArr[i2 + 2] == 103 && bArr[i2 + 3] == 83) {
                        hVar.skipFully(i2);
                        return true;
                    }
                    i2++;
                }
            }
            hVar.skipFully(i);
        }
    }

    public final void k(o3.h hVar) throws InterruptedException, IOException {
        this.a.a(hVar, false);
        while (true) {
            f fVar = this.a;
            if (fVar.c > this.h) {
                hVar.resetPeekPosition();
                return;
            }
            hVar.skipFully(fVar.h + fVar.i);
            this.i = hVar.getPosition();
            f fVar2 = this.a;
            this.f59k = fVar2.c;
            fVar2.a(hVar, false);
        }
    }

    public void startSeek(long j) {
        this.h = h0.r(j, 0L, this.f - 1);
        this.e = 2;
        this.i = this.b;
        this.j = this.c;
        this.f59k = 0L;
        this.f60l = this.f;
    }

    public a(i iVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        e5.a.a(z2);
        this.d = iVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = 0;
        } else {
            this.f = j4;
            this.e = 4;
        }
    }

    @VisibleForTesting
    public long h(o3.h hVar) throws InterruptedException, IOException {
        i(hVar);
        this.a.b();
        while ((this.a.b & 4) != 4 && hVar.getPosition() < this.c) {
            this.a.a(hVar, false);
            f fVar = this.a;
            hVar.skipFully(fVar.h + fVar.i);
        }
        return this.a.c;
    }
}
