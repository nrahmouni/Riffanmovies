package g6;

import com.vungle.ads.internal.signals.SignalKey;
import io.bidmachine.media3.extractor.metadata.dvbsi.AppInfoTableDecoder;

/* JADX INFO: compiled from: ErrorCorrection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class i {
    public static final int[] a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};
    public static final int[][] b = {new int[]{228, 48, 15, 111, 62}, new int[]{23, 68, 144, 134, 240, 92, 254}, new int[]{28, 24, 185, 166, 223, 248, AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID, 255, SignalKey.AD_LOADED_PLAYED_DURATION, 61}, new int[]{175, 138, 205, 12, 194, 168, 39, 245, 60, 97, 120}, new int[]{41, 153, 158, 91, 61, 42, 142, 213, 97, 178, 100, 242}, new int[]{156, 97, 192, 252, 95, 9, 157, 119, 138, 45, 18, 186, 83, 185}, new int[]{83, 195, 100, 39, 188, 75, 66, 61, 241, 213, SignalKey.DURATION_AFTER_PREVIOUS_LOAD, 129, 94, 254, 225, 48, 90, 188}, new int[]{15, 195, 244, 9, 233, 71, 168, 2, 188, 160, 153, 145, 253, 79, SignalKey.SCREEN_ORIENTATION, 82, 27, 174, 186, 172}, new int[]{52, 190, 88, 205, SignalKey.DURATION_AFTER_PREVIOUS_LOAD, 39, 176, 21, 155, 197, 251, 223, 155, 21, 5, 172, 254, 124, 12, 181, 184, 96, 50, 193}, new int[]{211, 231, 43, 97, 71, 96, SignalKey.SESSION_COUNT, 174, 37, 151, 170, 53, 75, 34, 249, 121, 17, 138, SignalKey.AD_LOADED_PLAYED_DURATION, 213, 141, 136, 120, 151, 233, 168, 93, 255}, new int[]{245, 127, 242, 218, 130, 250, 162, 181, SignalKey.SESSION_DURATION, 120, 84, 179, 220, 251, 80, 182, 229, 18, 2, 4, 68, 33, SignalKey.SESSION_ID, 137, 95, 119, 115, 44, 175, 184, 59, 25, 225, 98, 81, 112}, new int[]{77, 193, 137, 31, 19, 38, 22, 153, 247, SignalKey.UNCLOSED_AD, 122, 2, 245, 133, 242, 8, 175, 95, 100, 9, 167, SignalKey.UNCLOSED_AD, 214, 111, 57, 121, 21, 1, 253, 57, 54, SignalKey.SESSION_ID, 248, 202, 69, 50, 150, 177, 226, 5, 9, 5}, new int[]{245, 132, 172, 223, 96, 32, 117, 22, 238, 133, 238, 231, 205, 188, 237, 87, 191, SignalKey.AD_SIGNAL, 16, 147, 118, 23, 37, 90, 170, 205, 131, 88, 120, 100, 66, 138, 186, 240, 82, 44, 176, 87, 187, 147, 160, 175, 69, 213, 92, 253, 225, 19}, new int[]{175, 9, 223, 238, 12, 17, 220, 208, 100, 29, 175, 170, 230, 192, 215, 235, 150, 159, 36, 223, 38, 200, 132, 54, 228, 146, 218, 234, 117, 203, 29, 232, 144, 238, 22, 150, 201, 117, 62, 207, 164, 13, 137, 245, 127, 67, 247, 28, 155, 43, 203, SignalKey.EVENT_ID, 233, 53, 143, 46}, new int[]{242, 93, 169, 50, 144, 210, 39, 118, 202, 188, 201, 189, 143, SignalKey.SCREEN_ORIENTATION, 196, 37, 185, 112, 134, 230, 245, 63, 197, 190, 250, SignalKey.AD_SIGNAL, 185, 221, 175, 64, 114, 71, 161, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, 130, 188, 17, 163, 31, 176, 170, 4, SignalKey.EVENT_ID, 232, 7, 94, 166, 224, 124, 86, 47, 11, 204}, new int[]{220, 228, 173, 89, 251, 149, 159, 56, 89, 33, 147, 244, 154, 36, 73, 127, 213, 136, 248, 180, 234, 197, 158, 177, 68, 122, 93, 213, 15, 160, 227, 236, 66, 139, 153, 185, 202, 167, 179, 25, 220, 232, 96, 210, 231, 136, 223, 239, 181, 241, 59, 52, 172, 25, 49, 232, 211, 189, 64, 54, SignalKey.SCREEN_ORIENTATION, 153, 132, 63, 96, SignalKey.SESSION_COUNT, 82, 186}};
    public static final int[] c = new int[256];
    public static final int[] d = new int[255];

    public static String a(CharSequence charSequence, int i2) {
        int i4;
        int i5;
        int i7 = 0;
        while (true) {
            int[] iArr = a;
            if (i7 >= iArr.length) {
                i7 = -1;
                break;
            }
            if (iArr[i7] == i2) {
                break;
            }
            i7++;
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("Illegal number of error correction codewords specified: ".concat(String.valueOf(i2)));
        }
        int[] iArr2 = b[i7];
        char[] cArr = new char[i2];
        for (int i8 = 0; i8 < i2; i8++) {
            cArr[i8] = 0;
        }
        for (int i9 = 0; i9 < charSequence.length(); i9++) {
            int i10 = i2 - 1;
            int iCharAt = cArr[i10] ^ charSequence.charAt(i9);
            while (i10 > 0) {
                if (iCharAt == 0 || (i5 = iArr2[i10]) == 0) {
                    cArr[i10] = cArr[i10 - 1];
                } else {
                    char c2 = cArr[i10 - 1];
                    int[] iArr3 = d;
                    int[] iArr4 = c;
                    cArr[i10] = (char) (iArr3[(iArr4[iCharAt] + iArr4[i5]) % 255] ^ c2);
                }
                i10--;
            }
            if (iCharAt == 0 || (i4 = iArr2[0]) == 0) {
                cArr[0] = 0;
            } else {
                int[] iArr5 = d;
                int[] iArr6 = c;
                cArr[0] = (char) iArr5[(iArr6[iCharAt] + iArr6[i4]) % 255];
            }
        }
        char[] cArr2 = new char[i2];
        for (int i11 = 0; i11 < i2; i11++) {
            cArr2[i11] = cArr[(i2 - i11) - 1];
        }
        return String.valueOf(cArr2);
    }

    static {
        int i2 = 1;
        for (int i4 = 0; i4 < 255; i4++) {
            d[i4] = i2;
            c[i2] = i4;
            i2 <<= 1;
            if (i2 >= 256) {
                i2 ^= 301;
            }
        }
    }

    public static String b(String str, k kVar) {
        if (str.length() == kVar.a()) {
            StringBuilder sb = new StringBuilder(kVar.a() + kVar.c());
            sb.append(str);
            int iF = kVar.f();
            if (iF == 1) {
                sb.append(a(str, kVar.c()));
            } else {
                sb.setLength(sb.capacity());
                int[] iArr = new int[iF];
                int[] iArr2 = new int[iF];
                int i2 = 0;
                while (i2 < iF) {
                    int i4 = i2 + 1;
                    iArr[i2] = kVar.b(i4);
                    iArr2[i2] = kVar.d(i4);
                    i2 = i4;
                }
                for (int i5 = 0; i5 < iF; i5++) {
                    StringBuilder sb2 = new StringBuilder(iArr[i5]);
                    for (int i7 = i5; i7 < kVar.a(); i7 += iF) {
                        sb2.append(str.charAt(i7));
                    }
                    String strA = a(sb2.toString(), iArr2[i5]);
                    int i8 = 0;
                    int i9 = i5;
                    while (i9 < iArr2[i5] * iF) {
                        sb.setCharAt(kVar.a() + i9, strA.charAt(i8));
                        i9 += iF;
                        i8++;
                    }
                }
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
    }
}
