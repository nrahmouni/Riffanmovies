package x3;

/* JADX INFO: compiled from: TsUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class i0 {
    public static long c(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }

    public static int a(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    public static long b(e5.r rVar, int i, int i2) {
        boolean z;
        rVar.L(i);
        if (rVar.a() < 5) {
            return -9223372036854775807L;
        }
        int iJ = rVar.j();
        if ((8388608 & iJ) != 0 || ((2096896 & iJ) >> 8) != i2) {
            return -9223372036854775807L;
        }
        boolean z2 = true;
        if ((iJ & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && rVar.y() >= 7 && rVar.a() >= 7) {
            if ((rVar.y() & 16) != 16) {
                z2 = false;
            }
            if (z2) {
                byte[] bArr = new byte[6];
                rVar.h(bArr, 0, 6);
                return c(bArr);
            }
        }
        return -9223372036854775807L;
    }
}
