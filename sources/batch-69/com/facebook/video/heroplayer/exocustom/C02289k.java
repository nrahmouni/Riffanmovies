package com.facebook.video.heroplayer.exocustom;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.facebook.ads.redexgen.X.ia;
import com.facebook.ads.redexgen.X.na;
import com.facebook.ads.redexgen.X.nf;
import com.facebook.ads.redexgen.X.nl;
import com.facebook.ads.redexgen.X.nm;
import com.facebook.ads.redexgen.X.nn;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
@MetaExoPlayerCustomization("OculusDefaultDataSource extends this class and hence cannot be final")
public final class C02289k implements nl {
    public static byte[] A0B;
    public static String[] A0C = {"tGdrGbTKqUAyZjAtECCaXso437TIFtay", "xasvTmVCH4LeG7al8p8ObQF4UIpko", "linuVDi59rGKxPba8cSgrQfx0g5xcZS0", "EsZJycHVVsXuEv", "at8NLtJKkPgo1aJyGFOZsbSRJOLI96cu", "TOIRSmJtL8rNzzbss9LVqHyYWtEEJZpF", "R6ga9urJMlxgk01j3rMsq3yEpAD", "8pNo6y0"};
    public nl A00;
    public nl A01;
    public nl A02;
    public nl A03;
    public nl A04;
    public nl A05;
    public nl A06;

    @MetaExoPlayerCustomization("OculusDefaultDataSource accesses this field directly")
    public nl A07;
    public final nl A08;

    @MetaExoPlayerCustomization("OculusDefaultDataSource accesses this field directly")
    public final Context A09;

