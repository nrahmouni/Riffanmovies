package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.ads.redexgen.X.hX;
import com.facebook.ads.redexgen.X.mA;
import com.facebook.ads.redexgen.X.mL;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01766x {
    public static final mL A0E = new mL(new Object());
    public final int A00;
    public final long A01;
    public final long A02;
    public final Timeline A03;
    public final mL A04;
    public final mL A05;
    public final mA A06;
    public final EL A07;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"}, value = "Start Stall Logging")
    public final hX A08;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"}, value = "Determine if stall is from Audio for logging")
    public final boolean A09;
    public final boolean A0A;
    public volatile long A0B;
    public volatile long A0C;
    public volatile long A0D;

    public C01766x(Timeline timeline, long j, mA mAVar, EL el) {
        this(timeline, A0E, j, -9223372036854775807L, 1, false, mAVar, el, A0E, j, j, j, hX.A09, false);
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Customized to call base constructor")
    public C01766x(Timeline timeline, mL mLVar, long j, long j2, int i, boolean z, mA mAVar, EL el, mL mLVar2, long j3, long j4, long j5) {
        this(timeline, mLVar, j, j2, i, z, mAVar, el, mLVar2, j3, j4, j5, hX.A09, false);
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Customized to add new parameters")
    public C01766x(@MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) Timeline timeline, @MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) mL mLVar, long j, long j2, int i, boolean z, mA mAVar, EL el, mL mLVar2, long j3, long j4, long j5, hX hXVar, boolean z2) {
        this.A03 = timeline;
        this.A05 = mLVar;
        this.A02 = j;
        this.A01 = j2;
        this.A0C = j;
        this.A00 = i;
        this.A0A = z;
        this.A06 = mAVar;
        this.A07 = el;
        this.A04 = mLVar2;
        this.A0B = j3;
        this.A0D = j4;
        this.A0C = j5;
        this.A08 = hXVar;
        this.A09 = z2;
    }

    public static void A00(C01766x c01766x, C01766x c01766x2) {
        c01766x2.A0C = c01766x.A0C;
        c01766x2.A0B = c01766x.A0B;
        c01766x2.A0D = c01766x.A0D;
    }

    public final C01766x A01(int i) {
        C01766x c01766x = new C01766x(this.A03, this.A05, this.A02, this.A01, i, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c01766x);
        return c01766x;
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Stall Reason Logging in Hero")
    public final C01766x A02(int i, hX hXVar, boolean z) {
        C01766x c01766x = new C01766x(this.A03, this.A05, this.A02, this.A01, i, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, hXVar, z);
        A00(this, c01766x);
        return c01766x;
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "To track Audio Stalls for Logging")
    public final C01766x A03(int i, boolean z) {
        C01766x c01766x = new C01766x(this.A03, this.A05, this.A02, this.A01, i, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, z);
        A00(this, c01766x);
        return c01766x;
    }

    public final C01766x A04(Timeline timeline) {
        C01766x c01766x = new C01766x(timeline, this.A05, this.A02, this.A01, this.A00, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c01766x);
        return c01766x;
    }

    public final C01766x A05(mL mLVar) {
        return new C01766x(this.A03, this.A05, this.A02, this.A01, this.A00, this.A0A, this.A06, this.A07, mLVar, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
    }

    public final C01766x A06(mL mLVar, long j, long j2, long j3) {
        long j4 = j2;
        Timeline timeline = this.A03;
        if (!mLVar.A00()) {
            j4 = -9223372036854775807L;
        }
        return new C01766x(timeline, mLVar, j, j4, this.A00, this.A0A, this.A06, this.A07, this.A04, this.A0B, j3, j);
    }

    public final C01766x A07(mA mAVar, EL el) {
        C01766x c01766x = new C01766x(this.A03, this.A05, this.A02, this.A01, this.A00, this.A0A, mAVar, el, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c01766x);
        return c01766x;
    }

    public final C01766x A08(boolean z) {
        C01766x c01766x = new C01766x(this.A03, this.A05, this.A02, this.A01, this.A00, z, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c01766x);
        return c01766x;
    }
}
