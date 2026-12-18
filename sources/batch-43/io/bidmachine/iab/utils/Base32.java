package io.bidmachine.iab.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class Base32 {
    private static final byte[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};

    public static final class b {
        public long a;
        public byte[] b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f210e;
        public int f;

        private b() {
        }
    }

    private int a(int i, int i2) {
        int i3 = i - Integer.MIN_VALUE;
        int i5 = i2 - Integer.MIN_VALUE;
        if (i3 < i5) {
            return -1;
        }
        return i3 == i5 ? 0 : 1;
    }

    private int a(b bVar) {
        if (bVar.b != null) {
            return bVar.c - bVar.f209d;
        }
        return 0;
    }

    @NonNull
    public String decode(@NonNull String str) {
        return decode(str.getBytes(Charset.forName("UTF-8")));
    }

    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v20 */
    private void a(byte[] bArr, int i, int i2, b bVar) {
        byte b2;
        if (bVar.f210e) {
            return;
        }
        ?? r3 = 1;
        if (i2 < 0) {
            bVar.f210e = true;
        }
        int i3 = 0;
        int i5 = i;
        while (i3 < i2) {
            int i6 = i5 + 1;
            byte b3 = bArr[i5];
            if (b3 == 61) {
                bVar.f210e = r3;
                break;
            }
            byte[] bArrA = a(7, bVar);
            if (b3 >= 0) {
                byte[] bArr2 = a;
                if (b3 < bArr2.length && (b2 = bArr2[b3]) >= 0) {
                    int i7 = (bVar.f + r3) % 8;
                    bVar.f = i7;
                    long j = (bVar.a << 5) + ((long) b2);
                    bVar.a = j;
                    if (i7 == 0) {
                        int i8 = bVar.c;
                        bArrA[i8] = (byte) ((j >> 32) & 255);
                        bArrA[i8 + 1] = (byte) ((j >> 24) & 255);
                        bArrA[i8 + 2] = (byte) ((j >> 16) & 255);
                        bArrA[i8 + 3] = (byte) ((j >> 8) & 255);
                        bVar.c = i8 + 5;
                        bArrA[i8 + 4] = (byte) (j & 255);
                    }
                }
            }
            i3++;
            i5 = i6;
            r3 = 1;
        }
        if (!bVar.f210e || bVar.f <= 0) {
            return;
        }
        byte[] bArrA2 = a(7, bVar);
        switch (bVar.f) {
            case 1:
            case 2:
                int i10 = bVar.c;
                bVar.c = i10 + 1;
                bArrA2[i10] = (byte) ((bVar.a >> 2) & 255);
                return;
            case 3:
                int i11 = bVar.c;
                bVar.c = i11 + 1;
                bArrA2[i11] = (byte) ((bVar.a >> 7) & 255);
                return;
            case 4:
                long j2 = bVar.a;
                long j4 = j2 >> 4;
                bVar.a = j4;
                int i12 = bVar.c;
                bArrA2[i12] = (byte) ((j2 >> 12) & 255);
                bVar.c = i12 + 2;
                bArrA2[i12 + 1] = (byte) (j4 & 255);
                return;
            case 5:
                long j5 = bVar.a;
                long j6 = j5 >> 1;
                bVar.a = j6;
                int i13 = bVar.c;
                bArrA2[i13] = (byte) ((j5 >> 17) & 255);
                bArrA2[i13 + 1] = (byte) ((j5 >> 9) & 255);
                bVar.c = i13 + 3;
                bArrA2[i13 + 2] = (byte) (j6 & 255);
                return;
            case 6:
                long j7 = bVar.a;
                long j8 = j7 >> 6;
                bVar.a = j8;
                int i14 = bVar.c;
                bArrA2[i14] = (byte) ((j7 >> 22) & 255);
                bArrA2[i14 + 1] = (byte) ((j7 >> 14) & 255);
                bVar.c = i14 + 3;
                bArrA2[i14 + 2] = (byte) (j8 & 255);
                return;
            case 7:
                long j9 = bVar.a;
                long j10 = j9 >> 3;
                bVar.a = j10;
                int i15 = bVar.c;
                bArrA2[i15] = (byte) ((j9 >> 27) & 255);
                bArrA2[i15 + 1] = (byte) ((j9 >> 19) & 255);
                bArrA2[i15 + 2] = (byte) ((j9 >> 11) & 255);
                bVar.c = i15 + 4;
                bArrA2[i15 + 3] = (byte) (j10 & 255);
                return;
            default:
                throw new IllegalStateException("Impossible modulus " + bVar.f);
        }
    }

    @NonNull
    public String decode(@Nullable byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new String(bArr);
        }
        b bVar = new b();
        a(bArr, 0, bArr.length, bVar);
        a(bArr, 0, -1, bVar);
        int i = bVar.c;
        byte[] bArr2 = new byte[i];
        a(bArr2, i, bVar);
        return new String(bArr2);
    }

    private byte[] a(int i, b bVar) {
        byte[] bArr = bVar.b;
        if (bArr == null) {
            bVar.b = new byte[Math.max(i, 8192)];
            bVar.c = 0;
            bVar.f209d = 0;
        } else {
            int i2 = bVar.c + i;
            if (i2 - bArr.length > 0) {
                return a(bVar, i2);
            }
        }
        return bVar.b;
    }

    private void a(byte[] bArr, int i, b bVar) {
        if (bVar.b != null) {
            int iMin = Math.min(a(bVar), i);
            System.arraycopy(bVar.b, bVar.f209d, bArr, 0, iMin);
            int i2 = bVar.f209d + iMin;
            bVar.f209d = i2;
            if (i2 >= bVar.c) {
                bVar.b = null;
            }
        }
    }

    private byte[] a(b bVar, int i) {
        int length = bVar.b.length * 2;
        if (a(length, i) < 0) {
            length = i;
        }
        if (a(length, 2147483639) > 0) {
            length = Math.max(i, 2147483639);
        }
        byte[] bArr = new byte[length];
        byte[] bArr2 = bVar.b;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        bVar.b = bArr;
        return bArr;
    }
}
