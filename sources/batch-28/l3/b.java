package l3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import e5.r;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Ac4Util.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b {
    public static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX INFO: renamed from: l3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Ac4Util.java */
    public static final class C0008b {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        public C0008b(int i, int i2, int i3, int i4, int i5) {
            this.a = i;
            this.c = i2;
            this.b = i3;
            this.d = i4;
            this.e = i5;
        }
    }

    public static void a(int i, r rVar) {
        rVar.H(7);
        byte[] bArr = rVar.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & 255);
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
    }

    public static Format b(r rVar, String str, String str2, @Nullable DrmInitData drmInitData) {
        rVar.M(1);
        return Format.p(str, "audio/ac4", null, -1, -1, 2, ((rVar.y() & 32) >> 5) == 1 ? 48000 : 44100, null, drmInitData, 0, str2);
    }

    public static int e(byte[] bArr, int i) {
        int i2 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i3 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i3 == 65535) {
            i3 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i2 = 4;
        }
        if (i == 44097) {
            i2 += 2;
        }
        return i3 + i2;
    }

    public static int f(e5.q qVar, int i) {
        int i2 = 0;
        while (true) {
            int iH = i2 + qVar.h(i);
            if (!qVar.g()) {
                return iH;
            }
            i2 = (iH + 1) << i;
        }
    }

    public static int c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return d(new e5.q(bArr)).e;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x008a */
    /* JADX WARN: Code duplicated, block: B:45:0x008e */
    public static C0008b d(e5.q qVar) {
        int i;
        int i2;
        int iH = qVar.h(16);
        int iH2 = qVar.h(16);
        if (iH2 == 65535) {
            iH2 = qVar.h(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = iH2 + i;
        if (iH == 44097) {
            i3 += 2;
        }
        int i4 = i3;
        int iH3 = qVar.h(2);
        if (iH3 == 3) {
            iH3 += f(qVar, 2);
        }
        int i5 = iH3;
        int iH4 = qVar.h(10);
        if (qVar.g() && qVar.h(3) > 0) {
            qVar.q(2);
        }
        int i6 = qVar.g() ? 48000 : 44100;
        int iH5 = qVar.h(4);
        int i7 = 0;
        if (i6 == 44100 && iH5 == 13) {
            i2 = a[iH5];
        } else {
            if (i6 == 48000) {
                int[] iArr = a;
                if (iH5 < iArr.length) {
                    i7 = iArr[iH5];
                    int i8 = iH4 % 5;
                    if (i8 == 1) {
                        if (iH5 != 3 || iH5 == 8) {
                            i7++;
                        }
                    } else if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 == 4 && (iH5 == 3 || iH5 == 8 || iH5 == 11)) {
                                i7++;
                            }
                        } else if (iH5 != 3) {
                            i7++;
                        } else {
                            i7++;
                        }
                    } else if (iH5 == 8 || iH5 == 11) {
                        i7++;
                    }
                }
            }
            i2 = i7;
        }
        return new C0008b(i5, 2, i6, i4, i2);
    }
}
