package com.facebook.video.heroplayer.exocustom;

import android.view.View;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.redexgen.X.MP;
import com.facebook.ads.redexgen.X.NT;
import com.facebook.ads.redexgen.X.NU;
import com.facebook.ads.redexgen.X.NV;
import com.facebook.ads.redexgen.X.TC;
import com.facebook.ads.redexgen.X.TE;
import com.facebook.ads.redexgen.X.TF;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.Wr;
import com.facebook.ads.redexgen.X.hQ;
import com.facebook.ads.redexgen.X.hS;
import com.facebook.ads.redexgen.X.hT;
import com.facebook.ads.redexgen.X.id;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.72, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class AnonymousClass72 extends hQ {
    public static byte[] A03;
    public long A00;
    public View A01;
    public C6M A02;

    static {
        A05();
    }

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 81);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{20, 23, 38, -15, -16, -3, -3, -12, 1, -18, 1, -12, -11, 1, -12, 2, -9, -18, 3, -8, -4, -12, -5, 0, -7, 1, 6, -9, 8, -7, 10, -7, 5, 11, 38, 55, 27, 40, 40, 37, 40, -42, 45, 30, 31, 34, 27, -42, 38, 23, 40, 41, 31, 36, 29, -42, 25, 30, 23, 31, 36, 27, 26, -42, 23, 26, 41, -42, -8, 23, 36, 36, 27, 40};
    }

    public AnonymousClass72(C6M c6m, NT nt) {
        super(c6m, nt);
        this.A00 = 10000L;
        this.A02 = c6m;
    }

    private hT A01(Runnable runnable) {
        return new hT(this, runnable);
    }

    private List<JSONObject> A04(NU nu) {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectA03 = nu.A03();
        String strA03 = A03(22, 12, 71);
        if (jSONObjectA03.has(strA03)) {
            try {
                this.A00 = jSONObjectA03.getJSONObject(strA03).optInt(A03(3, 19, 62), 10000);
                JSONArray adsArray = jSONObjectA03.getJSONArray(A03(0, 3, 98));
                if (adsArray.length() > 0) {
                    for (int i = 0; i < adsArray.length(); i++) {
                        arrayList.add((JSONObject) adsArray.get(i));
                    }
                }
            } catch (JSONException unused) {
                String strA04 = A03(36, 38, 101);
                this.A02.A0F().A5Y(V1.A01(AdErrorType.UNKNOWN_ERROR, strA04).A03().getErrorCode(), strA04);
                return arrayList;
            }
        } else {
            arrayList.add(jSONObjectA03);
        }
        return arrayList;
    }

    private void A06(id idVar, JSONObject jSONObject, TF tf) {
        ((hQ) this).A0C = false;
        hS hSVar = new hS(this, idVar, Wr.A02(jSONObject, A03(34, 2, 114)));
        A0H().postDelayed(hSVar, tf.A05());
        idVar.AAk(this.A02, ((hQ) this).A09, ((hQ) this).A08.A08, A01(hSVar), jSONObject, tf);
    }

    public final void A0P() {
        if (this.A01 != null) {
            this.A02.A0F().A4W();
            ((hQ) this).A07.A0E(this.A01);
        } else {
            this.A02.A0F().A4X();
        }
    }

    public final void A0R(MP mp, TE te, TC tc, NU nu) {
        this.A02.A0F().A4Q();
        id idVar = (id) mp;
        if (idVar.AJa()) {
            List<JSONObject> listA04 = A04(nu);
            A06(idVar, listA04.get(0), nu.A01());
            if (listA04.size() > 1) {
                A0H().postDelayed(new NV(this, idVar, listA04, nu), this.A00);
                return;
            }
            return;
        }
        A06(idVar, nu.A03(), nu.A01());
    }

    public final void A0U(String str) {
        this.A02.A0F().A4V(str != null);
        super.A0U(str);
    }

    public final void A0Y(boolean z) {
        super.A0Y(z);
        this.A01 = null;
    }

    public final /* synthetic */ void A0a(id idVar, List list, NU nu) {
        A06(idVar, (JSONObject) list.get(1), nu.A01());
    }
}
