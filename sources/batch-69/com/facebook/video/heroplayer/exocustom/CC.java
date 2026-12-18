package com.facebook.video.heroplayer.exocustom;

import android.os.AsyncTask;
import com.facebook.ads.redexgen.X.Vl;
import com.facebook.ads.redexgen.X.ec;
import com.facebook.ads.redexgen.X.ee;
import com.facebook.ads.redexgen.X.em;
import com.facebook.ads.redexgen.X.ep;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class CC extends AsyncTask<ep, Void, ec> implements em {
    public static byte[] A04;
    public static String[] A05 = {"QrFR9YxtZmjHUVEKV6oKE4DdGtsrpc8H", "TwcoDq13NGDzrd27uf1NctQWIs88CxA5", "DEQUIzHs8EHMaJWbR5cSGVZv3Gss2W35", "Ai8rFQMQjE1asV4GIWZxLQq3VKhMcnMa", "Q3dsJQvnRhhndIZBGw2JIf13CD9aK", "FSoxIZL2zci1XZCD3aOfhtBMx8TI21HW", "XwCxwzkF49MOW0uOTgxgRHHne1dL58CR", "45IZuxFnerodSJSRUIhMDhHmCeiAV"};
    public ee A00;
    public C8 A01;
    public Exception A02;
    public Executor A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=14; index=14
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private final ec A00(ep... epVarArr) {
        if (Vl.A02(this)) {
            return null;
        }
        String[] strArr = A05;
        if (strArr[5].charAt(28) != strArr[2].charAt(28)) {
            throw new RuntimeException();
        }
        A05[6] = "rZqzIjYv4aJ5FL2pEqspRVXwv6AN0NL2";
        try {
            try {
                if (epVarArr == null || epVarArr.length <= 0) {
                    throw new IllegalArgumentException(A01(0, 64, 49));
                }
                ec ecVarA0J = this.A01.A0J(epVarArr[0]);
                if (this.A01.A0K().A04() && ecVarA0J != null) {
                    String.format(Locale.US, A01(108, 21, 5), Integer.valueOf(ecVarA0J.A94()), ecVarA0J.getUrl(), ecVarA0J.A6v());
                }
                if (ecVarA0J != null) {
                    return ecVarA0J;
                }
                throw new IllegalStateException(A01(87, 21, 59));
            } catch (Exception e) {
                this.A02 = e;
                if (this.A01.A0K().A04()) {
                    String.format(Locale.US, A01(64, 23, 95), e.getMessage());
                }
                cancel(true);
                return null;
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
            return null;
        }
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = bArrCopyOfRange[i4] - i3;
            if (A05[0].charAt(24) != 'G') {
                throw new RuntimeException();
            }
            A05[0] = "mnFvayeDWU8YlLMMxELrFm0bGTjKFJH1";
            bArrCopyOfRange[i4] = (byte) (i5 - 20);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{-119, -76, -115, -71, -71, -75, -105, -86, -74, -70, -86, -72, -71, -103, -90, -72, -80, 101, -71, -90, -80, -86, -72, 101, -86, -67, -90, -88, -71, -79, -66, 101, -76, -77, -86, 101, -90, -73, -84, -70, -78, -86, -77, -71, 101, -76, -85, 101, -71, -66, -75, -86, 101, -115, -71, -71, -75, -105, -86, -74, -70, -86, -72, -71, -69, -57, -57, -61, -109, -27, -40, -28, -24, -40, -26, -25, -109, -39, -44, -36, -33, -40, -41, -83, -109, -104, -26, -105, -61, -61, -65, 111, -63, -76, -62, -65, -66, -67, -62, -76, 111, -72, -62, 111, -67, -60, -69, -69, 107, 126, -116, -119, -120, -121, -116, 126, 83, 57, 62, 125, 57, 65, 62, -116, 66, 83, 35, 62, -116};
    }

    static {
        A02();
    }

    public CC(C8 c8, ee eeVar, Executor executor) {
        this.A01 = c8;
        this.A00 = eeVar;
        this.A03 = executor;
    }

    private final void A03(ec result) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            this.A00.ACo(result);
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }

    public final void A04(ep epVar) {
        super.executeOnExecutor(this.A03, epVar);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ ec doInBackground(ep[] epVarArr) {
        if (Vl.A02(this)) {
            return null;
        }
        try {
            return A00(epVarArr);
        } catch (Throwable th) {
            Vl.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.A00.ADC(this.A02);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(ec ecVar) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            A03(ecVar);
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
