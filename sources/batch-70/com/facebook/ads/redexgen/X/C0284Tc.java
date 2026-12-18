package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0284Tc implements InterfaceC0317Uk {
    public WeakReference<C0207Qc> A00;

    public C0284Tc(C0207Qc c0207Qc) {
        this.A00 = new WeakReference<>(c0207Qc);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0317Uk
    public final void AEW(boolean z) {
        if (this.A00.get() != null) {
            this.A00.get().A1f(z, false);
        }
    }
}
