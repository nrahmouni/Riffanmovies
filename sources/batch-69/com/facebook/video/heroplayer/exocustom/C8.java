package com.facebook.video.heroplayer.exocustom;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.ads.redexgen.X.Su;
import com.facebook.ads.redexgen.X.Sv;
import com.facebook.ads.redexgen.X.Sw;
import com.facebook.ads.redexgen.X.WS;
import com.facebook.ads.redexgen.X.eb;
import com.facebook.ads.redexgen.X.ec;
import com.facebook.ads.redexgen.X.ed;
import com.facebook.ads.redexgen.X.ee;
import com.facebook.ads.redexgen.X.ei;
import com.facebook.ads.redexgen.X.el;
import com.facebook.ads.redexgen.X.en;
import com.facebook.ads.redexgen.X.eo;
import com.facebook.ads.redexgen.X.ep;
import com.facebook.ads.redexgen.X.eq;
import com.facebook.ads.redexgen.X.er;
import com.facebook.ads.redexgen.X.es;
import com.facebook.ads.redexgen.X.et;
import com.facebook.ads.redexgen.X.eu;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C8 implements ed {
    public static byte[] A07;
    public static String[] A08 = {"QhNFYJC9gEUd0JRpeTZcIYaCPwaofmcY", "H7lFuH2c6lRKE1KzrEc8woYXA3m4qwgD", "VasthUCsKtAfJQ49O69n9k2VDB8sk6Ry", "CLNAbcda3kskZ9l1P61KK9o7E81JDy0P", "FTSbac7VR6oRDuoXxASKkUBG2ay4Jl1O", "oDWQMCtwqliv6oQHoqRk4BTd2HTxQUcC", "maa7C87UpzAlS2qduOc8uqrscl2NkhxH", ""};
    public static final String A09;
    public Su A00;
    public Executor A01;
    public boolean A02;
    public ei A03;
    public final en A04 = new CH();
    public final es A05;
    public final et A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=11; index=15
    	at zp5sd9.w888ba.kjvsq2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:188)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private final ec A01(ep epVar) throws eq {
        eq eqVar;
        String strA07 = A07(220, 7, 86);
        HttpURLConnection httpURLConnection = null;
        C9 c9A05 = null;
        boolean z = false;
        try {
            try {
                this.A02 = false;
                HttpURLConnection httpURLConnectionA08 = A08(epVar.A05(), WS.A04() ? A09() : null);
                A0H(httpURLConnectionA08, epVar);
                A0G(httpURLConnectionA08, epVar);
                if (this.A06.AAQ()) {
                    this.A06.ABN(httpURLConnectionA08, epVar.A06());
                }
                httpURLConnectionA08.connect();
                this.A02 = true;
                Set setA01 = this.A03.A01();
                Set setA02 = this.A03.A02();
                boolean z2 = (setA01 == null || setA01.isEmpty()) ? false : true;
                if (setA02 != null && !setA02.isEmpty()) {
                    z = true;
                }
                if ((httpURLConnectionA08 instanceof HttpsURLConnection) && (z2 || z)) {
                    try {
                        eu.A03((HttpsURLConnection) httpURLConnectionA08, setA01, setA02);
                    } catch (CertificateException e) {
                        this.A00.ABR(strA07, Sv.A1z, new Sw(e));
                    } catch (Exception e2) {
                        this.A00.ABR(strA07, Sv.A1y, new Sw(e2));
                    }
                }
                if (httpURLConnectionA08.getDoOutput() && epVar.A06() != null) {
                    A00(httpURLConnectionA08, epVar.A06());
                }
                C9 c9A06 = httpURLConnectionA08.getDoInput() ? A06(httpURLConnectionA08) : new C9(httpURLConnectionA08, null);
                if (this.A06.AAQ()) {
                    this.A06.ABO(c9A06);
                }
                if (httpURLConnectionA08 != null) {
                    httpURLConnectionA08.disconnect();
                }
                return c9A06;
            } catch (Throwable th) {
                if (this.A06.AAQ()) {
                    this.A06.ABO(c9A05);
                }
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Exception e3) {
            try {
                try {
                    c9A05 = A05(null);
                    if (A08[7].length() == 19) {
                        throw new RuntimeException();
                    }
                    A08[5] = "6Q02gTcavt1J3D6llCgnQfsLExV7BLlB";
                    if (c9A05 == null || c9A05.A94() <= 0) {
                        eqVar = new eq(e3, c9A05);
                        throw eqVar;
                    }
                    if (this.A06.AAQ()) {
                        this.A06.ABO(c9A05);
                    }
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    return c9A05;
                } catch (Throwable unused) {
                    if (c9A05 == null || c9A05.A94() <= 0) {
                        throw new eq(e3, c9A05);
                    }
                    if (this.A06.AAQ()) {
                        this.A06.ABO(c9A05);
                    }
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    return c9A05;
                }
            } catch (Exception unused2) {
                Log.e(getClass().getSimpleName(), A07(117, 13, 98), e3);
                if (0 != 0 && c9A05.A94() > 0) {
                    if (this.A06.AAQ()) {
                        this.A06.ABO(null);
                    }
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                }
                eqVar = new eq(e3, null);
            }
        }
    }

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{59, 57, 102, 107, 14, 102, 100, 77, 64, 9, 77, 79, 30, 93, 75, 76, 82, 30, 42, 99, 121, 42, 100, 101, 126, 42, 107, 42, 124, 107, 102, 99, 110, 42, 95, 88, 70, 80, 31, 22, 80, 75, 120, 116, 23, 0, 116, 105, 116, 55, 59, 73, 79, 59, 38, 59, 38, 42, 126, 120, 115, 99, 100, 109, 42, 94, 4, 34, 43, 38, 55, 52, 34, 35, 71, 51, 46, 42, 34, 71, 90, 71, 71, 101, 116, 116, 105, 110, 103, 32, 116, 104, 101, 32, 104, 116, 116, 112, 32, 114, 101, 115, 112, 111, 110, 115, 101, 32, 116, 105, 109, 101, 100, 32, 111, 117, 116, 61, 22, 7, 4, 28, 1, 24, 83, 22, 1, 1, 28, 1, 23, 22, 4, 111, 122, 22, 7, 7, 27, 30, 20, 22, 3, 30, 24, 25, 88, 15, 90, 0, 0, 0, 90, 17, 24, 5, 26, 90, 2, 5, 27, 18, 25, 20, 24, 19, 18, 19, 76, 20, 31, 22, 5, 4, 18, 3, 74, 34, 35, 49, 90, 79, 89, 79, 72, 86, 26, 23, 81, 26, 23, 83, 120, 100, 100, 96, 62, 96, 98, 127, 104, 105, 88, 127, 99, 100, 27, 7, 7, 3, 93, 3, 1, 28, 11, 10, 35, 28, 1, 7, 41, 34, 51, 48, 40, 53, 44};
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00cb */
    /* JADX WARN: Code duplicated, block: B:43:0x011a */
    /* JADX WARN: Code duplicated, block: B:45:0x0123 */
    /* JADX WARN: Code duplicated, block: B:47:0x0129 */
    /* JADX WARN: Code duplicated, block: B:50:0x012f */
    /* JADX WARN: Code duplicated, block: B:52:0x0133 */
    /* JADX WARN: Code duplicated, block: B:55:0x013f */
    /* JADX WARN: Code duplicated, block: B:56:0x0144 */
    /* JADX WARN: Code duplicated, block: B:57:0x0149 */
    /* JADX WARN: Code duplicated, block: B:58:0x0150 */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=31; index=44
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public final ec A0J(ep epVar) throws eq {
        ec ecVarA00;
        long length;
        long length2;
        int iA94;
        int i = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iA01 = epVar.A02().A01();
        long jA03 = epVar.A02().A03();
        long jCurrentTimeMillis2 = System.currentTimeMillis() + ((long) epVar.A02().A04());
        while (true) {
            if (i >= iA01 || jCurrentTimeMillis2 <= System.currentTimeMillis()) {
                break;
            }
            try {
                if (this.A06.AAQ()) {
                    String str = (i + 1) + A07(37, 4, 97) + iA01 + A07(56, 9, 27) + epVar.A05();
                }
                jCurrentTimeMillis = System.currentTimeMillis();
                ec ecVarA01 = A01(epVar);
                if (ecVarA01 != null) {
                    this.A00.ABI(jCurrentTimeMillis, System.currentTimeMillis() - jCurrentTimeMillis, ecVarA01.A6u().length, epVar.A04 == null ? 0L : epVar.A04.length, ecVarA01.A94(), null);
                    return ecVarA01;
                }
                continue;
            } catch (eq e) {
                if (!A0I(e, jCurrentTimeMillis, epVar)) {
                    if (this.A05.ADE(e)) {
                    }
                    ecVarA00 = e.A00();
                    Su su = this.A00;
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (A08[1].charAt(0) != 'l') {
                        A08[4] = "ETXEAYq6mx6OG4ZVoxEdED8XICrn9DEf";
                        if (ecVarA00 != null) {
                            length = 0;
                        } else if (ecVarA00.A6u() == null) {
                            length = 0;
                        } else {
                            length = ecVarA00.A6u().length;
                        }
                    } else {
                        A08[1] = "GUaOJDLzyYCGW5Cxc7undAaXJNT5GVew";
                        if (ecVarA00 != null) {
                            length = 0;
                        } else if (ecVarA00.A6u() == null) {
                            length = 0;
                        } else {
                            length = ecVarA00.A6u().length;
                        }
                    }
                    if (epVar.A04 == null) {
                        length2 = 0;
                    } else {
                        length2 = epVar.A04.length;
                    }
                    if (ecVarA00 == null) {
                        iA94 = 0;
                    } else {
                        iA94 = ecVarA00.A94();
                    }
                    su.ABI(jCurrentTimeMillis, jCurrentTimeMillis3, length, length2, iA94, e);
                    throw e;
                }
                int i2 = iA01 - 1;
                if (A08[1].charAt(0) == 'l') {
                    throw new RuntimeException();
                }
                A08[1] = "iDEOxz3pTPjJqVLmMx3mPs9K2XOoyKBI";
                if (i < i2) {
                    continue;
                } else {
                    if (this.A05.ADE(e) || i >= iA01 - 1) {
                        ecVarA00 = e.A00();
                        Su su2 = this.A00;
                        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (A08[1].charAt(0) != 'l') {
                            A08[4] = "ETXEAYq6mx6OG4ZVoxEdED8XICrn9DEf";
                            if (ecVarA00 != null) {
                                length = 0;
                            } else if (ecVarA00.A6u() == null) {
                                length = 0;
                            } else {
                                length = ecVarA00.A6u().length;
                            }
                        } else {
                            A08[1] = "GUaOJDLzyYCGW5Cxc7undAaXJNT5GVew";
                            if (ecVarA00 != null) {
                                length = 0;
                            } else if (ecVarA00.A6u() == null) {
                                length = 0;
                            } else {
                                length = ecVarA00.A6u().length;
                            }
                        }
                        if (epVar.A04 == null) {
                            length2 = 0;
                        } else {
                            length2 = epVar.A04.length;
                        }
                        if (ecVarA00 == null) {
                            iA94 = 0;
                        } else {
                            iA94 = ecVarA00.A94();
                        }
                        su2.ABI(jCurrentTimeMillis, jCurrentTimeMillis4, length, length2, iA94, e);
                        throw e;
                    }
                    if (jA03 > 0) {
                        try {
                            Thread.sleep(jA03);
                        } catch (InterruptedException e2) {
                            this.A00.ABI(jCurrentTimeMillis, System.currentTimeMillis() - jCurrentTimeMillis, 0L, epVar.A04 != null ? epVar.A04.length : 0L, 0, e2);
                            throw e;
                        }
                    } else {
                        continue;
                    }
                }
            }
            i++;
        }
        this.A00.ABI(jCurrentTimeMillis, System.currentTimeMillis() - jCurrentTimeMillis, 0L, epVar.A04 == null ? 0L : epVar.A04.length, 0, new TimeoutException(A07(82, 35, 17)));
        return null;
    }

    static {
        A0A();
        A09 = ed.class.getSimpleName();
    }

    public C8(ei eiVar, Su su, Executor executor) {
        A0B();
        this.A03 = eiVar;
        this.A06 = new C7(eiVar.A04());
        final et etVar = this.A06;
        this.A05 = new CF(etVar) { // from class: com.facebook.ads.redexgen.X.21
        };
        this.A01 = executor;
        this.A00 = su;
    }

    private final int A00(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        OutputStream outputStreamAG3 = null;
        try {
            outputStreamAG3 = this.A05.AG3(httpURLConnection);
            if (outputStreamAG3 != null) {
                this.A05.AKN(outputStreamAG3, bArr);
            }
            return httpURLConnection.getResponseCode();
        } finally {
            if (outputStreamAG3 != null) {
                try {
                    outputStreamAG3.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    private final ec A02(ep epVar) {
        if (this.A03.A04()) {
            A0C(epVar);
        }
        ec ecVarA01 = null;
        try {
            ecVarA01 = A01(epVar);
            return ecVarA01;
        } catch (eq hre) {
            this.A05.ADE(hre);
            return ecVarA01;
        } catch (Exception e) {
            this.A05.ADE(new eq(e, ecVarA01));
            return ecVarA01;
        }
    }

    private final ec A03(String str, er erVar, el elVar) {
        return A02(new CB(str, erVar, elVar));
    }

    private final ec A04(String str, String str2, byte[] bArr, el elVar) {
        return A02(new CA(str, null, str2, bArr, elVar));
    }

    private final C9 A05(HttpURLConnection httpURLConnection) throws Exception {
        InputStream errorStream = null;
        byte[] responseBody = null;
        try {
            errorStream = httpURLConnection.getErrorStream();
            if (errorStream != null) {
                responseBody = this.A05.AGj(errorStream);
            }
            return new C9(httpURLConnection, responseBody);
        } finally {
            if (errorStream != null) {
                try {
                    errorStream.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    private final C9 A06(HttpURLConnection httpURLConnection) throws Exception {
        InputStream inputStreamAG2 = null;
        byte[] responseBody = null;
        try {
            inputStreamAG2 = this.A05.AG2(httpURLConnection);
            if (inputStreamAG2 != null) {
                responseBody = this.A05.AGj(inputStreamAG2);
            }
            C9 c9 = new C9(httpURLConnection, responseBody);
            if (inputStreamAG2 != null) {
                try {
                    inputStreamAG2.close();
                } catch (Exception unused) {
                }
            }
            return c9;
        } catch (Throwable th) {
            String[] strArr = A08;
            if (strArr[3].charAt(2) != strArr[0].charAt(2)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "UXNjV4lzV2ywD4tdDbD0LjxSkhTqZWDx";
            strArr2[0] = "ckNMQEffDKJwLTwRJSWHE7UL6GsW6bMO";
            if (inputStreamAG2 != null) {
                try {
                    inputStreamAG2.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    private final HttpURLConnection A08(String str, Proxy proxy) throws IOException {
        try {
            new URL(str);
            TrafficStats.setThreadStatsTag(61453);
            return this.A05.AG1(str, proxy);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(str + A07(18, 19, 27), e);
        }
    }

    public static Proxy A09() {
        Proxy proxy = Proxy.NO_PROXY;
        String property = System.getProperty(A07(192, 14, 1));
        String proxyAddress = System.getProperty(A07(206, 14, 98));
        int port = -1;
        if (proxyAddress != null) {
            try {
                port = Integer.parseInt(proxyAddress);
            } catch (NumberFormatException unused) {
                return proxy;
            }
        }
        if (!TextUtils.isEmpty(property) && port > 0 && port <= 65535) {
            return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(property, port));
        }
        return proxy;
    }

    public static synchronized void A0B() {
        if (CookieHandler.getDefault() == null) {
            CookieHandler.setDefault(new CookieManager());
        }
    }

    private void A0C(ep epVar) {
        StringBuilder sb = new StringBuilder(A07(182, 10, 43));
        boolean zEquals = epVar.A03().equals(eo.A06);
        String strA07 = A07(41, 1, 120);
        if (zEquals) {
            byte[] bArrA06 = epVar.A06();
            if (A08[1].charAt(0) == 'l') {
                throw new RuntimeException();
            }
            A08[4] = "MgpsgMtpOSh21D9UNcI3ZUtvoefc4JIC";
            if (bArrA06 != null) {
                sb.append(A07(7, 5, 124));
                sb.append(new String(epVar.A06(), Charset.forName(A07(130, 5, 83))));
                sb.append(strA07);
            }
        }
        for (Map.Entry entry : epVar.A02().A06().entrySet()) {
            sb.append(A07(2, 5, 87));
            sb.append((String) entry.getKey());
            sb.append(A07(66, 1, 47));
            sb.append((String) entry.getValue());
            sb.append(strA07);
        }
        sb.append(A07(0, 2, 10));
        sb.append(epVar.A05());
        sb.append(strA07);
        String string = sb.toString();
        A0E(string, 1, (string.length() / 4000) + 1);
    }

    private void A0D(ep epVar, ee eeVar) {
        this.A04.A6q(this, eeVar, this.A01).A04(epVar);
        if (this.A03.A04()) {
            A0C(epVar);
        }
    }

    private void A0E(String str, int i, int i2) {
        String str2 = A09 + A07(12, 6, 47) + i + A07(65, 1, 96) + i2;
        if (str.length() > 4000) {
            str.substring(0, 4000);
            A0E(str.substring(4000), i + 1, i2);
        }
    }

    private void A0F(String str, String str2, byte[] bArr, ee eeVar, el elVar) {
        CA req = new CA(str, null, str2, bArr, elVar);
        A0D(req, eeVar);
    }

    private void A0G(HttpURLConnection httpURLConnection, ep epVar) {
        Map mapA06 = epVar.A02().A06();
        eb ebVarA05 = epVar.A02().A05();
        for (String str : mapA06.keySet()) {
            httpURLConnection.setRequestProperty(str, (String) mapA06.get(str));
        }
        if (ebVarA05 != null) {
            Map mapA6Y = ebVarA05.A6Y(this.A03.A03());
            for (String str2 : mapA6Y.keySet()) {
                httpURLConnection.setRequestProperty(str2, (String) mapA6Y.get(str2));
            }
        }
    }

    private final void A0H(HttpURLConnection httpURLConnection, ep epVar) throws IOException {
        el elVarA02 = epVar.A02();
        httpURLConnection.setConnectTimeout(elVarA02.A00());
        httpURLConnection.setReadTimeout(elVarA02.A02());
        this.A05.AGM(httpURLConnection, epVar.A03(), epVar.A04());
    }

    private final boolean A0I(Throwable th, long j, ep epVar) {
        el elVarA02 = epVar.A02();
        long jCurrentTimeMillis = (System.currentTimeMillis() - j) + 10;
        if (this.A06.AAQ()) {
            String str = A07(67, 15, 118) + jCurrentTimeMillis + A07(42, 7, 69) + elVarA02.A00() + A07(49, 7, 10) + elVarA02.A02();
        }
        if (this.A02) {
            long jA02 = elVarA02.A02();
            if (A08[4].charAt(1) == 'Y') {
                throw new RuntimeException();
            }
            A08[7] = "tgQXMymp9cIZW";
            return jCurrentTimeMillis >= jA02;
        }
        long elapsedTime = elVarA02.A00();
        return jCurrentTimeMillis >= elapsedTime;
    }

    public final ei A0K() {
        return this.A03;
    }

    @Deprecated
    public final ec AGC(String str, Map<String, String> parameters) {
        return A03(str, new er(parameters), this.A03.A00());
    }

    @Deprecated
    public final ec AGD(String str, byte[] bArr) {
        return A04(str, A07(135, 47, 102), bArr, this.A03.A00());
    }

    public final void AGE(String str, byte[] bArr, ee eeVar) {
        A0F(str, A07(135, 47, 102), bArr, eeVar, this.A03.A00());
    }
}
