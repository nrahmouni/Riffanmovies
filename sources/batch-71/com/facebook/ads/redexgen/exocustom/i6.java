package com.facebook.ads.redexgen.exocustom;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.ads.redexgen.X.0L;
import com.facebook.ads.redexgen.X.KZ;
import com.facebook.ads.redexgen.X.Mk;
import com.facebook.ads.redexgen.X.OB;
import com.facebook.ads.redexgen.X.QC;
import com.facebook.ads.redexgen.X.Qc;
import com.facebook.ads.redexgen.X.Up;
import com.facebook.ads.redexgen.X.Wl;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class i6 extends QC<OB> {
    public static String[] A05 = {"BofGdT", "Cb8B81bPHxSAbCDzy4", "tLXqRIVVg6Ax3ByQPtTHAjuCLXMkMIv2", "Awqy8gsEnlsE3SarczMGKLCzZdtyeG5w", "c95zYEegXXkMe1M4f4KrlDKZ96YYHdKl", "dzB1VPy83al1mBxHBTo", "7fXNgxpNBgLKECdM7L4CyN3WmxsqHAeT", "HUwJOtf8ZOX36MmDYBkOhN0MiSikj2Pg"};
    public static final int A06 = (int) (Wl.A02 * 4.0f);
    public Mk A00;
    public final List<Qc> A01;
    public final int A02;
    public final dL A03;
    public final eW A04 = new i9(this);

    public i6(0L r2, List<Qc> list, dL dLVar) {
        this.A03 = dLVar;
        this.A02 = r2.getChildSpacing();
        this.A01 = list;
    }

    private ViewGroup.MarginLayoutParams A01(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int i2 = this.A02;
        if (i == 0) {
            i2 *= 2;
        }
        int size = this.A01.size() - 1;
        String[] strArr = A05;
        if (strArr[3].charAt(2) == strArr[4].charAt(2)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A05;
        strArr2[7] = "KlchvvVcsY9zV3e8wqzNtTZQscUuxnqD";
        strArr2[1] = "gQBYn2ao1l5plthpQQ";
        marginLayoutParams.setMargins(i2, 0, i >= size ? this.A02 * 2 : this.A02, 0);
        return marginLayoutParams;
    }

    public final int A0B() {
        return this.A01.size();
    }

    public final void A0O(ImageView imageView, int i) {
        Qc qc = this.A01.get(i);
        Up upA14 = qc.A14();
        if (upA14 != null) {
            KZ kzA04 = new KZ(imageView, this.A03).A04();
            kzA04.A06(new i8(this, i, qc));
            kzA04.A07(upA14.getUrl());
        }
    }

    public final void A0P(Mk mk) {
        this.A00 = mk;
    }

    public void A0Q(OB ob, int i) {
        ob.A0p().setLayoutParams(A01(i));
    }
}
