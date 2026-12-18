package com.applovin.impl.sdk.utils;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f63a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ e(ImageView imageView, Bitmap bitmap) {
        this.f63a = imageView;
        this.b = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageViewUtils.c(this.f63a, this.b);
    }
}
