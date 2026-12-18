package com.applovin.impl.sdk.utils;

import android.net.Uri;
import android.widget.ImageView;
import com.applovin.impl.sdk.k;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f61a;
    public final /* synthetic */ k b;
    public final /* synthetic */ ImageView c;
    public final /* synthetic */ Uri d;

    public /* synthetic */ c(String str, k kVar, ImageView imageView, Uri uri) {
        this.f61a = str;
        this.b = kVar;
        this.c = imageView;
        this.d = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageViewUtils.e(this.f61a, this.b, this.c, this.d);
    }
}
