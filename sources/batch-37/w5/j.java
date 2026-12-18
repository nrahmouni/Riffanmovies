package w5;

/* JADX INFO: compiled from: ResultPoint.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class j {
    public final float a;
    public final float b;

    public static void e(j[] jVarArr) {
        j jVar;
        j jVar2;
        j jVar3;
        float fB = b(jVarArr[0], jVarArr[1]);
        float fB2 = b(jVarArr[1], jVarArr[2]);
        float fB3 = b(jVarArr[0], jVarArr[2]);
        if (fB2 >= fB && fB2 >= fB3) {
            jVar = jVarArr[0];
            jVar2 = jVarArr[1];
            jVar3 = jVarArr[2];
        } else if (fB3 < fB2 || fB3 < fB) {
            jVar = jVarArr[2];
            jVar2 = jVarArr[0];
            jVar3 = jVarArr[1];
        } else {
            jVar = jVarArr[1];
            jVar2 = jVarArr[0];
            jVar3 = jVarArr[2];
        }
        if (a(jVar2, jVar, jVar3) < 0.0f) {
            j jVar4 = jVar3;
            jVar3 = jVar2;
            jVar2 = jVar4;
        }
        jVarArr[0] = jVar2;
        jVarArr[1] = jVar;
        jVarArr[2] = jVar3;
    }

    public static float a(j jVar, j jVar2, j jVar3) {
        float f = jVar2.a;
        float f2 = jVar2.b;
        return ((jVar3.a - f) * (jVar.b - f2)) - ((jVar3.b - f2) * (jVar.a - f));
    }

    public static float b(j jVar, j jVar2) {
        return b6.a.a(jVar.a, jVar.b, jVar2.a, jVar2.b);
    }

    public final float c() {
        return this.a;
    }

    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.a == jVar.a && this.b == jVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }

    public j(float f, float f2) {
        this.a = f;
        this.b = f2;
    }
}
