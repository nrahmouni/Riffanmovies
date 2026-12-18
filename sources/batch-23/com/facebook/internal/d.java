package com.facebook.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import com.facebook.login.CustomTabPrefetchHelper;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;

/* JADX INFO: compiled from: CustomTab.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class d {
    public static final a b = new a(null);
    public Uri a;

    /* JADX INFO: compiled from: CustomTab.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public Uri a(String str, Bundle bundle) {
            wh.p.g(str, "action");
            j0 j0Var = j0.a;
            return j0.g(g0.b(), o1.t.w() + "/dialog/" + str, bundle);
        }
    }

    public static void safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91(CustomTabsIntent p0, Context p1, Uri p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V");
        if (p2 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p2, "com.facebook");
        p0.launchUrl(p1, p2);
    }

    public d(String str, Bundle bundle) {
        Uri uriA;
        wh.p.g(str, "action");
        bundle = bundle == null ? new Bundle() : bundle;
        GamingAction[] gamingActionArrValues = GamingAction.values();
        ArrayList arrayList = new ArrayList(gamingActionArrValues.length);
        for (GamingAction gamingAction : gamingActionArrValues) {
            arrayList.add(gamingAction.getRawValue());
        }
        if (arrayList.contains(str)) {
            j0 j0Var = j0.a;
            uriA = j0.g(g0.g(), wh.p.p("/dialog/", str), bundle);
        } else {
            uriA = b.a(str, bundle);
        }
        this.a = uriA;
    }

    public final boolean a(Activity activity, String str) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            wh.p.g(activity, "activity");
            CustomTabsIntent customTabsIntentBuild = new CustomTabsIntent.Builder(CustomTabPrefetchHelper.b.b()).build();
            customTabsIntentBuild.intent.setPackage(str);
            try {
                safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91(customTabsIntentBuild, activity, this.a);
                return true;
            } catch (ActivityNotFoundException unused) {
                return false;
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }

    public final void b(Uri uri) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            wh.p.g(uri, "<set-?>");
            this.a = uri;
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
