package ej;

/* JADX INFO: compiled from: FTDanmaku.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h extends c {
    public float L = 0.0f;
    public float M = -1.0f;
    public float[] N = null;
    public float O;
    public float P;
    public int Q;

    @Override // ej.c
    public int getType() {
        return 5;
    }

    public float D(l lVar) {
        if (this.Q == lVar.getWidth() && this.P == this.o) {
            return this.O;
        }
        float width = (lVar.getWidth() - this.o) / 2.0f;
        this.Q = lVar.getWidth();
        this.P = this.o;
        this.O = width;
        return width;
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
            long jB = eVar.a - b();
            if (jB <= 0 || jB >= this.q.c) {
                C(false);
                this.M = -1.0f;
                this.L = lVar.getWidth();
            } else {
                if (u()) {
                    return;
                }
                this.L = D(lVar);
                this.M = f3;
                C(true);
            }
        }
    }

    public h(f fVar) {
        this.q = fVar;
    }

    @Override // ej.c
    public float[] h(l lVar, long j) {
        if (!p()) {
            return null;
        }
        float fD = D(lVar);
        if (this.N == null) {
            this.N = new float[4];
        }
        float[] fArr = this.N;
        fArr[0] = fD;
        float f2 = this.M;
        fArr[1] = f2;
        fArr[2] = fD + this.o;
        fArr[3] = f2 + this.p;
        return fArr;
    }
}
