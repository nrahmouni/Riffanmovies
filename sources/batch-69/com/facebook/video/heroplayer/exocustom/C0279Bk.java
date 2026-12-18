package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.ec;
import com.facebook.ads.redexgen.X.ee;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0279Bk implements ee {
    public final /* synthetic */ C00421r A00;
    public final /* synthetic */ CountDownLatch A01;
    public final /* synthetic */ AtomicReference A02;
    public final /* synthetic */ AtomicReference A03;

    public C0279Bk(C00421r c00421r, AtomicReference atomicReference, AtomicReference atomicReference2, CountDownLatch countDownLatch) {
        this.A00 = c00421r;
        this.A03 = atomicReference;
        this.A02 = atomicReference2;
        this.A01 = countDownLatch;
    }

    public final void ACo(ec ecVar) {
        C00421r.A06(ecVar.A6v(), this.A03, this.A02);
        this.A01.countDown();
    }

    public final void ADC(Exception exc) {
        this.A02.set(exc);
        this.A01.countDown();
    }
}
