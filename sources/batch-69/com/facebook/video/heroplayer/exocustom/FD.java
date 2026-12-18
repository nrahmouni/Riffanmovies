package com.facebook.video.heroplayer.exocustom;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import com.facebook.ads.redexgen.X.N3;
import com.facebook.ads.redexgen.X.Qg;
import com.facebook.ads.redexgen.X.SF;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.XH;
import com.facebook.ads.redexgen.X.Xu;
import com.facebook.ads.redexgen.X.cn;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.eW;
import com.facebook.ads.redexgen.X.eX;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class FD extends Qg implements Xu {
    public static String[] A08 = {"biNTtjxa0xULALtZEUOcP", "rMVpYr4hwZgX", "y0rebd1hOaNR", "snwXdVXwO66aPvNuuMD2", "jxkMgVVp1g5", "Dcah1JX", "lglxOXHbCZFpcLf1TWQPAMUDis4zLCZx", "n80A5ryznQOlcAJIvKv7FeLq2ck19EHB"};
    public N3 A00;
    public eW A01;
    public eX A02;
    public eX A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final dL A06;
    public final C01345h A07;

    public FD(C01345h c01345h, SparseBooleanArray sparseBooleanArray, eX eXVar, int i, dL dLVar, N3 n3) {
        super(c01345h);
        this.A06 = dLVar;
        this.A07 = c01345h;
        this.A05 = sparseBooleanArray;
        this.A02 = eXVar;
        this.A04 = i;
        this.A00 = n3;
    }

    private void A05(US us, XH xh, String str, cn cnVar) {
        if (this.A05.get(cnVar.A02())) {
            return;
        }
        if (this.A03 != null) {
            this.A03.A0V();
            String[] strArr = A08;
            if (strArr[1].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "sEemyGdXpNnP2WRBMWcD";
            strArr2[0] = "kawPFcVLuq3VyedHvbBIc";
            this.A03 = null;
        }
        this.A01 = new FF(this, str, cnVar, us, cnVar.A04(), xh);
        this.A03 = new eX(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new FE(this, cnVar));
    }

    public final void A0p(cn cnVar, US us, SF sf, XH xh, String str, int i, int i2, int i3) {
        int iA02 = cnVar.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(iA02));
        this.A07.setupNativeCtaExtension(cnVar);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i, -2);
        int rightMargin = iA02 == 0 ? i3 : i2;
        if (iA02 < this.A04 - 1) {
            i3 = i2;
        }
        String[] strArr = A08;
        if (strArr[1].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[1] = "ng4t5bAKqCWK";
        strArr2[2] = "n9xBZs9SEWUc";
        marginLayoutParams.setMargins(rightMargin, 0, i3, 0);
        String strA08 = cnVar.A03().A0H().A08();
        String strA09 = cnVar.A03().A0H().A09();
        this.A07.setIsVideo(!TextUtils.isEmpty(strA09));
        if (this.A07.A1T()) {
            this.A07.setVideoPlaceholderUrl(strA08);
            this.A07.setVideoUrl(sf.A0T(strA09));
        } else {
            this.A07.setImageUrl(strA08);
        }
        this.A07.setLayoutParams(marginLayoutParams);
        this.A07.setCTAInfo(cnVar.A03().A0J(), cnVar.A04());
        this.A07.A1U(cnVar.A04());
        A05(us, xh, str, cnVar);
    }

    public final void A0q(eX eXVar) {
        this.A02 = eXVar;
    }

    public final void AIV() {
        this.A07.A1O();
    }
}
