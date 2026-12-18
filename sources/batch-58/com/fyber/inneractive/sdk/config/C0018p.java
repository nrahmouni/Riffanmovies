package com.fyber.inneractive.sdk.config;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0018p implements com.fyber.inneractive.sdk.network.E {
    public final /* synthetic */ C0020s a;

    public C0018p(C0020s c0020s) {
        this.a = c0020s;
    }

    public final void a(Object obj, Exception exc, boolean z) {
        C0017o c0017o = (C0017o) obj;
        if (c0017o != null) {
            C0020s c0020s = this.a;
            if (c0017o.equals(c0020s.b)) {
                return;
            }
            c0020s.d = true;
            c0020s.b = c0017o;
            com.fyber.inneractive.sdk.util.r.a.execute(new RunnableC0019q(c0020s));
        }
    }
}
