package o3;

import com.google.android.exoplayer2.ParserException;
import e5.h0;
import java.io.IOException;
import okhttp3.internal.http2.Settings;
import okio.internal.ZipKt;

/* JADX INFO: compiled from: FlacFrameReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l {

    /* JADX INFO: compiled from: FlacFrameReader.java */
    public static final class a {
        public long a;
    }

    public static boolean f(int i, e5.h hVar) {
        return i == 0 || i == hVar.i;
    }

    public static boolean g(int i, e5.h hVar) {
        if (i <= 7) {
            return i == hVar.g - 1;
        }
        return i <= 10 && hVar.g == 2;
    }

    public static boolean d(e5.r rVar, e5.h hVar, int i, a aVar) {
        int iC = rVar.c();
        long jA = rVar.A();
        long j = jA >>> 16;
        if (j != i) {
            return false;
        }
        return g((int) ((jA >> 4) & 15), hVar) && f((int) ((jA >> 1) & 7), hVar) && !(((jA & 1) > 1L ? 1 : ((jA & 1) == 1L ? 0 : -1)) == 0) && c(rVar, hVar, ((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)) == 0, aVar) && a(rVar, hVar, (int) ((jA >> 12) & 15)) && e(rVar, hVar, (int) ((jA >> 8) & 15)) && b(rVar, iC);
    }

    public static boolean e(e5.r rVar, e5.h hVar, int i) {
        int i2 = hVar.e;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == hVar.f;
        }
        if (i == 12) {
            return rVar.y() * 1000 == i2;
        }
        if (i > 14) {
            return false;
        }
        int iE = rVar.E();
        if (i == 14) {
            iE *= 10;
        }
        return iE == i2;
    }

    public static boolean a(e5.r rVar, e5.h hVar, int i) {
        int iJ = j(rVar, i);
        if (iJ != -1 && iJ <= hVar.b) {
            return true;
        }
        return false;
    }

    public static boolean b(e5.r rVar, int i) {
        if (rVar.y() == h0.u(rVar.a, i, rVar.c() - 1, 0)) {
            return true;
        }
        return false;
    }

    public static boolean c(e5.r rVar, e5.h hVar, boolean z, a aVar) {
        try {
            long jF = rVar.F();
            if (!z) {
                jF *= (long) hVar.b;
            }
            aVar.a = jF;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean h(h hVar, e5.h hVar2, int i, a aVar) throws InterruptedException, IOException {
        long peekPosition = hVar.getPeekPosition();
        byte[] bArr = new byte[2];
        hVar.peekFully(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
            hVar.resetPeekPosition();
            hVar.advancePeekPosition((int) (peekPosition - hVar.getPosition()));
            return false;
        }
        e5.r rVar = new e5.r(16);
        System.arraycopy(bArr, 0, rVar.a, 0, 2);
        rVar.K(j.a(hVar, rVar.a, 2, 14));
        hVar.resetPeekPosition();
        hVar.advancePeekPosition((int) (peekPosition - hVar.getPosition()));
        return d(rVar, hVar2, i, aVar);
    }

    public static long i(h hVar, e5.h hVar2) throws InterruptedException, IOException {
        int i;
        hVar.resetPeekPosition();
        boolean z = true;
        hVar.advancePeekPosition(1);
        byte[] bArr = new byte[1];
        hVar.peekFully(bArr, 0, 1);
        if ((bArr[0] & 1) != 1) {
            z = false;
        }
        hVar.advancePeekPosition(2);
        if (z) {
            i = 7;
        } else {
            i = 6;
        }
        e5.r rVar = new e5.r(i);
        rVar.K(j.a(hVar, rVar.a, 0, i));
        hVar.resetPeekPosition();
        a aVar = new a();
        if (c(rVar, hVar2, z, aVar)) {
            return aVar.a;
        }
        throw new ParserException();
    }

    public static int j(e5.r rVar, int i) {
        switch (i) {
            case Settings.HEADER_TABLE_SIZE /* 1 */:
                return 192;
            case Settings.ENABLE_PUSH /* 2 */:
            case 3:
            case Settings.MAX_CONCURRENT_STREAMS /* 4 */:
            case Settings.MAX_FRAME_SIZE /* 5 */:
                return 576 << (i - 2);
            case Settings.MAX_HEADER_LIST_SIZE /* 6 */:
                return rVar.y() + 1;
            case Settings.INITIAL_WINDOW_SIZE /* 7 */:
                return rVar.E() + 1;
            case ZipKt.COMPRESSION_METHOD_DEFLATED /* 8 */:
            case 9:
            case Settings.COUNT /* 10 */:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }
}
