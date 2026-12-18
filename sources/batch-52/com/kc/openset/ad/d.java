package com.kc.openset.ad;

import android.app.Activity;
import android.view.ViewGroup;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.BaseAdLoad;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.listener.OSETBaseListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class d {
    private final BaseAdLoad a;

    static {
        OSETSDKProtected.interface11(146);
    }

    public d(BaseAdLoad baseAdLoad) {
        this.a = baseAdLoad;
    }

    public native void a();

    public native void a(d dVar);

    public native void a(d dVar, boolean z);

    public native boolean a(Activity activity, ViewGroup viewGroup, boolean z, OSETBaseListener oSETBaseListener);

    public native AdType b();

    public native void b(d dVar);

    public native String c();

    public native String d();

    public native long e();

    public native double f();

    public native String g();

    public native String h();

    public native boolean i();

    public native boolean j();

    public native boolean k();

    public native String toString();
}
