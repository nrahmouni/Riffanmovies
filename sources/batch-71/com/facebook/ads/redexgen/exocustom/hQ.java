package com.facebook.ads.redexgen.exocustom;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.dynamicloading.FlashPreferences;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.facebook.ads.redexgen.X.MP;
import com.facebook.ads.redexgen.X.MQ;
import com.facebook.ads.redexgen.X.MU;
import com.facebook.ads.redexgen.X.MW;
import com.facebook.ads.redexgen.X.Mo;
import com.facebook.ads.redexgen.X.NT;
import com.facebook.ads.redexgen.X.NU;
import com.facebook.ads.redexgen.X.PW;
import com.facebook.ads.redexgen.X.SP;
import com.facebook.ads.redexgen.X.Sv;
import com.facebook.ads.redexgen.X.Sw;
import com.facebook.ads.redexgen.X.TC;
import com.facebook.ads.redexgen.X.TE;
import com.facebook.ads.redexgen.X.TF;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.V2;
import com.facebook.ads.redexgen.X.VB;
import com.facebook.ads.redexgen.X.VR;
import com.facebook.ads.redexgen.X.VT;
import com.facebook.ads.redexgen.X.VU;
import com.facebook.ads.redexgen.X.W2;
import com.facebook.ads.redexgen.X.XG;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class hQ implements VT {
    public static byte[] A0D;
    public static String[] A0E = {"mx9sJqsz4sgJcdPgoYbgRIW9VnwzqRx6", "rFbyGWP2Ub8PQhtH", "vlmOFoI5eqS6Nw0ENJhYNh6o4BRmenqE", "", "JTMxf3amnDxIP84vbXSIdB2jgXN5bQ", "LkG9NIMCA2H26FKF", "xLNm9V1ZNmyFYJ5qhdZubuzSePd6Iimu", "7SoM7bEoo8CKfR8pxc6QG8O9JCd0xBEh"};
    public static final Handler A0F;
    public static final MU A0G = null;
    public static final VU A0H = null;
    public static final String A0I;
    public MP A00;
    public MP A01;
    public TE A04;
    public VR A05;
    public VU A06;
    public MQ A07;
    public final NT A08;
    public final US A09;
    public final MU A0A;
    public final dL A0B;
    public volatile boolean A0C;
    public long A03 = -1L;
    public String A02 = null;

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 95);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0D = new byte[]{-58, -23, -26, -11, -7, -22, -9, -91, -23, -12, -22, -8, -91, -13, -12, -7, -91, -22, -3, -18, -8, -7, -14, 21, 18, 33, 37, 22, 35, -47, 26, 36, -47, 31, 38, 29, 29, -47, -39, 20, 25, 18, 26, 31, -47, 31, 32, 37, -47, 29, 32, 18, 21, 22, 21, -38, -56, -21, -24, -9, -5, -20, -7, -89, -16, -6, -89, -11, -4, -13, -13, -89, -81, -22, -17, -24, -16, -11, -20, -21, -80, -91, -56, -59, -44, -40, -55, -42, -124, -51, -41, -124, -46, -39, -48, -48, -124, -116, -46, -45, -124, -57, -52, -59, -51, -46, -115, 6, 41, 38, 53, 57, 42, 55, -27, 46, 56, -27, 51, 58, 49, 49, -27, 52, 51, -27, 56, 57, 38, 55, 57, 6, 41, -21, 12, -67, 10, 12, 15, 2, -67, -2, 1, -67, 0, -2, 11, 1, 6, 1, -2, 17, 2, 16, -53, -50, -23, -26, -27, -34, -105, -40, -37, -40, -25, -21, -36, -23, -105, -21, -16, -25, -36, -91, 63, 66, -2, 63, 74, 80, 67, 63, 66, 87, -2, 81, 82, 63, 80, 82, 67, 66, 47, 50, 65, -51, -36, -43, 62, 67, 60, 68, 73, 58, 75, 60, 77, 60, 72, 78, -50, -33, -29, -32, -13, -32, -50, -31, -23, -28, -30, -13, -97, -24, -14, -97, -19, -12, -21, -21, 19, 28, 17, 32, 39, 30, 34, 19, 18, 13, 23, 18, 60, 69, 77, 64, 73, 70, 69, 68, 60, 69, 75, -9, 64, 74, -9, 60, 68, 71, 75, 80, 51, 57, 46, 64, 53, 44, 48, 60, 59, 51, 54, 52, 21, 33, 20, 32, 36, 20, 29, 18, 40, 14, 18, 16, 31, 31, 24, 29, 22, -3, 2, 10, -11, 0, -3, -8, -76, 4, 0, -11, -9, -7, 1, -7, 2, 8, -76, -3, 2, -76, 6, -7, 7, 4, 3, 2, 7, -7, 36, 39, 25, 28, 23, 44, 33, 37, 29, 23, 37, 43, 17, 4, 16, 20, 4, 18, 19, -2, 8, 3, 10, 5, -7, -10, 9, -6, -12, 9, -2, 2, -6, 8, 9, -10, 2, 5};
    }

    public abstract void A0P();

    public abstract void A0R(MP mp, TE te, TC tc, NU nu);

    static {
        A08();
        XR.A02();
        A0I = hQ.class.getSimpleName();
        A0F = new Handler(Looper.getMainLooper());
    }

    public hQ(dL dLVar, NT nt) {
        this.A0B = dLVar;
        this.A08 = nt;
        if (A0H != null) {
            this.A06 = A0H;
        } else {
            this.A06 = new VU(this.A0B);
        }
        this.A06.A0R(this);
        if (A0G != null) {
            this.A0A = A0G;
        } else {
            this.A0A = new MU();
        }
        DynamicLoaderFactory.makeLoader(this.A0B).getInitApi().onAdLoadInvoked(this.A0B);
        this.A09 = dLVar.A0A();
        this.A0B.A0F().A5W();
    }

    private void A09(TE te) {
        if (ProcessUtils.isRemoteRenderingProcess()) {
            return;
        }
        SharedPreferences sharedPreferences = FlashPreferences.getSharedPreferences(this.A0B);
        if (te.A0C() != null) {
            sharedPreferences.edit().putString(A07(262, 12, 110), te.A0C()).putLong(A07(342, 16, 54), System.currentTimeMillis()).apply();
            return;
        }
        sharedPreferences.edit().clear().apply();
    }

    private void A0A(TE te) {
        this.A0B.A0F().AIi(te.A0H());
    }

    private void A0B(PW pw) {
        TE placement = pw.A00();
        if (placement == null || placement.A05() == null) {
            String strA07 = A07(291, 29, 53);
            V1 error = new V1(AdErrorType.NO_AD_PLACEMENT, strA07);
            this.A0B.A0F().A5Y(error.A03().getErrorCode(), strA07);
            if (this.A07 != null) {
                this.A07.A0G(error);
                return;
            }
            return;
        }
        this.A04 = placement;
        this.A00 = null;
        TE te = this.A04;
        JSONObject jSONObjectA0E = te.A0E();
        String strA08 = A07(195, 3, 13);
        if (jSONObjectA0E == null) {
            TC tcA04 = te.A04();
            if (!A0F(te, tcA04)) {
                return;
            }
            if (this.A00 == null) {
                this.A0B.A08().AAy(strA08, Sv.A0a, new Sw(A07(81, 26, 5), tcA04.A02()));
                ADB(V1.A00(AdErrorType.INTERNAL_ERROR));
                return;
            }
            A0R(this.A00, te, tcA04, new NU(tcA04.A04(), te.A05(), this.A08.A0A, te.A05().A0C()));
        } else {
            ArrayList arrayList = new ArrayList();
            TC tcA05 = te.A04();
            do {
                if (arrayList.isEmpty()) {
                    if (A0F(te, tcA05)) {
                        arrayList.add(tcA05);
                    } else {
                        return;
                    }
                } else if (A0E(tcA05)) {
                    arrayList.add(tcA05);
                }
                tcA05 = te.A04();
            } while (tcA05 != null);
            MP mp = this.A00;
            String[] strArr = A0E;
            if (strArr[7].charAt(26) != strArr[6].charAt(26)) {
                throw new RuntimeException();
            }
            A0E[2] = "ioxWOihgwDfBac41kTr6w1CF9LpRHapv";
            if (mp == null) {
                this.A0B.A08().AAy(strA08, Sv.A0a, new Sw(A07(56, 25, 40), ((TC) arrayList.get(0)).A02()));
                ADB(V1.A00(AdErrorType.INTERNAL_ERROR));
                return;
            }
            boolean z = false;
            try {
                if (arrayList.size() > 1 && this.A00 != null && this.A00.AJa()) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(((TC) it.next()).A04());
                    }
                    jSONObject.put(A07(192, 3, 111), jSONArray);
                    jSONObject.put(A07(198, 12, 124), te.A0E());
                    A0R(this.A00, te, tcA05, new NU(jSONObject, te.A05(), this.A08.A0A, te.A05().A0C()));
                    z = true;
                }
            } catch (Exception unused) {
                z = false;
            }
            if (!z) {
                if (arrayList.isEmpty()) {
                    V1 v1A01 = V1.A01(AdErrorType.NO_FILL, A07(0, 0, 103));
                    this.A0B.A0F().A5Y(v1A01.A03().getErrorCode(), A07(133, 22, 62));
                    if (this.A07 != null) {
                        this.A07.A0G(v1A01);
                        return;
                    }
                    return;
                }
                if (this.A00 == null) {
                    this.A0B.A08().AAy(strA08, Sv.A0a, new Sw(A07(22, 34, 82), ((TC) arrayList.get(0)).A02()));
                    ADB(V1.A00(AdErrorType.INTERNAL_ERROR));
                    return;
                }
                TC tc = (TC) arrayList.get(0);
                A0R(this.A00, te, tc, new NU(tc.A04(), te.A05(), this.A08.A0A, te.A05().A0C()));
            }
        }
        A09(placement);
        A0A(placement);
    }

    private final void A0C(String str, AdExperienceType adExperienceType) {
        this.A0B.A0F().A5Z(str != null);
        this.A03 = System.currentTimeMillis();
        try {
            VB bidPayload = new VB(this.A0B, str, this.A08.A0A, this.A08.A09);
            this.A05 = this.A08.A00(this.A0B, bidPayload, adExperienceType);
            if (this.A06 != null) {
                this.A06.A0Q(this.A05);
            }
        } catch (V2 e) {
            ADB(V1.A02(e));
        }
    }

    private void A0D(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.A02 = jSONObject.optString(A07(230, 12, 79));
            MW.A01(this.A0B).A0O(jSONObject);
        }
    }

    private boolean A0E(TC tc) {
        return (tc == null || tc.A04() == null) ? false : true;
    }

    private boolean A0F(TE te, TC tc) {
        String strA07 = A07(0, 0, 103);
        if (tc == null) {
            V1 v1A01 = V1.A01(AdErrorType.NO_FILL, strA07);
            this.A0B.A0F().A5Y(v1A01.A03().getErrorCode(), A07(133, 22, 62));
            if (this.A07 != null) {
                this.A07.A0G(v1A01);
            }
            return false;
        }
        String strA02 = tc.A02();
        MP mpA00 = this.A0A.A00(this.A0B, te.A05().A0D());
        if (mpA00 == null) {
            this.A0B.A08().AAy(A07(195, 3, 13), Sv.A0a, new Sw(A07(0, 22, 38), strA02));
            ADB(V1.A00(AdErrorType.INTERNAL_ERROR));
            return false;
        }
        if (!this.A08.A01().contains(mpA00.A8c())) {
            V1 v1A02 = V1.A01(AdErrorType.INTERNAL_ERROR, strA07);
            this.A0B.A0F().A5Y(v1A02.A03().getErrorCode(), A07(155, 19, 24));
            if (this.A07 != null) {
                MQ mq = this.A07;
                if (A0E[0].length() != 32) {
                    throw new RuntimeException();
                }
                String[] strArr = A0E;
                strArr[7] = "XDVsCbJ3K5v8dlUMGtS0uKtjThdAM1fs";
                strArr[6] = "AXbWkB0jI9efrJtSTWvCCcVR8Wd1ee9G";
                mq.A0G(v1A02);
            }
            return false;
        }
        this.A00 = mpA00;
        JSONObject jSONObjectA04 = tc.A04();
        if (jSONObjectA04 != null) {
            String strOptString = jSONObjectA04.optString(A07(332, 10, 64));
            this.A0B.A0F().AJ0(strOptString);
            this.A0B.A0D(strOptString);
            C0139cu c0139cuA00 = SP.A00();
            if (c0139cuA00 != null) {
                c0139cuA00.A0D(strOptString);
            }
            JSONObject dataObject = jSONObjectA04.optJSONObject(A07(274, 17, 80));
            A0D(dataObject);
            if (this.A05 == null) {
                String strA08 = A07(242, 20, 120);
                V1 v1A03 = V1.A01(AdErrorType.UNKNOWN_ERROR, strA08);
                this.A0B.A0F().A5Y(v1A03.A03().getErrorCode(), strA08);
                if (this.A07 != null) {
                    this.A07.A0G(v1A03);
                }
                return false;
            }
            return true;
        }
        String strA09 = A07(212, 18, 32);
        V1 v1A04 = V1.A01(AdErrorType.UNKNOWN_ERROR, strA09);
        this.A0B.A0F().A5Y(v1A04.A03().getErrorCode(), strA09);
        if (this.A07 != null) {
            this.A07.A0G(v1A04);
        }
        return false;
    }

    public final long A0G() {
        if (this.A04 != null) {
            return this.A04.A03();
        }
        String[] strArr = A0E;
        if (strArr[7].charAt(26) != strArr[6].charAt(26)) {
            throw new RuntimeException();
        }
        A0E[2] = "cOTrI9DB0oxjTyLR1voyMrEgWVbVphTL";
        return -1L;
    }

    public final Handler A0H() {
        return A0F;
    }

    public Mo A0I() {
        if (this.A01 != null) {
            MP mp = this.A01;
            if (A0E[2].charAt(15) == 'D') {
                return ((iA) mp).A0I();
            }
            A0E[0] = "oRXWb94touLPnP0lmqQIoCQNN81QkmVq";
            return ((iA) mp).A0I();
        }
        String[] strArr = A0E;
        if (strArr[3].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0E;
        strArr2[7] = "c4mFc8cvcfHQyghvzrB7bYP2aMdrhGND";
        strArr2[6] = "OOjdStzIF6ducmayoMT1WxOsFGdjLtMG";
        return null;
    }

    public final TF A0J() {
        if (this.A04 == null) {
            return null;
        }
        return this.A04.A05();
    }

    public final void A0K() {
        if (!U7.A1q(this.A0B)) {
            return;
        }
        MP mp = this.A01;
        String[] strArr = A0E;
        if (strArr[3].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0E;
        strArr2[3] = "";
        strArr2[4] = "YS2d1pFjROLoYd3yH38ADYRoaACmCS";
        if (mp != null) {
            W2.A00(this.A0B).A0D(this.A01.A8c().toString(), this.A01.A7G());
        }
        if (this.A06 != null) {
            this.A06.A0R(null);
            this.A06 = null;
        }
        this.A07 = null;
        this.A00 = null;
        this.A01 = null;
    }

    public final void A0L() {
        String strA7G;
        this.A0B.A0F().A3J(XG.A01(this.A03));
        if (this.A01 == null || (strA7G = this.A01.A7G()) == null) {
            return;
        }
        HashMap map = new HashMap();
        String strA05 = XG.A05(this.A03);
        String clientToken = A07(320, 12, 89);
        map.put(clientToken, strA05);
        new Ua(strA7G, this.A09).A04(UZ.A08, map);
    }

    public final void A0M() {
        MP mp = this.A01;
        String strA07 = A07(195, 3, 13);
        if (mp == null) {
            String strA08 = A07(107, 26, 102);
            this.A0B.A08().AAy(strA07, Sv.A0Q, new Sw(strA08));
            AdErrorType adErrorType = AdErrorType.INTERNAL_ERROR;
            this.A0B.A0F().A5Y(adErrorType.getErrorCode(), strA08);
            if (this.A07 != null) {
                MQ mq = this.A07;
                String errorMessage = adErrorType.getDefaultErrorMessage();
                mq.A0G(V1.A01(adErrorType, errorMessage));
            }
            this.A0B.A0F().A5b();
            return;
        }
        if (this.A0C) {
            String strA09 = A07(174, 18, 127);
            this.A0B.A08().AAy(strA07, Sv.A0M, new Sw(strA09));
            AdErrorType adErrorType2 = AdErrorType.AD_ALREADY_STARTED;
            this.A0B.A0F().A5Y(adErrorType2.getErrorCode(), strA09);
            if (this.A07 != null) {
                MQ mq2 = this.A07;
                String errorMessage2 = adErrorType2.getDefaultErrorMessage();
                mq2.A0G(V1.A01(adErrorType2, errorMessage2));
            }
            this.A0B.A0F().A5a();
            return;
        }
        if (!TextUtils.isEmpty(this.A01.A7G())) {
            this.A09.ABS(this.A01.A7G());
        }
        this.A0B.A0F().A5c();
        this.A0C = true;
        A0P();
    }

    public final void A0N() {
        A0Y(false);
    }

    public final void A0O() {
        if (this.A02 != null) {
            MW.A01(this.A0B).A0N(this.A02);
        }
    }

    public final void A0Q(MP mp) {
        if (mp != null) {
            mp.onDestroy();
        }
    }

    public final void A0S(MQ mq) {
        this.A07 = mq;
    }

    public final void A0T(NU nu) {
        A0V(nu.A03().optString(A07(210, 2, 12)));
    }

    public void A0U(String str) {
        A0C(str, null);
    }

    public final void A0V(String str) {
        this.A0B.A0F().A5V();
        if (!TextUtils.isEmpty(str)) {
            new Ua(str, this.A09).A04(UZ.A04, null);
        }
    }

    public final void A0W(String str) {
        A0U(str);
    }

    public final void A0X(String str, AdExperienceType adExperienceType) {
        A0C(str, adExperienceType);
    }

    public void A0Y(boolean z) {
        if (!z && !this.A0C) {
            return;
        }
        this.A0B.A0F().A5d();
        A0Q(this.A01);
        this.A0C = false;
    }

    public final boolean A0Z() {
        return this.A04 == null || this.A04.A0I();
    }

    public final synchronized void ADB(V1 v1) {
        A0H().post(new hR(this, v1));
    }

    public final synchronized void AFO(PW pw) {
        try {
            A0B(pw);
        } catch (Exception e) {
            this.A0B.A08().AAy(A07(195, 3, 13), Sv.A0T, new Sw(e));
        }
    }
}
