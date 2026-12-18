package com.bytedance.sdk.component.vCE.IlO.MY.MY;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.vCE.IlO.IlO.IlO.Bc;
import com.bytedance.sdk.component.vCE.IlO.IlO.IlO.vCE;
import com.bytedance.sdk.component.vCE.IlO.lEW;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class IlO {
    public static void IlO() {
        if (lEW.Bc().vCE() == null) {
            return;
        }
        try {
            ContentResolver contentResolverEO = EO();
            if (contentResolverEO != null) {
                contentResolverEO.getType(Uri.parse(tV() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    private static String tV() {
        return Bc.MY + "/ad_log_event/";
    }

    private static ContentResolver EO() {
        try {
            if (lEW.Bc().vCE() != null) {
                return lEW.Bc().vCE().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void MY() {
        if (lEW.Bc().vCE() == null) {
            return;
        }
        try {
            ContentResolver contentResolverEO = EO();
            if (contentResolverEO != null) {
                contentResolverEO.getType(Uri.parse(tV() + "adLogStop"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void IlO(com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO) {
        if (ilO == null) {
            return;
        }
        try {
            ContentResolver contentResolverEO = EO();
            if (contentResolverEO != null) {
                contentResolverEO.getType(Uri.parse(tV() + "adLogDispatch?event=" + vCE.IlO(ilO.vCE())));
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public static void IlO(String str, List<String> list, boolean z) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(vCE.IlO(it.next()));
                sb.append(",");
            }
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(vCE.IlO(sb.toString())) + "&replace=" + String.valueOf(z);
            ContentResolver contentResolverEO = EO();
            if (contentResolverEO != null) {
                contentResolverEO.getType(Uri.parse(tV() + "trackAdUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    public static void IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverEO = EO();
            if (contentResolverEO != null) {
                contentResolverEO.getType(Uri.parse(tV() + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }
}
