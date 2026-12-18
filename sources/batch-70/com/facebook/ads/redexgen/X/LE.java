package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class LE extends QC<FD> {
    public int A00;
    public int A01;
    public int A02;
    public Xn A03;
    public eX A04;
    public String A05;
    public List<cn> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final hy A08;
    public final SF A09;
    public final dL A0A;
    public final US A0B;
    public final C0207Qc A0C;
    public final XH A0D;
    public final 5s A0E;
    public final Cw A0F;

    public LE(dL dLVar, List<cn> list, hy hyVar, US us, C0207Qc c0207Qc, Xn xn, String str, 5s r9, Cw cw) {
        this.A0A = dLVar;
        this.A0B = us;
        this.A0C = c0207Qc;
        this.A09 = c0207Qc.A11();
        this.A04 = c0207Qc.A1B();
        this.A0D = c0207Qc.A1A();
        this.A03 = xn;
        this.A08 = hyVar;
        this.A06 = list;
        this.A05 = str;
        this.A0E = r9;
        this.A0F = cw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.QC
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final FD A0F(ViewGroup viewGroup, int i) {
        return new FD(a6.A00(new ah(this.A0A, this.A0B, this.A03, this.A08, null, this.A04, this.A0D).A0T(this.A0F).A0O(this.A0C).A0W(), this.A0C, this.A05, this.A0E), this.A07, this.A04, this.A06.size(), this.A0A, this.A08.A21());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.QC
    /* JADX INFO: renamed from: A01, reason: from bridge method before code generation */
    public final void A0K(FD fd, int i) {
        cn cnVar = this.A06.get(i);
        fd.A0q(this.A04);
        fd.A0p(cnVar, this.A0B, this.A09, this.A0D, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.QC
    public final int A0B() {
        return this.A06.size();
    }

    public final void A0O(int i, int i2, int i3) {
        boolean needsUpdate = i != this.A00;
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        if (needsUpdate) {
            A0G();
        }
    }

    public final void A0P(eX eXVar) {
        this.A04 = eXVar;
    }
}
