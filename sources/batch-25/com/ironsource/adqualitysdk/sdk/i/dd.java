package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dd extends cz {
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static View m656(List<Object> list) {
        return ke.ﾇ((Activity) cz.m633(list, 0, Activity.class));
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static boolean m657(List<Object> list) {
        return ke.ﻛ((View) cz.m633(list, 0, View.class));
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static <E extends View> E m658(List<Object> list) {
        return (E) ke.ﻛ((View) cz.m633(list, 0, View.class), (Class) cz.m633(list, 1, Class.class), ((Boolean) cz.m633(list, 2, Boolean.class)).booleanValue());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static WebView m659(List<Object> list) {
        int iIntValue;
        Activity activity = (Activity) cz.m633(list, 0, Activity.class);
        List arrayList = new ArrayList();
        String str = null;
        if (list.size() > 1) {
            iIntValue = ((Integer) cz.m633(list, 1, Integer.class)).intValue();
            if (list.size() > 2) {
                str = (String) cz.m633(list, 2, String.class);
                if (list.size() > 3) {
                    arrayList = (List) cz.m633(list, 3, List.class);
                }
            }
        } else {
            iIntValue = -1;
        }
        return (WebView) ke.ﻛ(activity, WebView.class, iIntValue, arrayList, str);
    }
}
