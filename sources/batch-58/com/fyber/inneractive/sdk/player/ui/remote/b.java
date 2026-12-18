package com.fyber.inneractive.sdk.player.ui.remote;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b implements Runnable {
    public final /* synthetic */ d a;

    @Override // java.lang.Runnable
    public final void run() {
        IAlog.a("%s : remote UI load timeout task executed", new Object[]{"RemoteUIWebviewController"});
        d dVar = this.a;
        dVar.g = true;
        IAlog.a("%s : UI load timed out", new Object[]{"RemoteUIWebviewController"});
        r.b.post(dVar.l);
    }

    public b(d dVar) {
        this.a = dVar;
    }
}
