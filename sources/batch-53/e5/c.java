package e5;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.scwang.smart.refresh.header.classics.R$styleable;
import io.bidmachine.media3.extractor.ts.TsExtractor;
import java.util.ArrayList;

/* JADX INFO: compiled from: CodecSpecificDataUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c {
    public static final byte[] a = {0, 0, 0, 1};
    public static final int[] b = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static byte[] a(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & TsExtractor.TS_STREAM_TYPE_DC2_H262) | ((i3 << 3) & 120))};
    }

    public static byte[] b(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int[] iArr = b;
            if (i4 >= iArr.length) {
                break;
            }
            if (i == iArr[i4]) {
                i5 = i4;
            }
            i4++;
        }
        int i6 = -1;
        while (true) {
            int[] iArr2 = c;
            if (i3 >= iArr2.length) {
                break;
            }
            if (i2 == iArr2[i3]) {
                i6 = i3;
            }
            i3++;
        }
        if (i != -1 && i6 != -1) {
            return a(2, i5, i6);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i + ", " + i2);
    }

    public static String c(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static int e(byte[] bArr, int i) {
        int length = bArr.length - a.length;
        while (i <= length) {
            if (h(bArr, i)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int f(q qVar) {
        int iH = qVar.h(5);
        return iH == 31 ? qVar.h(6) + 32 : iH;
    }

    public static int g(q qVar) {
        int iH = qVar.h(4);
        if (iH == 15) {
            return qVar.h(24);
        }
        a.a(iH < 13);
        return b[iH];
    }

    public static boolean h(byte[] bArr, int i) {
        if (bArr.length - i <= a.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = a;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    public static void l(q qVar, int i, int i2) {
        qVar.q(1);
        if (qVar.g()) {
            qVar.q(14);
        }
        boolean zG = qVar.g();
        if (i2 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i == 6 || i == 20) {
            qVar.q(3);
        }
        if (zG) {
            if (i == 22) {
                qVar.q(16);
            }
            if (i == 17 || i == 19 || i == 20 || i == 23) {
                qVar.q(3);
            }
            qVar.q(1);
        }
    }

    @Nullable
    public static byte[][] m(byte[] bArr) {
        if (!h(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iE = 0;
        do {
            arrayList.add(Integer.valueOf(iE));
            iE = e(bArr, iE + a.length);
        } while (iE != -1);
        byte[][] bArr2 = new byte[arrayList.size()][];
        int i = 0;
        while (i < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i)).intValue();
            int iIntValue2 = (i < arrayList.size() + (-1) ? ((Integer) arrayList.get(i + 1)).intValue() : bArr.length) - iIntValue;
            byte[] bArr3 = new byte[iIntValue2];
            System.arraycopy(bArr, iIntValue, bArr3, 0, iIntValue2);
            bArr2[i] = bArr3;
            i++;
        }
        return bArr2;
    }

    public static byte[] d(byte[] bArr, int i, int i2) {
        byte[] bArr2 = a;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, bArr2.length, i2);
        return bArr3;
    }

    public static Pair<Integer, Integer> j(byte[] bArr) throws ParserException {
        return i(new q(bArr), false);
    }

    public static Pair<Integer, Integer> k(byte[] bArr) {
        r rVar = new r(bArr);
        rVar.L(9);
        int iY = rVar.y();
        rVar.L(20);
        return Pair.create(Integer.valueOf(rVar.C()), Integer.valueOf(iY));
    }

    public static Pair<Integer, Integer> i(q qVar, boolean z) throws ParserException {
        int iF = f(qVar);
        int iG = g(qVar);
        int iH = qVar.h(4);
        if (iF == 5 || iF == 29) {
            iG = g(qVar);
            iF = f(qVar);
            if (iF == 22) {
                iH = qVar.h(4);
            }
        }
        boolean z2 = true;
        if (z) {
            if (iF != 1 && iF != 2 && iF != 3 && iF != 4 && iF != 6 && iF != 7 && iF != 17) {
                switch (iF) {
                    case R$styleable.ClassicsHeader_srlTextSizeTitle /* 19 */:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw new ParserException("Unsupported audio object type: " + iF);
                }
            }
            l(qVar, iF, iH);
            switch (iF) {
                case 17:
                case R$styleable.ClassicsHeader_srlTextSizeTitle /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iH2 = qVar.h(2);
                    if (iH2 == 2 || iH2 == 3) {
                        throw new ParserException("Unsupported epConfig: " + iH2);
                    }
                    break;
            }
        }
        int i = c[iH];
        if (i == -1) {
            z2 = false;
        }
        a.a(z2);
        return Pair.create(Integer.valueOf(iG), Integer.valueOf(i));
    }
}
