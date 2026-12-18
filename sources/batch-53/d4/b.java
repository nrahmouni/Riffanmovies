package d4;

import a4.c;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import e5.h0;
import e5.k;
import e5.q;
import e5.r;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.extractor.ts.TsExtractor;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import m3.e;

/* JADX INFO: compiled from: Id3Decoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b implements a4.a {
    public static final a b = new d4.a();

    @Nullable
    public final a a;

    /* JADX INFO: compiled from: Id3Decoder.java */
    public interface a {
        boolean evaluate(int i, int i2, int i3, int i4, int i5);
    }

    /* JADX INFO: renamed from: d4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Id3Decoder.java */
    public static final class C0001b {
        public final int a;
        public final boolean b;
        public final int c;

        public C0001b(int i, boolean z, int i2) {
            this.a = i;
            this.b = z;
            this.c = i2;
        }
    }

    public b() {
        this(null);
    }

    public static ChapterFrame g(r rVar, int i, int i2, boolean z, int i3, @Nullable a aVar) throws UnsupportedEncodingException {
        int iC = rVar.c();
        int iX = x(rVar.a, iC);
        String str = new String(rVar.a, iC, iX - iC, "ISO-8859-1");
        rVar.L(iX + 1);
        int iJ = rVar.j();
        int iJ2 = rVar.j();
        long jA = rVar.A();
        long j = jA == 4294967295L ? -1L : jA;
        long jA2 = rVar.A();
        long j2 = jA2 == 4294967295L ? -1L : jA2;
        ArrayList arrayList = new ArrayList();
        int i4 = iC + i;
        while (rVar.c() < i4) {
            Id3Frame id3FrameJ = j(i2, rVar, z, i3, aVar);
            if (id3FrameJ != null) {
                arrayList.add(id3FrameJ);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, iJ, iJ2, j, j2, id3FrameArr);
    }

    public static ChapterTocFrame h(r rVar, int i, int i2, boolean z, int i3, @Nullable a aVar) throws UnsupportedEncodingException {
        int iC = rVar.c();
        int iX = x(rVar.a, iC);
        String str = new String(rVar.a, iC, iX - iC, "ISO-8859-1");
        rVar.L(iX + 1);
        int iY = rVar.y();
        boolean z2 = (iY & 2) != 0;
        boolean z3 = (iY & 1) != 0;
        int iY2 = rVar.y();
        String[] strArr = new String[iY2];
        for (int i4 = 0; i4 < iY2; i4++) {
            int iC2 = rVar.c();
            int iX2 = x(rVar.a, iC2);
            strArr[i4] = new String(rVar.a, iC2, iX2 - iC2, "ISO-8859-1");
            rVar.L(iX2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = iC + i;
        while (rVar.c() < i5) {
            Id3Frame id3FrameJ = j(i2, rVar, z, i3, aVar);
            if (id3FrameJ != null) {
                arrayList.add(id3FrameJ);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterTocFrame(str, z2, z3, strArr, id3FrameArr);
    }

    @Nullable
    public static CommentFrame i(r rVar, int i) throws UnsupportedEncodingException {
        if (i < 4) {
            return null;
        }
        int iY = rVar.y();
        String strU = u(iY);
        byte[] bArr = new byte[3];
        rVar.h(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        rVar.h(bArr2, 0, i2);
        int iW = w(bArr2, 0, iY);
        String str2 = new String(bArr2, 0, iW, strU);
        int iT = iW + t(iY);
        return new CommentFrame(str, str2, o(bArr2, iT, w(bArr2, iT, iY), strU));
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0198 */
    /* JADX WARN: Code duplicated, block: B:140:0x01a9 */
    /* JADX WARN: Code duplicated, block: B:141:0x01ab */
    /* JADX WARN: Code duplicated, block: B:146:0x01c3 */
    /* JADX WARN: Code duplicated, block: B:147:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:151:0x01db */
    /* JADX WARN: Code duplicated, block: B:152:0x01dd */
    /* JADX WARN: Code duplicated, block: B:157:0x01ea */
    @Nullable
    public static Id3Frame j(int i, r rVar, boolean z, int i2, @Nullable a aVar) {
        int iC;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Id3Frame id3FrameF;
        int iY = rVar.y();
        int iY2 = rVar.y();
        int iY3 = rVar.y();
        int iY4 = i >= 3 ? rVar.y() : 0;
        if (i == 4) {
            iC = rVar.C();
            if (!z) {
                iC = (((iC >> 24) & 255) << 21) | (iC & 255) | (((iC >> 8) & 255) << 7) | (((iC >> 16) & 255) << 14);
            }
        } else {
            iC = i == 3 ? rVar.C() : rVar.B();
        }
        int iZ = iC;
        int iE = i >= 3 ? rVar.E() : 0;
        if (iY == 0 && iY2 == 0 && iY3 == 0 && iY4 == 0 && iZ == 0 && iE == 0) {
            rVar.L(rVar.d());
            return null;
        }
        int iC2 = rVar.c() + iZ;
        if (iC2 > rVar.d()) {
            k.h("Id3Decoder", "Frame size exceeds remaining tag data");
            rVar.L(rVar.d());
            return null;
        }
        if (aVar != null) {
            i3 = iC2;
            if (!aVar.evaluate(i, iY, iY2, iY3, iY4)) {
                rVar.L(i3);
                return null;
            }
        } else {
            i3 = iC2;
        }
        if (i == 3) {
            int i4 = iE;
            z3 = (i4 & TsExtractor.TS_STREAM_TYPE_DC2_H262) != 0;
            z4 = (i4 & 64) != 0;
            z2 = (i4 & 32) != 0;
            z6 = z3;
            z5 = false;
        } else {
            int i5 = iE;
            if (i == 4) {
                boolean z7 = (i5 & 64) != 0;
                boolean z8 = (i5 & 8) != 0;
                boolean z9 = (i5 & 4) != 0;
                z5 = (i5 & 2) != 0;
                boolean z10 = (i5 & 1) != 0;
                z2 = z7;
                z3 = z10;
                z6 = z8;
                z4 = z9;
            } else {
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
            }
        }
        if (z6 || z4) {
            k.h("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            rVar.L(i3);
            return null;
        }
        if (z2) {
            iZ--;
            rVar.M(1);
        }
        if (z3) {
            iZ -= 4;
            rVar.M(4);
        }
        if (z5) {
            iZ = z(rVar, iZ);
        }
        try {
            if (iY == 84 && iY2 == 88 && iY3 == 88 && (i == 2 || iY4 == 88)) {
                id3FrameF = q(rVar, iZ);
            } else if (iY == 84) {
                id3FrameF = p(rVar, iZ, v(i, iY, iY2, iY3, iY4));
            } else if (iY == 87 && iY2 == 88 && iY3 == 88 && (i == 2 || iY4 == 88)) {
                id3FrameF = s(rVar, iZ);
            } else if (iY == 87) {
                id3FrameF = r(rVar, iZ, v(i, iY, iY2, iY3, iY4));
            } else if (iY == 80 && iY2 == 82 && iY3 == 73 && iY4 == 86) {
                id3FrameF = n(rVar, iZ);
            } else if (iY == 71 && iY2 == 69 && iY3 == 79 && (iY4 == 66 || i == 2)) {
                id3FrameF = k(rVar, iZ);
            } else if (i == 2) {
                if (iY == 80 && iY2 == 73 && iY3 == 67) {
                    id3FrameF = e(rVar, iZ, i);
                } else if (iY != 67 && iY2 == 79 && iY3 == 77 && (iY4 == 77 || i == 2)) {
                    id3FrameF = i(rVar, iZ);
                } else if (iY != 67 && iY2 == 72 && iY3 == 65 && iY4 == 80) {
                    id3FrameF = g(rVar, iZ, i, z, i2, aVar);
                } else if (iY != 67 && iY2 == 84 && iY3 == 79 && iY4 == 67) {
                    id3FrameF = h(rVar, iZ, i, z, i2, aVar);
                } else if (iY != 77 && iY2 == 76 && iY3 == 76 && iY4 == 84) {
                    id3FrameF = m(rVar, iZ);
                } else {
                    id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                }
            } else if (iY == 65 && iY2 == 80 && iY3 == 73 && iY4 == 67) {
                id3FrameF = e(rVar, iZ, i);
            } else if (iY != 67) {
                if (iY != 67) {
                    if (iY != 67) {
                        if (iY != 77) {
                            id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                        } else {
                            id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                        }
                    } else if (iY != 77) {
                        id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                    } else {
                        id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                    }
                } else if (iY != 67) {
                    if (iY != 77) {
                        id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                    } else {
                        id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                    }
                } else if (iY != 77) {
                    id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                } else {
                    id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                }
            } else if (iY != 67) {
                if (iY != 67) {
                    if (iY != 77) {
                        id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                    } else {
                        id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                    }
                } else if (iY != 77) {
                    id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                } else {
                    id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                }
            } else if (iY != 67) {
                if (iY != 77) {
                    id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                } else {
                    id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
                }
            } else if (iY != 77) {
                id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
            } else {
                id3FrameF = f(rVar, iZ, v(i, iY, iY2, iY3, iY4));
            }
            if (id3FrameF == null) {
                k.h("Id3Decoder", "Failed to decode frame: id=" + v(i, iY, iY2, iY3, iY4) + ", frameSize=" + iZ);
            }
            rVar.L(i3);
            return id3FrameF;
        } catch (UnsupportedEncodingException unused) {
            k.h("Id3Decoder", "Unsupported character encoding");
            return null;
        } finally {
            rVar.L(i3);
        }
    }

    @Nullable
    public static TextInformationFrame p(r rVar, int i, String str) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int iY = rVar.y();
        String strU = u(iY);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        rVar.h(bArr, 0, i2);
        return new TextInformationFrame(str, null, new String(bArr, 0, w(bArr, 0, iY), strU));
    }

    @Nullable
    public static TextInformationFrame q(r rVar, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int iY = rVar.y();
        String strU = u(iY);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        rVar.h(bArr, 0, i2);
        int iW = w(bArr, 0, iY);
        String str = new String(bArr, 0, iW, strU);
        int iT = iW + t(iY);
        return new TextInformationFrame("TXXX", str, o(bArr, iT, w(bArr, iT, iY), strU));
    }

    @Nullable
    public static UrlLinkFrame s(r rVar, int i) throws UnsupportedEncodingException {
        if (i < 1) {
            return null;
        }
        int iY = rVar.y();
        String strU = u(iY);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        rVar.h(bArr, 0, i2);
        int iW = w(bArr, 0, iY);
        String str = new String(bArr, 0, iW, strU);
        int iT = iW + t(iY);
        return new UrlLinkFrame("WXXX", str, o(bArr, iT, x(bArr, iT), "ISO-8859-1"));
    }

    public static int t(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static String u(int i) {
        if (i == 1) {
            return "UTF-16";
        }
        if (i != 2) {
            return i != 3 ? "ISO-8859-1" : "UTF-8";
        }
        return "UTF-16BE";
    }

    public static String v(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int x(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static /* synthetic */ boolean y(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    public b(@Nullable a aVar) {
        this.a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0079 */
    public static boolean A(r rVar, int i, int i2, boolean z) {
        int iB;
        long jB;
        int iE;
        int i3;
        int iC = rVar.c();
        while (true) {
            try {
                boolean z2 = true;
                if (rVar.a() < i2) {
                    rVar.L(iC);
                    return true;
                }
                if (i >= 3) {
                    iB = rVar.j();
                    jB = rVar.A();
                    iE = rVar.E();
                } else {
                    iB = rVar.B();
                    jB = rVar.B();
                    iE = 0;
                }
                if (iB == 0 && jB == 0 && iE == 0) {
                    rVar.L(iC);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jB) != 0) {
                        rVar.L(iC);
                        return false;
                    }
                    jB = (((jB >> 24) & 255) << 21) | (jB & 255) | (((jB >> 8) & 255) << 7) | (((jB >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i3 = (iE & 64) != 0 ? 1 : 0;
                    if ((iE & 1) == 0) {
                        z2 = false;
                    }
                } else if (i == 3) {
                    i3 = (iE & 32) != 0 ? 1 : 0;
                    if ((iE & TsExtractor.TS_STREAM_TYPE_DC2_H262) == 0) {
                        z2 = false;
                    }
                } else {
                    i3 = 0;
                    z2 = false;
                }
                if (z2) {
                    i3 += 4;
                }
                if (jB < i3) {
                    rVar.L(iC);
                    return false;
                }
                if (rVar.a() < jB) {
                    rVar.L(iC);
                    return false;
                }
                rVar.M((int) jB);
            } catch (Throwable th) {
                rVar.L(iC);
                throw th;
            }
        }
    }

    public static byte[] c(byte[] bArr, int i, int i2) {
        return i2 <= i ? h0.f : Arrays.copyOfRange(bArr, i, i2);
    }

    public static BinaryFrame f(r rVar, int i, String str) {
        byte[] bArr = new byte[i];
        rVar.h(bArr, 0, i);
        return new BinaryFrame(str, bArr);
    }

    public static PrivFrame n(r rVar, int i) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        rVar.h(bArr, 0, i);
        int iX = x(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iX, "ISO-8859-1"), c(bArr, iX + 1, i));
    }

    public static String o(byte[] bArr, int i, int i2, String str) throws UnsupportedEncodingException {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }

    public static UrlLinkFrame r(r rVar, int i, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i];
        rVar.h(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, x(bArr, 0), "ISO-8859-1"));
    }

    public static int z(r rVar, int i) {
        byte[] bArr = rVar.a;
        int iC = rVar.c();
        int i2 = iC;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iC + i) {
                return i;
            }
            if ((bArr[i2] & 255) == 255 && bArr[i3] == 0) {
                System.arraycopy(bArr, i2 + 2, bArr, i3, (i - (i2 - iC)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    @Nullable
    public Metadata a(c cVar) {
        ByteBuffer byteBuffer = (ByteBuffer) e5.a.e(((e) cVar).b);
        return d(byteBuffer.array(), byteBuffer.limit());
    }

    @Nullable
    public Metadata d(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        r rVar = new r(bArr, i);
        C0001b c0001bL = l(rVar);
        if (c0001bL == null) {
            return null;
        }
        int iC = rVar.c();
        int i2 = c0001bL.a == 2 ? 6 : 10;
        int iZ = c0001bL.c;
        if (c0001bL.b) {
            iZ = z(rVar, c0001bL.c);
        }
        rVar.K(iC + iZ);
        boolean z = false;
        if (!A(rVar, c0001bL.a, i2, false)) {
            if (c0001bL.a != 4 || !A(rVar, 4, i2, true)) {
                k.h("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + c0001bL.a);
                return null;
            }
            z = true;
        }
        while (rVar.a() >= i2) {
            Id3Frame id3FrameJ = j(c0001bL.a, rVar, z, i2, this.a);
            if (id3FrameJ != null) {
                arrayList.add(id3FrameJ);
            }
        }
        return new Metadata(arrayList);
    }

    public static ApicFrame e(r rVar, int i, int i2) throws UnsupportedEncodingException {
        int iX;
        String str;
        int iY = rVar.y();
        String strU = u(iY);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        rVar.h(bArr, 0, i3);
        if (i2 == 2) {
            str = "image/" + h0.B0(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(str)) {
                str = MimeTypes.IMAGE_JPEG;
            }
            iX = 2;
        } else {
            iX = x(bArr, 0);
            String strB0 = h0.B0(new String(bArr, 0, iX, "ISO-8859-1"));
            if (strB0.indexOf(47) == -1) {
                str = "image/" + strB0;
            } else {
                str = strB0;
            }
        }
        int i4 = bArr[iX + 1] & 255;
        int i5 = iX + 2;
        int iW = w(bArr, i5, iY);
        return new ApicFrame(str, new String(bArr, i5, iW - i5, strU), i4, c(bArr, iW + t(iY), i3));
    }

    public static GeobFrame k(r rVar, int i) throws UnsupportedEncodingException {
        int iY = rVar.y();
        String strU = u(iY);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        rVar.h(bArr, 0, i2);
        int iX = x(bArr, 0);
        String str = new String(bArr, 0, iX, "ISO-8859-1");
        int i3 = iX + 1;
        int iW = w(bArr, i3, iY);
        String strO = o(bArr, i3, iW, strU);
        int iT = iW + t(iY);
        int iW2 = w(bArr, iT, iY);
        return new GeobFrame(str, strO, o(bArr, iT, iW2, strU), c(bArr, iW2 + t(iY), i2));
    }

    @Nullable
    public static C0001b l(r rVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (rVar.a() < 10) {
            k.h("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iB = rVar.B();
        boolean z5 = false;
        if (iB != 4801587) {
            k.h("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iB)));
            return null;
        }
        int iY = rVar.y();
        rVar.M(1);
        int iY2 = rVar.y();
        int iX = rVar.x();
        if (iY == 2) {
            if ((iY2 & 64) != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                k.h("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iY == 3) {
            if ((iY2 & 64) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                int iJ = rVar.j();
                rVar.M(iJ);
                iX -= iJ + 4;
            }
        } else if (iY == 4) {
            if ((iY2 & 64) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int iX2 = rVar.x();
                rVar.M(iX2 - 4);
                iX -= iX2;
            }
            if ((iY2 & 16) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                iX -= 10;
            }
        } else {
            k.h("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iY);
            return null;
        }
        if (iY < 4 && (iY2 & TsExtractor.TS_STREAM_TYPE_DC2_H262) != 0) {
            z5 = true;
        }
        return new C0001b(iY, z5, iX);
    }

    public static MlltFrame m(r rVar, int i) {
        int iE = rVar.E();
        int iB = rVar.B();
        int iB2 = rVar.B();
        int iY = rVar.y();
        int iY2 = rVar.y();
        q qVar = new q();
        qVar.l(rVar);
        int i2 = ((i - 10) * 8) / (iY + iY2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iH = qVar.h(iY);
            int iH2 = qVar.h(iY2);
            iArr[i3] = iH;
            iArr2[i3] = iH2;
        }
        return new MlltFrame(iE, iB, iB2, iArr, iArr2);
    }

    public static int w(byte[] bArr, int i, int i2) {
        int iX = x(bArr, i);
        if (i2 != 0 && i2 != 3) {
            while (iX < bArr.length - 1) {
                if (iX % 2 == 0 && bArr[iX + 1] == 0) {
                    return iX;
                }
                iX = x(bArr, iX + 1);
            }
            return bArr.length;
        }
        return iX;
    }
}
