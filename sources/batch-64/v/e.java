package v;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.TransportInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import wh.p;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class e {
    public static final e a = new e();

    public static /* synthetic */ String b(e eVar, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 9091;
        }
        return eVar.a(context, i);
    }

    public final String a(Context context, int i) {
        p.g(context, "context");
        return "http://" + c(context) + ':' + i + '/';
    }

    public final String c(Context context) {
        int ipAddress;
        p.g(context, "context");
        if (Build.VERSION.SDK_INT < 29) {
            Object systemService = context.getApplicationContext().getSystemService("wifi");
            p.e(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
            ipAddress = ((WifiManager) systemService).getConnectionInfo().getIpAddress();
        } else {
            Object systemService2 = context.getApplicationContext().getSystemService("connectivity");
            p.e(systemService2, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService2;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            int ipAddress2 = 0;
            if (activeNetwork != null) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                TransportInfo transportInfoA = networkCapabilities != null ? d.a(networkCapabilities) : null;
                WifiInfo wifiInfo = transportInfoA instanceof WifiInfo ? (WifiInfo) transportInfoA : null;
                if (wifiInfo != null) {
                    ipAddress2 = wifiInfo.getIpAddress();
                }
            }
            ipAddress = ipAddress2;
        }
        if (ipAddress == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(ipAddress & 255);
        sb.append('.');
        sb.append((ipAddress >> 8) & 255);
        sb.append('.');
        sb.append((ipAddress >> 16) & 255);
        sb.append('.');
        sb.append((ipAddress >> 24) & 255);
        return sb.toString();
    }
}
