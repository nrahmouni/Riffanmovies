package com.facebook.video.heroplayer.exocustom;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import com.facebook.ads.redexgen.X.KE;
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

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ev, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0366Ev extends Qg implements Xu {
    public N3 A00;
    public eW A01;
    public eX A02;
    public eX A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final SparseBooleanArray A08;
    public final dL A09;
    public final C5Q A0A;

    public C0366Ev(C5Q c5q, SparseBooleanArray sparseBooleanArray, eX eXVar, int i, int i2, int i3, int i4, dL dLVar, N3 n3) {
        super(c5q);
        this.A09 = dLVar;
        this.A0A = c5q;
        this.A08 = sparseBooleanArray;
        this.A02 = eXVar;
        this.A04 = i;
        this.A05 = i2;
        this.A06 = i3;
        this.A07 = i4;
        this.A00 = n3;
    }

    private void A05(US us, XH xh, String str, cn cnVar) {
        if (this.A08.get(cnVar.A02())) {
            return;
        }
        if (this.A03 != null) {
            this.A03.A0V();
            this.A03 = null;
        }
        this.A01 = new C0368Ex(this, str, cnVar, us, cnVar.A04(), xh);
        this.A03 = new eX(this.A0A, 10, new WeakReference(this.A01), this.A09);
        this.A03.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A0A.setOnAssetsLoadedListener(new C0367Ew(this, cnVar));
    }

    public final KE A0p() {
        return this.A0A.getCtaButton();
    }

    public final void A0q(cn cnVar, US us, SF sf, XH xh, String str) {
        int iA02 = cnVar.A02();
        this.A0A.setTag(-1593835536, Integer.valueOf(iA02));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.A04, -2);
        int rightMargin = iA02 == 0 ? this.A05 : this.A06;
        int position = this.A07;
        marginLayoutParams.setMargins(rightMargin, 0, iA02 >= position + (-1) ? this.A05 : this.A06, 0);
        String imageUrl = cnVar.A03().A0H().A08();
        String strA09 = cnVar.A03().A0H().A09();
        this.A0A.setIsVideo(!TextUtils.isEmpty(strA09));
        if (this.A0A.A1T()) {
            this.A0A.setVideoPlaceholderUrl(imageUrl);
            this.A0A.setVideoUrl(sf.A0T(strA09));
        } else {
            this.A0A.setImageUrl(imageUrl);
        }
        this.A0A.setLayoutParams(marginLayoutParams);
        this.A0A.setAdTitleAndDescription(cnVar.A03().A0I().A0F(), cnVar.A03().A0I().A04());
        this.A0A.setCTAInfo(cnVar.A03().A0J(), cnVar.A04());
        this.A0A.A1W(cnVar.A04());
        A05(us, xh, str, cnVar);
    }

    public final void AIV() {
        this.A0A.A1O();
    }
}
