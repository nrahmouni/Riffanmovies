package com.fyber.inneractive.sdk.web;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.web.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class RunnableC0050s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f272a;

    public RunnableC0050s(I i) {
        this.f272a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            I i = this.f272a;
            if (i.V != null) {
                IAlog.a("%sunregistering orientation broadcast receiver", new Object[]{IAlog.a(i)});
                this.f272a.V.a();
            }
        } catch (IllegalArgumentException e) {
            if (e.getMessage() != null && !e.getMessage().contains("Receiver not registered")) {
                throw e;
            }
        }
        this.f272a.V = null;
    }
}
