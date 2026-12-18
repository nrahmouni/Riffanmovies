package com.ironsource.mediationsdk;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.a8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class e0 implements Runnable {
    public final /* synthetic */ IronSourceBannerLayout a;
    public final /* synthetic */ View b;
    public final /* synthetic */ ISBannerSize c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ FrameLayout.LayoutParams e;
    public final /* synthetic */ a8 f;

    public /* synthetic */ e0(IronSourceBannerLayout ironSourceBannerLayout, View view, ISBannerSize iSBannerSize, Context context, FrameLayout.LayoutParams layoutParams, a8 a8Var) {
        this.a = ironSourceBannerLayout;
        this.b = view;
        this.c = iSBannerSize;
        this.d = context;
        this.e = layoutParams;
        this.f = a8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.b(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
