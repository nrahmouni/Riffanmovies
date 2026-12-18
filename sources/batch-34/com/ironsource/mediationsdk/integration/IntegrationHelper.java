package com.ironsource.mediationsdk.integration;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.n9;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@Deprecated
public class IntegrationHelper {
    private static final String a = "IntegrationHelper";
    private static final String b = "4.1";
    private static final String c = "4.3";

    public class a extends Thread {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Log.w(IntegrationHelper.a, "--------------- Google Play Services --------------");
                if (this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), 128).metaData.containsKey("com.google.android.gms.version")) {
                    Log.i(IntegrationHelper.a, "Google Play Services - VERIFIED");
                    String advertiserId = p.j().getAdvertiserId(this.a);
                    if (!TextUtils.isEmpty(advertiserId)) {
                        Log.i(IntegrationHelper.a, "GAID is: " + advertiserId + " (use this for test devices)");
                    }
                } else {
                    Log.e(IntegrationHelper.a, "Google Play Services - MISSING");
                }
            } catch (Exception e) {
                n9.d().a(e);
                Log.e(IntegrationHelper.a, "Google Play Services - MISSING");
            }
        }
    }

    private static IntegrationData a(Context context, String str) {
        String str2;
        try {
            IntegrationData integrationData = (IntegrationData) Class.forName(str).getMethod("getIntegrationData", Context.class).invoke(null, context);
            Log.i(a, "Adapter " + integrationData.version + " - VERIFIED");
            return integrationData;
        } catch (ClassNotFoundException e) {
            n9.d().a(e);
            str2 = "Adapter - MISSING";
            Log.e(a, str2);
            return null;
        } catch (Exception e2) {
            n9.d().a(e2);
            str2 = "Adapter version - NOT VERIFIED";
            Log.e(a, str2);
            return null;
        }
    }

    private static void a(Context context) {
        new a(context).start();
    }

    private static void a(String str) {
        try {
            Log.i(a, "SDK Version - " + ((String) Class.forName(str).getMethod("getAdapterSDKVersion", new Class[0]).invoke(null, new Object[0])));
        } catch (Exception e) {
            n9.d().a(e);
            Log.w("validateSDKVersion", "Unable to get SDK version");
        }
    }

    private static boolean a(IntegrationData integrationData) {
        if (integrationData.version.startsWith(b) || integrationData.version.startsWith(c)) {
            Log.i(a, "Adapter - VERIFIED");
            return true;
        }
        Log.e(a, integrationData.name + " adapter " + integrationData.version + " is incompatible with SDK version " + IronSourceUtils.getSDKVersion() + ", please update your adapter to version " + b + ".*");
        return false;
    }

    private static void b(Context context) {
        Log.i(a, "*** Permissions ***");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.checkPermission("android.permission.INTERNET", context.getPackageName()) == 0) {
            Log.i(a, "android.permission.INTERNET - VERIFIED");
        } else {
            Log.e(a, "android.permission.INTERNET - MISSING");
        }
        if (packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0) {
            Log.i(a, "android.permission.ACCESS_NETWORK_STATE - VERIFIED");
        } else {
            Log.e(a, "android.permission.ACCESS_NETWORK_STATE - MISSING");
        }
    }

    private static boolean b(Context context, String str) {
        String str2;
        try {
            String lowerCase = StringUtils.toLowerCase(str);
            byte b2 = -1;
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -805296079) {
                if (iHashCode != 92668925) {
                    if (iHashCode == 497130182 && lowerCase.equals("facebook")) {
                        b2 = 0;
                    }
                } else if (lowerCase.equals("admob")) {
                    b2 = 1;
                }
            } else if (lowerCase.equals("vungle")) {
                b2 = 2;
            }
            if (b2 == 0) {
                str2 = "--------------- Meta --------------";
            } else if (b2 == 1) {
                str2 = "--------------- Google (AdMob and Ad Manager) --------------";
            } else if (b2 != 2) {
                str2 = "--------------- " + str + " --------------";
            } else {
                str2 = "--------------- Liftoff Monetization --------------";
            }
            Log.i(a, str2);
            String str3 = "com.ironsource.adapters." + StringUtils.toLowerCase(str) + "." + str + "Adapter";
            IntegrationData integrationDataA = a(context, str3);
            if (integrationDataA == null) {
                return false;
            }
            if (!str.equalsIgnoreCase(IronSourceConstants.IRONSOURCE_CONFIG_NAME) && !a(integrationDataA)) {
                return false;
            }
            a(str3);
            return true;
        } catch (Exception e) {
            n9.d().a(e);
            Log.e(a, "isAdapterValid " + str, e);
            return false;
        }
    }

    @Deprecated
    public static void validateIntegration(Context context) {
        String str;
        Log.i(a, "Verifying Integration:");
        b(context);
        String[] strArr = {"AppLovin", "APS", "BidMachine", "Bigo", "Chartboost", "Fyber", "AdMob", "HyprMX", "InMobi", IronSourceConstants.IRONSOURCE_CONFIG_NAME, "Vungle", "Maio", "Facebook", "Mintegral", "MobileFuse", "Moloco", "MyTarget", "Ogury", "Pangle", "Smaato", "SuperAwesome", "UnityAds", "Verve", "Yandex"};
        for (int i = 0; i < 24; i++) {
            String str2 = strArr[i];
            byte b2 = 2;
            if (!b(context, str2)) {
                String lowerCase = StringUtils.toLowerCase(str2);
                lowerCase.hashCode();
                switch (lowerCase.hashCode()) {
                    case -805296079:
                        b2 = lowerCase.equals("vungle") ? (byte) 0 : (byte) -1;
                        break;
                    case 92668925:
                        b2 = lowerCase.equals("admob") ? (byte) 1 : (byte) -1;
                        break;
                    case 497130182:
                        if (!lowerCase.equals("facebook")) {
                            b2 = -1;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                switch (b2) {
                    case 0:
                        str = ">>>> Liftoff Monetization - NOT VERIFIED";
                        break;
                    case 1:
                        str = ">>>> Google (AdMob and Ad Manager) - NOT VERIFIED";
                        break;
                    case 2:
                        str = ">>>> Meta - NOT VERIFIED";
                        break;
                    default:
                        Log.e(a, ">>>> " + str2 + " - NOT VERIFIED");
                        continue;
                        break;
                }
            } else {
                String lowerCase2 = StringUtils.toLowerCase(str2);
                lowerCase2.hashCode();
                switch (lowerCase2.hashCode()) {
                    case -805296079:
                        b2 = lowerCase2.equals("vungle") ? (byte) 0 : (byte) -1;
                        break;
                    case 92668925:
                        b2 = lowerCase2.equals("admob") ? (byte) 1 : (byte) -1;
                        break;
                    case 497130182:
                        if (!lowerCase2.equals("facebook")) {
                            b2 = -1;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                switch (b2) {
                    case 0:
                        str = ">>>> Liftoff Monetization - VERIFIED";
                        break;
                    case 1:
                        str = ">>>> Google (AdMob and Ad Manager) - VERIFIED";
                        break;
                    case 2:
                        str = ">>>> Meta - VERIFIED";
                        break;
                    default:
                        str = ">>>> " + str2 + " - VERIFIED";
                        break;
                }
            }
            Log.i(a, str);
        }
        a(context);
    }
}
