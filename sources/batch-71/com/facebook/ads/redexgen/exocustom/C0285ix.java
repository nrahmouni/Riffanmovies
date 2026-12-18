package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.31;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.4t;
import com.facebook.ads.redexgen.X.4w;
import com.facebook.ads.redexgen.X.7S;
import com.facebook.ads.redexgen.X.Ln;
import com.facebook.ads.redexgen.X.Lw;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ix, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0285ix implements 4w {
    public static String[] A08 = {"FmqEYLEjOBovlIuvu7xTusZ6GIuR3pge", "QeU0DUuOAkxor0HSqOzEAO6P6r4bp110", "WNDsEfwHyCZVTn6rYNycLV5FNYvDeUGR", "", "9kl6sBOZXnbWpCxdvxnR8wYz13jzyZGc", "QdIGCZBZzwjOBdbigrYBFiKU6cV", "ZYM92CzuhlmQLmzBChoRToTytAMTrYW0", "W1yocJmlBB3ILJesLtmFt5l7ilHzoTT3"};
    public int A00;
    public int A01;
    public 4t A02;
    public 4w A04;
    public Ln A05;
    public boolean A07;
    public 4w A03 = new C0388nh();
    public Lw A06 = Lw.A00;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final 7S A5A() {
        return A01(this.A04 != null ? this.A04.A5A() : null, this.A00, this.A01);
    }

    private 7S A01(InterfaceC0392nl interfaceC0392nl, int i, int i2) {
        C0286iy c0286iyA59;
        Ln ln = (Ln) 3M.A01(this.A05);
        if (this.A07 || interfaceC0392nl == null) {
            c0286iyA59 = null;
        } else if (this.A02 != null) {
            4t r4 = this.A02;
            String[] strArr = A08;
            if (strArr[6].charAt(29) == strArr[7].charAt(29)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "BsDku37cs2h0edzjFuAGMntAOCTwp5qB";
            strArr2[1] = "0s0KxP1bBIf3QxkhX8XEl0TpXhOFUtvY";
            c0286iyA59 = r4.A59();
        } else {
            c0286iyA59 = new C0287iz().A00(ln).A59();
        }
        return new 7S(ln, interfaceC0392nl, this.A03.A5A(), c0286iyA59, this.A06, i, null, i2, null, null);
    }

    public final 31 A02() {
        return null;
    }

    public final C0285ix A03(int i) {
        this.A00 = i;
        return this;
    }

    public final C0285ix A04(4w r1) {
        this.A03 = r1;
        return this;
    }

    public final C0285ix A05(4w r1) {
        this.A04 = r1;
        return this;
    }

    public final C0285ix A06(Ln ln) {
        this.A05 = ln;
        return this;
    }

    public final 7S A07() {
        return A01(this.A04 != null ? this.A04.A5A() : null, this.A00 | 1, -1000);
    }
}
