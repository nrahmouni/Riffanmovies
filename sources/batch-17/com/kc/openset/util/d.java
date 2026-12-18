package com.kc.openset.util;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import com.jiagu.sdk.OSETSDKProtected;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class d {

    @com.qihoo.SdkProtected.OSETSDK.a
    public static class a {
        private String a;
        private String b;
        private Drawable c;
        private String d;
        private String e;
        private int f;
        private int g;
        private int h;
        private boolean i;

        static {
            OSETSDKProtected.interface11(317);
        }

        public a(String str, String str2, Drawable drawable, String str3, String str4, int i, int i2, int i3, boolean z) {
            a(str2);
            a(drawable);
            b(str);
            c(str3);
            d(str4);
            c(i);
            a(i2);
            b(i3);
            a(z);
        }

        public native Drawable a();

        public native void a(int i);

        public native void a(Drawable drawable);

        public native void a(String str);

        public native void a(boolean z);

        public native int b();

        public native void b(int i);

        public native void b(String str);

        public native String c();

        public native void c(int i);

        public native void c(String str);

        public native String d();

        public native void d(String str);

        public native String e();

        public native int f();

        public native int g();

        public native String h();

        public native boolean i();

        public native String toString();
    }

    static {
        OSETSDKProtected.interface11(318);
    }

    public static native a a(PackageManager packageManager, PackageInfo packageInfo);

    public static native List<a> a(Application application);
}
