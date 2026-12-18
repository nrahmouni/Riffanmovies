package com.kc.openset.ad;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdType;
import java.io.IOException;
import java.util.List;
import java.util.Queue;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class OSETHttpUtils {
    private static OkHttpClient b;
    private static volatile OSETHttpUtils c;
    private long a;

    @com.qihoo.SdkProtected.OSETSDK.a
    public interface ICallBack {
        void onLoadFail(String str, String str2);

        void onSuccess(b bVar);
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a implements Callback {
        public final /* synthetic */ ICallBack a;
        public final /* synthetic */ AdType b;
        public final /* synthetic */ int c;
        public final /* synthetic */ String d;

        static {
            OSETSDKProtected.interface11(42);
        }

        public a(ICallBack iCallBack, AdType adType, int i, String str) {
            this.a = iCallBack;
            this.b = adType;
            this.c = i;
            this.d = str;
        }

        public native void onFailure(Call call, IOException iOException);

        public native void onResponse(Call call, Response response);
    }

    public static native /* synthetic */ void $r8$lambda$2pTgQvrjYjsKMMqIKN35rhTchA8(OSETHttpUtils oSETHttpUtils, int i, String str, ICallBack iCallBack, AdType adType);

    /* JADX INFO: renamed from: $r8$lambda$cWFd-spgH5e5gB3-J-6mXZt7ytk, reason: not valid java name */
    public static native /* synthetic */ void m354$r8$lambda$cWFdspgH5e5gB3J6mXZt7ytk(OSETHttpUtils oSETHttpUtils, AdType adType, String str, ICallBack iCallBack, String str2);

    public static native /* synthetic */ void $r8$lambda$orFeIScvcrgLPpel8vvULmS9YIA(ICallBack iCallBack, b bVar, boolean z, String str, String str2);

    static {
        OSETSDKProtected.interface11(43);
    }

    private OSETHttpUtils() {
        b = com.od.c.a.a().b();
    }

    public static native OSETHttpUtils a();

    private native String a(AdType adType);

    private static native Queue<f> a(List<f> list, int i, int i2);

    private native Queue<c> a(List<f> list, List<f> list2, int i, String str, int i2, String str2, String str3, AdType adType);

    private native Queue<c> a(List<f> list, List<f> list2, int i, String str, String str2, String str3, AdType adType);

    private native /* synthetic */ void a(int i, String str, ICallBack iCallBack, AdType adType);

    private static native /* synthetic */ void a(ICallBack iCallBack, b bVar, boolean z, String str, String str2);

    public static native /* synthetic */ void a(OSETHttpUtils oSETHttpUtils, AdType adType, int i, String str, ICallBack iCallBack, String str2, boolean z);

    public static native /* synthetic */ void a(OSETHttpUtils oSETHttpUtils, String str, String str2, ICallBack iCallBack, AdType adType);

    private native void a(AdType adType, int i, String str, ICallBack iCallBack, String str2, boolean z);

    private native void a(AdType adType, String str, int i, ICallBack iCallBack, String str2, String str3, boolean z);

    private native /* synthetic */ void a(AdType adType, String str, ICallBack iCallBack, String str2);

    private native void a(String str, String str2, ICallBack iCallBack, AdType adType);

    public native void a(AdType adType, String str, int i, ICallBack iCallBack);

    public native void b(AdType adType, String str, int i, ICallBack iCallBack);
}
