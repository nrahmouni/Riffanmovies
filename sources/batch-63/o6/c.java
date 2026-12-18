package o6;

import com.google.zxing.NotFoundException;
import w5.j;

/* JADX INFO: compiled from: BoundingBox.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c {
    public final a6.b a;
    public final j b;
    public final j c;
    public final j d;
    public final j e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public c(a6.b bVar, j jVar, j jVar2, j jVar3, j jVar4) throws NotFoundException {
        boolean z = jVar == null || jVar2 == null;
        boolean z2 = jVar3 == null || jVar4 == null;
        if (z && z2) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (z) {
            jVar = new j(0.0f, jVar3.d());
            jVar2 = new j(0.0f, jVar4.d());
        } else if (z2) {
            jVar3 = new j(bVar.j() - 1, jVar.d());
            jVar4 = new j(bVar.j() - 1, jVar2.d());
        }
        this.a = bVar;
        this.b = jVar;
        this.c = jVar2;
        this.d = jVar3;
        this.e = jVar4;
        this.f = (int) Math.min(jVar.c(), jVar2.c());
        this.g = (int) Math.max(jVar3.c(), jVar4.c());
        this.h = (int) Math.min(jVar.d(), jVar3.d());
        this.i = (int) Math.max(jVar2.d(), jVar4.d());
    }

    public static c j(c cVar, c cVar2) throws NotFoundException {
        if (cVar == null) {
            return cVar2;
        }
        return cVar2 == null ? cVar : new c(cVar.a, cVar.b, cVar.c, cVar2.d, cVar2.e);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d */
    /* JADX WARN: Code duplicated, block: B:18:0x002f */
    /* JADX WARN: Code duplicated, block: B:19:0x0032 */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 */
    /* JADX WARN: Code duplicated, block: B:25:0x0056 */
    /* JADX WARN: Code duplicated, block: B:26:0x0058 */
    /* JADX WARN: Code duplicated, block: B:27:0x005b */
    public c a(int i, int i2, boolean z) throws NotFoundException {
        j jVar;
        j jVar2;
        j jVar3;
        j jVar4;
        j jVar5;
        int iD;
        j jVar6;
        j jVar7 = this.b;
        j jVar8 = this.c;
        j jVar9 = this.d;
        j jVar10 = this.e;
        if (i > 0) {
            j jVar11 = z ? jVar7 : jVar9;
            int iD2 = ((int) jVar11.d()) - i;
            if (iD2 < 0) {
                iD2 = 0;
            }
            j jVar12 = new j(jVar11.c(), iD2);
            if (z) {
                jVar = jVar12;
            } else {
                jVar2 = jVar12;
                jVar = jVar7;
            }
            if (i2 > 0) {
                if (z) {
                    jVar5 = this.c;
                } else {
                    jVar5 = this.e;
                }
                iD = ((int) jVar5.d()) + i2;
                if (iD >= this.a.g()) {
                    iD = this.a.g() - 1;
                }
                jVar6 = new j(jVar5.c(), iD);
                if (z) {
                    jVar3 = jVar6;
                } else {
                    jVar4 = jVar6;
                    jVar3 = jVar8;
                }
                return new c(this.a, jVar, jVar3, jVar2, jVar4);
            }
            jVar3 = jVar8;
            jVar4 = jVar10;
            return new c(this.a, jVar, jVar3, jVar2, jVar4);
        }
        jVar = jVar7;
        jVar2 = jVar9;
        if (i2 > 0) {
            if (z) {
                jVar5 = this.c;
            } else {
                jVar5 = this.e;
            }
            iD = ((int) jVar5.d()) + i2;
            if (iD >= this.a.g()) {
                iD = this.a.g() - 1;
            }
            jVar6 = new j(jVar5.c(), iD);
            if (z) {
                jVar3 = jVar6;
            } else {
                jVar4 = jVar6;
                jVar3 = jVar8;
            }
            return new c(this.a, jVar, jVar3, jVar2, jVar4);
        }
        jVar3 = jVar8;
        jVar4 = jVar10;
        return new c(this.a, jVar, jVar3, jVar2, jVar4);
    }

    public j b() {
        return this.c;
    }

    public j c() {
        return this.e;
    }

    public int d() {
        return this.g;
    }

    public int e() {
        return this.i;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.h;
    }

    public j h() {
        return this.b;
    }

    public j i() {
        return this.d;
    }

    public c(c cVar) {
        this.a = cVar.a;
        this.b = cVar.b;
        this.c = cVar.c;
        this.d = cVar.d;
        this.e = cVar.e;
        this.f = cVar.f;
        this.g = cVar.g;
        this.h = cVar.h;
        this.i = cVar.i;
    }
}