    @MetaExoPlayerCustomization("OculusDefaultDataSource accesses this field directly")
    public final List<C5H> A0A = new ArrayList();

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 6);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0B = new byte[]{24, 86, 89, 83, 69, 88, 94, 83, 104, 86, 68, 68, 82, 67, 24, 76, 121, 121, 104, 96, 125, 121, 100, 99, 106, 45, 121, 98, 45, 125, 97, 108, 116, 45, 95, 89, 64, 93, 45, 126, 121, 127, 104, 108, 96, 45, 122, 100, 121, 101, 98, 120, 121, 45, 105, 104, 125, 104, 99, 105, 100, 99, 106, 45, 98, 99, 45, 121, 101, 104, 45, 95, 89, 64, 93, 45, 104, 117, 121, 104, 99, 126, 100, 98, 99, 83, 114, 113, 118, 98, 123, 99, 83, 118, 99, 118, 68, 120, 98, 101, 116, 114, 7, 48, 48, 45, 48, 98, 43, 44, 49, 54, 35, 44, 54, 43, 35, 54, 43, 44, 37, 98, 16, 22, 15, 18, 98, 39, 58, 54, 39, 44, 49, 43, 45, 44, 70, 73, 67, 85, 72, 78, 67, 9, 85, 66, 84, 72, 82, 85, 68, 66, 48, 34, 34, 52, 37, 38, 42, 40, 107, 35, 36, 38, 32, 39, 42, 42, 46, 107, 36, 33, 54, 107, 34, 42, 42, 34, 41, 32, 107, 36, 43, 33, 55, 42, 44, 33, 107, 32, 61, 42, 53, 41, 36, 60, 32, 55, 119, 107, 32, 61, 49, 107, 55, 49, 40, 53, 107, 23, 49, 40, 53, 1, 36, 49, 36, 22, 42, 48, 55, 38, 32, 12, 0, 1, 27, 10, 1, 27, 63, 58, 47, 58, 51, 32, 54, 51, 36, 50, 46, 52, 51, 34, 36, 75, 77, 84, 73, 70, 87, 67};
    }

    static {
        A08();
    }

    public C02289k(Context context, nl nlVar) {
        this.A09 = context.getApplicationContext();
        this.A08 = (nl) C3M.A01(nlVar);
    }

    private nl A00() {
        if (this.A00 == null) {
            final Context context = this.A09;
            this.A00 = new AbstractC02299l(context) { // from class: com.facebook.ads.redexgen.X.1B
                public static byte[] A05;
                public static String[] A06 = {"PTz87XAKzq7jvDXOa", "sgpUZ", "Bde9N92B9PLOW1wkk", "DRZuAIPcc", "gakZC5ePxUI2GDKV9", "pz9vQcEWFJbuREE6smExYo368tZlwkrG", "j43UPSzsV7IrH", "51Zh85ddLdY4jrUIDlK8L"};
                public long A00;
                public Uri A01;
                public InputStream A02;
                public boolean A03;
                public final AssetManager A04;

                public static String A00(int i, int i2, int i3) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
                    for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                        int i5 = (bArrCopyOfRange[i4] ^ i3) ^ 113;
                        String[] strArr = A06;
                        if (strArr[2].length() != strArr[4].length()) {
                            throw new RuntimeException();
                        }
                        A06[1] = "rCVU";
                        bArrCopyOfRange[i4] = (byte) i5;
                    }
                    return new String(bArrCopyOfRange);
                }

                public static void A01() {
                    A05 = new byte[]{124, 116, 58, 53, 63, 41, 52, 50, 63, 4, 58, 40, 40, 62, 47, 116};
                }

                /* JADX WARN: Failed to parse debug info
                java.lang.ArrayIndexOutOfBoundsException: length=10; index=12
                	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
                	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
                	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
                	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
                 */
                public final long AFy(AnonymousClass56 anonymousClass56) throws nn {
                    try {
                        this.A01 = anonymousClass56.A06;
                        String strSubstring = (String) C3M.A01(this.A01.getPath());
                        boolean zStartsWith = strSubstring.startsWith(A00(1, 15, 42));
                        String[] strArr = A06;
                        if (strArr[2].length() == strArr[4].length()) {
                            String[] strArr2 = A06;
                            strArr2[2] = "3xdRIl55zUe0UeQhp";
                            strArr2[4] = "pS29hwepCfn47vExr";
                            if (zStartsWith) {
                                strSubstring = strSubstring.substring(15);
                            } else if (strSubstring.startsWith(A00(0, 1, 34))) {
                                strSubstring = strSubstring.substring(1);
                            }
                            A0G(anonymousClass56);
                            this.A02 = this.A04.open(strSubstring, 1);
                            if (this.A02.skip(anonymousClass56.A04) < anonymousClass56.A04) {
                                throw new nn(null, 2008);
                            }
                            if (anonymousClass56.A03 != -1) {
                                this.A00 = anonymousClass56.A03;
                            } else {
                                this.A00 = this.A02.available();
                                if (this.A00 == 2147483647L) {
                                    this.A00 = -1L;
                                }
                            }
                            this.A03 = true;
                            A0H(anonymousClass56);
                            return this.A00;
                        }
                    } catch (nn e) {
                        throw e;
                    } catch (IOException e2) {
                        boolean z = e2 instanceof FileNotFoundException;
                        if (A06[6].length() == 13) {
                            A06[6] = "P3wDYI6sXfUMf";
                            throw new nn(e2, z ? 2005 : 2000);
                        }
                    }
                    throw new RuntimeException();
                }

                static {
                    A01();
                }

                {
                    super(false);
                    this.A04 = context.getAssets();
                }

                public final Uri A9H() {
                    return this.A01;
                }

                public final void close() throws nn {
                    this.A01 = null;
                    try {
                        try {
                            if (this.A02 != null) {
                                this.A02.close();
                            }
                            this.A02 = null;
                            if (this.A03) {
                                this.A03 = false;
                                A0E();
                            }
                        } catch (IOException e) {
                            throw new nn(e, 2000);
                        }
                    } catch (Throwable th) {
                        this.A02 = null;
                        if (this.A03) {
                            this.A03 = false;
                            A0E();
                        }
                        throw th;
                    }
                }

                @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass20
                public final int read(byte[] bArr, int i, int i2) throws IOException {
                    if (i2 == 0) {
                        return 0;
                    }
                    if (this.A00 == 0) {
                        return -1;
                    }
                    try {
                        if (this.A00 != -1) {
                            i2 = (int) Math.min(this.A00, i2);
                        }
                        int i3 = ((InputStream) AbstractC01014a.A0f(this.A02)).read(bArr, i, i2);
                        if (i3 == -1) {
                            return -1;
                        }
                        long j = this.A00;
                        if (A06[6].length() != 13) {
                            throw new RuntimeException();
                        }
                        A06[6] = "7Z6S4bUZVA19c";
                        if (j != -1) {
                            this.A00 -= (long) i3;
                        }
                        A0F(i3);
                        return i3;
                    } catch (IOException e) {
                        throw new nn(e, 2000);
                    }
                }
            };
            A09(this.A00);
        }
        return this.A00;
    }

    private nl A01() {
        if (this.A01 == null) {
            final Context context = this.A09;
            this.A01 = new AbstractC02299l(context) { // from class: com.facebook.ads.redexgen.X.1A
                public static byte[] A06;
                public static String[] A07 = {"2ftN4rqyMzReasXlS0Bd7yvXq4Z2w8Rd", "SB3v1XRSpovCjfjTdx7anKa7xqXJKcRT", "XVjCn6r7eDTGJtLvngTS2wgt8nCOhnB8", "1Z3zzaFrxDlwod4BzGavHrSG6vNvtkR5", "UgcL11Y1AQOJlkVRTNTymNMOAMwNhJW2", "NkTGPgJcqOjwrAzhjPkYXMY7OTNaeVTG", "UuxCrg9I54LtW8vlxqROWB7HyIfBI135", "4rxicH75x32fMwhdD1obBcUBdLwTm4oP"};
                public long A00;
                public AssetFileDescriptor A01;
                public Uri A02;
                public FileInputStream A03;
                public boolean A04;
                public final ContentResolver A05;

                public static String A00(int i, int i2, int i3) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
                    for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                        bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 87);
                    }
                    return new String(bArrCopyOfRange);
                }

                public static void A01() {
                    A06 = new byte[]{-76, -71, -76, 10, 54, 60, 51, 43, -25, 53, 54, 59, -25, 54, 55, 44, 53, -25, 45, 48, 51, 44, -25, 43, 44, 58, 42, 57, 48, 55, 59, 54, 57, -25, 45, 54, 57, 1, -25, 12, 25, 15, 29, 26, 20, 15, -39, 27, 29, 26, 33, 20, 15, 16, 29, -39, 16, 35, 31, 29, 12, -39, -20, -18, -18, -16, -5, -1, 10, -6, -3, -12, -14, -12, -7, -20, -9, 10, -8, -16, -17, -12, -20, 10, -15, -6, -3, -8, -20, -1, -70, -58, -59, -53, -68, -59, -53, 1};
                }

                /* JADX WARN: Code restructure failed: missing block: B:30:0x00e4, code lost:
                
                    if (r0 >= 0) goto L39;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:33:0x00ee, code lost:
                
                    if (r0 >= 0) goto L39;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:38:0x010e, code lost:
                
                    if (r0 >= 0) goto L39;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:43:0x012a, code lost:
                
                    if (r0 >= 0) goto L39;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:58:0x016d, code lost:
                
                    throw new com.facebook.ads.redexgen.X.nm(null, 2008);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:60:0x0176, code lost:
                
                    throw new com.facebook.ads.redexgen.X.nm(null, 2008);
                 */
                /* JADX WARN: Failed to parse debug info
                java.lang.ArrayIndexOutOfBoundsException: length=15; index=23
                	at zp5sd9.w888ba.kjvsq2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
                	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:188)
                	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
                	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
                	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final long AFy(com.facebook.video.heroplayer.exocustom.AnonymousClass56 r14) throws com.facebook.ads.redexgen.X.nm {
                    /*
                        Method dump skipped, instruction units count: 449
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facebook.video.heroplayer.exocustom.C1A.AFy(com.facebook.ads.redexgen.X.56):long");
                }

                static {
                    A01();
                }

                {
                    super(false);
                    this.A05 = context.getContentResolver();
                }

                public final Uri A9H() {
                    return this.A02;
                }

                public final void close() throws nm {
                    this.A02 = null;
                    try {
                        try {
                            if (this.A03 != null) {
                                this.A03.close();
                            }
                            this.A03 = null;
                            try {
                                try {
                                    if (this.A01 != null) {
                                        this.A01.close();
                                    }
                                    this.A01 = null;
                                    if (this.A04) {
                                        this.A04 = false;
                                        A0E();
                                    }
                                } catch (IOException e) {
                                    throw new nm(e, 2000);
                                }
                            } catch (Throwable th) {
                                this.A01 = null;
                                if (this.A04) {
                                    this.A04 = false;
                                    A0E();
                                }
                                throw th;
                            }
                        } catch (IOException e2) {
                            throw new nm(e2, 2000);
                        }
                    } catch (Throwable th2) {
                        this.A03 = null;
                        try {
                            try {
                                if (this.A01 != null) {
                                    this.A01.close();
                                }
                                this.A01 = null;
                                if (this.A04) {
                                    this.A04 = false;
                                    A0E();
                                }
                                throw th2;
                            } catch (IOException e3) {
                                throw new nm(e3, 2000);
                            }
                        } catch (Throwable th3) {
                            this.A01 = null;
                            if (this.A04) {
                                this.A04 = false;
                                A0E();
                            }
                            throw th3;
                        }
                    }
                }

                @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass20
                public final int read(byte[] bArr, int i, int i2) throws IOException {
                    if (i2 == 0) {
                        return 0;
                    }
                    long j = this.A00;
                    if (A07[1].charAt(15) != 'T') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A07;
                    strArr[0] = "xrRDl1n0HP8M9562uVsbLDb97IGJJORF";
                    strArr[3] = "BxGqKYmJPgWUa88HGr5IfMWzChfrhfRY";
                    if (j == 0) {
                        return -1;
                    }
                    try {
                        if (this.A00 != -1) {
                            i2 = (int) Math.min(this.A00, i2);
                        }
                        int i3 = ((FileInputStream) AbstractC01014a.A0f(this.A03)).read(bArr, i, i2);
                        if (i3 == -1) {
                            return -1;
                        }
                        if (this.A00 != -1) {
                            this.A00 -= (long) i3;
                        }
                        A0F(i3);
                        return i3;
                    } catch (IOException e) {
                        throw new nm(e, 2000);
                    }
                }
            };
            A09(this.A01);
        }
        return this.A01;
    }

    private nl A02() {
        if (this.A02 == null) {
            this.A02 = new AbstractC02299l() { // from class: com.facebook.ads.redexgen.X.19
                public static byte[] A04;
                public int A00;
                public int A01;
                public AnonymousClass56 A02;
                public byte[] A03;

                static {
                    A01();
                }

                public static String A00(int i, int i2, int i3) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
                    for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                        bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 120);
                    }
                    return new String(bArrCopyOfRange);
                }

                public static void A01() {
                    A04 = new byte[]{-17, 48, 87, 86, 104, 90, 43, 41, 58, 103, 103, 100, 103, 21, 108, 93, 94, 97, 90, 21, 101, 86, 103, 104, 94, 99, 92, 21, 55, 86, 104, 90, 43, 41, 21, 90, 99, 88, 100, 89, 90, 89, 21, 104, 105, 103, 94, 99, 92, 47, 21, -23, 2, -7, 12, 4, -7, -9, 8, -7, -8, -76, -23, -26, -35, -76, -6, 3, 6, 1, -11, 8, -50, -76, 60, 85, 90, 92, 87, 87, 86, 89, 91, 76, 75, 7, 90, 74, 79, 76, 84, 76, 33, 7, 25, 22, 41, 22};
                }

                public final Uri A9H() {
                    if (this.A02 != null) {
                        return this.A02.A06;
                    }
                    return null;
                }

                public final long AFy(AnonymousClass56 anonymousClass56) throws IOException {
                    A0G(anonymousClass56);
                    this.A02 = anonymousClass56;
                    Uri uri = anonymousClass56.A06;
                    String scheme = uri.getScheme();
                    C3M.A09(A00(94, 4, 61).equals(scheme), A00(74, 20, 111) + scheme);
                    String[] uriParts = AbstractC01014a.A1O(uri.getSchemeSpecificPart(), A00(0, 1, 75));
                    if (uriParts.length == 2) {
                        String str = uriParts[1];
                        String dataString = uriParts[0];
                        if (dataString.contains(A00(1, 7, 125))) {
                            try {
                                this.A03 = Base64.decode(str, 0);
                            } catch (IllegalArgumentException e) {
                                throw C00572i.A02(A00(8, 43, 125) + str, e);
                            }
                        } else {
                            this.A03 = AbstractC01014a.A1G(URLDecoder.decode(str, ia.A02.name()));
                        }
                        if (anonymousClass56.A04 <= this.A03.length) {
                            this.A01 = (int) anonymousClass56.A04;
                            this.A00 = this.A03.length - this.A01;
                            if (anonymousClass56.A03 != -1) {
                                this.A00 = (int) Math.min(this.A00, anonymousClass56.A03);
                            }
                            A0H(anonymousClass56);
                            return anonymousClass56.A03 != -1 ? anonymousClass56.A03 : this.A00;
                        }
                        this.A03 = null;
                        throw new C01264z(2008);
                    }
                    throw C00572i.A02(A00(51, 23, 28) + uri, null);
                }

                public final void close() {
                    if (this.A03 != null) {
                        this.A03 = null;
                        A0E();
                    }
                    this.A02 = null;
                }

                @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass20
                public final int read(byte[] bArr, int i, int i2) {
                    if (i2 == 0) {
                        return 0;
                    }
                    if (this.A00 == 0) {
                        return -1;
                    }
                    int iMin = Math.min(i2, this.A00);
                    System.arraycopy(AbstractC01014a.A0f(this.A03), this.A01, bArr, i, iMin);
                    this.A01 += iMin;
                    this.A00 -= iMin;
                    A0F(iMin);
                    return iMin;
                }
            };
            A09(this.A02);
        }
        return this.A02;
    }

    private nl A03() {
        if (this.A03 == null) {
            this.A03 = new AbstractC02299l() { // from class: com.facebook.ads.redexgen.X.17
                public static byte[] A04;
                public static String[] A05 = {"EpUFNdKyF", "ElnVCWkanZ28CNZmVbXI8Cgdfk8l0", "X39VUuGfeiZ7XA2vCr", "EABpQNGHZAa4ZPAJBF04BZM7WLurFTC9", "chwMXTauvlPIh4ZEXg6aw7fxDLbtX6Fs", "XZGBORnRKKQlpHrvvOBFjnqbRPoZpqW4", "uC2aRCtD", "rZqfEylCjzpizgmEVXgae15ipmvYBT3W"};
                public long A00;
                public Uri A01;
                public RandomAccessFile A02;
                public boolean A03;

                public static String A01(int i, int i2, int i3) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
                    for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                        bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 66);
                    }
                    return new String(bArrCopyOfRange);
                }

                public static void A02() {
                    byte[] bArr = {99, 108, 105, 96, 86, 119, 102, 87, 96, 100, 97, 74, 117, 96, 107, 111, 96, 101, 108, 90, 123, 106, 91, 108, 104, 109, 91, 72, 79, 47, 36, 35, 56, 113, 57, 48, 34, 113, 32, 36, 52, 35, 40, 113, 48, 63, 53, 126, 62, 35, 113, 55, 35, 48, 54, 60, 52, 63, 37, 125, 113, 38, 57, 56, 50, 57, 113, 48, 35, 52, 113, 63, 62, 37, 113, 34, 36, 33, 33, 62, 35, 37, 52, 53, 127, 113, 21, 56, 53, 113, 40, 62, 36, 113, 50, 48, 61, 61, 113, 4, 35, 56, 127, 33, 48, 35, 34, 52, 121, 120, 113, 62, 63, 113, 48, 113, 34, 37, 35, 56, 63, 54, 113, 50, 62, 63, 37, 48, 56, 63, 56, 63, 54, 113, 118, 110, 118, 113, 62, 35, 113, 118, 114, 118, 110, 113, 4, 34, 52, 113, 4, 35, 56, 127, 55, 35, 62, 60, 23, 56, 61, 52, 121, 63, 52, 38, 113, 23, 56, 61, 52, 121, 33, 48, 37, 57, 120, 120, 113, 37, 62, 113, 48, 39, 62, 56, 53, 113, 37, 57, 56, 34, 127, 113, 33, 48, 37, 57, 108, 116, 34, 125, 32, 36, 52, 35, 40, 108, 116, 34, 125, 55, 35, 48, 54, 60, 52, 63, 37, 108, 116, 34};
                    String[] strArr = A05;
                    if (strArr[0].length() == strArr[2].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A05;
                    strArr2[3] = "X0VoZl0WlZuonvRnqv5GR18rztIlLTBl";
                    strArr2[7] = "XOIDFuTAWw0P55lYRHi5z3HfEt22MTH0";
                    A04 = bArr;
                }

                /* JADX WARN: Failed to parse debug info
                java.lang.ArrayIndexOutOfBoundsException: length=7; index=7
                	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
                	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
                	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
                	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
                 */
                @MetaExoPlayerCustomization("FB tracing added in D4783963 for calls to TraceUtil.beginSection and TraceUtil.endSection")
                public final long AFy(AnonymousClass56 anonymousClass56) throws nf {
                    C4S.A02(A01(0, 15, 71));
                    Uri uri = anonymousClass56.A06;
                    this.A01 = uri;
                    A0G(anonymousClass56);
                    this.A02 = A00(uri);
                    try {
                        try {
                            this.A02.seek(anonymousClass56.A04);
                            this.A00 = anonymousClass56.A03 == -1 ? this.A02.length() - anonymousClass56.A04 : anonymousClass56.A03;
                            C4S.A00();
                            if (this.A00 < 0) {
                                throw new nf(null, null, 2008);
                            }
                            this.A03 = true;
                            A0H(anonymousClass56);
                            long j = this.A00;
                            if (A05[1].length() == 32) {
                                throw new RuntimeException();
                            }
                            String[] strArr = A05;
                            strArr[0] = "xa7zJISj9";
                            strArr[2] = "YSvWE2PgVF009LXgrm";
                            return j;
                        } catch (IOException e) {
                            throw new nf(e, 2000);
                        }
                    } catch (Throwable th) {
                        C4S.A00();
                        throw th;
                    }
                }

                static {
                    A02();
                }

                public static RandomAccessFile A00(Uri uri) throws nf {
                    try {
                        return new RandomAccessFile((String) C3M.A01(uri.getPath()), A01(29, 1, 31));
                    } catch (FileNotFoundException e) {
                        boolean zIsEmpty = TextUtils.isEmpty(uri.getQuery());
                        String[] strArr = A05;
                        if (strArr[3].charAt(29) != strArr[7].charAt(29)) {
                            throw new RuntimeException();
                        }
                        A05[1] = "uF4";
                        if (zIsEmpty && TextUtils.isEmpty(uri.getFragment())) {
                            throw new nf(e, (AbstractC01014a.A02 < 21 || !AnonymousClass58.A00(e.getCause())) ? 2005 : 2006);
                        }
                        throw new nf(String.format(A01(30, 192, 19), uri.getPath(), uri.getQuery(), uri.getFragment()), e, 1004);
                    } catch (SecurityException e2) {
                        throw new nf(e2, 2006);
                    } catch (RuntimeException e3) {
                        throw new nf(e3, 2000);
                    }
                }

                public final Uri A9H() {
                    return this.A01;
                }

                /* JADX WARN: Code duplicated, block: B:22:0x006d */
                public final void close() throws nf {
                    this.A01 = null;
                    try {
                        try {
                            if (this.A02 != null) {
                                this.A02.close();
                            }
                            this.A02 = null;
                            boolean z = this.A03;
                            String[] strArr = A05;
                            if (strArr[0].length() == strArr[2].length()) {
                                throw new RuntimeException();
                            }
                            String[] strArr2 = A05;
                            strArr2[3] = "OaGc5WGUg2QUkWgGCbKJpnMVI4k73TqR";
                            strArr2[7] = "7y85lWdOal5lz5BxO7mJ0PPL1NIIxTrt";
                            if (z) {
                                this.A03 = false;
                                A0E();
                            }
                        } catch (IOException e) {
                            throw new nf(e, 2000);
                        }
                    } catch (Throwable th) {
                        this.A02 = null;
                        boolean z2 = this.A03;
                        String[] strArr3 = A05;
                        if (strArr3[3].charAt(29) != strArr3[7].charAt(29)) {
                            String[] strArr4 = A05;
                            strArr4[0] = "Vm3YcALUN";
                            strArr4[2] = "c4edS4Kr4EVyTdnKAl";
                            if (z2) {
                                this.A03 = false;
                                A0E();
                            }
                        } else {
                            String[] strArr5 = A05;
                            strArr5[5] = "xGGiO6aoc87d3bdrOM0514KxVU6xxq2z";
                            strArr5[4] = "rL55lenIs2jXGgYduJCww9Rx5eQkWv1P";
                            if (z2) {
                                this.A03 = false;
                                A0E();
                            }
                        }
                        throw th;
                    }
                }

                @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass20
                @MetaExoPlayerCustomization("FB tracing added in D4783963 for calls to TraceUtil.beginSection and TraceUtil.endSection")
                public final int read(byte[] bArr, int i, int i2) throws nf {
                    if (i2 == 0) {
                        return 0;
                    }
                    try {
                        if (this.A00 == 0) {
                            return -1;
                        }
                        try {
                            C4S.A02(A01(15, 14, 75));
                            int i3 = ((RandomAccessFile) AbstractC01014a.A0f(this.A02)).read(bArr, i, (int) Math.min(this.A00, i2));
                            C4S.A00();
                            if (i3 > 0) {
                                this.A00 -= (long) i3;
                                A0F(i3);
                            }
                            return i3;
                        } catch (IOException e) {
                            throw new nf(e, 2000);
                        }
                    } catch (Throwable th) {
                        C4S.A00();
                        throw th;
                    }
                }
            };
            A09(this.A03);
        }
        return this.A03;
    }

    private nl A04() {
        if (this.A04 == null) {
            final Context context = this.A09;
            this.A04 = new AbstractC02299l(context) { // from class: com.facebook.ads.redexgen.X.16
                public static byte[] A07;
                public static String[] A08 = {"QLuP8Pt4KiB", "RgtlFkBshe2uzsEMObMvf6GLE9oju0kX", "TTP1lITjIL7gpSd4kE", "ZIRCIqgztw3RRTH34yg2MmGGdHBG3Sqw", "W8lxrl5W", "1BP9Supp2XIZ7aBeV", "CPoLKetsO3XScG5XHhoA5", "r"};
                public long A00;
                public AssetFileDescriptor A01;
                public Uri A02;
                public InputStream A03;
                public boolean A04;
                public final Resources A05;
                public final String A06;

                public static String A00(int i, int i2, int i3) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
                    for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                        bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 127);
                    }
                    return new String(bArrCopyOfRange);
                }

                public static void A01() {
                    A07 = new byte[]{105, 54, 72, 99, 105, 45, 98, 107, 45, 126, 121, 127, 104, 108, 96, 45, 127, 104, 108, 110, 101, 104, 105, 45, 101, 108, 123, 100, 99, 106, 45, 99, 98, 121, 45, 127, 104, 108, 105, 45, 126, 120, 107, 107, 100, 110, 100, 104, 99, 121, 45, 105, 108, 121, 108, 35, 122, 77, 91, 71, 93, 90, 75, 77, 8, 65, 76, 77, 70, 92, 65, 78, 65, 77, 90, 8, 69, 93, 91, 92, 8, 74, 77, 8, 73, 70, 8, 65, 70, 92, 77, 79, 77, 90, 6, 27, 44, 58, 38, 60, 59, 42, 44, 105, 32, 58, 105, 42, 38, 36, 57, 59, 44, 58, 58, 44, 45, 115, 105, 50, 5, 19, 15, 21, 18, 3, 5, 64, 14, 15, 20, 64, 6, 15, 21, 14, 4, 78, 115, 116, 111, 6, 75, 83, 85, 82, 6, 67, 79, 82, 78, 67, 84, 6, 83, 85, 67, 6, 85, 69, 78, 67, 75, 67, 6, 84, 71, 81, 84, 67, 85, 73, 83, 84, 69, 67, 6, 73, 84, 6, 71, 72, 66, 84, 73, 79, 66, 8, 84, 67, 85, 73, 83, 84, 69, 67, 114, 74, 5, 98, 109, 103, 113, 108, 106, 103, 45, 113, 102, 112, 108, 118, 113, 96, 102, 69, 86, 64, 92, 79, 89, 92, 75, 93, 65, 91, 92, 77, 75};
                }

                /* JADX WARN: Code duplicated, block: B:107:0x0076 */
                /* JADX WARN: Code duplicated, block: B:33:0x013d */
                /* JADX WARN: Code duplicated, block: B:43:0x0173 */
                /* JADX WARN: Code duplicated, block: B:45:0x0179 */
                /* JADX WARN: Code duplicated, block: B:47:0x0185 */
                /* JADX WARN: Code duplicated, block: B:53:0x018f */
                /* JADX WARN: Code duplicated, block: B:56:0x01a1 */
                /* JADX WARN: Code duplicated, block: B:57:0x01a2 */
                /* JADX WARN: Code duplicated, block: B:59:0x01aa */
                /* JADX WARN: Code duplicated, block: B:63:0x01ca */
                /* JADX WARN: Code duplicated, block: B:65:0x01d5 */
                /* JADX WARN: Code duplicated, block: B:67:0x01db */
                /* JADX WARN: Code duplicated, block: B:71:0x01ed */
                /* JADX WARN: Code duplicated, block: B:73:0x01f0 */
                /* JADX WARN: Code duplicated, block: B:74:0x01f3 */
                /* JADX WARN: Code duplicated, block: B:77:0x0202 */
                /* JADX WARN: Code duplicated, block: B:79:0x020a */
                /* JADX WARN: Code duplicated, block: B:94:0x0225 */
                /* JADX WARN: Code restructure failed: missing block: B:100:0x0260, code lost:
                
                    throw new com.facebook.ads.redexgen.X.na(A00(119, 19, 31), null, 2005);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:24:0x00f7, code lost:
                
                    if (r1 != 0) goto L25;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:27:0x0116, code lost:
                
                    if (r1 != 0) goto L25;
                 */
                /* JADX WARN: Failed to parse debug info
                java.lang.ArrayIndexOutOfBoundsException: length=15; index=24
                	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
                	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
                	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
                	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final long AFy(com.facebook.video.heroplayer.exocustom.AnonymousClass56 r14) throws com.facebook.ads.redexgen.X.na {
                    /*
                        Method dump skipped, instruction units count: 641
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facebook.video.heroplayer.exocustom.AnonymousClass16.AFy(com.facebook.ads.redexgen.X.56):long");
                }

                static {
                    A01();
                }

                {
                    super(false);
                    this.A05 = context.getResources();
                    this.A06 = context.getPackageName();
                }

                public final Uri A9H() {
                    return this.A02;
                }

                public final void close() throws na {
                    this.A02 = null;
                    try {
                        try {
                            if (this.A03 != null) {
                                this.A03.close();
                            }
                            this.A03 = null;
                            try {
                                try {
                                    if (this.A01 != null) {
                                        this.A01.close();
                                    }
                                    this.A01 = null;
                                    if (this.A04) {
                                        this.A04 = false;
                                        A0E();
                                    }
                                } catch (IOException e) {
                                    throw new na(null, e, 2000);
                                }
                            } catch (Throwable th) {
                                this.A01 = null;
                                String[] strArr = A08;
                                if (strArr[1].charAt(14) == strArr[3].charAt(14)) {
                                    throw new RuntimeException();
                                }
                                A08[6] = "iC26zNxzLLnB2GH7qyOIGlAQhGgRPuU";
                                if (this.A04) {
                                    this.A04 = false;
                                    A0E();
                                }
                                throw th;
                            }
                        } catch (IOException e2) {
                            throw new na(null, e2, 2000);
                        }
                    } catch (Throwable th2) {
                        this.A03 = null;
                        try {
                            try {
                                if (this.A01 != null) {
                                    this.A01.close();
                                }
                                this.A01 = null;
                                if (this.A04) {
                                    this.A04 = false;
                                    A0E();
                                }
                                throw th2;
                            } catch (IOException e3) {
                                throw new na(null, e3, 2000);
                            }
                        } catch (Throwable th3) {
                            this.A01 = null;
                            if (this.A04) {
                                this.A04 = false;
                                A0E();
                            }
                            throw th3;
                        }
                    }
                }

                @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass20
                public final int read(byte[] bArr, int i, int i2) throws na {
                    if (i2 == 0) {
                        return 0;
                    }
                    if (this.A00 == 0) {
                        return -1;
                    }
                    try {
                        if (this.A00 != -1) {
                            i2 = (int) Math.min(this.A00, i2);
                        }
                        int i3 = ((InputStream) AbstractC01014a.A0f(this.A03)).read(bArr, i, i2);
                        if (i3 == -1) {
                            if (this.A00 == -1) {
                                return -1;
                            }
                            throw new na(A00(2, 54, 114), new EOFException(), 2000);
                        }
                        if (this.A00 != -1) {
                            this.A00 -= (long) i3;
                        }
                        A0F(i3);
                        return i3;
                    } catch (IOException e) {
                        throw new na(null, e, 2000);
                    }
                }
            };
            A09(this.A04);
        }
        return this.A04;
    }

    private nl A05() throws Exception {
        if (this.A05 == null) {
            try {
                this.A05 = (nl) Class.forName(A07(157, 66, 67)).getConstructor(new Class[0]).newInstance(new Object[0]);
                A09(this.A05);
            } catch (ClassNotFoundException unused) {
                AnonymousClass44.A07(A07(85, 17, 17), A07(15, 70, 11));
            } catch (Exception e) {
                throw new RuntimeException(A07(102, 34, 68), e);
            }
            if (this.A05 == null) {
                this.A05 = this.A08;
            }
        }
        return this.A05;
    }

    private nl A06() {
        if (this.A06 == null) {
            this.A06 = new AnonymousClass15();
            A09(this.A06);
        }
        return this.A06;
    }

    private void A09(nl nlVar) {
        for (int i = 0; i < i; i++) {
            nlVar.A3v(this.A0A.get(i));
        }
    }

    private void A0A(nl nlVar, C5H c5h) {
        if (nlVar != null) {
            nlVar.A3v(c5h);
        }
    }

    public final void A3v(C5H c5h) {
        C3M.A01(c5h);
        this.A08.A3v(c5h);
        this.A0A.add(c5h);
        A0A(this.A03, c5h);
        A0A(this.A00, c5h);
        A0A(this.A01, c5h);
        A0A(this.A05, c5h);
        A0A(this.A06, c5h);
        A0A(this.A02, c5h);
        A0A(this.A04, c5h);
    }

    public final Map<String, List<String>> A8l() {
        return this.A07 == null ? Collections.emptyMap() : this.A07.A8l();
    }

    public final Uri A9H() {
        if (this.A07 == null) {
            return null;
        }
        return this.A07.A9H();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:43:0x012e */
    public final long AFy(AnonymousClass56 anonymousClass56) throws IOException {
        C3M.A08(this.A07 == null);
        String scheme = anonymousClass56.A06.getScheme();
        if (AbstractC01014a.A1A(anonymousClass56.A06)) {
            String path = anonymousClass56.A06.getPath();
            if (path != null) {
                String[] strArr = A0C;
                String uriPath = strArr[4];
                if (uriPath.charAt(27) != strArr[0].charAt(27)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0C;
                strArr2[4] = "woaZ3GsQ3DbiayOrUPjNVqqq8n8IT0aY";
                strArr2[0] = "klzvMTRWbU3yZvxB9bRoGsioUmbI9kjx";
                String scheme2 = A07(0, 15, 49);
                if (path.startsWith(scheme2)) {
                    nl nlVarA00 = A00();
                    String[] strArr3 = A0C;
                    String uriPath2 = strArr3[4];
                    if (uriPath2.charAt(27) != strArr3[0].charAt(27)) {
                        String[] strArr4 = A0C;
                        strArr4[1] = "PIVfyqk1Etrv0Wbxq4vDpVOoMCV7O";
                        strArr4[7] = "Bsp2dR1";
                        this.A07 = nlVarA00;
                    } else {
                        String[] strArr5 = A0C;
                        strArr5[1] = "maZBVk5L4nnlZEqCNC7SxmxFjkMbb";
                        strArr5[7] = "XTvzFpJ";
                        this.A07 = nlVarA00;
                    }
                } else {
                    this.A07 = A03();
                }
            } else {
                this.A07 = A03();
            }
        } else {
            String scheme3 = A07(152, 5, 87);
            if (scheme3.equals(scheme)) {
                this.A07 = A00();
            } else {
                String scheme4 = A07(223, 7, 105);
                if (scheme4.equals(scheme)) {
                    this.A07 = A01();
                } else {
                    String scheme5 = A07(245, 4, 63);
                    if (scheme5.equals(scheme)) {
                        this.A07 = A05();
                    } else {
                        String scheme6 = A07(249, 3, 53);
                        if (scheme6.equals(scheme)) {
                            this.A07 = A06();
                        } else {
                            String scheme7 = A07(230, 4, 93);
                            if (scheme7.equals(scheme)) {
                                this.A07 = A02();
                            } else {
                                String scheme8 = A07(234, 11, 71);
                                if (scheme8.equals(scheme)) {
                                    this.A07 = A04();
                                } else {
                                    String scheme9 = A07(136, 16, 33);
                                    if (scheme9.equals(scheme)) {
                                        this.A07 = A04();
                                    } else {
                                        this.A07 = this.A08;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return this.A07.AFy(anonymousClass56);
    }

    public final void close() throws IOException {
        if (this.A07 != null) {
            try {
                this.A07.close();
            } finally {
                this.A07 = null;
            }
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass20
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        return ((nl) C3M.A01(this.A07)).read(bArr, i, i2);
    }
}
