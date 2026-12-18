package com.inmobi.media;

import android.content.Context;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class O8 implements Runnable {
    public final WeakReference a;
    public final WeakReference b;

    public O8(Context context, ImageView imageView) {
        wh.p.g(context, "context");
        wh.p.g(imageView, "imageView");
        this.a = new WeakReference(context);
        this.b = new WeakReference(imageView);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = (Context) this.a.get();
        ImageView imageView = (ImageView) this.b.get();
        if (context == null || imageView == null) {
            return;
        }
        HashMap map = d9.c;
        N8.a(context, imageView);
    }
}
