package ej;

/* JADX INFO: compiled from: R2LDanmaku.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class o extends c {
    public int N;
    public float P;
    public long Q;
    public float L = 0.0f;
    public float M = -1.0f;
    public float[] O = null;

    @Override // ej.c
    public int getType() {
        return 1;
    }

    @Override // ej.c
    public float d() {
        return this.M + this.p;
    }

    @Override // ej.c
    public float g() {
        return this.L;
    }

    @Override // ej.c
    public float i() {
        return this.L + this.o;
    }

    @Override // ej.c
    public float l() {
        return this.M;
    }

    @Override // ej.c
    public void x(l lVar, float f2, float f3) {
        e eVar = this.D;
        if (eVar != null) {
            long j = eVar.a;
            long jB = j - b();
            if (jB > 0 && jB < this.q.c) {
                this.L = D(lVar, j);
                if (!u()) {
                    this.M = f3;
                    C(true);
                }
                this.Q = j;
                return;
            }
            this.Q = j;
        }
        C(false);
    }

    public o(f fVar) {
        this.q = fVar;
    }

    public float D(l lVar, long j) {
        long jB = j - b();
        if (jB >= this.q.c) {
            return -this.o;
        }
        return lVar.getWidth() - (jB * this.P);
    }

    @Override // ej.c
    public float[] h(l lVar, long j) {
        if (!p()) {
            return null;
        }
        float fD = D(lVar, j);
        if (this.O == null) {
            this.O = new float[4];
        }
        float[] fArr = this.O;
        fArr[0] = fD;
        float f2 = this.M;
        fArr[1] = f2;
        fArr[2] = fD + this.o;
        fArr[3] = f2 + this.p;
        return fArr;
    }

    @Override // ej.c
    public void y(l lVar, boolean z) {
        super.y(lVar, z);
        int width = (int) (lVar.getWidth() + this.o);
        this.N = width;
        this.P = width / this.q.c;
    }
}
