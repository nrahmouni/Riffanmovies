package com.facebook.video.heroplayer.exocustom;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import com.facebook.ads.redexgen.X.QC;
import com.facebook.ads.redexgen.X.SF;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.XH;
import com.facebook.ads.redexgen.X.Xm;
import com.facebook.ads.redexgen.X.Xn;
import com.facebook.ads.redexgen.X.ah;
import com.facebook.ads.redexgen.X.bf;
import com.facebook.ads.redexgen.X.cn;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.eX;
import com.facebook.ads.redexgen.X.hy;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class F4 extends QC<C0366Ev> {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Xm A04;
    public Xn A05;
    public String A06;
    public List<cn> A07;
    public boolean A08;
    public final SparseBooleanArray A09 = new SparseBooleanArray();
    public final hy A0A;
    public final SF A0B;
    public final dL A0C;
    public final US A0D;
    public final XH A0E;
    public final FH A0F;
    public final eX A0G;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=18; index=18
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public F4(dL dLVar, List<cn> list, hy hyVar, US us, SF sf, eX eXVar, XH xh, Xn xn, String str, int i, int i2, int i3, int i4, FH fh, Xm xm) {
        this.A0C = dLVar;
        this.A0D = us;
        this.A0B = sf;
        this.A0G = eXVar;
        this.A0E = xh;
        this.A05 = xn;
        this.A0A = hyVar;
        this.A07 = list;
        this.A00 = i;
        this.A03 = i4;
        this.A06 = str;
        this.A01 = i3;
        this.A02 = i2;
        this.A0F = fh;
        this.A04 = xm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final C0366Ev A0F(ViewGroup viewGroup, int i) {
        return new C0366Ev(bf.A00(new ah(this.A0C, this.A0D, this.A05, this.A0A, null, this.A0G, this.A0E).A0R(this.A04).A0W(), this.A03, this.A06, this.A0F), this.A09, this.A0G, this.A00, this.A01, this.A02, this.A07.size(), this.A0C, this.A0A.A21());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A01, reason: from bridge method before code generation */
    public final void A0K(C0366Ev c0366Ev, int i) {
        c0366Ev.A0q(this.A07.get(i), this.A0D, this.A0B, this.A0E, this.A06);
        if (!this.A08 && i == 0) {
            c0366Ev.AIV();
            this.A08 = true;
        }
    }

    public final int A0B() {
        return this.A07.size();
    }
}
