package com.unity3d.ads.core.domain;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import wh.p;

/* JADX INFO: compiled from: AndroidHandleOpenUrl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AndroidHandleOpenUrl implements HandleOpenUrl {
    private final Context context;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.unity3d.ads");
        p0.startActivity(p1);
    }

    public AndroidHandleOpenUrl(Context context) {
        p.g(context, "context");
        this.context = context;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019 */
    public void invoke(String str, String str2) {
        p.g(str, VideoLookHistoryEntry.URL);
        Intent intent = new Intent();
        if (str2 == null) {
            str2 = null;
        } else {
            if (!(str2.length() > 0)) {
                str2 = null;
            }
        }
        intent.setPackage(str2);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.setFlags(268435456);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.context, intent);
    }
}
