package ej;

/* JADX INFO: compiled from: L2RDanmaku.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class n extends o {
    @Override // ej.o, ej.c
    public int getType() {
        return 6;
    }

    @Override // ej.o, ej.c
    public float d() {
        return this.M + this.p;
    }

    @Override // ej.o, ej.c
    public float g() {
        return this.L;
    }

    @Override // ej.o, ej.c
    public float i() {
        return this.L + this.o;
    }

    @Override // ej.o, ej.c
    public float l() {
        return this.M;
    }

    @Override // ej.o, ej.c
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

    public n(f fVar) {
        super(fVar);
    }

    @Override // ej.o
    public float D(l lVar, long j) {
        long jB = j - b();
        if (jB >= this.q.c) {
            return lVar.getWidth();
        }
        return (this.P * jB) - this.o;
    }

    @Override // ej.o, ej.c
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
}
