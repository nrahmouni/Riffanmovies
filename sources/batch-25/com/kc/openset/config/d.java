package com.kc.openset.config;

import android.app.Application;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.listener.OSETInitListener;
import com.kc.openset.listener.OSETRequestCallback;
import java.io.IOException;
import okhttp3.Call;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@com.qihoo.SdkProtected.OSETSDK.a
final class d extends OSETSDK {
    private long a = 0L;
    private long b = 0L;
    public boolean c = false;
    private long d = 0L;

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a implements OSETRequestCallback {
        public final /* synthetic */ OSETInitListener a;
        public final /* synthetic */ String b;

        static {
            OSETSDKProtected.interface11(280);
        }

        public a(OSETInitListener oSETInitListener, String str) {
            this.a = oSETInitListener;
            this.b = str;
        }

        public native void onFailure(Call call, IOException iOException);

        public native void onResponse(String str);
    }

    static {
        OSETSDKProtected.interface11(281);
    }

    public static native /* synthetic */ long a(d dVar);

    public static native /* synthetic */ long a(d dVar, long j);

    private native void a(com.kc.openset.bean.a aVar);

    private native void a(com.kc.openset.bean.a aVar, OSETInitListener oSETInitListener);

    public static native /* synthetic */ void a(d dVar, com.kc.openset.bean.a aVar);

    public static native /* synthetic */ void a(d dVar, com.kc.openset.bean.a aVar, OSETInitListener oSETInitListener);

    public static native /* synthetic */ void a(d dVar, String str, String str2, long j);

    private native void a(String str, String str2, long j);

    private native boolean a();

    private native void b();

    public native int getVersionCode();

    public native String getVersionName();

    public native void init(Application application, String str, OSETInitListener oSETInitListener);

    public native OSETSDK setUserId(String str);
}
