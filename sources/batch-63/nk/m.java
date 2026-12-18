package nk;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;

/* JADX INFO: compiled from: HttpWriter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class m extends Writer {
    public final l a;
    public final hk.a b;
    public int c;
    public int d = 0;

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        while (i2 > 512) {
            write(str, i, 512);
            i += 512;
            i2 -= 512;
        }
        l lVar = this.a;
        if (lVar.h == null) {
            lVar.h = new char[512];
        }
        char[] cArr = lVar.h;
        str.getChars(i, i + i2, cArr, 0);
        write(cArr, 0, i2);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public final Writer d() throws IOException {
        l lVar = this.a;
        if (lVar.g == null) {
            l lVar2 = this.a;
            lVar.g = new OutputStreamWriter(lVar2.i, lVar2.f);
        }
        return this.a.g;
    }

    public void e(String str) {
        if (str == null || "ISO-8859-1".equalsIgnoreCase(str)) {
            this.c = 1;
        } else if ("UTF-8".equalsIgnoreCase(str)) {
            this.c = 2;
        } else {
            this.c = 0;
            String str2 = this.a.f;
            if (str2 == null || !str2.equalsIgnoreCase(str)) {
                this.a.g = null;
            }
        }
        l lVar = this.a;
        lVar.f = str;
        if (lVar.i == null) {
            lVar.i = new tk.g(512);
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        this.a.flush();
    }

    public m(l lVar) {
        this.a = lVar;
        this.b = lVar.c;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0178 */
    /* JADX WARN: Code duplicated, block: B:93:0x0175 */
    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        int codePoint;
        int i3;
        l lVar = this.a;
        while (i2 > 0) {
            lVar.i.reset();
            int length = i2 <= 512 ? i2 : 512;
            int i4 = this.c;
            if (i4 != 0) {
                int i5 = 0;
                if (i4 == 1) {
                    byte[] bArrD = lVar.i.d();
                    int count = lVar.i.getCount();
                    if (length > bArrD.length - count) {
                        length = bArrD.length - count;
                    }
                    while (i5 < length) {
                        char c = cArr[i + i5];
                        int i6 = count + 1;
                        if (c >= 256) {
                            c = '?';
                        }
                        bArrD[count] = (byte) c;
                        i5++;
                        count = i6;
                    }
                    if (count >= 0) {
                        lVar.i.e(count);
                    }
                } else if (i4 == 2) {
                    byte[] bArrD2 = lVar.i.d();
                    int count2 = lVar.i.getCount();
                    if (count2 + length > bArrD2.length) {
                        length = bArrD2.length - count2;
                    }
                    int i7 = 0;
                    while (i7 < length) {
                        char c2 = cArr[i + i7];
                        if (this.d == 0) {
                            boolean zIsHighSurrogate = Character.isHighSurrogate(c2);
                            codePoint = c2;
                            if (zIsHighSurrogate) {
                                this.d = c2;
                            }
                            i7++;
                        } else {
                            char c3 = c2;
                            if (Character.isLowSurrogate(c3)) {
                                codePoint = Character.toCodePoint((char) this.d, c3);
                            } else {
                                int i8 = this.d;
                                this.d = 0;
                                i7--;
                                codePoint = i8;
                            }
                        }
                        if ((codePoint & (-128)) != 0) {
                            if ((codePoint & (-2048)) == 0) {
                                if (count2 + 2 <= bArrD2.length) {
                                    int i9 = count2 + 1;
                                    bArrD2[count2] = (byte) ((codePoint >> 6) | 192);
                                    count2 = i9 + 1;
                                    bArrD2[i9] = (byte) ((codePoint & 63) | 128);
                                    this.d = 0;
                                    if (count2 == bArrD2.length) {
                                        i7++;
                                    } else {
                                        i7++;
                                    }
                                }
                            } else if (((-65536) & codePoint) == 0) {
                                if (count2 + 3 <= bArrD2.length) {
                                    int i10 = count2 + 1;
                                    bArrD2[count2] = (byte) ((codePoint >> 12) | 224);
                                    int i11 = i10 + 1;
                                    bArrD2[i10] = (byte) (((codePoint >> 6) & 63) | 128);
                                    i3 = i11 + 1;
                                    bArrD2[i11] = (byte) ((codePoint & 63) | 128);
                                    count2 = i3;
                                    this.d = 0;
                                    if (count2 == bArrD2.length) {
                                        i7++;
                                    } else {
                                        i7++;
                                    }
                                }
                            } else if (((-14680064) & codePoint) == 0) {
                                if (count2 + 4 <= bArrD2.length) {
                                    int i12 = count2 + 1;
                                    bArrD2[count2] = (byte) ((codePoint >> 18) | 240);
                                    int i13 = i12 + 1;
                                    bArrD2[i12] = (byte) (((codePoint >> 12) & 63) | 128);
                                    int i14 = i13 + 1;
                                    bArrD2[i13] = (byte) (((codePoint >> 6) & 63) | 128);
                                    count2 = i14 + 1;
                                    bArrD2[i14] = (byte) ((codePoint & 63) | 128);
                                    this.d = 0;
                                    if (count2 == bArrD2.length) {
                                        i7++;
                                    } else {
                                        i7++;
                                    }
                                }
                            } else if (((-201326592) & codePoint) == 0) {
                                if (count2 + 5 <= bArrD2.length) {
                                    int i15 = count2 + 1;
                                    bArrD2[count2] = (byte) ((codePoint >> 24) | 248);
                                    int i16 = i15 + 1;
                                    bArrD2[i15] = (byte) (((codePoint >> 18) & 63) | 128);
                                    int i17 = i16 + 1;
                                    bArrD2[i16] = (byte) (((codePoint >> 12) & 63) | 128);
                                    int i18 = i17 + 1;
                                    bArrD2[i17] = (byte) (((codePoint >> 6) & 63) | 128);
                                    i3 = i18 + 1;
                                    bArrD2[i18] = (byte) ((codePoint & 63) | 128);
                                    count2 = i3;
                                    this.d = 0;
                                    if (count2 == bArrD2.length) {
                                        i7++;
                                    } else {
                                        i7++;
                                    }
                                }
                            } else {
                                if ((Integer.MIN_VALUE & codePoint) == 0) {
                                    if (count2 + 6 <= bArrD2.length) {
                                        int i19 = count2 + 1;
                                        bArrD2[count2] = (byte) ((codePoint >> 30) | 252);
                                        int i20 = i19 + 1;
                                        bArrD2[i19] = (byte) (((codePoint >> 24) & 63) | 128);
                                        int i21 = i20 + 1;
                                        bArrD2[i20] = (byte) (((codePoint >> 18) & 63) | 128);
                                        int i22 = i21 + 1;
                                        bArrD2[i21] = (byte) (((codePoint >> 12) & 63) | 128);
                                        int i23 = i22 + 1;
                                        bArrD2[i22] = (byte) (((codePoint >> 6) & 63) | 128);
                                        count2 = i23 + 1;
                                        bArrD2[i23] = (byte) ((codePoint & 63) | 128);
                                    }
                                } else {
                                    bArrD2[count2] = 63;
                                    count2++;
                                }
                                this.d = 0;
                                if (count2 == bArrD2.length) {
                                    i7++;
                                } else {
                                    i7++;
                                }
                            }
                            length = i7;
                            break;
                        }
                        if (count2 >= bArrD2.length) {
                            length = i7;
                            break;
                        } else {
                            bArrD2[count2] = (byte) codePoint;
                            count2++;
                            i7++;
                        }
                    }
                    lVar.i.e(count2);
                } else {
                    throw new IllegalStateException();
                }
            } else {
                Writer writerD = d();
                writerD.write(cArr, i, length);
                writerD.flush();
            }
            lVar.i.writeTo(lVar);
            i2 -= length;
            i += length;
        }
    }
}
