package com.applovin.impl.sdk.utils;

import android.net.Uri;
import android.widget.ImageView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Uri f59a;
    public final /* synthetic */ ImageView b;

    public /* synthetic */ a(Uri uri, ImageView imageView) {
        this.f59a = uri;
        this.b = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageViewUtils.b(this.f59a, this.b);
    }
}
