package com.ironsource.mediationsdk.ads.nativead.interfaces;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface NativeAdDataInterface {

    public static class Image {
        private final Drawable a;
        private final Uri b;

        public Image(Drawable drawable, Uri uri) {
            this.a = drawable;
            this.b = uri;
        }

        public final Drawable getDrawable() {
            return this.a;
        }

        public final Uri getUri() {
            return this.b;
        }
    }

    String getAdvertiser();

    String getBody();

    String getCallToAction();

    Image getIcon();

    String getTitle();
}
