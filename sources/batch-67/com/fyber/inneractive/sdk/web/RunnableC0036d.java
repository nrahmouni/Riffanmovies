package com.fyber.inneractive.sdk.web;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.web.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class RunnableC0036d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0041i f262a;

    public RunnableC0036d(j0 j0Var) {
        this.f262a = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0041i abstractC0041i = this.f262a;
        if (abstractC0041i.k) {
            IAlog.a("No user web action detected for : %s blocking.", new Object[]{abstractC0041i.l});
            AbstractC0041i abstractC0041i2 = this.f262a;
            String strC = abstractC0041i2.l.c();
            String strA = this.f262a.l.a();
            k0 k0Var = abstractC0041i2.g;
            if (k0Var != null) {
                k0Var.a(strC, strA);
            }
            IAlog.d("AD_AUTO_CLICK_DETECTED", new Object[0]);
            this.f262a.l.b();
            this.f262a.i();
        } else {
            IAlog.a("User web action detected for: %s", new Object[]{abstractC0041i.l});
            this.f262a.l.d();
        }
        this.f262a.l = null;
    }
}
