package com.facebook.video.heroplayer.exocustom;

import android.os.Handler;
import com.facebook.ads.redexgen.X.Tf;
import com.facebook.ads.redexgen.X.dc;
import com.facebook.ads.redexgen.X.e1;
import com.facebook.ads.redexgen.X.e2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class D9 implements dc {
    public static String[] A0E = {"2ZSu0wXuDbQnaud22BC", "QCmSLF", "fQxhtf", "E3sU0uCnWEnB3ZcSzOkvj4xNFgaNSXPe", "Ye0yKWwaCEsRuR61siA7kBVWrkv2bkox", "1q930HE08Ni0sTckStF", "wfAs2pJjw0biCEJKLi3nGPcNksloIp8Y", "ZBBhRoR6L"};
    public E1 A01;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final DR A09 = new DR() { // from class: com.facebook.ads.redexgen.X.3P
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
        public final void A03(C3Y c3y) {
            this.A00.A07.removeCallbacksAndMessages(null);
            if (this.A00.A0G(e1.A04)) {
                this.A00.A03();
                this.A00.A06(true, false);
            }
            this.A00.A05 = true;
        }
    };
    public final DX A08 = new DX() { // from class: com.facebook.ads.redexgen.X.3L
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
        public final void A03(C00783d c00783d) {
            this.A00.A02 = true;
            if (this.A00.A03) {
                return;
            }
            this.A00.A03();
            this.A00.A06(false, false);
            this.A00.A05 = true;
        }
    };
    public final DP A0A = new C3K(this);
    public final DM A0B = new DM() { // from class: com.facebook.ads.redexgen.X.3J
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
        public final void A03(C3Q c3q) {
            if (this.A00.A04 || !this.A00.A0G(e1.A04)) {
                return;
            }
            this.A00.A03();
            this.A00.A06(true, false);
        }
    };
    public final DG A0C = new C3I(this);
    public final Handler A07 = new Handler();
    public final List<e2> A0D = new ArrayList();
    public int A00 = 2000;
    public boolean A02 = false;

    public D9(boolean z, boolean z2) {
        this.A04 = z;
        this.A03 = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03() {
        this.A07.removeCallbacksAndMessages(null);
        Iterator<e2> it = this.A0D.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A0E[7].length() != 9) {
                throw new RuntimeException();
            }
            String[] strArr = A0E;
            strArr[6] = "Y40dGjVL9Zscw9FMyiKWKh6z3JvZ0T5u";
            strArr[4] = "hO4VpYUkDoigTR3nwiJ8PFOPPoG0N1QG";
            if (zHasNext) {
                it.next().cancel();
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06(boolean z, boolean z2) {
        Iterator<e2> it = this.A0D.iterator();
        while (it.hasNext()) {
            it.next().A42(z, z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0G(e1 e1Var) {
        Iterator<e2> it = this.A0D.iterator();
        while (it.hasNext()) {
            if (it.next().A93() != e1Var) {
                return false;
            }
        }
        return true;
    }

    public final void A0H() {
        this.A0D.clear();
    }

    public final void A0I() {
        if (this.A04) {
            this.A07.removeCallbacksAndMessages(null);
            this.A04 = false;
        }
    }

    public final void A0J() {
        this.A06 = true;
        this.A05 = true;
        A06(false, false);
    }

    public final void A0K(int i) {
        this.A00 = i;
    }

    public final void A0L(e2 e2Var) {
        this.A0D.add(e2Var);
    }

    public final boolean A0M() {
        return this.A04;
    }

    public final void AAm(E1 e1) {
        this.A01 = e1;
        e1.getEventBus().A03(new Tf[]{this.A09, this.A0C, this.A0A, this.A0B, this.A08});
    }

    public final void AJk(E1 e1) {
        A03();
        e1.getEventBus().A04(new Tf[]{this.A08, this.A0C, this.A0A, this.A0B, this.A09});
        this.A01 = null;
    }
}
