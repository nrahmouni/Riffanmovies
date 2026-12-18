package com.ironsource;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.mbridge.msdk.MBridgeConstans;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class x8 {
    public static final String a = "NETWORK_TYPE_WIFI";
    public static final String b = "NETWORK_TYPE_VPN";
    public static final String c = "NETWORK_TYPE_ETHERNET";
    public static final String d = "NETWORK_TYPE_UNKNOWN";
    public static final String e = "notReachable";
    public static final String f = "PHONE_TYPE_NONE";
    public static final String g = "NETWORK_TYPE_GPRS";
    public static final String h = "NETWORK_TYPE_EDGE";
    public static final String i = "NETWORK_TYPE_UMTS";
    public static final String j = "NETWORK_TYPE_CDMA";
    public static final String k = "NETWORK_TYPE_EVDO_0";
    public static final String l = "NETWORK_TYPE_EVDO_A";
    public static final String m = "NETWORK_TYPE_1xRTT";
    public static final String n = "NETWORK_TYPE_HSDPA";
    public static final String o = "NETWORK_TYPE_HSUPA";
    public static final String p = "NETWORK_TYPE_HSPA";
    public static final String q = "NETWORK_TYPE_IDEN";
    public static final String r = "NETWORK_TYPE_EVDO_B";
    public static final String s = "NETWORK_TYPE_LTE";
    public static final String t = "NETWORK_TYPE_EHRPD";
    public static final String u = "NETWORK_TYPE_HSPAP";
    public static final String v = "NETWORK_TYPE_GSM";
    public static final String w = "NETWORK_TYPE_TD_SCDMA";
    public static final String x = "NETWORK_TYPE_IWLAN";
    public static final String y = "NETWORK_TYPE_LTE_CA";
    public static final String z = "NETWORK_TYPE_NR";

    @SuppressLint({"MissingPermission"})
    public static Network a(Context context) {
        if (context == null) {
            return null;
        }
        return a((ConnectivityManager) context.getSystemService("connectivity"));
    }

    @Nullable
    private static Network a(ConnectivityManager connectivityManager) {
        try {
            return connectivityManager.getActiveNetwork();
        } catch (Throwable th) {
            n9.d().a(th);
            return null;
        }
    }

    private static String a(int i2) {
        switch (i2) {
            case 0:
                return f;
            case 1:
                return g;
            case 2:
                return h;
            case 3:
                return i;
            case 4:
                return j;
            case 5:
                return k;
            case 6:
                return l;
            case MBridgeConstans.NOTIFY_CLICK_CLOSE_BUTTON /* 7 */:
                return m;
            case MBridgeConstans.NOTIFY_CLICK_CLOSE_ALERT /* 8 */:
                return n;
            case MBridgeConstans.NOTIFY_CLICK_LINK /* 9 */:
                return o;
            case MBridgeConstans.WEBVIEW_RENDER_TYPE_BIG_TEMPLATE /* 10 */:
                return p;
            case MBridgeConstans.WEBVIEW_RENDER_TYPE_TEMPLATE /* 11 */:
                return q;
            case MBridgeConstans.WEBVIEW_RENDER_TYPE_END_CARD /* 12 */:
                return r;
            case 13:
                return s;
            case 14:
                return t;
            case 15:
                return u;
            case 16:
                return v;
            case MBridgeConstans.TEMPLATE_TYPE_WEB_RENDER_FAIL_PLAY /* 17 */:
                return w;
            case MBridgeConstans.TEMPLATE_TYPE_WEB_RENDER_FAIL_EC /* 18 */:
                return x;
            case 19:
                return y;
            case 20:
                return z;
            default:
                return d;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static String a(Network network, Context context) {
        String strC;
        if (context == null) {
            return "none";
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (network == null || connectivityManager == null) {
            return "none";
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities == null) {
                return c(context);
            }
            if (networkCapabilities.hasTransport(1)) {
                strC = "wifi";
            } else {
                strC = networkCapabilities.hasTransport(0) ? w8.a : c(context);
            }
            return strC;
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
            return "none";
        }
    }

    @SuppressLint({"MissingPermission"})
    public static JSONObject a(Context context, Network network) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return IronSourceVideoBridge.jsonObjectInit();
        }
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        if (network != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null) {
                    jSONObjectJsonObjectInit.put(v8.a, networkCapabilities.toString());
                    jSONObjectJsonObjectInit.put(v8.b, networkCapabilities.getLinkDownstreamBandwidthKbps());
                    jSONObjectJsonObjectInit.put(v8.c, networkCapabilities.getLinkUpstreamBandwidthKbps());
                    jSONObjectJsonObjectInit.put(v8.d, e(context));
                }
            } catch (Exception e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }
        return jSONObjectJsonObjectInit;
    }

    public static String b(Context context) {
        return a(a(context), context);
    }

    @SuppressLint({"MissingPermission"})
    private static String b(Context context, Network network) {
        NetworkCapabilities networkCapabilities;
        if (network != null && context != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) == null) {
                    return VersionInfo.MAVEN_GROUP;
                }
                if (networkCapabilities.hasTransport(1)) {
                    return "wifi";
                }
                if (networkCapabilities.hasTransport(0)) {
                    return "cellular";
                }
                if (networkCapabilities.hasTransport(4)) {
                    return "vpn";
                }
                if (networkCapabilities.hasTransport(3)) {
                    return w8.e;
                }
                if (networkCapabilities.hasTransport(5)) {
                    return w8.h;
                }
                if (networkCapabilities.hasTransport(6)) {
                    return w8.i;
                }
                if (networkCapabilities.hasTransport(2)) {
                    return w8.d;
                }
            } catch (Exception e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }
        return VersionInfo.MAVEN_GROUP;
    }

    private static String c(Context context) {
        String strA = w8.a(context);
        return TextUtils.isEmpty(strA) ? "none" : strA;
    }

    public static String d(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
            Network networkA = a(connectivityManager);
            if (networkA == null) {
                return e;
            }
            try {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(networkA);
                if (networkCapabilities == null) {
                    return d;
                }
                if (networkCapabilities.hasTransport(1)) {
                    return a;
                }
                if (networkCapabilities.hasTransport(0) && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                    return a(activeNetworkInfo.getSubtype());
                }
            } catch (Throwable th) {
                n9.d().a(th);
                IronLog.INTERNAL.error("Error getting network capabilities: " + th);
            }
        }
        return d;
    }

    public static boolean e(Context context) {
        return b(context, a(context)).equals("vpn");
    }
}
