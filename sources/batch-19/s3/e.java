package s3;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.video.ColorInfo;
import e5.h0;
import e5.l;
import e5.n;
import e5.o;
import e5.r;
import j3.j;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import o3.h;
import o3.i;
import o3.k;
import o3.s;
import o3.u;

/* JADX INFO: compiled from: MatroskaExtractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class e implements o3.g {
    public static final k b0 = new k() { // from class: s3.d
        public final o3.g[] createExtractors() {
            return e.t();
        }
    };
    public static final byte[] c0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] d0 = h0.W("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    public static final byte[] e0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    public static final UUID f0 = new UUID(72057594037932032L, -9223371306706625679L);
    public long A;
    public long B;
    public l C;
    public l D;
    public boolean E;
    public boolean F;
    public int G;
    public long H;
    public long I;
    public int J;
    public int K;
    public int[] L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int X;
    public byte Y;
    public boolean Z;
    public final s3.c a;
    public i a0;
    public final g b;
    public final SparseArray<c> c;
    public final boolean d;
    public final r e;
    public final r f;
    public final r g;
    public final r h;
    public final r i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f54j;
    public final r k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f55l;
    public final r m;
    public final r n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ByteBuffer f56o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public c u;
    public boolean v;
    public int w;
    public long x;
    public boolean y;
    public long z;

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    public final class b implements s3.b {
        public b() {
        }

        @Override // s3.b
        public void a(int i, int i2, h hVar) throws InterruptedException, IOException {
            e.this.g(i, i2, hVar);
        }

        @Override // s3.b
        public void endMasterElement(int i) throws ParserException {
            e.this.j(i);
        }

        @Override // s3.b
        public void floatElement(int i, double d) throws ParserException {
            e.this.m(i, d);
        }

        @Override // s3.b
        public int getElementType(int i) {
            return e.this.o(i);
        }

        @Override // s3.b
        public void integerElement(int i, long j2) throws ParserException {
            e.this.q(i, j2);
        }

        @Override // s3.b
        public boolean isLevel1Element(int i) {
            return e.this.s(i);
        }

        @Override // s3.b
        public void startMasterElement(int i, long j2, long j4) throws ParserException {
            e.this.z(i, j2, j4);
        }

        @Override // s3.b
        public void stringElement(int i, String str) throws ParserException {
            e.this.A(i, str);
        }
    }

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    public static final class c {
        public int A;
        public int B;
        public float C;
        public float D;
        public float E;
        public float F;
        public float G;
        public float H;
        public float I;
        public float J;
        public float K;
        public float L;
        public int M;
        public int N;
        public int O;
        public long P;
        public long Q;

        @Nullable
        public d R;
        public boolean S;
        public boolean T;
        public String U;
        public u V;
        public int W;
        public String a;
        public String b;
        public int c;
        public int d;
        public int e;
        public int f;
        public boolean g;
        public byte[] h;
        public u.a i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte[] f57j;
        public DrmInitData k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f58l;
        public int m;
        public int n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f59o;
        public int p;
        public int q;
        public float r;
        public float s;
        public float t;
        public byte[] u;
        public int v;
        public boolean w;
        public int x;
        public int y;
        public int z;

        public c() {
            this.f58l = -1;
            this.m = -1;
            this.n = -1;
            this.f59o = -1;
            this.p = 0;
            this.q = -1;
            this.r = 0.0f;
            this.s = 0.0f;
            this.t = 0.0f;
            this.u = null;
            this.v = -1;
            this.w = false;
            this.x = -1;
            this.y = -1;
            this.z = -1;
            this.A = 1000;
            this.B = 200;
            this.C = -1.0f;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = -1.0f;
            this.H = -1.0f;
            this.I = -1.0f;
            this.J = -1.0f;
            this.K = -1.0f;
            this.L = -1.0f;
            this.M = 1;
            this.N = -1;
            this.O = 8000;
            this.P = 0L;
            this.Q = 0L;
            this.T = true;
            this.U = "eng";
        }

        public static Pair<String, List<byte[]>> e(r rVar) throws ParserException {
            try {
                rVar.M(16);
                long jO = rVar.o();
                if (jO == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (jO == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (jO != 826496599) {
                    e5.k.h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] bArr = rVar.a;
                for (int iC = rVar.c() + 20; iC < bArr.length - 4; iC++) {
                    if (bArr[iC] == 0 && bArr[iC + 1] == 0 && bArr[iC + 2] == 1 && bArr[iC + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr, iC, bArr.length)));
                    }
                }
                throw new ParserException("Failed to find FourCC VC1 initialization data");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        public static List<byte[]> g(byte[] bArr) throws ParserException {
            int i;
            int i2;
            try {
                if (bArr[0] != 2) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                int i3 = 0;
                int i4 = 1;
                while (true) {
                    i = bArr[i4];
                    if (i != -1) {
                        break;
                    }
                    i3 += 255;
                    i4++;
                }
                int i5 = i4 + 1;
                int i6 = i3 + i;
                int i7 = 0;
                while (true) {
                    i2 = bArr[i5];
                    if (i2 != -1) {
                        break;
                    }
                    i7 += 255;
                    i5++;
                }
                int i8 = i5 + 1;
                int i9 = i7 + i2;
                if (bArr[i8] != 1) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                byte[] bArr2 = new byte[i6];
                System.arraycopy(bArr, i8, bArr2, 0, i6);
                int i10 = i8 + i6;
                if (bArr[i10] != 3) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                int i11 = i10 + i9;
                if (bArr[i11] != 5) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                byte[] bArr3 = new byte[bArr.length - i11];
                System.arraycopy(bArr, i11, bArr3, 0, bArr.length - i11);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing vorbis codec private");
            }
        }

        @Nullable
        public final byte[] b() {
            if (this.C == -1.0f || this.D == -1.0f || this.E == -1.0f || this.F == -1.0f || this.G == -1.0f || this.H == -1.0f || this.I == -1.0f || this.J == -1.0f || this.K == -1.0f || this.L == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.C * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.D * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.K + 0.5f));
            byteBufferOrder.putShort((short) (this.L + 0.5f));
            byteBufferOrder.putShort((short) this.A);
            byteBufferOrder.putShort((short) this.B);
            return bArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:139:0x024b */
        /* JADX WARN: Code duplicated, block: B:179:0x0350 */
        /* JADX WARN: Code duplicated, block: B:180:0x0352 */
        /* JADX WARN: Code duplicated, block: B:183:0x035a */
        /* JADX WARN: Code duplicated, block: B:184:0x0380 */
        /* JADX WARN: Code duplicated, block: B:186:0x0386 */
        /* JADX WARN: Code duplicated, block: B:188:0x038a */
        /* JADX WARN: Code duplicated, block: B:190:0x038f */
        /* JADX WARN: Code duplicated, block: B:193:0x0397 */
        /* JADX WARN: Code duplicated, block: B:195:0x039c */
        /* JADX WARN: Code duplicated, block: B:198:0x03a3 */
        /* JADX WARN: Code duplicated, block: B:203:0x03b6 */
        /* JADX WARN: Code duplicated, block: B:204:0x03c8 */
        /* JADX WARN: Code duplicated, block: B:207:0x03d8 */
        /* JADX WARN: Code duplicated, block: B:208:0x03da */
        /* JADX WARN: Code duplicated, block: B:210:0x03e4 */
        /* JADX WARN: Code duplicated, block: B:211:0x03e6 */
        /* JADX WARN: Code duplicated, block: B:213:0x03f0 */
        /* JADX WARN: Code duplicated, block: B:214:0x03f2 */
        /* JADX WARN: Code duplicated, block: B:216:0x03fc */
        /* JADX WARN: Code duplicated, block: B:217:0x03ff */
        /* JADX WARN: Code duplicated, block: B:220:0x0404 */
        /* JADX WARN: Code duplicated, block: B:239:0x0452 */
        /* JADX WARN: Code duplicated, block: B:241:0x047d */
        /* JADX WARN: Code duplicated, block: B:243:0x0483 */
        /* JADX WARN: Code duplicated, block: B:245:0x0492 */
        /* JADX WARN: Code duplicated, block: B:247:0x0498 */
        /* JADX WARN: Code duplicated, block: B:248:0x04cc */
        /* JADX WARN: Code duplicated, block: B:250:0x04d2 */
        /* JADX WARN: Code duplicated, block: B:4:0x0014 */
        public void c(i iVar, int i) throws ParserException {
            byte b;
            List listSingletonList;
            String str;
            int iM;
            String str2;
            int i2;
            String str3;
            String str4;
            int i3;
            List list;
            int i4;
            int i5;
            int i6;
            Format formatR;
            int i7;
            float f;
            int i8;
            ColorInfo colorInfo;
            int i9;
            int i10;
            int i11;
            int i12;
            int i13;
            String str5 = this.b;
            str5.hashCode();
            int i14 = 1;
            int i15 = 0;
            switch (str5) {
                case "V_MPEG4/ISO/AP":
                    b = 0;
                    break;
                case "V_MPEG4/ISO/SP":
                    b = 1;
                    break;
                case "A_MS/ACM":
                    b = 2;
                    break;
                case "A_TRUEHD":
                    b = 3;
                    break;
                case "A_VORBIS":
                    b = 4;
                    break;
                case "A_MPEG/L2":
                    b = 5;
                    break;
                case "A_MPEG/L3":
                    b = 6;
                    break;
                case "V_MS/VFW/FOURCC":
                    b = 7;
                    break;
                case "S_DVBSUB":
                    b = 8;
                    break;
                case "V_MPEG4/ISO/ASP":
                    b = 9;
                    break;
                case "V_MPEG4/ISO/AVC":
                    b = 10;
                    break;
                case "S_VOBSUB":
                    b = 11;
                    break;
                case "A_DTS/LOSSLESS":
                    b = 12;
                    break;
                case "A_AAC":
                    b = 13;
                    break;
                case "A_AC3":
                    b = 14;
                    break;
                case "A_DTS":
                    b = 15;
                    break;
                case "V_AV1":
                    b = 16;
                    break;
                case "V_VP8":
                    b = 17;
                    break;
                case "V_VP9":
                    b = 18;
                    break;
                case "S_HDMV/PGS":
                    b = 19;
                    break;
                case "V_THEORA":
                    b = 20;
                    break;
                case "A_DTS/EXPRESS":
                    b = 21;
                    break;
                case "A_PCM/INT/LIT":
                    b = 22;
                    break;
                case "S_TEXT/ASS":
                    b = 23;
                    break;
                case "V_MPEGH/ISO/HEVC":
                    b = 24;
                    break;
                case "S_TEXT/UTF8":
                    b = 25;
                    break;
                case "V_MPEG2":
                    b = 26;
                    break;
                case "A_EAC3":
                    b = 27;
                    break;
                case "A_FLAC":
                    b = 28;
                    break;
                case "A_OPUS":
                    b = 29;
                    break;
                default:
                    b = -1;
                    break;
            }
            String str6 = "audio/x-unknown";
            switch (b) {
                case 0:
                case 1:
                case 9:
                    byte[] bArr = this.f57j;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str = "video/mp4v-es";
                    str6 = str;
                    i4 = -1;
                    i3 = -1;
                    int i16 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i16 | i5;
                    if (!n.l(str6)) {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    } else if (n.n(str6)) {
                        if (this.p == 0) {
                            i12 = this.n;
                            i7 = -1;
                            if (i12 == -1) {
                                i12 = this.f58l;
                            }
                            this.n = i12;
                            i13 = this.f59o;
                            if (i13 == -1) {
                                i13 = this.m;
                            }
                            this.f59o = i13;
                        } else {
                            i7 = -1;
                        }
                        f = -1.0f;
                        i8 = this.n;
                        if (i8 != i7 && (i11 = this.f59o) != i7) {
                            f = (this.m * i8) / (this.f58l * i11);
                        }
                        float f2 = f;
                        if (this.w) {
                            colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                        } else {
                            colorInfo = null;
                        }
                        if ("htc_video_rotA-000".equals(this.a)) {
                            i9 = 0;
                        } else if ("htc_video_rotA-090".equals(this.a)) {
                            i9 = 90;
                        } else if ("htc_video_rotA-180".equals(this.a)) {
                            i9 = 180;
                        } else if ("htc_video_rotA-270".equals(this.a)) {
                            i9 = 270;
                        } else {
                            i9 = i7;
                        }
                        if (this.q == 0 || Float.compare(this.r, 0.0f) != 0 || Float.compare(this.s, 0.0f) != 0) {
                            i10 = i9;
                        } else if (Float.compare(this.t, 0.0f) == 0) {
                            i10 = i15;
                        } else if (Float.compare(this.s, 90.0f) == 0) {
                            i10 = 90;
                        } else if (Float.compare(this.s, -180.0f) == 0 || Float.compare(this.s, 180.0f) == 0) {
                            i10 = 180;
                        } else if (Float.compare(this.s, -90.0f) == 0) {
                            i15 = 270;
                            i10 = i15;
                        } else {
                            i10 = i9;
                        }
                        formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f2, this.u, this.v, colorInfo, this.k);
                        i14 = 2;
                    } else {
                        if ("application/x-subrip".equals(str6)) {
                            formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                        } else if ("text/x-ssa".equals(str6)) {
                            ArrayList arrayList = new ArrayList(2);
                            arrayList.add(e.d0);
                            arrayList.add(this.f57j);
                            formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList);
                        } else {
                            if ("application/vobsub".equals(str6) && !"application/pgs".equals(str6) && !"application/dvbsubs".equals(str6)) {
                                throw new ParserException("Unexpected MIME type.");
                            }
                            formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                        }
                        i14 = 3;
                    }
                    u uVarTrack = iVar.track(this.c, i14);
                    this.V = uVarTrack;
                    uVarTrack.a(formatR);
                    return;
                case 2:
                    if (f(new r(this.f57j))) {
                        iM = h0.M(this.N);
                        if (iM == 0) {
                            e5.k.h("MatroskaExtractor", "Unsupported PCM bit depth: " + this.N + ". Setting mimeType to audio/x-unknown");
                        } else {
                            i4 = iM;
                            str6 = "audio/raw";
                            listSingletonList = null;
                        }
                        i3 = -1;
                        int i17 = (this.T ? 1 : 0) | 0;
                        if (this.S) {
                            i5 = 2;
                        } else {
                            i5 = 0;
                        }
                        i6 = i17 | i5;
                        if (!n.l(str6)) {
                            if (n.n(str6)) {
                                if (this.p == 0) {
                                    i12 = this.n;
                                    i7 = -1;
                                    if (i12 == -1) {
                                        i12 = this.f58l;
                                    }
                                    this.n = i12;
                                    i13 = this.f59o;
                                    if (i13 == -1) {
                                        i13 = this.m;
                                    }
                                    this.f59o = i13;
                                } else {
                                    i7 = -1;
                                }
                                f = -1.0f;
                                i8 = this.n;
                                if (i8 != i7) {
                                    f = (this.m * i8) / (this.f58l * i11);
                                }
                                float f3 = f;
                                if (this.w) {
                                    colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                                } else {
                                    colorInfo = null;
                                }
                                if ("htc_video_rotA-000".equals(this.a)) {
                                    i9 = 0;
                                } else if ("htc_video_rotA-090".equals(this.a)) {
                                    i9 = 90;
                                } else if ("htc_video_rotA-180".equals(this.a)) {
                                    i9 = 180;
                                } else if ("htc_video_rotA-270".equals(this.a)) {
                                    i9 = 270;
                                } else {
                                    i9 = i7;
                                }
                                if (this.q == 0) {
                                    i10 = i9;
                                } else {
                                    i10 = i9;
                                }
                                formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f3, this.u, this.v, colorInfo, this.k);
                                i14 = 2;
                            } else {
                                if ("application/x-subrip".equals(str6)) {
                                    formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                                } else if ("text/x-ssa".equals(str6)) {
                                    ArrayList arrayList2 = new ArrayList(2);
                                    arrayList2.add(e.d0);
                                    arrayList2.add(this.f57j);
                                    formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList2);
                                } else {
                                    if ("application/vobsub".equals(str6)) {
                                    }
                                    formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                                }
                                i14 = 3;
                            }
                            break;
                        } else {
                            formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                        }
                        u uVarTrack2 = iVar.track(this.c, i14);
                        this.V = uVarTrack2;
                        uVarTrack2.a(formatR);
                        return;
                    }
                    e5.k.h("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i18 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i18 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f4 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f4, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList3 = new ArrayList(2);
                                arrayList3.add(e.d0);
                                arrayList3.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList3);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack3 = iVar.track(this.c, i14);
                    this.V = uVarTrack3;
                    uVarTrack3.a(formatR);
                    return;
                case 3:
                    this.R = new d();
                    str2 = "audio/true-hd";
                    str6 = str2;
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i19 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i19 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f5 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f5, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList4 = new ArrayList(2);
                                arrayList4.add(e.d0);
                                arrayList4.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList4);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack4 = iVar.track(this.c, i14);
                    this.V = uVarTrack4;
                    uVarTrack4.a(formatR);
                    return;
                case 4:
                    i2 = 8192;
                    listSingletonList = g(this.f57j);
                    str3 = "audio/vorbis";
                    str6 = str3;
                    i3 = i2;
                    i4 = -1;
                    int i110 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i110 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f6 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f6, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList5 = new ArrayList(2);
                                arrayList5.add(e.d0);
                                arrayList5.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList5);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack5 = iVar.track(this.c, i14);
                    this.V = uVarTrack5;
                    uVarTrack5.a(formatR);
                    return;
                case 5:
                    str4 = "audio/mpeg-L2";
                    str6 = str4;
                    i3 = 4096;
                    listSingletonList = null;
                    i4 = -1;
                    int i111 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i111 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f7 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f7, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList6 = new ArrayList(2);
                                arrayList6.add(e.d0);
                                arrayList6.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList6);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack6 = iVar.track(this.c, i14);
                    this.V = uVarTrack6;
                    uVarTrack6.a(formatR);
                    return;
                case 6:
                    str4 = "audio/mpeg";
                    str6 = str4;
                    i3 = 4096;
                    listSingletonList = null;
                    i4 = -1;
                    int i112 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i112 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f8 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f8, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList7 = new ArrayList(2);
                                arrayList7.add(e.d0);
                                arrayList7.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList7);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack7 = iVar.track(this.c, i14);
                    this.V = uVarTrack7;
                    uVarTrack7.a(formatR);
                    return;
                case 7:
                    Pair<String, List<byte[]>> pairE = e(new r(this.f57j));
                    str = (String) pairE.first;
                    listSingletonList = (List) pairE.second;
                    str6 = str;
                    i4 = -1;
                    i3 = -1;
                    int i113 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i113 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f9 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f9, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList8 = new ArrayList(2);
                                arrayList8.add(e.d0);
                                arrayList8.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList8);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack8 = iVar.track(this.c, i14);
                    this.V = uVarTrack8;
                    uVarTrack8.a(formatR);
                    return;
                case 8:
                    byte[] bArr2 = this.f57j;
                    listSingletonList = Collections.singletonList(new byte[]{bArr2[0], bArr2[1], bArr2[2], bArr2[3]});
                    str6 = "application/dvbsubs";
                    i4 = -1;
                    i3 = -1;
                    int i114 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i114 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f10 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f10, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList9 = new ArrayList(2);
                                arrayList9.add(e.d0);
                                arrayList9.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList9);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack9 = iVar.track(this.c, i14);
                    this.V = uVarTrack9;
                    uVarTrack9.a(formatR);
                    return;
                case 10:
                    f5.a aVarB = f5.a.b(new r(this.f57j));
                    list = aVarB.a;
                    this.W = aVarB.b;
                    str = "video/avc";
                    listSingletonList = list;
                    str6 = str;
                    i4 = -1;
                    i3 = -1;
                    int i115 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i115 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f11 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f11, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList10 = new ArrayList(2);
                                arrayList10.add(e.d0);
                                arrayList10.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList10);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack10 = iVar.track(this.c, i14);
                    this.V = uVarTrack10;
                    uVarTrack10.a(formatR);
                    return;
                case 11:
                    listSingletonList = Collections.singletonList(this.f57j);
                    str6 = "application/vobsub";
                    i4 = -1;
                    i3 = -1;
                    int i116 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i116 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f12 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f12, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList11 = new ArrayList(2);
                                arrayList11.add(e.d0);
                                arrayList11.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList11);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack11 = iVar.track(this.c, i14);
                    this.V = uVarTrack11;
                    uVarTrack11.a(formatR);
                    return;
                case 12:
                    str2 = "audio/vnd.dts.hd";
                    str6 = str2;
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i117 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i117 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f13 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f13, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList12 = new ArrayList(2);
                                arrayList12.add(e.d0);
                                arrayList12.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList12);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack12 = iVar.track(this.c, i14);
                    this.V = uVarTrack12;
                    uVarTrack12.a(formatR);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(this.f57j);
                    str = "audio/mp4a-latm";
                    str6 = str;
                    i4 = -1;
                    i3 = -1;
                    int i118 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i118 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f14 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f14, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList13 = new ArrayList(2);
                                arrayList13.add(e.d0);
                                arrayList13.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList13);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack13 = iVar.track(this.c, i14);
                    this.V = uVarTrack13;
                    uVarTrack13.a(formatR);
                    return;
                case 14:
                    str2 = "audio/ac3";
                    str6 = str2;
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i119 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i119 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f15 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f15, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList14 = new ArrayList(2);
                                arrayList14.add(e.d0);
                                arrayList14.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList14);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack14 = iVar.track(this.c, i14);
                    this.V = uVarTrack14;
                    uVarTrack14.a(formatR);
                    return;
                case 15:
                case 21:
                    str2 = "audio/vnd.dts";
                    str6 = str2;
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i1110 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i1110 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f16 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f16, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList15 = new ArrayList(2);
                                arrayList15.add(e.d0);
                                arrayList15.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList15);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack15 = iVar.track(this.c, i14);
                    this.V = uVarTrack15;
                    uVarTrack15.a(formatR);
                    return;
                case 16:
                    str2 = "video/av01";
                    str6 = str2;
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i1111 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i1111 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f17 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f17, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList16 = new ArrayList(2);
                                arrayList16.add(e.d0);
                                arrayList16.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList16);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack16 = iVar.track(this.c, i14);
                    this.V = uVarTrack16;
                    uVarTrack16.a(formatR);
                    return;
                case 17:
                    str2 = "video/x-vnd.on2.vp8";
                    str6 = str2;
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i1112 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i1112 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f18 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f18, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList17 = new ArrayList(2);
                                arrayList17.add(e.d0);
                                arrayList17.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList17);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack17 = iVar.track(this.c, i14);
                    this.V = uVarTrack17;
                    uVarTrack17.a(formatR);
                    return;
                case 18:
                    str2 = "video/x-vnd.on2.vp9";
                    str6 = str2;
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i1113 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i1113 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f19 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f19, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList18 = new ArrayList(2);
                                arrayList18.add(e.d0);
                                arrayList18.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList18);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack18 = iVar.track(this.c, i14);
                    this.V = uVarTrack18;
                    uVarTrack18.a(formatR);
                    return;
                case 19:
                    str6 = "application/pgs";
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i1114 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i1114 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f110 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f110, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList19 = new ArrayList(2);
                                arrayList19.add(e.d0);
                                arrayList19.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList19);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack19 = iVar.track(this.c, i14);
                    this.V = uVarTrack19;
                    uVarTrack19.a(formatR);
                    return;
                case 20:
                    str2 = "video/x-unknown";
                    str6 = str2;
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i1115 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i1115 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f111 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f111, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList110 = new ArrayList(2);
                                arrayList110.add(e.d0);
                                arrayList110.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList110);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack110 = iVar.track(this.c, i14);
                    this.V = uVarTrack110;
                    uVarTrack110.a(formatR);
                    return;
                case 22:
                    iM = h0.M(this.N);
                    if (iM == 0) {
                        e5.k.h("MatroskaExtractor", "Unsupported PCM bit depth: " + this.N + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        i4 = -1;
                    } else {
                        i4 = iM;
                        str6 = "audio/raw";
                        listSingletonList = null;
                    }
                    i3 = -1;
                    int i1116 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i1116 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f112 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f112, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList111 = new ArrayList(2);
                                arrayList111.add(e.d0);
                                arrayList111.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList111);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack111 = iVar.track(this.c, i14);
                    this.V = uVarTrack111;
                    uVarTrack111.a(formatR);
                    return;
                case 23:
                    str6 = "text/x-ssa";
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i1117 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i1117 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f113 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f113, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList112 = new ArrayList(2);
                                arrayList112.add(e.d0);
                                arrayList112.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList112);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack112 = iVar.track(this.c, i14);
                    this.V = uVarTrack112;
                    uVarTrack112.a(formatR);
                    return;
                case 24:
                    f5.c cVarA = f5.c.a(new r(this.f57j));
                    list = cVarA.a;
                    this.W = cVarA.b;
                    str = "video/hevc";
                    listSingletonList = list;
                    str6 = str;
                    i4 = -1;
                    i3 = -1;
                    int i1118 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i1118 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f114 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f114, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList113 = new ArrayList(2);
                                arrayList113.add(e.d0);
                                arrayList113.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList113);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack113 = iVar.track(this.c, i14);
                    this.V = uVarTrack113;
                    uVarTrack113.a(formatR);
                    return;
                case 25:
                    str6 = "application/x-subrip";
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i1119 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i1119 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f115 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f115, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList114 = new ArrayList(2);
                                arrayList114.add(e.d0);
                                arrayList114.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList114);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack114 = iVar.track(this.c, i14);
                    this.V = uVarTrack114;
                    uVarTrack114.a(formatR);
                    return;
                case 26:
                    str2 = "video/mpeg2";
                    str6 = str2;
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i11110 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i11110 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f116 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f116, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList115 = new ArrayList(2);
                                arrayList115.add(e.d0);
                                arrayList115.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList115);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack115 = iVar.track(this.c, i14);
                    this.V = uVarTrack115;
                    uVarTrack115.a(formatR);
                    return;
                case 27:
                    str2 = "audio/eac3";
                    str6 = str2;
                    listSingletonList = null;
                    i4 = -1;
                    i3 = -1;
                    int i11111 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i11111 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f117 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f117, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList116 = new ArrayList(2);
                                arrayList116.add(e.d0);
                                arrayList116.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList116);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack116 = iVar.track(this.c, i14);
                    this.V = uVarTrack116;
                    uVarTrack116.a(formatR);
                    return;
                case 28:
                    listSingletonList = Collections.singletonList(this.f57j);
                    str = "audio/flac";
                    str6 = str;
                    i4 = -1;
                    i3 = -1;
                    int i11112 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i11112 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f118 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f118, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList117 = new ArrayList(2);
                                arrayList117.add(e.d0);
                                arrayList117.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList117);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack117 = iVar.track(this.c, i14);
                    this.V = uVarTrack117;
                    uVarTrack117.a(formatR);
                    return;
                case 29:
                    i2 = 5760;
                    listSingletonList = new ArrayList(3);
                    listSingletonList.add(this.f57j);
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.P).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.Q).array());
                    str3 = "audio/opus";
                    str6 = str3;
                    i3 = i2;
                    i4 = -1;
                    int i11113 = (this.T ? 1 : 0) | 0;
                    if (this.S) {
                        i5 = 2;
                    } else {
                        i5 = 0;
                    }
                    i6 = i11113 | i5;
                    if (!n.l(str6)) {
                        if (n.n(str6)) {
                            if (this.p == 0) {
                                i12 = this.n;
                                i7 = -1;
                                if (i12 == -1) {
                                    i12 = this.f58l;
                                }
                                this.n = i12;
                                i13 = this.f59o;
                                if (i13 == -1) {
                                    i13 = this.m;
                                }
                                this.f59o = i13;
                            } else {
                                i7 = -1;
                            }
                            f = -1.0f;
                            i8 = this.n;
                            if (i8 != i7) {
                                f = (this.m * i8) / (this.f58l * i11);
                            }
                            float f119 = f;
                            if (this.w) {
                                colorInfo = new ColorInfo(this.x, this.z, this.y, b());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.a)) {
                                i9 = 0;
                            } else if ("htc_video_rotA-090".equals(this.a)) {
                                i9 = 90;
                            } else if ("htc_video_rotA-180".equals(this.a)) {
                                i9 = 180;
                            } else if ("htc_video_rotA-270".equals(this.a)) {
                                i9 = 270;
                            } else {
                                i9 = i7;
                            }
                            if (this.q == 0) {
                                i10 = i9;
                            } else {
                                i10 = i9;
                            }
                            formatR = Format.C(Integer.toString(i), str6, null, -1, i3, this.f58l, this.m, -1.0f, listSingletonList, i10, f119, this.u, this.v, colorInfo, this.k);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str6)) {
                                formatR = Format.x(Integer.toString(i), str6, i6, this.U, this.k);
                            } else if ("text/x-ssa".equals(str6)) {
                                ArrayList arrayList118 = new ArrayList(2);
                                arrayList118.add(e.d0);
                                arrayList118.add(this.f57j);
                                formatR = Format.y(Integer.toString(i), str6, null, -1, i6, this.U, -1, this.k, Long.MAX_VALUE, arrayList118);
                            } else {
                                if ("application/vobsub".equals(str6)) {
                                }
                                formatR = Format.r(Integer.toString(i), str6, null, -1, i6, listSingletonList, this.U, this.k);
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        formatR = Format.o(Integer.toString(i), str6, null, -1, i3, this.M, this.O, i4, listSingletonList, this.k, i6, this.U);
                    }
                    u uVarTrack118 = iVar.track(this.c, i14);
                    this.V = uVarTrack118;
                    uVarTrack118.a(formatR);
                    return;
                default:
                    throw new ParserException("Unrecognized codec identifier.");
            }
        }

        public void d() {
            d dVar = this.R;
            if (dVar != null) {
                dVar.a(this);
            }
        }

        public void h() {
            d dVar = this.R;
            if (dVar != null) {
                dVar.b();
            }
        }

        public static boolean f(r rVar) throws ParserException {
            try {
                int iQ = rVar.q();
                if (iQ == 1) {
                    return true;
                }
                if (iQ != 65534) {
                    return false;
                }
                rVar.L(24);
                if (rVar.r() == e.f0.getMostSignificantBits() && rVar.r() == e.f0.getLeastSignificantBits()) {
                    return true;
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }
    }

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    public static final class d {
        public final byte[] a = new byte[10];
        public boolean b;
        public int c;
        public long d;
        public int e;
        public int f;
        public int g;

        public void b() {
            this.b = false;
            this.c = 0;
        }

        public void a(c cVar) {
            if (this.c > 0) {
                cVar.V.c(this.d, this.e, this.f, this.g, cVar.i);
                this.c = 0;
            }
        }

        public void c(c cVar, long j2, int i, int i2, int i3) {
            if (this.b) {
                int i4 = this.c;
                int i5 = i4 + 1;
                this.c = i5;
                if (i4 == 0) {
                    this.d = j2;
                    this.e = i;
                    this.f = 0;
                }
                this.f += i2;
                this.g = i3;
                if (i5 >= 16) {
                    a(cVar);
                }
            }
        }

        public void d(h hVar) throws InterruptedException, IOException {
            if (this.b) {
                return;
            }
            hVar.peekFully(this.a, 0, 10);
            hVar.resetPeekPosition();
            if (l3.a.i(this.a) == 0) {
                return;
            }
            this.b = true;
        }
    }

    public e() {
        this(0);
    }

    public static /* synthetic */ o3.g[] t() {
        return new o3.g[]{new e()};
    }

    public final void C(h hVar, byte[] bArr, int i) throws InterruptedException, IOException {
        int length = bArr.length + i;
        if (this.k.b() < length) {
            this.k.a = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, this.k.a, 0, bArr.length);
        }
        hVar.readFully(this.k.a, bArr.length, i);
        this.k.H(length);
    }

    public final int b(h hVar, o3.r rVar) throws InterruptedException, IOException {
        this.F = false;
        boolean zA = true;
        while (zA && !this.F) {
            zA = this.a.a(hVar);
            if (zA && u(rVar, hVar.getPosition())) {
                return 1;
            }
        }
        if (zA) {
            return 0;
        }
        for (int i = 0; i < this.c.size(); i++) {
            this.c.valueAt(i).d();
        }
        return -1;
    }

    @CallSuper
    public int o(int i) {
        switch (i) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    public void p(c cVar, int i, h hVar, int i2) throws InterruptedException, IOException {
        if (i != 4 || !"V_VP9".equals(cVar.b)) {
            hVar.skipFully(i2);
        } else {
            this.n.H(i2);
            hVar.readFully(this.n.a, 0, i2);
        }
    }

    public final void release() {
    }

    @CallSuper
    public boolean s(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    public final void w() {
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = 0;
        this.Y = (byte) 0;
        this.Z = false;
        this.f54j.G();
    }

    public e(int i) {
        this(new s3.a(), i);
    }

    public static int[] k(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    public static boolean r(String str) {
        return "V_VP8".equals(str) || "V_VP9".equals(str) || "V_AV1".equals(str) || "V_MPEG2".equals(str) || "V_MPEG4/ISO/SP".equals(str) || "V_MPEG4/ISO/ASP".equals(str) || "V_MPEG4/ISO/AP".equals(str) || "V_MPEG4/ISO/AVC".equals(str) || "V_MPEGH/ISO/HEVC".equals(str) || "V_MS/VFW/FOURCC".equals(str) || "V_THEORA".equals(str) || "A_OPUS".equals(str) || "A_VORBIS".equals(str) || "A_AAC".equals(str) || "A_MPEG/L2".equals(str) || "A_MPEG/L3".equals(str) || "A_AC3".equals(str) || "A_EAC3".equals(str) || "A_TRUEHD".equals(str) || "A_DTS".equals(str) || "A_DTS/EXPRESS".equals(str) || "A_DTS/LOSSLESS".equals(str) || "A_FLAC".equals(str) || "A_MS/ACM".equals(str) || "A_PCM/INT/LIT".equals(str) || "S_TEXT/UTF8".equals(str) || "S_TEXT/ASS".equals(str) || "S_VOBSUB".equals(str) || "S_HDMV/PGS".equals(str) || "S_DVBSUB".equals(str);
    }

    @CallSuper
    public void A(int i, String str) throws ParserException {
        if (i == 134) {
            this.u.b = str;
            return;
        }
        if (i != 17026) {
            if (i == 21358) {
                this.u.a = str;
                return;
            } else {
                if (i != 2274716) {
                    return;
                }
                this.u.U = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw new ParserException("DocType " + str + " not supported");
    }

    public final int B(h hVar, c cVar, int i) throws InterruptedException, IOException {
        int i2;
        if ("S_TEXT/UTF8".equals(cVar.b)) {
            C(hVar, c0, i);
            return l();
        }
        if ("S_TEXT/ASS".equals(cVar.b)) {
            C(hVar, e0, i);
            return l();
        }
        u uVar = cVar.V;
        if (!this.U) {
            if (cVar.g) {
                this.O &= -1073741825;
                if (!this.V) {
                    hVar.readFully(this.g.a, 0, 1);
                    this.R++;
                    byte b2 = this.g.a[0];
                    if ((b2 & 128) == 128) {
                        throw new ParserException("Extension bit is set in signal byte");
                    }
                    this.Y = b2;
                    this.V = true;
                }
                byte b3 = this.Y;
                if ((b3 & 1) == 1) {
                    boolean z = (b3 & 2) == 2;
                    this.O |= 1073741824;
                    if (!this.Z) {
                        hVar.readFully(this.f55l.a, 0, 8);
                        this.R += 8;
                        this.Z = true;
                        r rVar = this.g;
                        rVar.a[0] = (byte) ((z ? 128 : 0) | 8);
                        rVar.L(0);
                        uVar.d(this.g, 1);
                        this.S++;
                        this.f55l.L(0);
                        uVar.d(this.f55l, 8);
                        this.S += 8;
                    }
                    if (z) {
                        if (!this.W) {
                            hVar.readFully(this.g.a, 0, 1);
                            this.R++;
                            this.g.L(0);
                            this.X = this.g.y();
                            this.W = true;
                        }
                        int i3 = this.X * 4;
                        this.g.H(i3);
                        hVar.readFully(this.g.a, 0, i3);
                        this.R += i3;
                        short s = (short) ((this.X / 2) + 1);
                        int i4 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.f56o;
                        if (byteBuffer == null || byteBuffer.capacity() < i4) {
                            this.f56o = ByteBuffer.allocate(i4);
                        }
                        this.f56o.position(0);
                        this.f56o.putShort(s);
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            i2 = this.X;
                            if (i5 >= i2) {
                                break;
                            }
                            int iC = this.g.C();
                            if (i5 % 2 == 0) {
                                this.f56o.putShort((short) (iC - i6));
                            } else {
                                this.f56o.putInt(iC - i6);
                            }
                            i5++;
                            i6 = iC;
                        }
                        int i7 = (i - this.R) - i6;
                        if (i2 % 2 == 1) {
                            this.f56o.putInt(i7);
                        } else {
                            this.f56o.putShort((short) i7);
                            this.f56o.putInt(0);
                        }
                        this.m.J(this.f56o.array(), i4);
                        uVar.d(this.m, i4);
                        this.S += i4;
                    }
                }
            } else {
                byte[] bArr = cVar.h;
                if (bArr != null) {
                    this.f54j.J(bArr, bArr.length);
                }
            }
            if (cVar.f > 0) {
                this.O |= 268435456;
                this.n.G();
                this.g.H(4);
                r rVar2 = this.g;
                byte[] bArr2 = rVar2.a;
                bArr2[0] = (byte) ((i >> 24) & 255);
                bArr2[1] = (byte) ((i >> 16) & 255);
                bArr2[2] = (byte) ((i >> 8) & 255);
                bArr2[3] = (byte) (i & 255);
                uVar.d(rVar2, 4);
                this.S += 4;
            }
            this.U = true;
        }
        int iD = i + this.f54j.d();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.b) && !"V_MPEGH/ISO/HEVC".equals(cVar.b)) {
            if (cVar.R != null) {
                e5.a.f(this.f54j.d() == 0);
                cVar.R.d(hVar);
            }
            while (true) {
                int i8 = this.R;
                if (i8 >= iD) {
                    break;
                }
                int iD2 = D(hVar, uVar, iD - i8);
                this.R += iD2;
                this.S += iD2;
            }
        } else {
            byte[] bArr3 = this.f.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i9 = cVar.W;
            int i10 = 4 - i9;
            while (this.R < iD) {
                int i11 = this.T;
                if (i11 == 0) {
                    E(hVar, bArr3, i10, i9);
                    this.R += i9;
                    this.f.L(0);
                    this.T = this.f.C();
                    this.e.L(0);
                    uVar.d(this.e, 4);
                    this.S += 4;
                } else {
                    int iD3 = D(hVar, uVar, i11);
                    this.R += iD3;
                    this.S += iD3;
                    this.T -= iD3;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.b)) {
            this.h.L(0);
            uVar.d(this.h, 4);
            this.S += 4;
        }
        return l();
    }

    public final int D(h hVar, u uVar, int i) throws InterruptedException, IOException {
        int iA = this.f54j.a();
        if (iA <= 0) {
            return uVar.b(hVar, i, false);
        }
        int iMin = Math.min(i, iA);
        uVar.d(this.f54j, iMin);
        return iMin;
    }

    public final void E(h hVar, byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        int iMin = Math.min(i2, this.f54j.a());
        hVar.readFully(bArr, i + iMin, i2 - iMin);
        if (iMin > 0) {
            this.f54j.h(bArr, i, iMin);
        }
    }

    public final boolean a(h hVar) throws InterruptedException, IOException {
        return new f().b(hVar);
    }

    public final void c(i iVar) {
        this.a0 = iVar;
    }

    @CallSuper
    public void g(int i, int i2, h hVar) throws InterruptedException, IOException {
        int i3;
        int i4;
        int i5;
        int i6;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (this.G != 2) {
                    return;
                }
                p(this.c.get(this.M), this.P, hVar, i2);
                return;
            }
            if (i == 16981) {
                byte[] bArr = new byte[i2];
                this.u.h = bArr;
                hVar.readFully(bArr, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr2 = new byte[i2];
                hVar.readFully(bArr2, 0, i2);
                this.u.i = new u.a(1, bArr2, 0, 0);
                return;
            }
            if (i == 21419) {
                Arrays.fill(this.i.a, (byte) 0);
                hVar.readFully(this.i.a, 4 - i2, i2);
                this.i.L(0);
                this.w = (int) this.i.A();
                return;
            }
            if (i == 25506) {
                byte[] bArr3 = new byte[i2];
                this.u.f57j = bArr3;
                hVar.readFully(bArr3, 0, i2);
                return;
            } else {
                if (i != 30322) {
                    throw new ParserException("Unexpected id: " + i);
                }
                byte[] bArr4 = new byte[i2];
                this.u.u = bArr4;
                hVar.readFully(bArr4, 0, i2);
                return;
            }
        }
        if (this.G == 0) {
            this.M = (int) this.b.d(hVar, false, true, 8);
            this.N = this.b.b();
            this.I = -9223372036854775807L;
            this.G = 1;
            this.g.G();
        }
        c cVar = this.c.get(this.M);
        if (cVar == null) {
            hVar.skipFully(i2 - this.N);
            this.G = 0;
            return;
        }
        if (this.G == 1) {
            v(hVar, 3);
            int i7 = (this.g.a[2] & 6) >> 1;
            if (i7 == 0) {
                this.K = 1;
                int[] iArrK = k(this.L, 1);
                this.L = iArrK;
                iArrK[0] = (i2 - this.N) - 3;
            } else {
                int i8 = 4;
                v(hVar, 4);
                int i9 = (this.g.a[3] & 255) + 1;
                this.K = i9;
                int[] iArrK2 = k(this.L, i9);
                this.L = iArrK2;
                if (i7 == 2) {
                    int i10 = (i2 - this.N) - 4;
                    int i11 = this.K;
                    Arrays.fill(iArrK2, 0, i11, i10 / i11);
                } else if (i7 == 1) {
                    int i12 = 0;
                    int i13 = 0;
                    while (true) {
                        i4 = this.K;
                        if (i12 >= i4 - 1) {
                            break;
                        }
                        this.L[i12] = 0;
                        do {
                            i8++;
                            v(hVar, i8);
                            i5 = this.g.a[i8 - 1] & 255;
                            int[] iArr = this.L;
                            i6 = iArr[i12] + i5;
                            iArr[i12] = i6;
                        } while (i5 == 255);
                        i13 += i6;
                        i12++;
                    }
                    this.L[i4 - 1] = ((i2 - this.N) - i8) - i13;
                } else {
                    if (i7 != 3) {
                        throw new ParserException("Unexpected lacing value: " + i7);
                    }
                    int i14 = 0;
                    int i15 = 0;
                    while (true) {
                        int i16 = this.K;
                        if (i14 >= i16 - 1) {
                            this.L[i16 - 1] = ((i2 - this.N) - i8) - i15;
                            break;
                        }
                        this.L[i14] = 0;
                        i8++;
                        v(hVar, i8);
                        int i17 = i8 - 1;
                        if (this.g.a[i17] == 0) {
                            throw new ParserException("No valid varint length mask found");
                        }
                        long j2 = 0;
                        for (int i18 = 0; i18 < 8; i18++) {
                            int i19 = 1 << (7 - i18);
                            if ((this.g.a[i17] & i19) != 0) {
                                i8 += i18;
                                v(hVar, i8);
                                long j4 = (~i19) & this.g.a[i17] & 255;
                                int i20 = i17 + 1;
                                while (true) {
                                    j2 = j4;
                                    if (i20 >= i8) {
                                        break;
                                    }
                                    j4 = ((long) (this.g.a[i20] & 255)) | (j2 << 8);
                                    i20++;
                                }
                                if (i14 <= 0) {
                                    break;
                                }
                                j2 -= (1 << ((i18 * 7) + 6)) - 1;
                                break;
                            }
                        }
                        long j5 = j2;
                        if (j5 < -2147483648L || j5 > 2147483647L) {
                            throw new ParserException("EBML lacing sample size out of range.");
                        }
                        int i21 = (int) j5;
                        int[] iArr2 = this.L;
                        if (i14 != 0) {
                            i21 += iArr2[i14 - 1];
                        }
                        iArr2[i14] = i21;
                        i15 += i21;
                        i14++;
                    }
                }
            }
            byte[] bArr5 = this.g.a;
            this.H = this.B + x((bArr5[1] & 255) | (bArr5[0] << 8));
            byte b2 = this.g.a[2];
            this.O = ((cVar.d == 2 || (i == 163 && (b2 & 128) == 128)) ? 1 : 0) | ((b2 & 8) == 8 ? Integer.MIN_VALUE : 0);
            this.G = 2;
            this.J = 0;
            i3 = 163;
        } else {
            i3 = 163;
        }
        if (i == i3) {
            while (true) {
                int i22 = this.J;
                if (i22 >= this.K) {
                    this.G = 0;
                    return;
                } else {
                    i(cVar, ((long) ((this.J * cVar.e) / 1000)) + this.H, this.O, B(hVar, cVar, this.L[i22]), 0);
                    this.J++;
                }
            }
        } else {
            while (true) {
                int i23 = this.J;
                if (i23 >= this.K) {
                    return;
                }
                int[] iArr3 = this.L;
                iArr3[i23] = B(hVar, cVar, iArr3[i23]);
                this.J++;
            }
        }
    }

    public final s h() {
        l lVar;
        l lVar2;
        int i;
        if (this.q == -1 || this.t == -9223372036854775807L || (lVar = this.C) == null || lVar.c() == 0 || (lVar2 = this.D) == null || lVar2.c() != this.C.c()) {
            this.C = null;
            this.D = null;
            return new s.b(this.t);
        }
        int iC = this.C.c();
        int[] iArrCopyOf = new int[iC];
        long[] jArrCopyOf = new long[iC];
        long[] jArrCopyOf2 = new long[iC];
        long[] jArrCopyOf3 = new long[iC];
        int i2 = 0;
        for (int i3 = 0; i3 < iC; i3++) {
            jArrCopyOf3[i3] = this.C.b(i3);
            jArrCopyOf[i3] = this.q + this.D.b(i3);
        }
        while (true) {
            i = iC - 1;
            if (i2 >= i) {
                break;
            }
            int i4 = i2 + 1;
            iArrCopyOf[i2] = (int) (jArrCopyOf[i4] - jArrCopyOf[i2]);
            jArrCopyOf2[i2] = jArrCopyOf3[i4] - jArrCopyOf3[i2];
            i2 = i4;
        }
        iArrCopyOf[i] = (int) ((this.q + this.p) - jArrCopyOf[i]);
        long j2 = this.t - jArrCopyOf3[i];
        jArrCopyOf2[i] = j2;
        if (j2 <= 0) {
            e5.k.h("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j2);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i);
        }
        this.C = null;
        this.D = null;
        return new o3.b(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    public final void i(c cVar, long j2, int i, int i2, int i3) {
        d dVar = cVar.R;
        if (dVar != null) {
            dVar.c(cVar, j2, i, i2, i3);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.b) || "S_TEXT/ASS".equals(cVar.b)) {
                if (this.K > 1) {
                    e5.k.h("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j4 = this.I;
                    if (j4 == -9223372036854775807L) {
                        e5.k.h("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        y(cVar.b, j4, this.k.a);
                        u uVar = cVar.V;
                        r rVar = this.k;
                        uVar.d(rVar, rVar.d());
                        i2 += this.k.d();
                    }
                }
            }
            if ((268435456 & i) != 0) {
                if (this.K > 1) {
                    i &= -268435457;
                } else {
                    int iD = this.n.d();
                    cVar.V.d(this.n, iD);
                    i2 += iD;
                }
            }
            cVar.V.c(j2, i, i2, i3, cVar.i);
        }
        this.F = true;
    }

    @CallSuper
    public void j(int i) throws ParserException {
        if (i == 160) {
            if (this.G != 2) {
                return;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.K; i3++) {
                i2 += this.L[i3];
            }
            c cVar = this.c.get(this.M);
            for (int i4 = 0; i4 < this.K; i4++) {
                long j2 = ((long) ((cVar.e * i4) / 1000)) + this.H;
                int i5 = this.O;
                if (i4 == 0 && !this.Q) {
                    i5 |= 1;
                }
                int i6 = this.L[i4];
                i2 -= i6;
                i(cVar, j2, i5, i6, i2);
            }
            this.G = 0;
            return;
        }
        if (i == 174) {
            if (r(this.u.b)) {
                c cVar2 = this.u;
                cVar2.c(this.a0, cVar2.c);
                SparseArray<c> sparseArray = this.c;
                c cVar3 = this.u;
                sparseArray.put(cVar3.c, cVar3);
            }
            this.u = null;
            return;
        }
        if (i == 19899) {
            int i7 = this.w;
            if (i7 != -1) {
                long j4 = this.x;
                if (j4 != -1) {
                    if (i7 == 475249515) {
                        this.z = j4;
                        return;
                    }
                    return;
                }
            }
            throw new ParserException("Mandatory element SeekID or SeekPosition not found");
        }
        if (i == 25152) {
            c cVar4 = this.u;
            if (cVar4.g) {
                if (cVar4.i == null) {
                    throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                }
                cVar4.k = new DrmInitData(new DrmInitData.SchemeData[]{new DrmInitData.SchemeData(j.a, "video/webm", this.u.i.b)});
                return;
            }
            return;
        }
        if (i == 28032) {
            c cVar5 = this.u;
            if (cVar5.g && cVar5.h != null) {
                throw new ParserException("Combining encryption and compression is not supported");
            }
            return;
        }
        if (i == 357149030) {
            if (this.r == -9223372036854775807L) {
                this.r = te.i.MAX_MATCHING_FRAME_DIFFERENCE_NS;
            }
            long j5 = this.s;
            if (j5 != -9223372036854775807L) {
                this.t = x(j5);
                return;
            }
            return;
        }
        if (i == 374648427) {
            if (this.c.size() == 0) {
                throw new ParserException("No valid tracks were found");
            }
            this.a0.endTracks();
        } else if (i == 475249515 && !this.v) {
            this.a0.c(h());
            this.v = true;
        }
    }

    public final int l() {
        int i = this.S;
        w();
        return i;
    }

    @CallSuper
    public void m(int i, double d2) throws ParserException {
        if (i == 181) {
            this.u.O = (int) d2;
        }
        if (i == 17545) {
            this.s = (long) d2;
            return;
        }
        switch (i) {
            case 21969:
                this.u.C = (float) d2;
                break;
            case 21970:
                this.u.D = (float) d2;
                break;
            case 21971:
                this.u.E = (float) d2;
                break;
            case 21972:
                this.u.F = (float) d2;
                break;
            case 21973:
                this.u.G = (float) d2;
                break;
            case 21974:
                this.u.H = (float) d2;
                break;
            case 21975:
                this.u.I = (float) d2;
                break;
            case 21976:
                this.u.J = (float) d2;
                break;
            case 21977:
                this.u.K = (float) d2;
                break;
            case 21978:
                this.u.L = (float) d2;
                break;
            default:
                switch (i) {
                    case 30323:
                        this.u.r = (float) d2;
                        break;
                    case 30324:
                        this.u.s = (float) d2;
                        break;
                    case 30325:
                        this.u.t = (float) d2;
                        break;
                }
                break;
        }
    }

    @CallSuper
    public void q(int i, long j2) throws ParserException {
        if (i == 20529) {
            if (j2 == 0) {
                return;
            }
            throw new ParserException("ContentEncodingOrder " + j2 + " not supported");
        }
        if (i == 20530) {
            if (j2 == 1) {
                return;
            }
            throw new ParserException("ContentEncodingScope " + j2 + " not supported");
        }
        switch (i) {
            case 131:
                this.u.d = (int) j2;
                return;
            case 136:
                this.u.T = j2 == 1;
                return;
            case 155:
                this.I = x(j2);
                return;
            case 159:
                this.u.M = (int) j2;
                return;
            case 176:
                this.u.f58l = (int) j2;
                return;
            case 179:
                this.C.a(x(j2));
                return;
            case 186:
                this.u.m = (int) j2;
                return;
            case 215:
                this.u.c = (int) j2;
                return;
            case 231:
                this.B = x(j2);
                return;
            case 238:
                this.P = (int) j2;
                return;
            case 241:
                if (this.E) {
                    return;
                }
                this.D.a(j2);
                this.E = true;
                return;
            case 251:
                this.Q = true;
                return;
            case 16980:
                if (j2 == 3) {
                    return;
                }
                throw new ParserException("ContentCompAlgo " + j2 + " not supported");
            case 17029:
                if (j2 < 1 || j2 > 2) {
                    throw new ParserException("DocTypeReadVersion " + j2 + " not supported");
                }
                return;
            case 17143:
                if (j2 == 1) {
                    return;
                }
                throw new ParserException("EBMLReadVersion " + j2 + " not supported");
            case 18401:
                if (j2 == 5) {
                    return;
                }
                throw new ParserException("ContentEncAlgo " + j2 + " not supported");
            case 18408:
                if (j2 == 1) {
                    return;
                }
                throw new ParserException("AESSettingsCipherMode " + j2 + " not supported");
            case 21420:
                this.x = j2 + this.q;
                return;
            case 21432:
                int i2 = (int) j2;
                if (i2 == 0) {
                    this.u.v = 0;
                    return;
                }
                if (i2 == 1) {
                    this.u.v = 2;
                    return;
                } else if (i2 == 3) {
                    this.u.v = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    this.u.v = 3;
                    return;
                }
            case 21680:
                this.u.n = (int) j2;
                return;
            case 21682:
                this.u.p = (int) j2;
                return;
            case 21690:
                this.u.f59o = (int) j2;
                return;
            case 21930:
                this.u.S = j2 == 1;
                return;
            case 21998:
                this.u.f = (int) j2;
                return;
            case 22186:
                this.u.P = j2;
                return;
            case 22203:
                this.u.Q = j2;
                return;
            case 25188:
                this.u.N = (int) j2;
                return;
            case 30321:
                int i3 = (int) j2;
                if (i3 == 0) {
                    this.u.q = 0;
                    return;
                }
                if (i3 == 1) {
                    this.u.q = 1;
                    return;
                } else if (i3 == 2) {
                    this.u.q = 2;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    this.u.q = 3;
                    return;
                }
            case 2352003:
                this.u.e = (int) j2;
                return;
            case 2807729:
                this.r = j2;
                return;
            default:
                switch (i) {
                    case 21945:
                        int i4 = (int) j2;
                        if (i4 == 1) {
                            this.u.z = 2;
                            return;
                        } else {
                            if (i4 != 2) {
                                return;
                            }
                            this.u.z = 1;
                            return;
                        }
                    case 21946:
                        int i5 = (int) j2;
                        if (i5 != 1) {
                            if (i5 == 16) {
                                this.u.y = 6;
                                return;
                            } else if (i5 == 18) {
                                this.u.y = 7;
                                return;
                            } else if (i5 != 6 && i5 != 7) {
                                return;
                            }
                        }
                        this.u.y = 3;
                        return;
                    case 21947:
                        c cVar = this.u;
                        cVar.w = true;
                        int i6 = (int) j2;
                        if (i6 == 1) {
                            cVar.x = 1;
                            return;
                        }
                        if (i6 == 9) {
                            cVar.x = 6;
                            return;
                        } else {
                            if (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) {
                                cVar.x = 2;
                                return;
                            }
                            return;
                        }
                    case 21948:
                        this.u.A = (int) j2;
                        return;
                    case 21949:
                        this.u.B = (int) j2;
                        return;
                    default:
                        return;
                }
        }
    }

    public final boolean u(o3.r rVar, long j2) {
        if (this.y) {
            this.A = j2;
            rVar.a = this.z;
            this.y = false;
            return true;
        }
        if (this.v) {
            long j4 = this.A;
            if (j4 != -1) {
                rVar.a = j4;
                this.A = -1L;
                return true;
            }
        }
        return false;
    }

    public final void v(h hVar, int i) throws InterruptedException, IOException {
        if (this.g.d() >= i) {
            return;
        }
        if (this.g.b() < i) {
            r rVar = this.g;
            byte[] bArr = rVar.a;
            rVar.J(Arrays.copyOf(bArr, Math.max(bArr.length * 2, i)), this.g.d());
        }
        r rVar2 = this.g;
        hVar.readFully(rVar2.a, rVar2.d(), i - this.g.d());
        this.g.K(i);
    }

    public final long x(long j2) throws ParserException {
        long j4 = this.r;
        if (j4 != -9223372036854775807L) {
            return h0.r0(j2, j4, 1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    @CallSuper
    public void z(int i, long j2, long j4) throws ParserException {
        if (i == 160) {
            this.Q = false;
            return;
        }
        if (i == 174) {
            this.u = new c();
            return;
        }
        if (i == 187) {
            this.E = false;
            return;
        }
        if (i == 19899) {
            this.w = -1;
            this.x = -1L;
            return;
        }
        if (i == 20533) {
            this.u.g = true;
            return;
        }
        if (i == 21968) {
            this.u.w = true;
            return;
        }
        if (i == 408125543) {
            long j5 = this.q;
            if (j5 != -1 && j5 != j2) {
                throw new ParserException("Multiple Segment elements not supported");
            }
            this.q = j2;
            this.p = j4;
            return;
        }
        if (i == 475249515) {
            this.C = new l();
            this.D = new l();
        } else if (i == 524531317 && !this.v) {
            if (this.d && this.z != -1) {
                this.y = true;
            } else {
                this.a0.c(new s.b(this.t));
                this.v = true;
            }
        }
    }

    public e(s3.c cVar, int i) {
        this.q = -1L;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.t = -9223372036854775807L;
        this.z = -1L;
        this.A = -1L;
        this.B = -9223372036854775807L;
        this.a = cVar;
        cVar.b(new b());
        this.d = (i & 1) == 0;
        this.b = new g();
        this.c = new SparseArray<>();
        this.g = new r(4);
        this.h = new r(ByteBuffer.allocate(4).putInt(-1).array());
        this.i = new r(4);
        this.e = new r(o.a);
        this.f = new r(4);
        this.f54j = new r();
        this.k = new r();
        this.f55l = new r(8);
        this.m = new r();
        this.n = new r();
    }

    public static void y(String str, long j2, byte[] bArr) {
        byte[] bArrN;
        int i;
        str.hashCode();
        if (!str.equals("S_TEXT/ASS")) {
            if (str.equals("S_TEXT/UTF8")) {
                bArrN = n(j2, "%02d:%02d:%02d,%03d", 1000L);
                i = 19;
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            bArrN = n(j2, "%01d:%02d:%02d:%02d", 10000L);
            i = 21;
        }
        System.arraycopy(bArrN, 0, bArr, i, bArrN.length);
    }

    public static byte[] n(long j2, String str, long j4) {
        boolean z;
        if (j2 != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        e5.a.a(z);
        int i = (int) (j2 / 3600000000L);
        long j5 = j2 - (((long) (i * 3600)) * te.i.MAX_MATCHING_FRAME_DIFFERENCE_NS);
        int i2 = (int) (j5 / 60000000);
        long j6 = j5 - (((long) (i2 * 60)) * te.i.MAX_MATCHING_FRAME_DIFFERENCE_NS);
        int i3 = (int) (j6 / te.i.MAX_MATCHING_FRAME_DIFFERENCE_NS);
        return h0.W(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j6 - (((long) i3) * te.i.MAX_MATCHING_FRAME_DIFFERENCE_NS)) / j4))));
    }

    @CallSuper
    public void seek(long j2, long j4) {
        this.B = -9223372036854775807L;
        this.G = 0;
        this.a.reset();
        this.b.e();
        w();
        for (int i = 0; i < this.c.size(); i++) {
            this.c.valueAt(i).h();
        }
    }
}
