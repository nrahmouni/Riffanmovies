package com.kc.openset;

import android.content.Context;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.bean.e;
import com.kc.openset.listener.OSETRequestCallback;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b {
    private static final MediaType a;

    @com.qihoo.SdkProtected.OSETSDK.a
    public class a implements Callback {
        public final /* synthetic */ OnServiceRewardListener a;

        static {
            OSETSDKProtected.interface11(218);
        }

        public a(OnServiceRewardListener onServiceRewardListener) {
            this.a = onServiceRewardListener;
        }

        public native void onFailure(Call call, IOException iOException);

        public native void onResponse(Call call, Response response) throws IOException;
    }

    /* JADX INFO: renamed from: com.kc.openset.b$b, reason: collision with other inner class name */
    @com.qihoo.SdkProtected.OSETSDK.a
    public class C0005b implements Callback {
        public final /* synthetic */ OnVerifyResultListener a;

        static {
            OSETSDKProtected.interface11(219);
        }

        public C0005b(OnVerifyResultListener onVerifyResultListener) {
            this.a = onVerifyResultListener;
        }

        public native void onFailure(Call call, IOException iOException);

        public native void onResponse(Call call, Response response) throws IOException;
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public class c implements Callback {
        public final /* synthetic */ OSETRequestCallback a;

        public static native /* synthetic */ void $r8$lambda$kHpD4zI77HZoIFIRhiUbFUbdudQ(OSETRequestCallback oSETRequestCallback, String str);

        static {
            OSETSDKProtected.interface11(221);
        }

        public c(OSETRequestCallback oSETRequestCallback) {
            this.a = oSETRequestCallback;
        }

        private static native /* synthetic */ void a(OSETRequestCallback oSETRequestCallback, String str);

        public native void onFailure(Call call, IOException iOException);

        public native void onResponse(Call call, Response response) throws IOException;
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public class d implements Callback {
        public final /* synthetic */ String a;

        static {
            OSETSDKProtected.interface11(222);
        }

        public d(String str) {
            this.a = str;
        }

        public native void onFailure(Call call, IOException iOException);

        public native void onResponse(Call call, Response response) throws IOException;
    }

    static {
        OSETSDKProtected.interface11(223);
        a = MediaType.parse(OSETSDKProtected.getString2(364));
    }

    private static native OkHttpClient a();

    private static native RequestBody a(String str);

    public static native void a(Context context, OSETRequestCallback oSETRequestCallback);

    public static native void a(Context context, String str, String str2, String str3, String str4, String str5);

    public static native void a(e eVar, OnServiceRewardListener onServiceRewardListener);

    @Deprecated
    public static native void a(String str, String str2, String str3, String str4, OnVerifyResultListener onVerifyResultListener);

    public static native void a(String str, String str2, String str3, String str4, String str5);
}
