package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.FyberDiscovery;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.events.RedirectEvent;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class BrandSafetyUtils {
    private static final float A = 0.2f;
    private static final float B = 0.2f;
    private static int H = 0;
    private static int I = 0;
    static final String a = ".jpg";
    static final String b = ".txt";
    static final String c = "unknown";
    static final String d = "com.appsaholic";
    static final int e = 1000;
    static final int f = 500;
    public static final int g = 86400000;
    public static final int h = 20000;
    public static final int i = 5000;
    public static final String j = "INTER";
    public static final String k = "REWARDED";
    public static final String l = "APPOPEN";
    public static final String m = "BANNER";
    public static final String n = "LEADER";
    public static final String o = "MREC";
    public static final String p = "NATIVE";
    private static final String q = "BrandSafetyUtils";
    private static final Set<String> s;
    private static final Set<String> t;
    private static final int v = 100;
    private static final int w = 0;
    private static final int x = 8947848;
    private static final float y = 0.2f;
    private static final float z = 0.2f;
    private static final List<Integer> u = new LinkedList();
    private static m C = null;
    private static RedirectDetails D = null;
    private static String E = null;
    private static String F = null;
    private static final ExecutorService G = Executors.newSingleThreadExecutor();
    private static final String INTERSTITIAL_ACTIVITIES = "Y29tLnZ1bmdsZS5wdWJsaXNoZXIuRmxleFZpZXdBZEFjdGl2aXR5fGNvbS5pbm1vYmkuYWRzLnJlbmRlcmluZy5Jbk1vYmlBZEFjdGl2aXR5fGNvbS52dW5nbGUucHVibGlzaGVyLlZpZGVvRnVsbFNjcmVlbkFkQWN0aXZpdHl8Y29tLmJ5dGVkYW5jZS5zZGsub3BlbmFkc2RrLmFjdGl2aXR5LlRURnVsbFNjcmVlblZpZGVvQWN0aXZpdHl8Y29tLmdvb2dsZS5hZHMuQWRBY3Rpdml0eXxjb20uc21hYXRvLnNkay5pbnRlcnN0aXRpYWwudmlldy5JbnRlcnN0aXRpYWxBZEFjdGl2aXR5fGNvbS51bml0eTNkLmFkcy5hZHVuaXQuQWRVbml0QWN0aXZpdHl8Y29tLmFwcGxvdmluLmFkdmlldy5BcHBMb3ZpbkludGVyc3RpdGlhbEFjdGl2aXR5fGNvbS5tYnJpZGdlLm1zZGsucmV3YXJkLnBsYXllci5NQlJld2FyZFZpZGVvQWN0aXZpdHl8Y29tLmJ5dGVkYW5jZS5zZGsub3BlbmFkc2RrLmFjdGl2aXR5LlRUUmV3YXJkVmlkZW9BY3Rpdml0eXxjb20udW5pdHkzZC5hZHMuYW5kcm9pZC52aWV3LlVuaXR5QWRzRnVsbHNjcmVlbkFjdGl2aXR5fGNvbS5tYnJpZGdlLm1zZGsuaW50ZXJhY3RpdmVhZHMuYWN0aXZpdHkuSW50ZXJhY3RpdmVTaG93QWN0aXZpdHl8Y29tLnNtYWF0by5zZGsucmV3YXJkZWQudmlldy5SZXdhcmRlZEludGVyc3RpdGlhbEFkQWN0aXZpdHl8Y29tLnZ1bmdsZS53YXJyZW4udWkuVnVuZ2xlQWN0aXZpdHl8Y29tLnVuaXR5M2Quc2VydmljZXMuYWRzLmFkdW5pdC5BZFVuaXRTb2Z0d2FyZUFjdGl2aXR5fGNvbS52dW5nbGUucHVibGlzaGVyLk1yYWlkRnVsbFNjcmVlbkFkQWN0aXZpdHl8Y29tLmdvb2dsZS5hbmRyb2lkLmdtcy5hZHMuQWRBY3Rpdml0eXxjb20ubW9sb2NvLnNkay54ZW5vc3Muc2RrZGV2a2l0LmFuZHJvaWQuYWRyZW5kZXJlci5pbnRlcm5hbC5tcmFpZC5NcmFpZEFjdGl2aXR5fGNvbS5zbWFhdG8uc2RrLmludGVyc3RpdGlhbC5JbnRlcnN0aXRpYWxBZEFjdGl2aXR5fGNvbS51bml0eTNkLnNlcnZpY2VzLmFkcy5hZHVuaXQuQWRVbml0QWN0aXZpdHl8Y29tLmFwcGxvdmluLmltcGwuYWR2aWV3LkFwcExvdmluT3JpZW50YXRpb25Bd2FyZUludGVyc3RpdGlhbEFjdGl2aXR5fGNvbS5taW50ZWdyYWwubXNkay5yZXdhcmQucGxheWVyLk1UR1Jld2FyZFZpZGVvQWN0aXZpdHl8Y29tLmJ5dGVkYW5jZS5zZGsub3BlbmFkc2RrLmFjdGl2aXR5LlRUQXBwT3BlbkFkQWN0aXZpdHl8Y29tLmJ5dGVkYW5jZS5zZGsub3BlbmFkc2RrLmFjdGl2aXR5LlRURnVsbFNjcmVlbkV4cHJlc3NWaWRlb0FjdGl2aXR5fGNvbS5hcHBsb3Zpbi5hZHZpZXcuQXBwTG92aW5GdWxsc2NyZWVuVGhlbWVkQWN0aXZpdHl8Y29tLm1vbG9jby5zZGsueGVub3NzLnNka2RldmtpdC5hbmRyb2lkLmFkcmVuZGVyZXIuaW50ZXJuYWwuc3RhdGljcmVuZGVyZXIuU3RhdGljQWRBY3Rpdml0eXxjb20udW5pdHkzZC5hZHMuYWR1bml0LkFkVW5pdFNvZnR3YXJlQWN0aXZpdHl8Y29tLmlyb25zb3VyY2Uuc2RrLmNvbnRyb2xsZXIuSW50ZXJzdGl0aWFsQWN0aXZpdHl8Y29tLmFkY29sb255LnNkay5BZENvbG9ueUFkVmlld0FjdGl2aXR5fGNvbS5taW50ZWdyYWwubXNkay5pbnRlcnN0aXRpYWwudmlldy5NVEdJbnRlcnN0aXRpYWxBY3Rpdml0eXxjb20ubWJyaWRnZS5tc2RrLmludGVyc3RpdGlhbC52aWV3Lk1CSW50ZXJzdGl0aWFsQWN0aXZpdHl8Y29tLm1pbnRlZ3JhbC5tc2RrLmludGVyYWN0aXZlYWRzLmFjdGl2aXR5LkludGVyYWN0aXZlU2hvd0FjdGl2aXR5fGNvbS5ieXRlZGFuY2Uuc2RrLm9wZW5hZHNkay5hY3Rpdml0eS5UVFJld2FyZEV4cHJlc3NWaWRlb0FjdGl2aXR5fGNvbS52dW5nbGUucHVibGlzaGVyLkZ1bGxTY3JlZW5BZEFjdGl2aXR5fGNvbS5zdXBlcnNvbmljYWRzLnNkay5jb250cm9sbGVyLkludGVyc3RpdGlhbEFjdGl2aXR5fGNvbS5zbWFhdG8uc2RrLnJld2FyZGVkLndpZGdldC5SZXdhcmRlZEludGVyc3RpdGlhbEFkQWN0aXZpdHl8Y29tLmFwcGxvdmluLmFkdmlldy5BcHBMb3ZpbkZ1bGxzY3JlZW5BY3Rpdml0eXxjb20uZnliZXIuaW5uZXJhY3RpdmUuc2RrLmFjdGl2aXRpZXMuSW5uZXJhY3RpdmVGdWxsc2NyZWVuQWRBY3Rpdml0eXxjb20udnVuZ2xlLndhcnJlbi51aS5WdW5nbGVGbGV4Vmlld0FjdGl2aXR5fGNvbS5zdXBlcnNvbmljYWRzLnNkay5jb250cm9sbGVyLkNvbnRyb2xsZXJBY3Rpdml0eXxjb20udnVuZ2xlLmFkcy5pbnRlcm5hbC51aS5WdW5nbGVBY3Rpdml0eXxjb20uaXJvbnNvdXJjZS5zZGsuY29udHJvbGxlci5Db250cm9sbGVyQWN0aXZpdHl8Y29tLm1vbG9jby5zZGsueGVub3NzLnNka2RldmtpdC5hbmRyb2lkLmFkcmVuZGVyZXIuaW50ZXJuYWwudmFzdC5WYXN0QWN0aXZpdHl8Y29tLmFkY29sb255LnNkay5BZENvbG9ueUludGVyc3RpdGlhbEFjdGl2aXR5fGNvbS5maXZlX2NvcnAuYWQuQWRBY3Rpdml0eQ";
    private static final Set<String> r = new HashSet(Arrays.asList(new String(Base64.decode(INTERSTITIAL_ACTIVITIES, 0)).split("\\|")));

    public enum AdType {
        INTERSTITIAL,
        MREC,
        BANNER,
        NATIVE
    }

    public enum ScreenShotOrientation {
        NOT_INITIALIZED,
        PORTRAIT,
        LANDSCAPE
    }

    public enum ScreenshotValidity {
        VALID,
        UNIFORMITY_BLACK,
        UNIFORMITY_VERY_HIGH,
        UNIFORMITY_HIGH,
        UNIFORMITY_GRAY,
        NOT_SUITABLE_FOR_DASHBOARD
    }

    static {
        Logger.d(q, "BrandSafetyUtils initialized with " + r + ",  INTERSTITIAL_ACTIVITIES=" + INTERSTITIAL_ACTIVITIES);
        s = new HashSet(Arrays.asList(new String(Base64.decode("Y29tLmJ5dGVkYW5jZS5zZGsub3BlbmFkc2RrLmFjdGl2aXR5LlRUTGFuZGluZ1BhZ2VBY3Rpdml0eXxjb20uZnliZXIuaW5uZXJhY3RpdmUuc2RrLmFjdGl2aXRpZXMuSW5uZXJhY3RpdmVJbnRlcm5hbEJyb3dzZXJBY3Rpdml0eXxjb20uYnl0ZWRhbmNlLnNkay5vcGVuYWRzZGsuYWN0aXZpdHkuVFRQbGF5YWJsZUxhbmRpbmdQYWdlQWN0aXZpdHl8Y29tLmlyb25zb3VyY2Uuc2RrLmNvbnRyb2xsZXIuT3BlblVybEFjdGl2aXR5", 0)).split("\\|")));
        Logger.d(q, "BrandSafetyUtils initialized with " + s + ",  INTERNAL_BROWSER_ACTIVITIES=" + INTERSTITIAL_ACTIVITIES);
        t = new HashSet();
        H = 0;
        I = 0;
    }

    public static void a(String str) {
        s.add(str);
    }

    public static BrandSafetyEvent.AdFormatType a(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("ad_format");
            if (m.equals(string) || n.equals(string)) {
                return BrandSafetyEvent.AdFormatType.c;
            }
            if (o.equals(string)) {
                return BrandSafetyEvent.AdFormatType.e;
            }
            if (k.equals(string)) {
                return BrandSafetyEvent.AdFormatType.b;
            }
            if (j.equals(string)) {
                return BrandSafetyEvent.AdFormatType.a;
            }
            if (l.equals(string)) {
                return BrandSafetyEvent.AdFormatType.f;
            }
            if (p.equals(string)) {
                return BrandSafetyEvent.AdFormatType.g;
            }
        }
        return null;
    }

    public static BrandSafetyEvent.AdFormatType a(AdType adType) {
        if (adType != null) {
            switch (adType) {
                case INTERSTITIAL:
                    return BrandSafetyEvent.AdFormatType.a;
                case BANNER:
                    return BrandSafetyEvent.AdFormatType.c;
                case MREC:
                    return BrandSafetyEvent.AdFormatType.e;
                case NATIVE:
                    return BrandSafetyEvent.AdFormatType.g;
            }
        }
        return null;
    }

    public static AdType b(String str) {
        if (str != null) {
            return a(BrandSafetyEvent.AdFormatType.valueOf(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: com.safedk.android.analytics.brandsafety.BrandSafetyUtils$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] b = new int[BrandSafetyEvent.AdFormatType.values().length];

        static {
            try {
                b[BrandSafetyEvent.AdFormatType.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                b[BrandSafetyEvent.AdFormatType.b.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                b[BrandSafetyEvent.AdFormatType.f.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                b[BrandSafetyEvent.AdFormatType.c.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                b[BrandSafetyEvent.AdFormatType.d.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                b[BrandSafetyEvent.AdFormatType.e.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                b[BrandSafetyEvent.AdFormatType.g.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            a = new int[AdType.values().length];
            try {
                a[AdType.INTERSTITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError e8) {
            }
            try {
                a[AdType.BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError e9) {
            }
            try {
                a[AdType.MREC.ordinal()] = 3;
            } catch (NoSuchFieldError e10) {
            }
            try {
                a[AdType.NATIVE.ordinal()] = 4;
            } catch (NoSuchFieldError e11) {
            }
        }
    }

    public static AdType a(BrandSafetyEvent.AdFormatType adFormatType) {
        if (adFormatType != null) {
            switch (AnonymousClass6.b[adFormatType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    return AdType.INTERSTITIAL;
                case 4:
                case 5:
                    return AdType.BANNER;
                case 6:
                    return AdType.MREC;
                case 7:
                    return AdType.NATIVE;
            }
        }
        return null;
    }

    static class c implements FilenameFilter {
        c() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File dir, String name) {
            return name.endsWith(BrandSafetyUtils.a);
        }
    }

    static class b implements FilenameFilter {
        private String a;

        public b(String str) {
            this.a = null;
            this.a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File dir, String name) {
            return name.contains(this.a);
        }
    }

    public static void detectAdClick(Intent intent, String sdkPackageName) {
        a(intent, sdkPackageName, false);
    }

    public static void a(final Intent intent, final String str, final boolean z2) {
        if (SafeDK.getInstance() != null && SafeDK.getInstance().o()) {
            Logger.d(q, "detect ad click invoked, sdk=" + str);
            if (com.safedk.android.utils.k.c()) {
                G.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BrandSafetyUtils.c(intent, str, z2);
                    }
                });
            } else {
                c(intent, str, z2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Intent intent, String str, boolean z2) {
        Uri uri;
        String str2;
        String string;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String mainSdkPackage = SdksMapping.getMainSdkPackage(str);
            Logger.d(q, "detect ad click started, current timestamp (elapsed)=" + jElapsedRealtime + ", sdk=" + mainSdkPackage + ", intent=" + com.safedk.android.utils.k.a(intent) + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            if (SafeDK.getInstance().r()) {
                Logger.d(q, "detect ad click - should monitor");
                if (intent != null) {
                    Intent intent2 = (Intent) intent.clone();
                    Logger.d(q, "detect ad click - intent cloned");
                    int iF = SafeDK.getInstance().f();
                    Logger.d(q, "detect ad click - redirect click timeout is " + iF);
                    Uri data = intent2.getData();
                    String strA = a(mainSdkPackage, intent2);
                    if (strA != null) {
                        Logger.d(q, "detect ad click - uri extracted from intent extras");
                        uri = Uri.parse(strA);
                    } else {
                        uri = data;
                    }
                    String str3 = null;
                    if (uri == null) {
                        str2 = null;
                    } else {
                        String string2 = uri.toString();
                        try {
                            if (com.safedk.android.utils.k.w(uri.toString())) {
                                Logger.d(q, "detect ad click - Uri is a store url: " + uri);
                                string = uri.toString();
                            } else {
                                URL url = new URL(uri.toString());
                                Logger.d(q, "detect ad click - Uri is a standard url: " + url);
                                string = url.toString();
                            }
                            str3 = string;
                            str2 = string2;
                        } catch (MalformedURLException e2) {
                            Logger.d(q, "detect ad click - Uri is not a valid url: " + uri);
                            str2 = string2;
                        }
                    }
                    String strB = b(mainSdkPackage, intent2);
                    u uVarA = DetectTouchUtils.a(mainSdkPackage);
                    long jLongValue = uVarA == null ? 0L : uVarA.a.longValue();
                    long jLongValue2 = uVarA == null ? 0L : uVarA.b.longValue();
                    String str4 = uVarA == null ? null : uVarA.c;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (("android.intent.action.VIEW".equals(intent2.getAction()) || intent2.getAction() == null) && str3 != null) {
                        Logger.d(q, "detect ad click - has URL, intentUrl: " + str3);
                        AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(mainSdkPackage);
                        if (adNetworkDiscoveryH != null && adNetworkDiscoveryH.e(str3)) {
                            Logger.d(q, "detect ad click - url should be ignored (by discovery class), skipping");
                            return;
                        }
                        if (!a(intent)) {
                            Logger.d(q, "detect ad click - not handled (yet)");
                            Activity foregroundActivity = com.safedk.android.internal.b.getInstance().getForegroundActivity();
                            StatsCollector statsCollectorC = StatsCollector.c();
                            if (foregroundActivity != null && statsCollectorC != null) {
                                Logger.d(q, "detect ad click - has foreground");
                                InterstitialFinder interstitialFinderY = SafeDK.getInstance().y();
                                n nVarD = interstitialFinderY != null ? interstitialFinderY.d(foregroundActivity) : null;
                                boolean z3 = false;
                                if (SafeDK.getInstance().z() != null && SafeDK.getInstance().z().i(str4)) {
                                    z3 = true;
                                }
                                if (interstitialFinderY != null && nVarD != null && !z3) {
                                    Logger.d(q, "detect ad click - has interstitial");
                                    boolean zD = nVarD.d();
                                    Logger.d(q, "detect ad click - clicked " + zD);
                                    Logger.d(q, "detect ad click - last touch event(elapsed): " + jLongValue + " last touch event(current time millis): " + jLongValue2 + ", activityAddress=" + a(foregroundActivity.getClass().getName(), true));
                                    if (jElapsedRealtime2 - jLongValue < 20000 && interstitialFinderY.a(str3, mainSdkPackage, str4)) {
                                        if (str4 != null) {
                                            ImpressionLog.a[] aVarArr = new ImpressionLog.a[2];
                                            aVarArr[0] = new ImpressionLog.a(FyberDiscovery.d, str3);
                                            aVarArr[1] = new ImpressionLog.a("cuo", z2 ? "customtab" : "external");
                                            com.safedk.android.analytics.brandsafety.b.a(str4, "clk", aVarArr);
                                        } else {
                                            n nVarD2 = interstitialFinderY.d(foregroundActivity);
                                            ImpressionLog.a[] aVarArr2 = new ImpressionLog.a[2];
                                            aVarArr2[0] = new ImpressionLog.a(FyberDiscovery.d, str3);
                                            aVarArr2[1] = new ImpressionLog.a("cuo", z2 ? "customtab" : "external");
                                            nVarD2.a("clk", aVarArr2);
                                        }
                                    }
                                    String strA2 = t.a(mainSdkPackage, jLongValue);
                                    boolean z4 = true;
                                    if (SafeDK.b() && statsCollectorC.a(mainSdkPackage, strA2)) {
                                        z4 = false;
                                    } else {
                                        Logger.d(q, "Reporter thread not initialized or stats collector instance is null or redirect info does not exist, skipping");
                                    }
                                    Logger.d(q, "detect ad click - should handle click " + z4);
                                    if (z4) {
                                        Logger.d(q, "detect ad click - current elapsed realtime: " + jElapsedRealtime2 + ", activity last touched: " + jLongValue + ", diff: " + (jElapsedRealtime2 - jLongValue) + ", isClicked: " + zD);
                                        if ((jLongValue == 0 || jElapsedRealtime2 - jLongValue > iF) && !zD) {
                                            Logger.d(q, "detect ad click - redirect");
                                            a(mainSdkPackage, jElapsedRealtime, jLongValue2, o(mainSdkPackage) ? "suspected_store_kit" : "external", str3, foregroundActivity.getClass().getName());
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                Logger.d(q, "detect ad click - no interstitial");
                                a(mainSdkPackage, str2, strB, z2 ? "customtab" : null);
                                if (jElapsedRealtime2 - jLongValue < 20000) {
                                    Logger.d(q, "detect ad click - updating click URL. address : " + str4);
                                    for (com.safedk.android.analytics.brandsafety.a aVar : Arrays.asList(SafeDK.getInstance().z(), SafeDK.getInstance().B())) {
                                        if (aVar != null && aVar.a(str3, mainSdkPackage, str4) && str4 != null) {
                                            ImpressionLog.a[] aVarArr3 = new ImpressionLog.a[2];
                                            aVarArr3[0] = new ImpressionLog.a(FyberDiscovery.d, str3);
                                            aVarArr3[1] = new ImpressionLog.a("cuo", z2 ? "customtab" : "normal");
                                            com.safedk.android.analytics.brandsafety.b.a(str4, "clk", aVarArr3);
                                        }
                                    }
                                }
                                String strA3 = t.a(mainSdkPackage, jLongValue);
                                Logger.d(q, "detect ad click - last touch event(elapsed): " + jLongValue + ", last touch event(current time millis): " + jLongValue2 + ", redirectInfoKey: " + strA3);
                                Logger.d(q, "detect ad click - current elapsed realtime: " + jElapsedRealtime2 + ", last touch event(elapsed): " + jLongValue + ", diff: " + (jElapsedRealtime2 - jLongValue));
                                if (SafeDK.b() && !statsCollectorC.a(mainSdkPackage, strA3) && (jLongValue == 0 || jElapsedRealtime2 - jLongValue > iF)) {
                                    a(mainSdkPackage, jElapsedRealtime, jLongValue2, o(mainSdkPackage) ? "suspected_store_kit" : "external", str3, foregroundActivity.getClass().getName());
                                    return;
                                } else {
                                    Logger.d(q, "Reporter thread not initialized or stats collector instance is null or redirect info does not exist, skipping");
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    Logger.d(q, "detect ad click - Intent doesn't have url");
                    Activity foregroundActivity2 = com.safedk.android.internal.b.getInstance().getForegroundActivity();
                    if (foregroundActivity2 != null) {
                        if (!a(intent)) {
                            a(mainSdkPackage, str2, strB, z2 ? "customtab" : null);
                            if (g(foregroundActivity2.getClass().getName())) {
                                Logger.d(q, "detect ad click - current elapsed realtime: " + jElapsedRealtime2 + ", webview last touched: " + jLongValue + ", diff: " + (jElapsedRealtime2 - jLongValue));
                                if (jLongValue == 0 || jElapsedRealtime2 - jLongValue > iF) {
                                    Logger.d(q, "detect ad click - Redirecting through ad");
                                    a(mainSdkPackage, jElapsedRealtime, jLongValue2, o(mainSdkPackage) ? "suspected_store_kit" : "internal", str3, foregroundActivity2.getClass().getName());
                                    return;
                                }
                                return;
                            }
                            Logger.d(q, "detect ad click - activity " + foregroundActivity2.getClass().getName() + " is not in the redirect tracked activities, ignoring");
                            return;
                        }
                        return;
                    }
                    Logger.d(q, "detect ad click - current foreground activity is null");
                }
            }
        } catch (Throwable th) {
            Logger.d(q, "error in detect ad click", th);
            new CrashReporter().caughtException(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.StringBuilder] */
    private static String a(String str, Intent intent) {
        AdNetworkDiscovery adNetworkDiscoveryH;
        Logger.d(q, "Attempting to extract url from intent extra, sdkPackageName is " + str + ", intent : " + com.safedk.android.utils.k.a(intent));
        ?? string = 0;
        ?? r0 = 0;
        if (intent == null) {
            return null;
        }
        try {
            if (intent.getExtras() == null || (adNetworkDiscoveryH = CreativeInfoManager.h(str)) == null) {
                return null;
            }
            List<String> listG = adNetworkDiscoveryH.g();
            Iterator<String> it = listG.iterator();
            ?? r1 = listG;
            while (true) {
                try {
                    r1 = r0;
                    if (!it.hasNext()) {
                        return r1;
                    }
                    String next = it.next();
                    Logger.d(q, "looking for url in intent extra with name : " + next);
                    string = intent.getExtras().getString(next);
                    if (string != 0) {
                        Logger.d(q, "found url in intent : " + string);
                        return string;
                    }
                    r0 = string;
                    r1 = r1;
                } catch (Throwable th) {
                    string = r1;
                }
            }
        } catch (Throwable th2) {
        }
        Logger.e(q, "Exception when attempting to extract url from intent extra");
        return string;
    }

    private static String b(String str, Intent intent) {
        AdNetworkDiscovery adNetworkDiscoveryH;
        Logger.d(q, "Attempting to extract expanded ad webview address from intent extra, sdkPackageName is " + str + ", intent: " + com.safedk.android.utils.k.a(intent));
        if (intent == null) {
            return null;
        }
        try {
            if (intent.getExtras() == null || (adNetworkDiscoveryH = CreativeInfoManager.h(str)) == null) {
                return null;
            }
            return adNetworkDiscoveryH.a(intent.getExtras());
        } catch (Throwable th) {
            Logger.e(q, "Exception when attempting to extract expanded ad webview address from intent extra");
            return null;
        }
    }

    public static void detectAdClick(final Uri uri, final String sdkPackageName) {
        if (com.safedk.android.utils.k.c()) {
            G.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.2
                @Override // java.lang.Runnable
                public void run() {
                    BrandSafetyUtils.b(uri, sdkPackageName);
                }
            });
        } else {
            b(uri, sdkPackageName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Uri uri, String str) {
        RedirectDetails redirectDetailsH;
        Logger.d(q, "detect ad click Uri invoked, sdk=" + str + ", url = " + uri.toString() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(uri);
        if ("com.inmobi".equals(str) && SafeDK.P()) {
            u uVarA = DetectTouchUtils.a(str);
            long jLongValue = uVarA == null ? 0L : uVarA.a.longValue();
            if ((jLongValue == 0 || SystemClock.elapsedRealtime() - jLongValue > ((long) SafeDK.getInstance().f())) && ((redirectDetailsH = h()) == null || redirectDetailsH.g == null || !redirectDetailsH.g.equals(uri.toString()))) {
                try {
                    throw new Exception("redirect potential source");
                } catch (Exception e2) {
                    Logger.d(q, "detect ad click, redirect potential source", e2);
                }
            }
        }
        a(intent, str, true);
    }

    private static boolean a(Intent intent) {
        int iIdentityHashCode = System.identityHashCode(intent);
        if (u.contains(Integer.valueOf(iIdentityHashCode))) {
            Logger.d(q, "mark intent as handled found " + iIdentityHashCode);
            return true;
        }
        if (u.size() >= 100) {
            Logger.d(q, "mark intent as handled > MAX events");
            u.remove(0);
        }
        Logger.d(q, "mark intent as handled add " + iIdentityHashCode);
        u.add(Integer.valueOf(iIdentityHashCode));
        return false;
    }

    public static void a(String str, String str2, WebView webView) {
        InterstitialFinder interstitialFinderY;
        try {
            Logger.d(q, "attach loaded url to detected click started, sdk=" + str + ", url=" + str2 + ", webview=" + webView.toString() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            SafeDK safeDK = SafeDK.getInstance();
            if (!SafeDK.Y() || safeDK == null || str2 == null) {
                Logger.d(q, "attach loaded url to detected click loaded url is empty or app not initialized yet, skipping.");
                return;
            }
            if (str2.equals("about:blank") || str2.equals("About:blank")) {
                Logger.d(q, "url is blank, skipping");
                return;
            }
            AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(str);
            if (adNetworkDiscoveryH != null && adNetworkDiscoveryH.e(str2)) {
                Logger.d(q, "url should be ignored (by discovery class), skipping");
                return;
            }
            if ((str2.startsWith("http://") || str2.startsWith("https://")) && (interstitialFinderY = SafeDK.getInstance().y()) != null) {
                interstitialFinderY.b(str2, str, a(webView));
            }
            if (SafeDK.b() && StatsCollector.c() != null) {
                ConcurrentHashMap<String, StatsEvent> concurrentHashMapA = StatsCollector.c().a(StatsCollector.EventType.redirect);
                Iterator<String> it = concurrentHashMapA.keySet().iterator();
                while (it.hasNext()) {
                    RedirectEvent redirectEvent = (RedirectEvent) concurrentHashMapA.get(it.next());
                    if (redirectEvent.i().equals(str) && redirectEvent.d() == null) {
                        Logger.d(q, "Attaching url to url-less redirect event. event = " + redirectEvent.toString() + ", url = " + str2);
                        redirectEvent.a(str2);
                    }
                }
                return;
            }
            Logger.d(q, "Reporter thread not initialized or stats collector instance is null, skipping");
        } catch (Throwable th) {
            Logger.e(q, "failed to attach url to detected click (internal browser)", th);
        }
    }

    static String a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(byteArray, 0, byteArray.length);
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (NoSuchAlgorithmException e2) {
            Logger.e(q, "Failed to get hash value for bitmap", e2);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ea */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v14, types: [android.graphics.Bitmap] */
    static String a(Bitmap bitmap, AdType adType, String str, String str2, String str3, ScreenShotOrientation screenShotOrientation) throws Throwable {
        Throwable th;
        Throwable th2;
        String strA = a(adType, str, str2, str3, screenShotOrientation);
        if (new File(strA).exists()) {
            new File(strA).delete();
            Logger.d(q, "found existing file, deleted : " + strA);
        }
        ?? fileOutputStream = q;
        Logger.d(q, "Saving image to file: " + strA);
        ?? r2 = 0;
        try {
            try {
                Logger.d(q, "Saving screenshot to file " + strA);
                ?? CreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), false);
                fileOutputStream = new FileOutputStream(strA);
                if (fileOutputStream != 0) {
                    try {
                        CreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    } catch (Throwable th3) {
                        th2 = th3;
                        Logger.e(q, "Failed to save screenshot to file, error : " + th2.getMessage(), th2);
                        if (fileOutputStream == 0) {
                            return "";
                        }
                        try {
                            fileOutputStream.close();
                            return "";
                        } catch (IOException e2) {
                            Logger.e(q, "Failed to save screenshot to file (fos close) , error : " + e2.getMessage(), e2);
                            return "";
                        }
                    }
                }
                if (fileOutputStream == 0) {
                    return strA;
                }
                try {
                    fileOutputStream.close();
                    return strA;
                } catch (IOException e3) {
                    Logger.e(q, "Failed to save screenshot to file (fos close) , error : " + e3.getMessage(), e3);
                    return "";
                }
            } catch (Throwable th4) {
                th = th4;
                r2 = fileOutputStream;
                if (r2 != 0) {
                    try {
                        r2.close();
                    } catch (IOException e4) {
                        Logger.e(q, "Failed to save screenshot to file (fos close) , error : " + e4.getMessage(), e4);
                        return "";
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            if (r2 != 0) {
                try {
                    r2.close();
                } catch (IOException e5) {
                    Logger.e(q, "Failed to save screenshot to file (fos close) , error : " + e5.getMessage(), e5);
                    return "";
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0054 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.FileOutputStream] */
    static void a(String str, AdType adType, String str2, String str3, String str4, ScreenShotOrientation screenShotOrientation) throws Throwable {
        Throwable th;
        Throwable th2;
        if (str == null) {
            return;
        }
        String strReplace = a(adType, str2, str3, str4, screenShotOrientation).replace(a, b);
        ?? fileOutputStream = q;
        Logger.d(q, "Saving ad text to file: " + strReplace);
        try {
            try {
                fileOutputStream = new FileOutputStream(strReplace);
                try {
                    fileOutputStream.write(str.getBytes());
                    fileOutputStream.close();
                    if (fileOutputStream != 0) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    Logger.e(q, "Failed to save ad text to file", th);
                    if (fileOutputStream != 0) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                        }
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                if (fileOutputStream != 0) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e4) {
                    }
                }
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = 0;
        }
    }

    public static String a(String str, boolean z2) {
        String str2;
        try {
            if (str == null) {
                Logger.d(q, "Parameter name 'activityName' cannot be null");
                str2 = null;
            } else {
                String[] strArrSplit = str.split("@");
                str2 = strArrSplit.length > 1 ? strArrSplit[z2 ? (char) 1 : (char) 0] : "";
            }
            return str2;
        } catch (Throwable th) {
            Logger.e(q, "Failed to get activity address for " + str, th);
            return "";
        }
    }

    static long c(String str) {
        try {
            return new File(str).length();
        } catch (Throwable th) {
            Logger.e(q, "Failed to create new file for screenshot", th);
            return 0L;
        }
    }

    static synchronized void d(String str) {
        if (str != null) {
            Logger.d(q, "remove ad files started, filepath " + str + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            if (new File(str).exists()) {
                if (!new File(str).delete()) {
                    Logger.d(q, "remove ad files failed to delete file " + str);
                } else {
                    Logger.d(q, "remove ad files deleted file " + str);
                }
            } else {
                Logger.d(q, "remove ad files filePath does not exist. file=" + str);
            }
            File file = new File(str.replace(a, b));
            if (file.exists()) {
                Logger.d(q, "remove ad files deleting file " + file.getAbsolutePath());
                if (!file.delete()) {
                    Logger.d(q, "remove ad files failed to delete file " + file.getAbsolutePath());
                }
            }
        }
    }

    static synchronized void a(AdType adType, String str) {
        synchronized (BrandSafetyUtils.class) {
            Logger.d(q, "remove all ad files started, adType = " + adType.name() + " , impression = " + str + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            if (str.contains("_")) {
                String str2 = str.split("_")[1];
                File dir = SafeDK.getInstance().l().getDir("SafeDK_" + adType, 0);
                Logger.d(q, "remove all ad files impressionId = " + str2);
                File[] fileArrListFiles = dir.listFiles(new b(str2));
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    for (File file : fileArrListFiles) {
                        Logger.d(q, "remove all ad files deleting file for impression " + str2 + " : " + file.getAbsolutePath());
                        d(file.getAbsolutePath());
                    }
                }
            }
        }
    }

    public static String a(Class cls) {
        return e(cls.getName());
    }

    public static String e(String str) {
        if (str != null) {
            return r(str) ? "com.google.ads" : SdksMapping.getSdkPackageByClass(str);
        }
        return null;
    }

    public static String b(Class cls) {
        String name = cls.getName();
        String strE = e(name);
        if (strE == null) {
            strE = name;
        }
        Logger.v(q, "SDK package for class " + name + " is " + strE);
        return strE == null ? c : strE;
    }

    public static boolean f(String str) {
        return r(str) || SdksMapping.getSdkPackageByClass(str) != null;
    }

    private static boolean r(String str) {
        return str.startsWith("maps.bi.f") || str.startsWith("avu") || str.startsWith("com.google.android.gms.ads");
    }

    public static a a(String str, Bitmap bitmap) {
        return a(str, bitmap, 1000, AdType.INTERSTITIAL);
    }

    public static a b(String str, Bitmap bitmap) {
        return a(str, bitmap, f, AdType.BANNER);
    }

    private static a a(String str, Bitmap bitmap, int i2, AdType adType) {
        int i3;
        a aVar = new a();
        Random random = new Random();
        HashMap map = new HashMap();
        float fA = CreativeInfoManager.a(str, AdNetworkConfiguration.f, 0.2f);
        float fA2 = CreativeInfoManager.a(str, AdNetworkConfiguration.g, 0.2f);
        float fA3 = CreativeInfoManager.a(str, AdNetworkConfiguration.h, 0.2f);
        float fA4 = CreativeInfoManager.a(str, AdNetworkConfiguration.i, 0.2f);
        Logger.d(q, "scanBitmap started, sdkPackage = " + str + ", adType = " + adType.name() + " bitmap scan : margins are : top " + fA + " , right " + fA2 + ", left " + fA3 + ", right " + fA4 + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        int width = bitmap.getWidth();
        int i4 = (int) (fA3 * width);
        int i5 = (int) (width - (fA2 * width));
        int height = bitmap.getHeight();
        int i6 = (int) (fA * height);
        int i7 = (int) (height - (height * fA4));
        for (int i8 = 0; i8 < i2; i8++) {
            int pixel = 16777215 & bitmap.getPixel(random.nextInt(i5 - i4) + i4, random.nextInt(i7 - i6) + i6);
            Integer num = (Integer) map.get(Integer.valueOf(pixel));
            if (num == null) {
                map.put(Integer.valueOf(pixel), 1);
            } else {
                map.put(Integer.valueOf(pixel), Integer.valueOf(num.intValue() + 1));
            }
        }
        int iIntValue = 0;
        Iterator it = map.values().iterator();
        while (true) {
            i3 = iIntValue;
            if (!it.hasNext()) {
                break;
            }
            iIntValue = ((Integer) it.next()).intValue();
            if (iIntValue > i3) {
                aVar.a(iIntValue);
            } else {
                iIntValue = i3;
            }
        }
        if (map.get(0) != null && ((Integer) map.get(0)) != null) {
            int iIntValue2 = (((Integer) map.get(0)).intValue() * 100) / i2;
            Logger.d(q, "bitmap scan : Black Pixel Percentage is " + iIntValue2 + " (" + map.get(0) + "/" + i2 + ")");
            aVar.b(iIntValue2);
        }
        if (map.get(Integer.valueOf(x)) != null && ((Integer) map.get(Integer.valueOf(x))) != null) {
            int iIntValue3 = (((Integer) map.get(Integer.valueOf(x))).intValue() * 100) / i2;
            Logger.d(q, "bitmap scan : Grey Pixel Percentage is " + iIntValue3 + " (" + map.get(Integer.valueOf(x)) + "/" + i2 + ")");
            aVar.c(iIntValue3);
        }
        Logger.v(q, "bitmap scan : maxPixelValue = " + i3);
        if (CreativeInfoManager.a(str, AdNetworkConfiguration.j, false)) {
            aVar.a(a((Map<Integer, Integer>) map));
        }
        return aVar;
    }

    private static boolean a(Map<Integer, Integer> map) {
        Iterator<Integer> it = map.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (Color.red(iIntValue) != Color.blue(iIntValue) || Color.blue(iIntValue) != Color.green(iIntValue)) {
                Logger.d(q, "Image is not Greyscale");
                return false;
            }
        }
        Logger.d(q, "Image is Greyscale");
        return true;
    }

    public static boolean a(int i2) {
        return a(i2, 1000, SafeDK.getInstance().G());
    }

    public static boolean b(int i2) {
        return a(i2, f, SafeDK.getInstance().T());
    }

    public static boolean c(int i2) {
        return a(i2, f, SafeDK.getInstance().T());
    }

    private static boolean a(int i2, int i3, float f2) {
        Logger.d(q, "isScreenshotEnough Max Uniform Pixel Percentage to Stop Sampling is " + f2);
        return ((float) i2) < (f2 / 100.0f) * ((float) i3);
    }

    public static ScreenshotValidity a(String str, a aVar) {
        return a(str, aVar, 1000, CreativeInfoManager.a(str, AdNetworkConfiguration.F, SafeDK.getInstance().H()));
    }

    public static ScreenshotValidity b(String str, a aVar) {
        return a(str, aVar, f, SafeDK.getInstance().U());
    }

    public static ScreenshotValidity c(String str, a aVar) {
        return a(str, aVar, f, SafeDK.getInstance().U());
    }

    public static ScreenshotValidity a(String str, a aVar, int i2, float f2) {
        Logger.d(q, "screenshot validity check started, number of samples: " + i2 + ", BitmapScanResult: " + aVar);
        if (aVar.b() > 98) {
            Logger.d(q, "screenshot validity check, black pixel percentage is above threshold, image is black (not valid)");
            return ScreenshotValidity.UNIFORMITY_BLACK;
        }
        int iA = (aVar.a() * 100) / i2;
        if (iA > 98) {
            Logger.d(q, "screenshot validity check, uniform pixel count is " + iA + "% => above threshold, image is uniform (not valid)");
            return ScreenshotValidity.UNIFORMITY_VERY_HIGH;
        }
        if (iA > f2) {
            Logger.d(q, "screenshot validity check, uniformity check : Screenshot max color pixel count is above uniformity threshold, image is not valid (result = " + iA + "%)");
            return ScreenshotValidity.UNIFORMITY_HIGH;
        }
        if (aVar.b() > 10 && aVar.c() > 10) {
            Logger.d(q, "screenshot validity check, black pixel percentage is " + aVar.b() + "% , grey pixel percentage is " + aVar.c() + "%, => above threshold, image is not valid");
            return ScreenshotValidity.UNIFORMITY_GRAY;
        }
        if (aVar.c() > 50) {
            Logger.d(q, "screenshot validity check, black pixel percentage is " + aVar.b() + "%  => above threshold, image is not valid");
            return ScreenshotValidity.UNIFORMITY_GRAY;
        }
        if (CreativeInfoManager.a(str, AdNetworkConfiguration.j, false)) {
            if (aVar.d()) {
                Logger.d(q, "screenshot validity check, Screenshot is NSFD");
                return ScreenshotValidity.NOT_SUITABLE_FOR_DASHBOARD;
            }
            Logger.d(q, "screenshot validity check, Screenshot is NOT NSFD");
        }
        return ScreenshotValidity.VALID;
    }

    public static String a(AdType adType, String str, String str2, String str3, ScreenShotOrientation screenShotOrientation) {
        String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(str2);
        Logger.d(q, "getFileName Sdk UUID is " + sdkUUIDByPackage + " for sdk " + str2);
        return SafeDK.getInstance().l().getDir("SafeDK_" + adType, 0) + File.separator + str + "_" + sdkUUIDByPackage + "_" + str3 + "_" + screenShotOrientation.name().toLowerCase() + a;
    }

    public static boolean c(Class cls) {
        return g(cls.getName());
    }

    public static boolean g(String str) {
        Logger.d(q, "Redirect detection interstitial activity check started, Activity name : " + str + ", result : " + s.contains(str) + ", redirectDetectionInterstitialActivities= " + s);
        return s.contains(str);
    }

    public static boolean d(Class cls) {
        return h(cls.getName());
    }

    public static boolean h(String str) {
        Logger.d(q, "Interstitial activity check started, Activity name : " + str + ", result : " + r.contains(str) + ", interstitialActivities= " + r);
        return r.contains(str);
    }

    public static String i(String str) {
        for (String str2 : r) {
            if (str.startsWith(str2)) {
                return str2;
            }
        }
        return "";
    }

    public static void j(String str) {
        Logger.d(q, "addInterstitialActivity started name=" + str);
        r.add(str);
    }

    public static void k(String str) {
        Logger.d(q, "removeInterstitialActivity started name=" + str);
        r.remove(str);
    }

    public static int b(AdType adType) {
        try {
            Logger.d(q, "get image count by ad type started, adType = " + adType.name() + " : " + adType);
            File dir = SafeDK.getInstance().l().getDir("SafeDK_" + adType, 0);
            File[] fileArrListFiles = dir.listFiles();
            String str = "";
            for (File file : fileArrListFiles) {
                str = str + ", " + file.getName();
            }
            Logger.d(q, "get image count by ad type all files in " + dir.getName() + " : " + str);
            Logger.d(q, "get image count by ad type returned " + fileArrListFiles.length + " for adType " + adType.name());
            return fileArrListFiles.length;
        } catch (Throwable th) {
            Logger.d(q, "get image count by ad type  error :  " + th.getMessage(), th);
            return -1;
        }
    }

    public static List<d> c(AdType adType) {
        ScreenShotOrientation screenShotOrientationValueOf;
        ArrayList arrayList = new ArrayList();
        try {
            Logger.d(q, "Restoring " + adType + " images for upload, isOnUiThread = " + com.safedk.android.utils.k.c());
            File[] fileArrListFiles = SafeDK.getInstance().l().getDir("SafeDK_" + adType, 0).listFiles(new c());
            if (fileArrListFiles != null) {
                Logger.d(q, "Found " + fileArrListFiles.length + " candidate images for upload");
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    Logger.d(q, "Checking file " + name);
                    String absolutePath = file.getAbsolutePath();
                    File file2 = new File(absolutePath.replace(a, b));
                    Logger.d(q, "Deleting file " + file.getAbsolutePath());
                    file.delete();
                    if (file2.exists()) {
                        file2.delete();
                    }
                    String[] strArrSplit = name.replace(a, "").split("_");
                    if (strArrSplit.length == 4) {
                        String str = strArrSplit[0];
                        String sdkPackageByPackageUUID = strArrSplit[1];
                        Logger.d(q, "sdk = " + strArrSplit[1]);
                        if (SdksMapping.getSdkPackageByPackageUUID(strArrSplit[1]) != null) {
                            sdkPackageByPackageUUID = SdksMapping.getSdkPackageByPackageUUID(strArrSplit[1]);
                            Logger.d(q, "sdk value replaced : " + sdkPackageByPackageUUID);
                        }
                        String str2 = strArrSplit[2];
                        try {
                            screenShotOrientationValueOf = ScreenShotOrientation.valueOf(strArrSplit[3].toUpperCase());
                        } catch (IllegalArgumentException e2) {
                            screenShotOrientationValueOf = ScreenShotOrientation.NOT_INITIALIZED;
                        }
                        Logger.d(q, "Restore image for upload: " + absolutePath);
                        arrayList.add(new d(str, sdkPackageByPackageUUID, str2, screenShotOrientationValueOf, absolutePath, null));
                    }
                }
            }
        } catch (Throwable th) {
            Logger.d(q, "Error while restoring ads for upload", th);
            new CrashReporter().caughtException(th);
        }
        return arrayList;
    }

    private static void j() {
        DisplayMetrics displayMetrics = SafeDK.getInstance().l().getResources().getDisplayMetrics();
        I = displayMetrics.heightPixels;
        H = displayMetrics.widthPixels;
    }

    static int a() {
        if (H == 0) {
            j();
        }
        return H;
    }

    static int b() {
        if (I == 0) {
            j();
        }
        return I;
    }

    static ScreenShotOrientation c() {
        DisplayMetrics displayMetrics = SafeDK.getInstance().l().getResources().getDisplayMetrics();
        return displayMetrics.heightPixels > displayMetrics.widthPixels ? ScreenShotOrientation.PORTRAIT : ScreenShotOrientation.LANDSCAPE;
    }

    static ScreenShotOrientation b(Bitmap bitmap) {
        if (bitmap == null) {
            return ScreenShotOrientation.NOT_INITIALIZED;
        }
        return bitmap.getHeight() > bitmap.getWidth() ? ScreenShotOrientation.PORTRAIT : ScreenShotOrientation.LANDSCAPE;
    }

    public static String l(String str) {
        if (str != null) {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length > 1) {
                return strArrSplit[1];
            }
        }
        return "";
    }

    public static String a(Object obj) {
        if (obj == null) {
            return null;
        }
        return Integer.toHexString(obj.hashCode());
    }

    public static class d {
        String a;
        String b;
        String c;
        ScreenShotOrientation d;
        String e;
        String f;

        public d(String str, String str2, String str3, ScreenShotOrientation screenShotOrientation, String str4, String str5) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = screenShotOrientation;
            this.e = str4;
            this.f = str5;
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }

        public String c() {
            return this.c;
        }

        public ScreenShotOrientation d() {
            return this.d;
        }

        public String e() {
            return this.e;
        }

        public String f() {
            return this.f;
        }
    }

    private static void a(String str, long j2, long j3, String str2, String str3, String str4) {
        try {
            Logger.d(q, "Report click url with no impression to server starting, sdkPackageName=" + str + ", url=" + str3 + ", currentForegroundActivityName=" + str4 + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            if (!SafeDK.Y()) {
                Logger.d(q, "Max not initialized, this is not a Max mediated App.");
            }
            if (!e.a(str)) {
                Logger.d(q, "Redirect reporting not supported for Sdk " + str + ", report will not be sent");
                return;
            }
            if (str3 != null) {
                Uri uri = Uri.parse(str3);
                if (uri.getScheme() != null && uri.getHost() != null) {
                    if (e.a(str, str3)) {
                        Logger.d(q, "Ignoring this intent as it was already reported , sdkPackageName=" + str + " ,intentUrl=" + str);
                        return;
                    }
                    RedirectEvent redirectEvent = new RedirectEvent(str, str3, str2, str4, j2, j3);
                    redirectEvent.a(p.a().b());
                    if (SafeDK.b()) {
                        StatsCollector.c().a(redirectEvent);
                    } else {
                        Logger.d(q, "Reporter thread not initialized or stats collector instance is null, skipping");
                    }
                }
            }
        } catch (Throwable th) {
            Logger.e(q, "Exception during attempt to create redirect event", th);
        }
    }

    private static class e {
        private static final String a = "SdkUrlRedirectManager";
        private static Map<String, Long> b = new HashMap();
        private static int c = 1000;

        private e() {
        }

        private static String b(String str, String str2) {
            return str + "_" + str2;
        }

        private static boolean c(String str, String str2) {
            Logger.d(a, "Check : does timestamp exist for Sdk and url ?  sdkPackageName=" + str + ", url=" + str2 + " , result = " + b.containsKey(b(str, str2)));
            return b.containsKey(b(str, str2));
        }

        private static long d(String str, String str2) {
            Logger.d(a, "getting latest timestamp for Sdk and url started. sdkPackageName=" + str + ", url=" + str2);
            if (c(str, str2)) {
                return b.get(b(str, str2)).longValue();
            }
            return 0L;
        }

        public static boolean a(String str, String str2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            a();
            long jD = d(str, str2);
            Logger.d(a, "Checking if we should ignore the redirect instance sdkPackageName=" + str + ", url=" + str2 + ", timestamp=" + jCurrentTimeMillis + ",System.currentTimeMillis()=" + System.currentTimeMillis() + ", latestTimestamp=" + jD + ", diff=" + (System.currentTimeMillis() - jD));
            if (jD != 0 && System.currentTimeMillis() - jD < c) {
                Logger.d(a, "should ignore this redirect.");
                return true;
            }
            a(str, str2, jCurrentTimeMillis);
            return false;
        }

        private static void a(String str, String str2, long j) {
            Logger.d(a, "Update latest timestamp for Sdk and url started. sdkPackageName=" + str + ", url=" + str2);
            b.put(b(str, str2), Long.valueOf(j));
            Logger.d(a, "timestamps : " + b.toString());
        }

        private static void a() {
            Logger.d(a, "Clear data started, (" + b.size() + ") : " + b.toString());
            ArrayList<String> arrayList = new ArrayList();
            for (String str : b.keySet()) {
                Logger.d(a, "Clear System.currentTimeMillis()-sdkAndUrlToTimestamp.get(key)=" + (System.currentTimeMillis() - b.get(str).longValue()));
                if (System.currentTimeMillis() - b.get(str).longValue() > c) {
                    Logger.d(a, "Added key for removal : " + str);
                    arrayList.add(str);
                }
            }
            if (arrayList.size() > 0) {
                for (String str2 : arrayList) {
                    Logger.d(a, "Removing key " + str2);
                    b.remove(str2);
                }
            }
            Logger.d(a, "Clear data finished, Items (" + b.size() + ") : " + b.toString());
        }

        public static boolean a(String str) {
            String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(str);
            if (sdkUUIDByPackage != null && sdkUUIDByPackage.length() > 0 && SdksMapping.getRedirectSupportedSdks() != null) {
                Logger.d(a, "sdk=" + str + ", sdkUid=" + sdkUUIDByPackage + ", supported ? " + SdksMapping.getRedirectSupportedSdks().contains(sdkUUIDByPackage));
                return SdksMapping.getRedirectSupportedSdks().contains(sdkUUIDByPackage);
            }
            Logger.d(a, "Cannot determine if sdk is redirect detection supported, sdk=" + str);
            return false;
        }
    }

    public static void m(String str) {
        Logger.d(q, "adding to redirect current open fullscreen ad collection. sdk = " + str + ", redirectDetectionCurrentInterstitialBySdk = " + t.toString());
        t.add(str);
    }

    public static void n(String str) {
        Logger.d(q, "removing from redirect current open fullscreen ad collection. sdk = " + str + ", redirectDetectionCurrentInterstitialBySdk = " + t.toString());
        t.remove(str);
    }

    public static boolean o(String str) {
        Logger.d(q, "checking if there is a redirect current open fullscreen ad in collection. sdk = " + str + ", result is " + t.contains(str) + ", redirectDetectionCurrentInterstitialBySdk = " + t.toString());
        return t.contains(str);
    }

    public static class a {
        private static final String a = "BitmapScanResult";
        private int b;
        private int c;
        private int d;
        private boolean e = false;

        public int a() {
            return this.b;
        }

        public void a(int i) {
            this.b = i;
        }

        public int b() {
            return this.c;
        }

        public void b(int i) {
            Logger.d(a, "setBlackPixelPercentage : " + i);
            this.c = i;
        }

        public int c() {
            return this.d;
        }

        public void c(int i) {
            Logger.d(a, "setGreyPixelPercentage : " + i);
            this.d = i;
        }

        public boolean d() {
            return this.c > 50 && this.e;
        }

        public void a(boolean z) {
            this.e = z;
        }

        public String toString() {
            return "{MaxPixelCount = " + this.b + ", BlackPixelPercentage = " + this.c + "%, GreyPixelPercentage = " + this.d + "%}";
        }
    }

    public static String p(String str) {
        byte[] bArr = new byte[0];
        if (new File(str).exists()) {
            byte[] bArr2 = new byte[0];
            try {
                return new BigInteger(1, MessageDigest.getInstance("MD5").digest(a(new File(str)))).toString(16);
            } catch (NoSuchAlgorithmException e2) {
                throw new RuntimeException(e2);
            }
        }
        return "";
    }

    public static String a(byte[] bArr) {
        byte[] bArr2 = new byte[0];
        try {
            return new BigInteger(1, MessageDigest.getInstance("MD5").digest(bArr)).toString(16);
        } catch (NoSuchAlgorithmException e2) {
            return "";
        }
    }

    private static byte[] a(File file) {
        byte[] bArr = new byte[100];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            while (true) {
                int i2 = bufferedInputStream.read(bArr);
                if (i2 != -1) {
                    byteArrayOutputStream.write(bArr, 0, i2);
                } else {
                    bufferedInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (Exception e2) {
            Logger.d(q, "Exception reading file : " + e2.getMessage(), e2);
            return null;
        }
    }

    public static void onMraidOpen(String sdkPackageName, String urlJsonString, Object obj, String originatedMethod) {
        String strOptString;
        Logger.d(q, "on mraid open, sdk: " + sdkPackageName + ", urlJsonString: " + urlJsonString + ", object: " + obj + ", originated method: " + originatedMethod);
        if (obj != null && urlJsonString != null) {
            try {
                strOptString = new JSONObject(urlJsonString).optString(FyberDiscovery.d);
            } catch (JSONException e2) {
                Logger.d(q, "on mraid open, failed to get url from: " + urlJsonString);
                strOptString = null;
            }
            for (Field field : obj.getClass().getFields()) {
                try {
                    if (field.get(obj) instanceof WebView) {
                        onMraidOpen(sdkPackageName, null, strOptString, (WebView) field.get(obj), originatedMethod);
                    }
                } catch (IllegalAccessException e3) {
                    Logger.d(q, "on mraid open, failed to get webview from: " + obj);
                }
            }
        }
    }

    public static void onMraidExpand(String sdkPackageName, String urlJsonString, Object obj, String originatedMethod) {
        String strOptString;
        Logger.d(q, "on mraid expand, sdk: " + sdkPackageName + ", urlJsonString: " + urlJsonString + ", object: " + obj + ", originated method: " + originatedMethod);
        if (obj != null && urlJsonString != null) {
            try {
                strOptString = new JSONObject(urlJsonString).optString(FyberDiscovery.d);
            } catch (JSONException e2) {
                Logger.d(q, "on mraid expand, failed to get url from: " + urlJsonString);
                strOptString = null;
            }
            for (Field field : obj.getClass().getFields()) {
                try {
                    if (field.get(obj) instanceof WebView) {
                        onMraidExpand(sdkPackageName, null, strOptString, (WebView) field.get(obj), originatedMethod);
                    }
                } catch (IllegalAccessException e3) {
                    Logger.d(q, "on mraid expand, failed to get webview from: " + obj);
                }
            }
        }
    }

    public static void onMraidOpen(final String sdkPackageName, String str, final String url, final WebView view, final String originatedMethod) {
        Logger.d(q, "on mraid open, sdk: " + sdkPackageName + ", str: " + str + ", url: " + url + ", webview: " + view + ", originated method: " + originatedMethod);
        if (sdkPackageName != null && url != null) {
            G.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        BrandSafetyUtils.a(sdkPackageName, view, url, RedirectDetails.RedirectType.a, originatedMethod);
                    } catch (Throwable th) {
                        Logger.e(BrandSafetyUtils.q, "exception while handling mraid open", th);
                    }
                }
            });
        }
    }

    public static void onMraidExpand(final String sdkPackageName, String str, final String url, final WebView view, final String originatedMethod) {
        Logger.d(q, "on mraid expand, sdk: " + sdkPackageName + ", str: " + str + ", url: " + url + ", webview: " + view + ", originated method: " + originatedMethod);
        if (sdkPackageName != null) {
            G.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        BrandSafetyUtils.a(sdkPackageName, view, url, RedirectDetails.RedirectType.b, originatedMethod);
                    } catch (Throwable th) {
                        Logger.e(BrandSafetyUtils.q, "exception while handling mraid expand", th);
                    }
                }
            });
        }
    }

    public static boolean a(String str, WebView webView) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strA = a(webView);
        u uVarA = DetectTouchUtils.a(str, strA);
        long jLongValue = uVarA == null ? 0L : uVarA.a.longValue();
        boolean z2 = jElapsedRealtime - jLongValue < 20000;
        Logger.d(q, "is ad clicked recently - for package: " + str + " and view address: " + strA + " returned: " + z2 + "last touch event: " + jLongValue + " vs current: " + jElapsedRealtime);
        return z2;
    }

    public static void onShouldOverrideUrlLoading(final String sdkPackageName, final WebView view, final String url, boolean ret) {
        Logger.d(q, "on should override url loading, sdk: " + sdkPackageName + ", webview: " + view + ", url: " + url + ", ret: " + ret);
        CreativeInfoManager.a(sdkPackageName, view, url);
        final String strA = a(view);
        if (CreativeInfoManager.a(sdkPackageName, AdNetworkConfiguration.aw, false)) {
            Logger.d(q, "on should override url loading - ignoring the call because there is another way to handle this calls");
            return;
        }
        if (ret && sdkPackageName != null && view != null && url != null) {
            G.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h(sdkPackageName);
                        if (adNetworkDiscoveryH != null) {
                            RedirectDetails.RedirectType redirectTypeF = adNetworkDiscoveryH.f(url);
                            String strG = adNetworkDiscoveryH.g(url);
                            Logger.d(BrandSafetyUtils.q, "on should override url loading: target url is: " + strG + " redirect type is: " + redirectTypeF);
                            if (redirectTypeF != null) {
                                Logger.d(BrandSafetyUtils.q, "on should override url loading: webView's ancestors are: " + com.safedk.android.analytics.brandsafety.b.a(view));
                                BrandSafetyUtils.a(sdkPackageName, view, strG, redirectTypeF, "shouldOverrideUrlLoading");
                                if (BrandSafetyUtils.a(sdkPackageName, view)) {
                                    Logger.d(BrandSafetyUtils.q, "on should override url loading, updating click URL. address : " + strA);
                                    for (com.safedk.android.analytics.brandsafety.a aVar : Arrays.asList(SafeDK.getInstance().z(), SafeDK.getInstance().B())) {
                                        if (aVar != null && aVar.a(strG, sdkPackageName, strA)) {
                                            com.safedk.android.analytics.brandsafety.b.a(strA, "clk", new ImpressionLog.a[]{new ImpressionLog.a(FyberDiscovery.d, strG), new ImpressionLog.a("cuo", "internal")});
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            Logger.d(BrandSafetyUtils.q, "on should override url loading, ignore redirect, sdk: " + sdkPackageName + ", webview: " + view + ", url: " + url);
                        }
                    } catch (Throwable th) {
                        Logger.e(BrandSafetyUtils.q, "exception while handling should override url loading", th);
                    }
                }
            });
        } else if (!ret) {
            com.safedk.android.analytics.brandsafety.b.a(strA, "wnr", new ImpressionLog.a[]{new ImpressionLog.a("api", "so"), new ImpressionLog.a(FyberDiscovery.d, url), new ImpressionLog.a("dec", "allow")});
        }
    }

    public static void onShouldOverrideUrlLoadingWithHeaders(String sdkPackageName, WebView view, WebResourceRequest webResourceRequest, boolean ret) {
        Logger.d(q, "onShouldOverrideUrlLoadingWithHeaders started with: " + sdkPackageName + " and view: " + view + " request: " + webResourceRequest + " and ret: " + ret);
        if (Build.VERSION.SDK_INT >= 21) {
            onShouldOverrideUrlLoading(sdkPackageName, view, webResourceRequest.getUrl().toString(), ret);
        }
    }

    public static synchronized void a(String str, WebView webView, String str2, RedirectDetails.RedirectType redirectType, String str3) {
        synchronized (BrandSafetyUtils.class) {
            SafeDK safeDK = SafeDK.getInstance();
            if (SafeDK.Y() && safeDK != null) {
                String strReplaceAll = str2 != null ? str2.replaceAll("/$", "") : null;
                if (SafeDK.P() && E != null && str2 != null && !E.equals(str2) && !E.equals(strReplaceAll)) {
                    Logger.d(q, "ignore redirect indication, sdk: " + str + ", url: " + str2);
                    E = null;
                } else {
                    AdType adTypeA = com.safedk.android.analytics.brandsafety.b.a(str, webView);
                    if (adTypeA != AdType.INTERSTITIAL) {
                        l();
                        D = new RedirectDetails(str, adTypeA, redirectType, webView != null ? a(webView) : null, str2, str3, D != null ? D : null);
                        Logger.d(q, "handle redirect: last redirect - " + D);
                        e();
                    } else {
                        Logger.d(q, "handle redirect, ignore interstitial redirect, sdk: " + str + ", url: " + str2);
                    }
                }
            } else {
                Logger.d(q, "handle redirect, Max/SafeDK not initialized, skipping. ");
            }
        }
    }

    public static synchronized void a(String str, String str2, String str3, String str4) {
        synchronized (BrandSafetyUtils.class) {
            String mainSdkPackage = SdksMapping.getMainSdkPackage(str);
            String strReplaceAll = str2 != null ? str2.replaceAll("/$", "") : null;
            if (SafeDK.P() && F != null && str2 != null && !F.equals(str2) && !F.equals(strReplaceAll)) {
                Logger.d(q, "ignore intent, sdk: " + mainSdkPackage + ", url: " + str2);
                F = null;
            } else {
                k();
                C = new m(mainSdkPackage, str2, str3, str4, C != null ? C : null);
                Logger.d(q, "handle redirect: last intent details - " + C);
                e();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b9 */
    public static synchronized String d() {
        String str;
        synchronized (BrandSafetyUtils.class) {
            l();
            k();
            if (D != null && C != null && C.c != null && C.c.equals(D.c)) {
                boolean zA = CreativeInfoManager.a(D.c, AdNetworkConfiguration.X, false);
                if (D.e == RedirectDetails.RedirectType.a && zA) {
                    u uVarA = DetectTouchUtils.a(C.c, D.f);
                    long jLongValue = uVarA == null ? 0L : uVarA.a.longValue();
                    if (jLongValue == 0 || SystemClock.elapsedRealtime() - jLongValue > ((long) SafeDK.getInstance().f())) {
                        Logger.d(q, "check for potential auto redirect, identified for " + C.c + ", view address: " + D.f + ", webviewReqURL: " + D.g + ", landingPageURL: " + C.d);
                        str = C.d;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
        }
        return str;
    }

    public static synchronized void e() {
        l();
        k();
        if (D != null && C != null && C.c != null && C.c.equals(D.c)) {
            a(C.c, true, false);
        }
    }

    public static synchronized void f() {
        l();
        k();
        if (D != null && C != null && D.e == RedirectDetails.RedirectType.b && C.c != null && C.c.equals(D.c) && CreativeInfoManager.a(D.c, AdNetworkConfiguration.Z, false)) {
            a(C.c, false, true);
        }
    }

    public static synchronized void g() {
        l();
        k();
        if (D != null && C != null && C.c != null && C.c.equals(D.c)) {
            a(C.c, true, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007f */
    public static synchronized com.safedk.android.analytics.brandsafety.e a(Activity activity) {
        com.safedk.android.analytics.brandsafety.e eVarA;
        l();
        k();
        Logger.d(q, "handle Redirect If Needed with activity: " + activity + " last redirect: " + D + "\nlast intent: " + C);
        if (D == null || C == null) {
            eVarA = null;
        } else {
            String sdkPackageByClass = SdksMapping.getSdkPackageByClass(activity.toString());
            Logger.d(q, "handle Redirect If Needed with activity: activity sdk: " + sdkPackageByClass);
            if (sdkPackageByClass != null && sdkPackageByClass.equals(C.c) && sdkPackageByClass.equals(D.c)) {
                eVarA = a(sdkPackageByClass, false, true);
            } else {
                eVarA = null;
            }
        }
        return eVarA;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0125 */
    /* JADX WARN: Code duplicated, block: B:36:0x01ff */
    private static synchronized com.safedk.android.analytics.brandsafety.e a(String str, boolean z2, boolean z3) {
        com.safedk.android.analytics.brandsafety.c cVarA;
        List listA;
        com.safedk.android.analytics.brandsafety.e eVar = null;
        synchronized (BrandSafetyUtils.class) {
            Logger.d(q, "handle Redirect Report: last redirect name: " + D.e.name().toLowerCase() + ", intent: " + C + ", redirect: " + D);
            boolean zA = CreativeInfoManager.a(D.c, AdNetworkConfiguration.Y, false);
            boolean zA2 = CreativeInfoManager.a(D.c, AdNetworkConfiguration.X, false);
            if ((D.e == RedirectDetails.RedirectType.a && !zA2) || (D.e == RedirectDetails.RedirectType.b && !zA)) {
                Logger.d(q, "handle " + D.e.name().toLowerCase() + " is not supported for: " + D.c);
            } else if (D.d != null) {
                Logger.d(q, "handle " + D.e.name().toLowerCase() + ", for " + str + " " + D.d + ", view address: " + D.f + ", webviewReqURL: " + D.g + ", landingPageURL: " + C.d);
                com.safedk.android.analytics.brandsafety.a aVarA = SafeDK.getInstance().a(D.d);
                if (aVarA != null) {
                    cVarA = aVarA.a(str, D, C, z2, z3);
                } else {
                    cVarA = null;
                }
                if (z3) {
                    D = null;
                    C = null;
                }
                eVar = (com.safedk.android.analytics.brandsafety.e) cVarA;
            } else {
                InterstitialFinder interstitialFinderY = SafeDK.getInstance().y();
                if (interstitialFinderY != null && (listA = interstitialFinderY.a(str, D.f)) != null && !listA.isEmpty()) {
                    Logger.d(q, "handle " + D.e.name().toLowerCase() + ", redirect details belong to an interstitial ad, drop it: " + D);
                    D = null;
                } else {
                    BannerFinder bannerFinderZ = SafeDK.getInstance().z();
                    if (bannerFinderZ != null) {
                        Logger.d(q, "handle " + D.e.name().toLowerCase() + ", for " + str + " " + bannerFinderZ.a() + ", view address: " + D.f + ", webviewReqURL: " + D.g + ", landingPageURL: " + C.d);
                        cVarA = bannerFinderZ.a(str, D, C, z2, z3);
                    } else {
                        cVarA = null;
                    }
                    if (z3) {
                        D = null;
                        C = null;
                    }
                    eVar = (com.safedk.android.analytics.brandsafety.e) cVarA;
                }
            }
        }
        return eVar;
    }

    private static void k() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iG = SafeDK.getInstance().g();
        if (C != null && jElapsedRealtime - C.b.longValue() > iG) {
            Logger.d(q, "remove old intent: " + C);
            C = null;
        }
    }

    private static void l() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iG = SafeDK.getInstance().g();
        if (D != null && jElapsedRealtime - D.b.longValue() > iG) {
            Logger.d(q, "remove old redirect: " + D);
            D = null;
        }
    }

    public static RedirectDetails h() {
        l();
        return D;
    }

    public static void q(String str) {
        if (SafeDK.P()) {
            E = str;
            F = str;
        }
    }

    public static void i() {
        E = null;
        F = null;
    }

    public static AdType a(long j2, long j3) {
        if (com.safedk.android.utils.k.a(j2, j3)) {
            Logger.d(q, "generate info View check. banner identified");
            return AdType.BANNER;
        }
        if (com.safedk.android.utils.k.b(j2, j3)) {
            Logger.d(q, "generate info View check. mrec identified");
            return AdType.MREC;
        }
        Logger.d(q, "generate info View check. inter identified");
        return AdType.INTERSTITIAL;
    }
}
