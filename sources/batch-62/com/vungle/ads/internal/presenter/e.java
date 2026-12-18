package com.vungle.ads.internal.presenter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ MRAIDPresenter a;
    public final /* synthetic */ long b;

    public /* synthetic */ e(MRAIDPresenter mRAIDPresenter, long j) {
        this.a = mRAIDPresenter;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MRAIDPresenter.d(this.a, this.b);
    }
}
