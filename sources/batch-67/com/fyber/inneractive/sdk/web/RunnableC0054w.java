package com.fyber.inneractive.sdk.web;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.web.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class RunnableC0054w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0055x f276a;

    public RunnableC0054w(C0055x c0055x) {
        this.f276a = c0055x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f276a.f277a.getClass();
        com.fyber.inneractive.sdk.util.r.b.post(new RunnableC0053v("Image failed to download."));
        this.f276a.f277a.a(com.fyber.inneractive.sdk.mraid.k.STORE_PICTURE, "Error downloading and saving image file.");
        IAlog.a("failed to download and save the image file.", new Object[0]);
    }
}
