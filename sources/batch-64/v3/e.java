package v3;

import e5.r;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: OggPacket.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e {
    public final f a = new f();
    public final r b = new r(new byte[65025], 0);
    public int c = -1;
    public int d;
    public boolean e;

    public final int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            f fVar = this.a;
            if (i5 >= fVar.g) {
                break;
            }
            int[] iArr = fVar.j;
            this.d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public boolean d(o3.h hVar) throws InterruptedException, IOException {
        int i;
        e5.a.f(hVar != null);
        if (this.e) {
            this.e = false;
            this.b.G();
        }
        while (!this.e) {
            if (this.c < 0) {
                if (!this.a.a(hVar, true)) {
                    return false;
                }
                f fVar = this.a;
                int iA = fVar.h;
                if ((fVar.b & 1) == 1 && this.b.d() == 0) {
                    iA += a(0);
                    i = this.d + 0;
                } else {
                    i = 0;
                }
                hVar.skipFully(iA);
                this.c = i;
            }
            int iA2 = a(this.c);
            int i2 = this.c + this.d;
            if (iA2 > 0) {
                if (this.b.b() < this.b.d() + iA2) {
                    r rVar = this.b;
                    rVar.a = Arrays.copyOf(rVar.a, rVar.d() + iA2);
                }
                r rVar2 = this.b;
                hVar.readFully(rVar2.a, rVar2.d(), iA2);
                r rVar3 = this.b;
                rVar3.K(rVar3.d() + iA2);
                this.e = this.a.j[i2 + (-1)] != 255;
            }
            if (i2 == this.a.g) {
                i2 = -1;
            }
            this.c = i2;
        }
        return true;
    }

    public f b() {
        return this.a;
    }

    public r c() {
        return this.b;
    }

    public void e() {
        this.a.b();
        this.b.G();
        this.c = -1;
        this.e = false;
    }

    public void f() {
        r rVar = this.b;
        byte[] bArr = rVar.a;
        if (bArr.length == 65025) {
            return;
        }
        rVar.a = Arrays.copyOf(bArr, Math.max(65025, rVar.d()));
    }
}
