package com.facebook.video.heroplayer.exocustom;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import com.facebook.ads.redexgen.X.Ir;
import com.facebook.ads.redexgen.X.QT;
import com.facebook.ads.redexgen.X.Qb;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.ae;
import com.facebook.ads.redexgen.X.bW;
import com.facebook.ads.redexgen.X.bY;
import com.facebook.ads.redexgen.X.bZ;
import com.facebook.ads.redexgen.X.ba;
import com.facebook.ads.redexgen.X.cn;
import com.facebook.ads.redexgen.X.eX;
import com.facebook.ads.redexgen.X.gH;
import com.facebook.ads.redexgen.X.gI;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class FH extends QT {
    public static byte[] A0H;
    public static String[] A0I = {"oHxG", "", "w7XeyG7wcXlBDThCLG4YobF5JePdGcu8", "IQ8LgqWvoXOpUTXgnww89j6rU6uuZ1nj", "", "WKMwHhIum9", "0nm7H4VWCUBWNiJwCQAonSVvBZFyt", "hLsDwSpuFLAE"};
    public bW A02;
    public eX A04;
    public List<cn> A05;
    public boolean A09;
    public final int A0A;
    public final Context A0B;
    public final gI A0C;
    public final Qb A0D;
    public final Set<Integer> A0G = new HashSet();
    public boolean A08 = true;
    public boolean A06 = true;
    public boolean A07 = true;
    public int A01 = -1;
    public float A00 = 0.0f;
    public final ba A0F = new FK(this);
    public bY A03 = new FJ(this);
    public final bZ A0E = new FI(this);

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0H, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        String[] strArr = A0I;
        if (strArr[0].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0I;
        strArr2[7] = "Cbp585p0FHy9";
        strArr2[6] = "QC7w158vCCR5KGktiGCBodiqPhNZq";
        A0H = new byte[]{-122, -102, -103, -108, -92, -107, -111, -122, -98, -92, -118, -109, -122, -121, -111, -118, -119, -92, -107, -122, -105, -122, -110, 81, 91, 103, 78, 81, 90, 91, 92, 103, 94, 81, 76, 77, 87, 103, 88, 73, 90, 73, 85, -51, -58, -61, -52, -60, -68, -42, -61, -68, -51, -68, -61, -42, -57, -72, -55, -72, -60};
    }

    static {
        A08();
    }

    public FH(C00070h c00070h, int i, List<cn> list, eX eXVar, Bundle bundle) {
        this.A0C = c00070h.getLayoutManager();
        this.A0A = i;
        this.A05 = list;
        this.A04 = eXVar;
        this.A0D = new gH(c00070h.getContext());
        this.A0B = c00070h.getContext();
        c00070h.A1h(this);
        A0D(bundle);
    }

    private Ir A03(int i, int i2) {
        return A04(i, i2, true);
    }

    private Ir A04(int i, int i2, boolean z) {
        Ir ir = null;
        while (i <= i2) {
            Ir ir2 = (Ir) this.A0C.A1o(i);
            if (ir2 == null || ir2.A1S()) {
                return null;
            }
            boolean zA0a = A0a(ir2);
            if (ir == null && ir2.A1T() && zA0a && !this.A0G.contains(Integer.valueOf(i)) && (!z || A0I(ir2, this.A0A))) {
                ir = ir2;
            }
            if (ir2.A1T() && !zA0a) {
                A0C(i, false);
            }
            i++;
        }
        return ir;
    }

    private void A06() {
        if (!this.A07) {
            return;
        }
        int lastVisibleItem = this.A0C.A26();
        int firstVisibleItem = this.A0C.A27();
        Ir irA03 = A03(lastVisibleItem, firstVisibleItem);
        if (irA03 != null) {
            irA03.A1Q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        int iA25 = this.A0C.A25();
        if (iA25 != -1) {
            int curPos = this.A05.size();
            if (iA25 < curPos - 1) {
                int curPos2 = iA25 + 1;
                A0U(curPos2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(int i) {
        Ir irA04 = A04(i + 1, this.A0C.A27(), false);
        if (irA04 != null) {
            irA04.A1Q();
            A0U(((Integer) irA04.getTag(-1593835536)).intValue());
        }
    }

    private void A0A(int i, int i2) {
        while (i <= i2) {
            A0T(i);
            i++;
        }
    }

    private final void A0B(int i, int i2) {
        A0S(i);
        A0S(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(int i, boolean z) {
        if (z) {
            this.A0G.add(Integer.valueOf(i));
        } else {
            this.A0G.remove(Integer.valueOf(i));
        }
    }

    private void A0D(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.A00 = bundle.getFloat(A05(43, 18, 112), 0.0f);
        this.A07 = bundle.getBoolean(A05(0, 23, 62), true);
        this.A08 = bundle.getBoolean(A05(23, 20, 1), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0H() {
        return this.A0A == 1;
    }

    public static boolean A0I(ae aeVar, int i) {
        int allowedAreaMaxX;
        int furthestX;
        if (i == 2) {
            allowedAreaMaxX = Wl.A04.widthPixels - 1;
        } else {
            int width = aeVar.getWidth();
            int allowedAreaMinX = Wl.A04.widthPixels;
            allowedAreaMaxX = (int) (((width + allowedAreaMinX) * 1.3f) / 2.0f);
        }
        if (i == 2) {
            furthestX = 1;
        } else {
            int i2 = Wl.A04.widthPixels;
            int allowedAreaMinX2 = aeVar.getWidth();
            furthestX = (int) (((i2 - allowedAreaMinX2) * 0.7f) / 2.0f);
        }
        float x = aeVar.getX();
        int allowedAreaMinX3 = aeVar.getWidth();
        return ((int) (x + ((float) allowedAreaMinX3))) <= allowedAreaMaxX && aeVar.getX() >= ((float) furthestX);
    }

    private boolean A0J(Ir ir) {
        if (!this.A08 || !ir.A1T()) {
            return false;
        }
        this.A08 = false;
        return true;
    }

    public void A0L(C01596g c01596g, int i) {
        super.A0L(c01596g, i);
        if (i == 0) {
            this.A09 = true;
            A06();
        }
    }

    public void A0M(C01596g c01596g, int i, int i2) {
        super.A0M(c01596g, i, i2);
        this.A09 = false;
        if (this.A06) {
            this.A09 = true;
            A06();
            this.A06 = false;
        }
        int lastVisibleItem = this.A0C.A26();
        int firstVisibleItem = this.A0C.A27();
        A0B(lastVisibleItem, firstVisibleItem);
        A0A(lastVisibleItem, firstVisibleItem);
        A0V(lastVisibleItem, firstVisibleItem, i);
    }

    public final bY A0N() {
        return this.A03;
    }

    public final bZ A0O() {
        return this.A0E;
    }

    public final ba A0P() {
        return this.A0F;
    }

    public final void A0Q() {
        this.A01 = -1;
        int iA27 = this.A0C.A27();
        for (int iA26 = this.A0C.A26(); iA26 <= iA27 && iA26 >= 0; iA26++) {
            Ir card = (Ir) this.A0C.A1o(iA26);
            String[] strArr = A0I;
            String str = strArr[1];
            String str2 = strArr[4];
            int lastPos = str.length();
            int firstPos = str2.length();
            if (lastPos != firstPos) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0I;
            strArr2[0] = "4n0r";
            strArr2[5] = "UAml839wpr";
            if (card != null && card.A1S()) {
                this.A01 = iA26;
                card.A1P();
                return;
            }
        }
    }

    public final void A0R() {
        Ir ir = (Ir) this.A0C.A1o(this.A01);
        if (ir != null && this.A01 >= 0) {
            ir.A1Q();
        }
    }

    public final void A0S(int i) {
        Ir ir = (Ir) this.A0C.A1o(i);
        if (ir != null && !A0a(ir)) {
            A0Z(ir, false);
        }
    }

    public final void A0T(int i) {
        Ir ir = (Ir) this.A0C.A1o(i);
        if (ir == null) {
            return;
        }
        if (A0a(ir)) {
            A0Z(ir, true);
        }
        if (A0J(ir) && this.A05 != null) {
            this.A0F.setVolume(this.A05.get(((Integer) ir.getTag(-1593835536)).intValue()).A03().A0H().A0A() ? 0.0f : 1.0f);
        }
    }

    public final void A0U(int i) {
        this.A0D.A0A(i);
        this.A0C.A1N(this.A0D);
    }

    public final void A0V(int i, int i2, int i3) {
        if (!A0H() || this.A02 == null) {
            return;
        }
        int recomputeFrom = this.A0C.A25();
        if (recomputeFrom == -1) {
            recomputeFrom = i3 < 0 ? i : i2;
        }
        this.A02.AJp(recomputeFrom);
    }

    public final void A0W(Bundle bundle) {
        bundle.putFloat(A05(43, 18, 112), this.A00);
        bundle.putBoolean(A05(0, 23, 62), this.A07);
        bundle.putBoolean(A05(23, 20, 1), this.A08);
    }

    public void A0X(View view, boolean z) {
        view.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void A0Y(bW bWVar) {
        this.A02 = bWVar;
    }

    public void A0Z(Ir ir, boolean z) {
        if (A0H()) {
            A0X(ir, z);
        }
        if (!z && ir.A1S()) {
            ir.A1P();
        }
    }

    public boolean A0a(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return ((float) rect.width()) / ((float) view.getWidth()) >= 0.15f;
    }
}
