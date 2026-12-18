package com.fyber.inneractive.sdk.network;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Y implements E {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;

    public Y(String str, long j) {
        this.a = str;
        this.b = j;
    }

    public final void a(Object obj, Exception exc, boolean z) {
        String str = (String) obj;
        IAlog.a("Hit Request: Hitting URL finished: %s", new Object[]{this.a});
        if (exc == null) {
            IAlog.a("Hit Request: Hitting URL response code: %s", new Object[]{str});
        } else {
            IAlog.a("Hit Request: Hitting URL failed: %s", new Object[]{exc});
        }
        IAlog.a("Hit Request: Url hit took %s millis", new Object[]{Long.valueOf(System.currentTimeMillis() - this.b)});
    }
}
