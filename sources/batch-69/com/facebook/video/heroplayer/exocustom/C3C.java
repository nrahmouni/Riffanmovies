package com.facebook.video.heroplayer.exocustom;

import android.graphics.Bitmap;
import android.text.Layout;
import com.facebook.ads.redexgen.X.o2;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3C, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C3C {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public Bitmap A0C;
    public Layout.Alignment A0D;
    public Layout.Alignment A0E;
    public CharSequence A0F;
    public boolean A0G;

    public C3C() {
        this.A0F = null;
        this.A0C = null;
        this.A0E = null;
        this.A0D = null;
        this.A01 = -3.4028235E38f;
        this.A07 = Integer.MIN_VALUE;
        this.A06 = Integer.MIN_VALUE;
        this.A02 = -3.4028235E38f;
        this.A08 = Integer.MIN_VALUE;
        this.A09 = Integer.MIN_VALUE;
        this.A05 = -3.4028235E38f;
        this.A04 = -3.4028235E38f;
        this.A00 = -3.4028235E38f;
        this.A0G = false;
        this.A0B = -16777216;
        this.A0A = Integer.MIN_VALUE;
    }

    public C3C(o2 o2Var) {
        this.A0F = o2Var.A0F;
        this.A0C = o2Var.A0C;
        this.A0E = o2Var.A0E;
        this.A0D = o2Var.A0D;
        this.A01 = o2Var.A01;
        this.A07 = o2Var.A07;
        this.A06 = o2Var.A06;
        this.A02 = o2Var.A02;
        this.A08 = o2Var.A08;
        this.A09 = o2Var.A09;
        this.A05 = o2Var.A05;
        this.A04 = o2Var.A04;
        this.A00 = o2Var.A00;
        this.A0G = o2Var.A0G;
        this.A0B = o2Var.A0B;
        this.A0A = o2Var.A0A;
        this.A03 = o2Var.A03;
    }

    @Pure
    public final int A00() {
        return this.A06;
    }

    @Pure
    public final int A01() {
        return this.A08;
    }

    public final C3C A02() {
        this.A0G = false;
        return this;
    }

    public final C3C A03(float f) {
        this.A00 = f;
        return this;
    }

    public final C3C A04(float f) {
        this.A02 = f;
        return this;
    }

    public final C3C A05(float f) {
        this.A03 = f;
        return this;
    }

    public final C3C A06(float f) {
        this.A04 = f;
        return this;
    }

    public final C3C A07(float f, int i) {
        this.A01 = f;
        this.A07 = i;
        return this;
    }

    public final C3C A08(float f, int i) {
        this.A05 = f;
        this.A09 = i;
        return this;
    }

    public final C3C A09(int i) {
        this.A06 = i;
        return this;
    }

    public final C3C A0A(int i) {
        this.A08 = i;
        return this;
    }

    public final C3C A0B(int i) {
        this.A0A = i;
        return this;
    }

    public final C3C A0C(int i) {
        this.A0B = i;
        this.A0G = true;
        return this;
    }

    public final C3C A0D(Bitmap bitmap) {
        this.A0C = bitmap;
        return this;
    }

    public final C3C A0E(Layout.Alignment alignment) {
        this.A0D = alignment;
        return this;
    }

    public final C3C A0F(Layout.Alignment alignment) {
        this.A0E = alignment;
        return this;
    }

    public final C3C A0G(CharSequence charSequence) {
        this.A0F = charSequence;
        return this;
    }

    public final o2 A0H() {
        return new o2(this.A0F, this.A0E, this.A0D, this.A0C, this.A01, this.A07, this.A06, this.A02, this.A08, this.A09, this.A05, this.A04, this.A00, this.A0G, this.A0B, this.A0A, this.A03, null);
    }

    @Pure
    public final CharSequence A0I() {
        return this.A0F;
    }
}
