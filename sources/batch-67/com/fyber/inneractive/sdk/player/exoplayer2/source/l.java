package com.fyber.inneractive.sdk.player.exoplayer2.source;

import com.fyber.inneractive.sdk.player.controller.B;
import com.fyber.inneractive.sdk.player.controller.C0007f;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IOException f162a;
    public final /* synthetic */ p b;

    public l(p pVar, IOException iOException) {
        this.b = pVar;
        this.f162a = iOException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B b = this.b.e;
        IOException iOException = this.f162a;
        if (((C0007f) b.f129a.get()) != null) {
            iOException.getCause();
        }
    }
}
