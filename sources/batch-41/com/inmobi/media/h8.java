package com.inmobi.media;

import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class h8 extends PublisherCallbacks {
    private WeakReference<InMobiNative> a;

    public h8(InMobiNative inMobiNative) {
        wh.p.g(inMobiNative, "inMobiNative");
        this.a = new WeakReference<>(inMobiNative);
    }

    public final WeakReference<InMobiNative> getNativeRef() {
        return this.a;
    }

    public void onImraidLog(String str) {
        u7 mPubListener;
        wh.p.g(str, "log");
        InMobiNative inMobiNative = this.a.get();
        if (inMobiNative == null || (mPubListener = inMobiNative.getMPubListener()) == null) {
            return;
        }
        mPubListener.a(inMobiNative, str);
    }

    public final void setNativeRef(WeakReference<InMobiNative> weakReference) {
        wh.p.g(weakReference, "<set-?>");
        this.a = weakReference;
    }
}
