package com.applovin.impl.sdk.utils;

import android.net.Uri;
import android.widget.ImageView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f60a;
    public final /* synthetic */ Uri b;

    public /* synthetic */ b(ImageView imageView, Uri uri) {
        this.f60a = imageView;
        this.b = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageViewUtils.f(this.f60a, this.b);
    }
}
