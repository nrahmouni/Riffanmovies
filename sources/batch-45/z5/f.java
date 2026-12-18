package z5;

import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: State.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f {
    public static final f e = new f(g.b, 0, 0, 0);
    public final int a;
    public final g b;
    public final int c;
    public final int d;

    public String toString() {
        return String.format("%s bits=%d bytes=%d", d.b[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }

    public static int b(f fVar) {
        int i = fVar.c;
        if (i > 62) {
            return 21;
        }
        if (i > 31) {
            return 20;
        }
        return i > 0 ? 10 : 0;
    }

    public f a(int i) {
        int i2;
        g gVarA = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int i5 = d.c[i3][0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            gVarA = gVarA.a(i6, i7);
            i4 += i7;
            i3 = 0;
        }
        int i8 = this.c;
        if (i8 == 0 || i8 == 31) {
            i2 = 18;
        } else {
            i2 = i8 == 62 ? 9 : 8;
        }
        f fVar = new f(gVarA, i3, i8 + 1, i4 + i2);
        return fVar.c == 2078 ? fVar.c(i + 1) : fVar;
    }

    public f c(int i) {
        int i2 = this.c;
        return i2 == 0 ? this : new f(this.b.b(i - i2, i2), this.a, 0, this.d);
    }

    public int d() {
        return this.c;
    }

    public int e() {
        return this.d;
    }

    public int f() {
        return this.a;
    }

    public boolean g(f fVar) {
        int iB = this.d + (d.c[this.a][fVar.a] >> 16);
        int i = this.c;
        int i2 = fVar.c;
        if (i < i2) {
            iB += b(fVar) - b(this);
        } else if (i > i2 && i2 > 0) {
            iB += 10;
        }
        return iB <= fVar.d;
    }

    public f h(int i, int i2) {
        int i3 = this.d;
        g gVarA = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = d.c[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            gVarA = gVarA.a(i6, i7);
            i3 += i7;
        }
        int i8 = i == 2 ? 4 : 5;
        return new f(gVarA.a(i2, i8), i, 0, i3 + i8);
    }

    public f i(int i, int i2) {
        g gVar = this.b;
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        return new f(gVar.a(d.e[i3][i], i4).a(i2, 5), this.a, 0, this.d + i4 + 5);
    }

    public a6.a j(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (g gVarD = c(bArr.length).b; gVarD != null; gVarD = gVarD.d()) {
            linkedList.addFirst(gVarD);
        }
        a6.a aVar = new a6.a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).c(aVar, bArr);
        }
        return aVar;
    }

    public f(g gVar, int i, int i2, int i3) {
        this.b = gVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
    }
}
