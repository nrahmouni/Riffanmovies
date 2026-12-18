package com.kc.openset.ad;

import android.app.Activity;
import android.content.Context;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.BaseAdLoad;
import com.kc.openset.ad.config.AdapterType;
import com.kc.openset.ad.listener.AdLoadCacheListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class a {
    private final List<BaseAdLoad> a = new ArrayList();
    public long b;
    private AdapterType c;

    /* JADX INFO: renamed from: com.kc.openset.ad.a$a, reason: collision with other inner class name */
    @com.qihoo.SdkProtected.OSETSDK.a
    public static /* synthetic */ class C0010a {
        public static final /* synthetic */ int[] a;

        static {
            OSETSDKProtected.interface11(49);
            int[] iArr = new int[AdapterType.values().length];
            a = iArr;
            try {
                iArr[AdapterType.ADAPTER_TYPE_SPLASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AdapterType.ADAPTER_TYPE_BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AdapterType.ADAPTER_TYPE_INTERSTITIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[AdapterType.ADAPTER_TYPE_FULL_VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[AdapterType.ADAPTER_TYPE_REWARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[AdapterType.ADAPTER_TYPE_NATIVE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[AdapterType.ADAPTER_TYPE_NATIVE_VIEW.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[AdapterType.ADAPTER_TYPE_DRAW_NATIVE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[AdapterType.ADAPTER_TYPE_INTERSTITIAL_HORIZONTAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static native /* synthetic */ void $r8$lambda$CsiWWMfk6xhXNBDo2IYnDPJuvCs(a aVar, AdLoadCacheListener adLoadCacheListener, f fVar, String str);

    static {
        OSETSDKProtected.interface11(50);
    }

    private native void a(f fVar, String str, AdLoadCacheListener adLoadCacheListener);

    private native /* synthetic */ void a(AdLoadCacheListener adLoadCacheListener, f fVar, String str);

    private native String b();

    public final native void a();

    public final native void a(Activity activity, Context context, AdapterType adapterType, f fVar, AdLoadCacheListener adLoadCacheListener);

    public final native void c();
}
