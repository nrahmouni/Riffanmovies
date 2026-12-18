package x2;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.mbridge.msdk.MBridgeSDK;

/* JADX INFO: compiled from: MintegralUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class g {
    public static final String a = "g";

    public static String c() {
        return "16.9.71.0";
    }

    public static String d() {
        return "MAL_16.9.71";
    }

    public static boolean e(@NonNull Bundle bundle) {
        return bundle.getBoolean("mute_audio");
    }

    public static void a(Context context, MBridgeSDK mBridgeSDK) {
        boolean z = true;
        if (MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment() != 1) {
            z = false;
        }
        mBridgeSDK.setCoppaStatus(context, z);
    }

    public static int b(@NonNull Context context, float f) {
        Resources resources = context.getResources();
        if (resources == null) {
            return 0;
        }
        return (int) TypedValue.applyDimension(1, f + 0.5f, resources.getDisplayMetrics());
    }

    @Nullable
    public static AdError f(@Nullable String str, @Nullable String str2) {
        if (TextUtils.isEmpty(str)) {
            AdError adErrorA = b.a(101, "Missing or invalid ad Unit ID configured for this ad source instance in the AdMob or Ad Manager UI.");
            Log.e(a, adErrorA.toString());
            return adErrorA;
        }
        if (TextUtils.isEmpty(str2)) {
            AdError adErrorA2 = b.a(101, "Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.");
            Log.e(a, adErrorA2.toString());
            return adErrorA2;
        }
        return null;
    }

    @Nullable
    public static AdError g(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        AdError adErrorF = f(str, str2);
        if (adErrorF != null) {
            return adErrorF;
        }
        if (TextUtils.isEmpty(str3)) {
            AdError adErrorA = b.a(103, "Missing or invalid Mintegral bidding signal in this ad request.");
            Log.w(a, adErrorA.toString());
            return adErrorA;
        }
        return null;
    }
}
