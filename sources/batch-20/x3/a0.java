package x3;

/* JADX INFO: compiled from: SectionReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a0 implements h0 {
    public final z a;
    public final e5.r b = new e5.r(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    @Override // x3.h0
    public void a(e5.r rVar, int i) {
        int iC;
        boolean z = (i & 1) != 0;
        if (z) {
            iC = rVar.c() + rVar.y();
        } else {
            iC = -1;
        }
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            rVar.L(iC);
            this.d = 0;
        }
        while (rVar.a() > 0) {
            int i2 = this.d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iY = rVar.y();
                    rVar.L(rVar.c() - 1);
                    if (iY == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(rVar.a(), 3 - this.d);
                rVar.h(this.b.a, this.d, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    this.b.H(3);
                    this.b.M(1);
                    int iY2 = this.b.y();
                    int iY3 = this.b.y();
                    this.e = (iY2 & 128) != 0;
                    this.c = (((iY2 & 15) << 8) | iY3) + 3;
                    int iB = this.b.b();
                    int i4 = this.c;
                    if (iB < i4) {
                        e5.r rVar2 = this.b;
                        byte[] bArr = rVar2.a;
                        rVar2.H(Math.min(4098, Math.max(i4, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.b.a, 0, 3);
                    }
                }
            } else {
                int iMin2 = Math.min(rVar.a(), this.c - this.d);
                rVar.h(this.b.a, this.d, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        this.b.H(i6);
                    } else {
                        if (e5.h0.t(this.b.a, 0, i6, -1) != 0) {
                            this.f = true;
                            return;
                        }
                        this.b.H(this.c - 4);
                    }
                    this.a.a(this.b);
                    this.d = 0;
                }
            }
        }
    }

    @Override // x3.h0
    public void seek() {
        this.f = true;
    }

    @Override // x3.h0
    public void b(e5.d0 d0Var, o3.i iVar, h0.d dVar) {
        this.a.b(d0Var, iVar, dVar);
        this.f = true;
    }

    public a0(z zVar) {
        this.a = zVar;
    }
}
