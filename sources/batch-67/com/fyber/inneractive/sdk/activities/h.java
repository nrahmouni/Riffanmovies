package com.fyber.inneractive.sdk.activities;

import com.fyber.inneractive.sdk.click.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class h implements com.fyber.inneractive.sdk.click.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InneractiveInternalBrowserActivity f103a;

    public h(InneractiveInternalBrowserActivity inneractiveInternalBrowserActivity) {
        this.f103a = inneractiveInternalBrowserActivity;
    }

    public final void a(com.fyber.inneractive.sdk.click.b bVar) {
        if (bVar.a != q.FAILED) {
            InneractiveInternalBrowserActivity.a(this.f103a, bVar);
            this.f103a.finish();
        }
    }
}
