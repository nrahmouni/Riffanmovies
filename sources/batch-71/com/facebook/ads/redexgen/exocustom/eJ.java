package com.facebook.ads.redexgen.exocustom;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.facebook.ads.androidx.media3.exoplayer.offline.Download;
import com.facebook.ads.androidx.media3.exoplayer.offline.DownloadRequest;
import com.facebook.ads.redexgen.X.4m;
import com.facebook.ads.redexgen.X.4w;
import com.facebook.ads.redexgen.X.5H;
import com.facebook.ads.redexgen.X.7R;
import com.facebook.ads.redexgen.X.9j;
import com.facebook.ads.redexgen.X.B8;
import com.facebook.ads.redexgen.X.BS;
import com.facebook.ads.redexgen.X.BT;
import com.facebook.ads.redexgen.X.BW;
import com.facebook.ads.redexgen.X.CN;
import com.facebook.ads.redexgen.X.Ln;
import com.facebook.ads.redexgen.X.Sv;
import com.facebook.ads.redexgen.X.Sw;
import com.facebook.ads.redexgen.X.U7;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class eJ {
    public static 4m A06;
    public static BT A07;
    public static Ln A08;
    public static eJ A09;
    public static File A0A;
    public static byte[] A0B;
    public static String[] A0C = {"4y", "AwMrvrZaA3qCUMe4DaWf", "nMell2jjCxhf1iVkS1T4", "JoDZxKxhXC6KTCYPanywHJvOgx3oSz2Q", "c4TvbpAtmy9oRzm3BRhbekxSipSfphPN", "JNxty2uNXQJQugnl9tUmEGg4l4lnFcO6", "Bo5IZ2fGdsUyi7NqIQl4cfXztCU0TldF", "nOSbM9ZPEjvtyh7HAXbSWFPDuf7zpKmZ"};
    public boolean A00;
    public final C0139cu A04;
    public final Handler A01 = new Handler(Looper.getMainLooper());
    public final SparseArray<eH> A02 = new SparseArray<>();
    public final Runnable A05 = new eG(this);
    public final BS A03 = new CN(this);

    public static String A08(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 5);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0B = new byte[]{11, 6, 11, 73, 82, 95, 78, 88, 116, 79, 68, 92, 69, 71, 68, 74, 79, 78, 79, 17, 55, 58, 55, 103, 114, 101, 116, 114, 121, 99, 118, 112, 114, 55, 115, 120, 96, 121, 123, 120, 118, 115, 114, 115, 45, 123, 118, 123, 40, 47, 58, 47, 62, 97, 35, 65, 122, 119, 102, 112, 57, 35, 33, 99, 120, 117, 100, 114, 33, 4, 4, 4, 4, 9, 91, 76, 88, 92, 76, 90, 93, 96, 77, 19, 25, 50, 42, 51, 49, 50, 60, 57, 56, 57, 115, 125, 14, 41, 60, 41, 56, 103, 125, 62, 9, 9, 20, 9, 85, 91, 40, 15, 26, 15, 30, 65, 91, 110, 91, 73, 81, 126, 123, 113, 104, 50, 123, 112, 104, 113, 115, 112, 126, 123, 108, 37, 32, 55, 84, 86, 84, 95, 82};
    }

    static {
        A0D();
    }

    public eJ(C0139cu c0139cu, BT bt) {
        this.A04 = c0139cu;
        if (bt != null) {
            A07 = bt;
            bt.A0F(this.A03);
        }
        A03().A0E();
    }

    public static synchronized 4m A01(Context context) {
        if (A06 == null) {
            A06 = new C0395no(context);
        }
        return A06;
    }

    private 9j A02() {
        return new 9j().A01(A08(135, 3, 65)).A00(null);
    }

    private synchronized BT A03() {
        A0E();
        return A07;
    }

    public static synchronized Ln A04(Context context) {
        if (A08 == null) {
            A08 = new C0279ir(new File(A07(context), A08(121, 14, 26)), new 7R(U7.A0T(context)));
        }
        return A08;
    }

    public static C0285ix A05(C0391nk c0391nk, Ln ln) {
        return new C0285ix().A06(ln).A05(c0391nk).A04(new C0385ne()).A03(2);
    }

    public static synchronized eJ A06(C0139cu c0139cu) {
        if (A09 == null) {
            A09 = new eJ(c0139cu, null);
        }
        return A09;
    }

    public static synchronized File A07(Context context) {
        if (A0A == null) {
            A0A = context.getCacheDir();
            if (A0A == null) {
                A0A = context.getFilesDir();
            }
        }
        return A0A;
    }

    public static String A09(C0139cu c0139cu, Uri uri) {
        try {
            if (!U7.A1r(c0139cu)) {
                return null;
            }
            return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), null, uri.getFragment()).toString();
        } catch (URISyntaxException e) {
            c0139cu.A08().AAy(A08(138, 5, 50), Sv.A0u, new Sw(e));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x00cf */
    public void A0A() {
        List<Download> downloadItems = A03().A0D();
        Iterator<Download> it = downloadItems.iterator();
        while (it.hasNext()) {
            B8 b8 = (B8) it.next();
            int requestId = b8.A07.A02.hashCode();
            eH eHVar = this.A02.get(requestId);
            boolean z = b8.A02 == 2 && b8.A01() > 0;
            String str = A08(69, 15, 44) + requestId + A08(20, 25, 18) + b8.A00() + A08(0, 20, 46) + b8.A01() + A08(45, 9, 94) + b8.A02;
            if (eHVar != null) {
                int state = b8.A02;
                if (state != 3 && !z && b8.A00() < 100.0f) {
                    long jA01 = b8.A01();
                    String[] strArr = A0C;
                    if (strArr[7].charAt(29) == strArr[4].charAt(29)) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0C;
                    strArr2[3] = "Dot6Q3Penl8IgXRyTYIqC6CBr4bXo7x7";
                    strArr2[6] = "9ocSvY8ybipVJ0ZgVUYrz9Eev0RZQ1px";
                    if (jA01 > eHVar.A00) {
                        String str2 = A08(84, 19, 88) + state + A08(54, 8, 6) + b8.A01();
                        eHVar.A01.AD5(eHVar.A02);
                        this.A02.remove(requestId);
                    } else if (state == 4 || state == 1) {
                        String str3 = A08(103, 14, 126) + state;
                        eHVar.A01.ADD(new Throwable(String.valueOf(b8.A01)));
                        this.A02.remove(requestId);
                    }
                } else {
                    String str4 = A08(84, 19, 88) + state + A08(54, 8, 6) + b8.A01();
                    eHVar.A01.AD5(eHVar.A02);
                    this.A02.remove(requestId);
                }
            }
            String str5 = A08(117, 4, 63) + requestId + A08(62, 7, 4) + b8.A01();
        }
    }

    private void A0B() {
        if (!this.A00) {
            this.A00 = true;
            this.A01.post(this.A05);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C() {
        this.A01.removeCallbacks(this.A05);
        this.A00 = false;
    }

    private synchronized void A0E() {
        if (A07 == null) {
            A07 = new BT(this.A04, A01(this.A04), A04(this.A04), A0H(this.A04), Executors.newFixedThreadPool(6));
            A07.A0F(this.A03);
        }
    }

    public final 4w A0H(Context context) {
        return A05(new C0391nk(context, (5H) null, A02()), A04(context));
    }

    public final void A0I(Uri uri, eI eIVar, long j) {
        String cacheKey = A09(this.A04, uri);
        if (cacheKey == null) {
            cacheKey = uri.toString();
        }
        boolean zA0J = A0J(cacheKey);
        DownloadRequest downloadRequestA05 = new BW(uri.toString(), uri).A00(cacheKey).A05();
        A03().A0G(downloadRequestA05);
        this.A02.put(downloadRequestA05.A02.hashCode(), new eH(eIVar, j, zA0J, null));
        A0B();
    }

    public final boolean A0J(String str) {
        return A04(this.A04).A74(str, 0L, 1L) > 0;
    }
}
