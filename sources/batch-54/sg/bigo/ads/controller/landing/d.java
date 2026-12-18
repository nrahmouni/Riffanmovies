package sg.bigo.ads.controller.landing;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONArray;
import sg.bigo.ads.api.AdActivity;
import sg.bigo.ads.api.core.e;
import sg.bigo.ads.controller.form.AdFormActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d {
    private static final WeakHashMap<sg.bigo.ads.ad.c<?, ?>, Integer> a = new WeakHashMap<>();

    public static int a(int i) {
        if (i == 0) {
            return 2;
        }
        if (i != 1) {
            return i != 2 ? 5 : 4;
        }
        return 3;
    }

    public static e a(Context context, String str, String str2, String str3, boolean z, int i, @Nullable JSONArray jSONArray, @Nullable sg.bigo.ads.ad.c<?, ?> cVar, boolean z2) {
        ArrayList arrayList;
        if (str != null) {
            arrayList = new ArrayList();
            arrayList.add(str);
        } else {
            arrayList = null;
        }
        return a(context, arrayList, str2, str3, z, i, jSONArray, cVar, z2);
    }

    public static e a(Context context, @Nullable List<String> list, String str, String str2, boolean z, int i, @Nullable JSONArray jSONArray, @Nullable sg.bigo.ads.ad.c<?, ?> cVar, boolean z2) {
        a aVar;
        e eVar = new e();
        boolean zA = false;
        eVar.a = 0;
        if (cVar != null && (aVar = cVar.l) != null && !aVar.b()) {
            aVar.a();
        }
        if (list != null) {
            boolean zA2 = false;
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str3 = list.get(i2);
                if (!TextUtils.isEmpty(str3) && (zA2 = sg.bigo.ads.core.landing.a.a(Uri.parse(str3), context, eVar, str2))) {
                    eVar.a = 1;
                    break;
                }
            }
            zA = zA2;
        }
        if (!zA && z && !TextUtils.isEmpty(str2) && (zA = sg.bigo.ads.core.landing.a.a(context, str2))) {
            eVar.a = 4;
        }
        if (!zA && !TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            if (sg.bigo.ads.core.landing.a.a(str)) {
                eVar.a = 2;
                zA = sg.bigo.ads.core.landing.a.a(uri, context, eVar);
            } else {
                eVar.a = 3;
                zA = i == 1 ? sg.bigo.ads.core.landing.a.a(context, str, jSONArray) : i == 2 ? a(context, str, cVar, eVar, z2) : a(context, str, cVar, eVar, 0, z2);
            }
        }
        eVar.h = zA;
        if (zA && cVar != null) {
            sg.bigo.ads.api.core.c cVarF = cVar.f();
            if (cVar.s != cVarF.y()) {
                cVar.q = -1;
                cVar.s = cVarF.y();
            }
            cVar.r = System.currentTimeMillis();
            cVar.q++;
        }
        return eVar;
    }

    public static void a() {
    }

    private static void a(int i, @NonNull sg.bigo.ads.ad.c<?, ?> cVar) {
        WeakHashMap<sg.bigo.ads.ad.c<?, ?>, Integer> weakHashMap = a;
        synchronized (weakHashMap) {
            weakHashMap.put(cVar, Integer.valueOf(i));
        }
    }

    public static void a(Context context, String str, @Nullable sg.bigo.ads.ad.c<?, ?> cVar) {
        JSONArray jSONArrayD;
        int iC;
        e eVar = new e();
        eVar.a = 0;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(str);
        if (sg.bigo.ads.core.landing.a.a(str)) {
            eVar.a = 2;
            sg.bigo.ads.core.landing.a.a(uri, context, eVar);
            return;
        }
        eVar.a = 3;
        if (cVar != null) {
            iC = cVar.f().N().c();
            jSONArrayD = cVar.f().N().d();
        } else {
            jSONArrayD = null;
            iC = 0;
        }
        if (iC == 1) {
            sg.bigo.ads.core.landing.a.a(context, str, jSONArrayD);
        } else if (iC == 2) {
            a(context, str, cVar, eVar, false);
        } else {
            a(context, str, cVar, eVar, 0, false);
        }
    }

    public static boolean a(Context context, @NonNull Class<? extends sg.bigo.ads.controller.e.b<?>> cls, @NonNull sg.bigo.ads.ad.c<?, ?> cVar) {
        if (Build.VERSION.SDK_INT == 26) {
            sg.bigo.ads.core.d.b.a(cVar.f(), 3000, 10116, "android 8.0 cannot show popup");
            return false;
        }
        try {
            Intent intentB = AdActivity.b(context, cls);
            int iHashCode = cVar.hashCode();
            a(iHashCode, cVar);
            intentB.putExtra("ad_identifier", iHashCode);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentB);
            return true;
        } catch (Exception e) {
            sg.bigo.ads.core.d.b.a(cVar.f(), 3000, 10116, Log.getStackTraceString(e));
            return false;
        }
    }

    public static boolean a(Context context, @NonNull Class<? extends sg.bigo.ads.controller.e.b<?>> cls, @NonNull sg.bigo.ads.ad.c<?, ?> cVar, boolean z) {
        try {
            Intent intentE = z ? AdActivity.e(context, cls) : AdActivity.d(context, cls);
            int iHashCode = cVar.hashCode();
            a(iHashCode, cVar);
            intentE.putExtra("ad_identifier", iHashCode);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentE);
            return true;
        } catch (Exception e) {
            sg.bigo.ads.core.d.b.a(cVar.f(), 3000, 10116, Log.getStackTraceString(e));
            return false;
        }
    }

    public static boolean a(Context context, String str, @Nullable sg.bigo.ads.ad.c<?, ?> cVar, @NonNull e eVar, int i, boolean z) {
        Intent intentC;
        int i2;
        Class<? extends c> cls;
        WeakReference weakReference;
        try {
            LandingPageStyleConfig landingPageStyleConfigA = (cVar == null || (weakReference = cVar.t) == null || weakReference.get() == null) ? null : ((sg.bigo.ads.ad.c.a) cVar.t.get()).a(context, str, i, z);
            if (landingPageStyleConfigA == null || !landingPageStyleConfigA.a() || landingPageStyleConfigA.b()) {
                Class<? extends c> cls2 = c.class;
                if (landingPageStyleConfigA != null && (cls = landingPageStyleConfigA.g) != null) {
                    cls2 = cls;
                }
                intentC = z ? AdActivity.c(context, cls2) : AdActivity.a(context, cls2);
                i2 = 0;
            } else {
                i2 = landingPageStyleConfigA.a;
                intentC = AdActivity.f(context, landingPageStyleConfigA.g);
            }
            intentC.putExtra("layout_style", landingPageStyleConfigA);
            intentC.putExtra("webview_force_time", landingPageStyleConfigA != null ? landingPageStyleConfigA.b : 1);
            intentC.putExtra("url", str);
            if (cVar != null) {
                int iHashCode = cVar.hashCode();
                a(iHashCode, cVar);
                intentC.putExtra("ad_identifier", iHashCode);
                intentC.putExtra("land_way", i);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentC);
            if (eVar != null) {
                eVar.d = i2;
            }
            return true;
        } catch (Exception e) {
            sg.bigo.ads.core.d.b.a(cVar != null ? cVar.f() : null, 3000, 10116, Log.getStackTraceString(e));
            return false;
        }
    }

    private static boolean a(Context context, final String str, @Nullable final sg.bigo.ads.ad.c<?, ?> cVar, @NonNull final e eVar, final boolean z) {
        final b bVar = new b(str, cVar == null ? null : cVar.f(), cVar, cVar != null ? cVar.l : null);
        sg.bigo.ads.a.a.C0021a c0021a = new sg.bigo.ads.a.a.C0021a();
        c0021a.a = str;
        c0021a.b = bVar;
        c0021a.c = new sg.bigo.ads.a.a.b() { // from class: sg.bigo.ads.controller.landing.d.1
            @Override // sg.bigo.ads.a.a.b
            public final void a(Context context2, String str2, int i, String str3) {
                sg.bigo.ads.common.t.a.a(0, 3, "WebViewStatHelper", "Open landing page by chrome tabs failed, using webView.");
                d.a(context2, str, cVar, eVar, d.a(i), z);
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                sg.bigo.ads.ad.c cVar2 = cVar;
                sg.bigo.ads.core.d.b.a(cVar2 == null ? null : cVar2.f(), 3002, 10114, str3);
            }

            @Override // sg.bigo.ads.a.a.b
            public final void a(String str2, String str3, String str4) {
                b bVar2 = bVar;
                bVar2.a = str2;
                bVar2.b = str3;
                bVar2.c = str4;
            }
        };
        c0021a.a().a(context);
        return true;
    }

    public static boolean a(Context context, sg.bigo.ads.ad.c<?, ?> cVar) {
        if (cVar == null) {
            sg.bigo.ads.core.d.b.a(null, 3000, 10221, "ad == null, launchFormActivity failed");
            return false;
        }
        try {
            Intent intentA = AdFormActivity.a(context);
            int iHashCode = cVar.hashCode();
            int iB_ = cVar.b_();
            a(iHashCode, cVar);
            intentA.putExtra("ad_identifier", iHashCode);
            intentA.putExtra("open_form_time", iB_);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentA);
            return true;
        } catch (Exception e) {
            sg.bigo.ads.core.d.b.a(cVar.f(), 3000, 10221, Log.getStackTraceString(e));
            return false;
        }
    }

    @Nullable
    public static sg.bigo.ads.ad.c<?, ?> b(int i) {
        sg.bigo.ads.ad.c<?, ?> key;
        WeakHashMap<sg.bigo.ads.ad.c<?, ?>, Integer> weakHashMap = a;
        synchronized (weakHashMap) {
            for (Map.Entry<sg.bigo.ads.ad.c<?, ?>, Integer> entry : weakHashMap.entrySet()) {
                if (entry.getValue().intValue() == i) {
                    key = entry.getKey();
                }
            }
            key = null;
        }
        return key;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p2 == null) {
            return;
        }
        p0.startActivity(p2);
    }
}
