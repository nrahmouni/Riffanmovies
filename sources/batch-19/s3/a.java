package s3;

import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import java.util.ArrayDeque;
import o3.h;

/* JADX INFO: compiled from: DefaultEbmlReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a implements c {
    public final byte[] a = new byte[8];
    public final ArrayDeque<b> b = new ArrayDeque<>();
    public final g c = new g();
    public s3.b d;
    public int e;
    public int f;
    public long g;

    /* JADX INFO: compiled from: DefaultEbmlReader.java */
    public static final class b {
        public final int a;
        public final long b;

        public b(int i, long j2) {
            this.a = i;
            this.b = j2;
        }
    }

    @Override // s3.c
    public void reset() {
        this.e = 0;
        this.b.clear();
        this.c.e();
    }

    @Override // s3.c
    public boolean a(h hVar) throws InterruptedException, IOException {
        e5.a.e(this.d);
        while (true) {
            if (!this.b.isEmpty() && hVar.getPosition() >= this.b.peek().b) {
                this.d.endMasterElement(this.b.pop().a);
                return true;
            }
            if (this.e == 0) {
                long jD = this.c.d(hVar, true, false, 4);
                if (jD == -2) {
                    jD = c(hVar);
                }
                if (jD == -1) {
                    return false;
                }
                this.f = (int) jD;
                this.e = 1;
            }
            if (this.e == 1) {
                this.g = this.c.d(hVar, false, true, 8);
                this.e = 2;
            }
            int elementType = this.d.getElementType(this.f);
            if (elementType != 0) {
                if (elementType == 1) {
                    long position = hVar.getPosition();
                    this.b.push(new b(this.f, this.g + position));
                    this.d.startMasterElement(this.f, position, this.g);
                    this.e = 0;
                    return true;
                }
                if (elementType == 2) {
                    long j2 = this.g;
                    if (j2 <= 8) {
                        this.d.integerElement(this.f, e(hVar, (int) j2));
                        this.e = 0;
                        return true;
                    }
                    throw new ParserException("Invalid integer size: " + this.g);
                }
                if (elementType == 3) {
                    long j4 = this.g;
                    if (j4 <= 2147483647L) {
                        this.d.stringElement(this.f, f(hVar, (int) j4));
                        this.e = 0;
                        return true;
                    }
                    throw new ParserException("String element size: " + this.g);
                }
                if (elementType == 4) {
                    this.d.a(this.f, (int) this.g, hVar);
                    this.e = 0;
                    return true;
                }
                if (elementType != 5) {
                    throw new ParserException("Invalid element type " + elementType);
                }
                long j5 = this.g;
                if (j5 == 4 || j5 == 8) {
                    this.d.floatElement(this.f, d(hVar, (int) j5));
                    this.e = 0;
                    return true;
                }
                throw new ParserException("Invalid float size: " + this.g);
            }
            hVar.skipFully((int) this.g);
            this.e = 0;
        }
    }

    @Override // s3.c
    public void b(s3.b bVar) {
        this.d = bVar;
    }

    public final long e(h hVar, int i) throws InterruptedException, IOException {
        hVar.readFully(this.a, 0, i);
        long j2 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j2 = (j2 << 8) | ((long) (this.a[i2] & 255));
        }
        return j2;
    }

    public final String f(h hVar, int i) throws InterruptedException, IOException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        hVar.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    public final long c(h hVar) throws InterruptedException, IOException {
        hVar.resetPeekPosition();
        while (true) {
            hVar.peekFully(this.a, 0, 4);
            int iC = g.c(this.a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) g.a(this.a, iC, false);
                if (this.d.isLevel1Element(iA)) {
                    hVar.skipFully(iC);
                    return iA;
                }
            }
            hVar.skipFully(1);
        }
    }

    public final double d(h hVar, int i) throws InterruptedException, IOException {
        long jE = e(hVar, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) jE);
        }
        return Double.longBitsToDouble(jE);
    }
}
