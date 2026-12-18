package com.fyber.inneractive.sdk.flow;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class K extends CountDownTimer {
    public final /* synthetic */ N a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(N n, long j) {
        super(j, 1000L);
        this.a = n;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        K k = this.a.v;
        if (k != null) {
            k.cancel();
        }
        this.a.d(false);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        int i = ((int) j) / 1000;
        com.fyber.inneractive.sdk.interfaces.e eVar = this.a.k;
        if (eVar != null) {
            eVar.updateCloseCountdown(i);
        }
    }
}
