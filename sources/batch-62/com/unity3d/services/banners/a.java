package com.unity3d.services.banners;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ BannerView a;

    public /* synthetic */ a(BannerView bannerView) {
        this.a = bannerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BannerView.a(this.a);
    }
}
