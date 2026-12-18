package com.facebook.video.heroplayer.exocustom;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import com.facebook.ads.redexgen.X.Ir;
import com.facebook.ads.redexgen.X.LG;
import com.facebook.ads.redexgen.X.cn;
import com.facebook.ads.redexgen.X.eX;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01455s extends FH {
    public static String[] A00 = {"f1NrkMLFHAOxAk1WYXb4ZQBI9BQGMxNf", "ieQbYkP9qXWhodiL", "FasCpRA2RHhykdlBGUblwYUAQMGKU0mS", "sjzKgK2sh59qhJK5Sm5NCXrbKyy", "73hXtYSYooo4yypUFlMlXcqu25ITYI9G", "jFG3gQjXUuH0GALbmhZbm14pHMTfeDNL", "AB4YZhA3BNaHUCHwFjy4bae76Yz8EFa9", "dMMrkYyDXzmdfTW8HhUzXkOm8W"};

    public C01455s(C00070h c00070h, int i, List<cn> list, eX eXVar, Bundle bundle) {
        super(c00070h, i, list, eXVar, bundle);
        c00070h.A1h(this);
        this.A03 = new LG(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A00() {
        int iA25 = this.A0C.A25();
        if (this.A05 == null || iA25 == -1) {
            return;
        }
        int curPos = this.A05.size();
        if (iA25 < curPos - 1) {
            int i = iA25 + 1;
            if (A00[2].charAt(8) != 'R') {
                throw new RuntimeException();
            }
            A00[2] = "QoZYEwWSRtnMYn7R6MgH1oBp1kGEXSrp";
            A0U(i);
        }
    }

    private void A01(int i) {
        int visibleItem = this.A0C.A26();
        int lastVisibleItem = this.A0C.A27();
        int firstVisibleItem = this.A0C.A25();
        if (firstVisibleItem != visibleItem) {
            A0S(visibleItem);
        }
        if (firstVisibleItem != lastVisibleItem) {
            A0S(lastVisibleItem);
        }
        A0T(firstVisibleItem);
        A0V(visibleItem, lastVisibleItem, i);
    }

    @Override // com.facebook.video.heroplayer.exocustom.FH
    public final void A0L(C01596g c01596g, int i) {
    }

    @Override // com.facebook.video.heroplayer.exocustom.FH
    public final void A0M(C01596g c01596g, int i, int i2) {
        if (this.A0C.A25() != -1) {
            Ir curCard = (Ir) this.A0C.A1o(this.A0C.A25());
            if (curCard != null && curCard.A1T() && !curCard.A1S()) {
                curCard.A1Q();
            }
            A01(i);
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.FH
    public final void A0X(View view, boolean z) {
        view.setAlpha(z ? 1.0f : 0.8f);
    }

    @Override // com.facebook.video.heroplayer.exocustom.FH
    public final void A0Z(Ir ir, boolean z) {
        A0X(ir, z);
        if (!z && ir.A1S()) {
            ir.A1P();
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.FH
    public final boolean A0a(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return ((float) rect.width()) / ((float) view.getWidth()) >= 0.75f;
    }

    public final eX A0b() {
        return this.A04;
    }

    public final void A0c(eX eXVar) {
        this.A04 = eXVar;
    }

    public final void A0d(List<cn> list) {
        this.A05 = list;
    }
}
