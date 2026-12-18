package sg.bigo.ads.common.aa;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.webkit.WebSettings;
import sg.bigo.ads.api.AdTag;
import sg.bigo.ads.common.utils.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c {
    public static int a(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return 0;
            }
            int type = activeNetworkInfo.getType();
            if (type == 1) {
                return 3;
            }
            if (type != 0) {
                return 0;
            }
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case AdTag.CALL_TO_ACTION /* 7 */:
                case AdTag.NATIVE_AD_VIEW /* 11 */:
                case 16:
                    return 1;
                case 3:
                case AdTag.MEDIA_VIEW /* 5 */:
                case AdTag.DESCRIPTION /* 6 */:
                case 8:
                case 9:
                case 10:
                case AdTag.CLICK_GUIDE /* 12 */:
                case AdTag.SLIDE /* 14 */:
                case 15:
                case AdTag.LAYER_CTA_ICON /* 17 */:
                case AdTag.AD_COMPONENT_BLANK_AREA /* 18 */:
                    return 2;
                case AdTag.PLAYABLE /* 13 */:
                    return 4;
                case AdTag.PLAYABLE_BLANK_AREA /* 19 */:
                default:
                    return 0;
                case AdTag.COMPANION_BLANK_AREA /* 20 */:
                    return 5;
            }
        } catch (Throwable th) {
            sg.bigo.ads.common.t.a.a(0, "NetworkUtil", "exception on get network info:" + th.getMessage());
            return 0;
        }
    }

    public static boolean b(Context context) {
        if (context == null) {
            return true;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (Exception unused) {
            return true;
        }
    }

    public static String c(Context context) {
        String property;
        String strC = sg.bigo.ads.common.x.a.c();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jD = jCurrentTimeMillis - sg.bigo.ads.common.x.a.d();
        if (!TextUtils.isEmpty(strC) && jD > 0 && jD < r.d.a(1) * 7) {
            return strC;
        }
        try {
            property = WebSettings.getDefaultUserAgent(context);
        } catch (Exception unused) {
            property = System.getProperty("http.agent");
        }
        StringBuilder sb = new StringBuilder();
        int length = property.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = property.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        sg.bigo.ads.common.x.a.a(string);
        sg.bigo.ads.common.x.a.b(jCurrentTimeMillis);
        return string;
    }
}
