package e6;

/* JADX INFO: compiled from: DataBlock.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b {
    public final int a;
    public final byte[] b;

    public byte[] a() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public b(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    public static b[] b(byte[] bArr, d dVar) {
        boolean z;
        int i;
        int i2;
        int i3;
        d.c cVarD = dVar.d();
        d.b[] bVarArrA = cVarD.a();
        int iA = 0;
        for (d.b bVar : bVarArrA) {
            iA += bVar.a();
        }
        b[] bVarArr = new b[iA];
        int i5 = 0;
        for (d.b bVar2 : bVarArrA) {
            int i6 = 0;
            while (i6 < bVar2.a()) {
                int iB = bVar2.b();
                bVarArr[i5] = new b(iB, new byte[cVarD.b() + iB]);
                i6++;
                i5++;
            }
        }
        int length = bVarArr[0].b.length - cVarD.b();
        int i8 = length - 1;
        int i10 = 0;
        for (int i11 = 0; i11 < i8; i11++) {
            int i12 = 0;
            while (i12 < i5) {
                bVarArr[i12].b[i11] = bArr[i10];
                i12++;
                i10++;
            }
        }
        if (dVar.i() == 24) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 8;
        } else {
            i = i5;
        }
        int i13 = 0;
        while (i13 < i) {
            bVarArr[i13].b[i8] = bArr[i10];
            i13++;
            i10++;
        }
        int length2 = bVarArr[0].b.length;
        while (length < length2) {
            int i14 = 0;
            while (i14 < i5) {
                if (z) {
                    i2 = (i14 + 8) % i5;
                } else {
                    i2 = i14;
                }
                if (z && i2 > 7) {
                    i3 = length - 1;
                } else {
                    i3 = length;
                }
                bVarArr[i2].b[i3] = bArr[i10];
                i14++;
                i10++;
            }
            length++;
        }
        if (i10 == bArr.length) {
            return bVarArr;
        }
        throw new IllegalArgumentException();
    }
}
