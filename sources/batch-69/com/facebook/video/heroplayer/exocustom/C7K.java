package com.facebook.video.heroplayer.exocustom;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.redexgen.X.ML;
import com.facebook.ads.redexgen.X.MX;
import com.facebook.ads.redexgen.X.MY;
import com.facebook.ads.redexgen.X.Mg;
import com.facebook.ads.redexgen.X.S8;
import com.facebook.ads.redexgen.X.SB;
import com.facebook.ads.redexgen.X.SD;
import com.facebook.ads.redexgen.X.SF;
import com.facebook.ads.redexgen.X.SL;
import com.facebook.ads.redexgen.X.TF;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.Up;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.V4;
import com.facebook.ads.redexgen.X.Wr;
import com.facebook.ads.redexgen.X.Y8;
import com.facebook.ads.redexgen.X.Y9;
import com.facebook.ads.redexgen.X.iB;
import com.facebook.ads.redexgen.X.iD;
import com.facebook.ads.redexgen.X.iP;
import com.facebook.ads.redexgen.X.iQ;
import com.facebook.ads.redexgen.X.iR;
import com.facebook.ads.redexgen.X.id;
import com.facebook.ads.redexgen.X.j9;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7K, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C7K implements id {
    public static byte[] A09;
    public static String[] A0A = {"0TFgGHCmbDEnT", "P3BoNX3HbYs3p91Xznd9cH02Ego1LEzw", "OWrFl7C0gkEmqIZvATANnxtRvMpHSetZ", "XjLJU23F7IQ7TgYJbWjoa78", "8eUGin29aZrVydG4hLQZ04ng176drDiv", "tE42BGb8ExLW22Y3fw0IicKZ4ID1w2IZ", "N0c3cK9W7W98ikBdYu66t8J", "EarR2SOYmotvRVJvY11PbnGgxllwGrNq"};
    public MX A01;
    public MY A02;
    public iD A03;
    public iB A04;
    public C6M A05;
    public Y8 A06;
    public Y9 A07;
    public final String A08 = UUID.randomUUID().toString();
    public long A00 = -1L;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A09 = new byte[]{-81, -64, -11, -19, -20, -15, -3, -11, -25, -6, -19, -21, -4, -23, -10, -17, -12, -19};
    }

    static {
        A04();
    }

    private void A05(C6M c6m, iB iBVar, SF sf, MX mx, Y9 y9) {
        String strA7G = iBVar.A7G();
        if (!TextUtils.isEmpty(strA7G)) {
            sf.A0e(new Ua(strA7G, c6m.A0A()));
        }
        Up upA0F = iBVar.A0F();
        String[] strArr = A0A;
        String clientToken = strArr[3];
        if (clientToken.length() != strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0A;
        strArr2[3] = "l0iKT0z7S0YTo68xxrsf1qJ";
        strArr2[6] = "FTb7Q8n5ne47CtPUjUxYv1n";
        if (upA0F != null) {
            SD sd = new SD(iBVar.A0F().getUrl(), iBVar.A0F().getHeight(), iBVar.A0F().getWidth(), iBVar.A0Y(), A03(2, 16, 120));
            sd.A01 = new SL(false, -1, -1);
            sf.A0W();
            sf.A0c(sd);
        }
        if (iBVar.A0E() != null) {
            sf.A0c(new SD(iBVar.A0E().getUrl(), iBVar.A0E().getHeight(), iBVar.A0E().getWidth(), iBVar.A0Y(), A03(2, 16, 120)));
        }
        String strA0b = iBVar.A0b();
        if (strA0b != null && !TextUtils.isEmpty(strA0b)) {
            sf.A0b(new SB(strA0b, iBVar.A0Y(), A03(2, 16, 120), iBVar.A0A()));
        }
        iP iPVar = new iP(this, y9, mx, c6m);
        String strA0Y = iBVar.A0Y();
        String clientToken2 = A03(2, 16, 120);
        sf.A0X(iPVar, new S8(strA0Y, clientToken2));
    }

    public final String A7G() {
        if (this.A04 == null) {
            return null;
        }
        return this.A04.A7G();
    }

    public final AdPlacementType A8c() {
        return AdPlacementType.MEDIUM_RECTANGLE;
    }

    public final void AAk(C6M c6m, US us, V4 v4, MX mx, JSONObject jSONObject, TF tf) {
        c6m.A0F().A4F();
        this.A05 = c6m;
        this.A01 = mx;
        SF sf = new SF(c6m);
        this.A00 = System.currentTimeMillis();
        iB iBVarA00 = Mg.A00(c6m, jSONObject, Wr.A02(jSONObject, A03(0, 2, 60)));
        this.A04 = iBVarA00;
        if (!ML.A06(c6m, iBVarA00, us)) {
            Y8 adViewListener = new iR(this, c6m);
            this.A06 = adViewListener;
            Y9 y9 = new Y9(c6m, us, sf, new WeakReference(adViewListener), tf.A04(), tf.A07(), tf.A08(), tf.A09(), iBVarA00, this.A08);
            this.A07 = y9;
            this.A03 = new iD(c6m, new iQ(this, c6m, mx), y9.getViewabilityChecker(), us, iBVarA00);
            A05(c6m, iBVarA00, sf, mx, y9);
            this.A02 = new MY(c6m, this.A08, this, mx);
            this.A02.A02();
            return;
        }
        c6m.A0F().A4u();
        mx.ADj(this, V1.A00(AdErrorType.NO_FILL));
    }

    public final boolean AJa() {
        return false;
    }

    public final void onDestroy() {
        if (this.A05 != null) {
            j9 j9VarA0F = this.A05.A0F();
            String[] strArr = A0A;
            if (strArr[1].charAt(24) == strArr[4].charAt(24)) {
                throw new RuntimeException();
            }
            A0A[7] = "tMGyCfr9ucO4oWdztKDfdPlDfRrhkMp8";
            j9VarA0F.A4D(this.A07 != null);
        }
        if (this.A07 != null) {
            this.A07.A0I();
            this.A07 = null;
            this.A06 = null;
        }
        MY my = this.A02;
        if (A0A[0].length() == 16) {
            throw new RuntimeException();
        }
        A0A[7] = "5ZoCIskAsYlLTmabnaeKVzywNB4LbbVC";
        if (my != null) {
            this.A02.A03();
        }
    }
}
