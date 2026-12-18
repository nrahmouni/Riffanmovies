package l3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import e5.r;
import java.nio.ByteBuffer;
import okio.Utf8;

/* JADX INFO: compiled from: Ac3Util.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a {
    public static final int[] a = {1, 2, 3, 6};
    public static final int[] b = {48000, 44100, 32000};
    public static final int[] c = {24000, 22050, 16000};
    public static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    public static final int[] f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: compiled from: Ac3Util.java */
    public static final class b {

        @Nullable
        public final String a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public b(@Nullable String str, int i, int i2, int i3, int i4, int i5) {
            this.a = str;
            this.b = i;
            this.d = i2;
            this.c = i3;
            this.e = i4;
            this.f = i5;
        }
    }

    public static int f(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b2 = bArr[4];
        return b((b2 & 192) >> 6, b2 & Utf8.REPLACEMENT_BYTE);
    }

    public static Format g(r rVar, String str, String str2, @Nullable DrmInitData drmInitData) {
        rVar.M(2);
        int i = b[(rVar.y() & 192) >> 6];
        int iY = rVar.y();
        int i2 = d[(iY & 14) >> 1];
        if ((iY & 1) != 0) {
            i2++;
        }
        if (((rVar.y() & 30) >> 1) > 0 && (2 & rVar.y()) != 0) {
            i2 += 2;
        }
        return Format.p(str, (rVar.a() <= 0 || (rVar.y() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc", null, -1, -1, i2, i, null, drmInitData, 0, str2);
    }

    public static int i(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b2 = bArr[7];
            if ((b2 & 254) == 186) {
                return 40 << ((bArr[(b2 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }

    public static int b(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = b;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = e[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }

    public static b e(e5.q qVar) {
        int iB;
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        int iH;
        int i5;
        int i6;
        int i7;
        int i8;
        int iE = qVar.e();
        qVar.q(40);
        boolean z = qVar.h(5) > 10;
        qVar.o(iE);
        int i9 = -1;
        if (z) {
            qVar.q(16);
            int iH2 = qVar.h(2);
            if (iH2 == 0) {
                i9 = 0;
            } else if (iH2 == 1) {
                i9 = 1;
            } else if (iH2 == 2) {
                i9 = 2;
            }
            qVar.q(3);
            iB = (qVar.h(11) + 1) * 2;
            int iH3 = qVar.h(2);
            if (iH3 == 3) {
                i = c[qVar.h(2)];
                i5 = 6;
                iH = 3;
            } else {
                iH = qVar.h(2);
                i5 = a[iH];
                i = b[iH3];
            }
            i2 = i5 * 256;
            int iH4 = qVar.h(3);
            boolean zG = qVar.g();
            i3 = d[iH4] + (zG ? 1 : 0);
            qVar.q(10);
            if (qVar.g()) {
                qVar.q(8);
            }
            if (iH4 == 0) {
                qVar.q(5);
                if (qVar.g()) {
                    qVar.q(8);
                }
            }
            if (i9 == 1 && qVar.g()) {
                qVar.q(16);
            }
            if (qVar.g()) {
                if (iH4 > 2) {
                    qVar.q(2);
                }
                if ((iH4 & 1) == 0 || iH4 <= 2) {
                    i7 = 6;
                } else {
                    i7 = 6;
                    qVar.q(6);
                }
                if ((iH4 & 4) != 0) {
                    qVar.q(i7);
                }
                if (zG && qVar.g()) {
                    qVar.q(5);
                }
                if (i9 == 0) {
                    if (qVar.g()) {
                        i8 = 6;
                        qVar.q(6);
                    } else {
                        i8 = 6;
                    }
                    if (iH4 == 0 && qVar.g()) {
                        qVar.q(i8);
                    }
                    if (qVar.g()) {
                        qVar.q(i8);
                    }
                    int iH5 = qVar.h(2);
                    if (iH5 == 1) {
                        qVar.q(5);
                    } else if (iH5 == 2) {
                        qVar.q(12);
                    } else if (iH5 == 3) {
                        int iH6 = qVar.h(5);
                        if (qVar.g()) {
                            qVar.q(5);
                            if (qVar.g()) {
                                qVar.q(4);
                            }
                            if (qVar.g()) {
                                qVar.q(4);
                            }
                            if (qVar.g()) {
                                qVar.q(4);
                            }
                            if (qVar.g()) {
                                qVar.q(4);
                            }
                            if (qVar.g()) {
                                qVar.q(4);
                            }
                            if (qVar.g()) {
                                qVar.q(4);
                            }
                            if (qVar.g()) {
                                qVar.q(4);
                            }
                            if (qVar.g()) {
                                if (qVar.g()) {
                                    qVar.q(4);
                                }
                                if (qVar.g()) {
                                    qVar.q(4);
                                }
                            }
                        }
                        if (qVar.g()) {
                            qVar.q(5);
                            if (qVar.g()) {
                                qVar.q(7);
                                if (qVar.g()) {
                                    qVar.q(8);
                                }
                            }
                        }
                        qVar.q((iH6 + 2) * 8);
                        qVar.c();
                    }
                    if (iH4 < 2) {
                        if (qVar.g()) {
                            qVar.q(14);
                        }
                        if (iH4 == 0 && qVar.g()) {
                            qVar.q(14);
                        }
                    }
                    if (qVar.g()) {
                        if (iH == 0) {
                            qVar.q(5);
                        } else {
                            for (int i10 = 0; i10 < i5; i10++) {
                                if (qVar.g()) {
                                    qVar.q(5);
                                }
                            }
                        }
                    }
                }
            }
            if (qVar.g()) {
                qVar.q(5);
                if (iH4 == 2) {
                    qVar.q(4);
                }
                if (iH4 >= 6) {
                    qVar.q(2);
                }
                if (qVar.g()) {
                    qVar.q(8);
                }
                if (iH4 == 0 && qVar.g()) {
                    qVar.q(8);
                }
                if (iH3 < 3) {
                    qVar.p();
                }
            }
            if (i9 == 0 && iH != 3) {
                qVar.p();
            }
            if (i9 == 2 && (iH == 3 || qVar.g())) {
                i6 = 6;
                qVar.q(6);
            } else {
                i6 = 6;
            }
            str = (qVar.g() && qVar.h(i6) == 1 && qVar.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i4 = i9;
        } else {
            qVar.q(32);
            int iH7 = qVar.h(2);
            String str2 = iH7 == 3 ? null : "audio/ac3";
            iB = b(iH7, qVar.h(6));
            qVar.q(8);
            int iH8 = qVar.h(3);
            if ((iH8 & 1) != 0 && iH8 != 1) {
                qVar.q(2);
            }
            if ((iH8 & 4) != 0) {
                qVar.q(2);
            }
            if (iH8 == 2) {
                qVar.q(2);
            }
            int[] iArr = b;
            i = iH7 < iArr.length ? iArr[iH7] : -1;
            i2 = 1536;
            i3 = d[iH8] + (qVar.g() ? 1 : 0);
            i4 = -1;
            str = str2;
        }
        return new b(str, i4, i3, i, iB, i2);
    }

    public static int a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i = iPosition; i <= iLimit; i++) {
            if ((byteBuffer.getInt(i + 4) & (-16777217)) == -1167101192) {
                return i - iPosition;
            }
        }
        return -1;
    }

    public static Format c(r rVar, String str, String str2, @Nullable DrmInitData drmInitData) {
        int i = b[(rVar.y() & 192) >> 6];
        int iY = rVar.y();
        int i2 = d[(iY & 56) >> 3];
        if ((iY & 4) != 0) {
            i2++;
        }
        return Format.p(str, "audio/ac3", null, -1, -1, i2, i, null, drmInitData, 0, str2);
    }

    public static int d(ByteBuffer byteBuffer) {
        boolean z;
        int i = 3;
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
                i = (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4;
            }
            return a[i] * 256;
        }
        return 1536;
    }

    public static int h(ByteBuffer byteBuffer, int i) {
        boolean z;
        int i2;
        if ((byteBuffer.get(byteBuffer.position() + i + 7) & 255) == 187) {
            z = true;
        } else {
            z = false;
        }
        int iPosition = byteBuffer.position() + i;
        if (z) {
            i2 = 9;
        } else {
            i2 = 8;
        }
        return 40 << ((byteBuffer.get(iPosition + i2) >> 4) & 7);
    }
}
