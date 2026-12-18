package com.facebook.ads.redexgen.X;

import android.os.Handler;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0361Wd {
    public float A00;
    public float A01;
    public long A02;
    public boolean A03;
    public boolean A04;
    public final Handler A05;
    public final InterfaceC0360Wc A06;

    public C0361Wd(int i, float f, long j, Handler handler, InterfaceC0360Wc interfaceC0360Wc) {
        this(i, interfaceC0360Wc, handler);
        this.A02 = j;
        this.A01 = f;
    }

    public C0361Wd(int i, InterfaceC0360Wc interfaceC0360Wc) {
        this(i, interfaceC0360Wc, new Handler());
    }

    public C0361Wd(int i, InterfaceC0360Wc interfaceC0360Wc, Handler handler) {
        this.A04 = false;
        this.A00 = i;
        this.A06 = interfaceC0360Wc;
        this.A05 = handler;
        this.A02 = 250L;
        this.A01 = 0.25f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        this.A00 -= this.A01;
        this.A06.AEn(this.A00);
        if (this.A00 <= 0.0f && !this.A03) {
            this.A03 = true;
            this.A06.ACp();
            this.A04 = false;
        }
    }

    public final boolean A04() {
        return this.A00 <= 0.0f;
    }

    public final boolean A05() {
        return this.A04;
    }

    public final boolean A06() {
        if (!A05()) {
            return false;
        }
        this.A04 = false;
        return true;
    }

    public final boolean A07() {
        if (A04() && !this.A03) {
            this.A03 = true;
            this.A06.ACp();
        }
        if (A04() || A05()) {
            return false;
        }
        this.A04 = true;
        this.A06.AEn(this.A00);
        this.A05.postDelayed(new C0178Oz(this), this.A02);
        return true;
    }
}
