package io.bidmachine.util.appintents;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import dg.a;
import dg.b;
import fi.b0;
import ih.s;
import io.bidmachine.util.Executable;
import io.bidmachine.util.UiUtils;
import io.bidmachine.util.UrlUtilsKt;
import io.bidmachine.util.Utils;
import io.bidmachine.util.network.NetworkUtils;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import jh.p0;
import kotlin.Result;
import kotlin.c;
import wh.p;

/* JADX INFO: compiled from: IntentUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class IntentUtilsKt {
    private static final String CUSTOM_PARAM_RAW_URL = "lraw";
    private static final String CUSTOM_PARAM_REMOVE_CUSTOM_PARAMS = "rcp";
    private static final String KEY_CUSTOM_PARAMS = "bmcp";

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "io.bidmachine");
        p0.startActivity(p1);
    }

    public static final Set<String> extractBmCustomParams(String str) {
        p.g(str, "urlString");
        Uri uri = UrlUtilsKt.parseUri(str);
        if (uri == null) {
            return p0.b();
        }
        String queryParameter = uri.getQueryParameter(KEY_CUSTOM_PARAMS);
        if (queryParameter == null) {
            queryParameter = "";
        }
        List listK0 = b0.K0(queryParameter, new String[]{"_"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK0) {
            if (!b0.k0((String) obj)) {
                arrayList.add(obj);
            }
        }
        return jh.b0.F0(arrayList);
    }

    public static final boolean findAndSetIntentComponent(Context context, Intent intent) {
        p.g(context, "<this>");
        p.g(intent, "intent");
        ComponentName componentNameFindComponentName = findComponentName(context, intent);
        if (componentNameFindComponentName == null) {
            return false;
        }
        intent.setComponent(componentNameFindComponentName);
        return true;
    }

    public static final ComponentName findComponentName(Context context, Intent intent) {
        p.g(context, "<this>");
        p.g(intent, "intent");
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        p.f(listQueryIntentActivities, "packageManager.queryIntentActivities(intent, 0)");
        if (!(!listQueryIntentActivities.isEmpty())) {
            return null;
        }
        ComponentName componentNameFindStoreComponentName = IntentUtils.findStoreComponentName(listQueryIntentActivities);
        return componentNameFindStoreComponentName == null ? new ComponentName(listQueryIntentActivities.get(0).activityInfo.packageName, listQueryIntentActivities.get(0).activityInfo.name) : componentNameFindStoreComponentName;
    }

    public static final boolean findEndpointAndOpenUrl(Context context, String str, Executable<Boolean> executable) {
        p.g(context, "<this>");
        if (str == null || str.length() == 0) {
            if (executable != null) {
                executable.execute(Boolean.FALSE);
            }
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        String validUrl = Utils.getValidUrl(str);
        if (validUrl == null || validUrl.length() == 0) {
            if (executable != null) {
                executable.execute(Boolean.FALSE);
            }
            return false;
        }
        Set<String> setExtractBmCustomParams = extractBmCustomParams(validUrl);
        if (setExtractBmCustomParams.contains(CUSTOM_PARAM_RAW_URL)) {
            if (setExtractBmCustomParams.contains(CUSTOM_PARAM_REMOVE_CUSTOM_PARAMS)) {
                str = removeBmCustomParams(str);
            }
            return openRawUrl(context, str, executable);
        }
        if (Utils.isHttpUrl(validUrl)) {
            Executors.newSingleThreadExecutor().execute(new a(applicationContext, validUrl, executable));
            return true;
        }
        p.f(applicationContext, "applicationContext");
        return openUrlWithPostback(applicationContext, validUrl, executable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void findEndpointAndOpenUrl$lambda$0(Context context, String str, Executable executable) {
        p.f(context, "applicationContext");
        openUrlWithPostback(context, NetworkUtils.findEndpoint$default(str, 0, 2, null), executable);
    }

    public static final boolean openRawUrl(Context context, String str, Executable<Boolean> executable) {
        Object obj;
        s sVar;
        p.g(context, "<this>");
        p.g(str, "urlString");
        Uri uri = UrlUtilsKt.parseUri(str);
        if (uri == null) {
            if (executable == null) {
                return false;
            }
            executable.execute(Boolean.FALSE);
            return false;
        }
        try {
            Result.a aVar = Result.Companion;
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, toIntent(uri));
            if (executable != null) {
                executable.execute(Boolean.TRUE);
                sVar = s.a;
            } else {
                sVar = null;
            }
            obj = Result.constructor-impl(sVar);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(c.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null && executable != null) {
            executable.execute(Boolean.FALSE);
        }
        return Result.isSuccess-impl(obj);
    }

    public static final boolean openUrl(Context context, String str) {
        Boolean bool;
        p.g(context, "<this>");
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            Intent intentUrlToIntent = IntentUtils.urlToIntent(str);
            if (!IntentUtils.findAndSetIntentComponent(context, intentUrlToIntent)) {
                String strDecode = URLDecoder.decode(str, fi.c.b.name());
                p.f(strDecode, "decodedUrl");
                intentUrlToIntent = IntentUtils.urlToIntent(strDecode);
                IntentUtils.findAndSetIntentComponent(context, intentUrlToIntent);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentUrlToIntent);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return p.b(bool, Boolean.TRUE);
    }

    public static final boolean openUrlWithPostback(Context context, String str, Executable<Boolean> executable) {
        p.g(context, "<this>");
        boolean zOpenUrl = openUrl(context, str);
        UiUtils.onUiThread(new b(executable, zOpenUrl));
        return zOpenUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openUrlWithPostback$lambda$3$lambda$2(Executable executable, boolean z) {
        if (executable != null) {
            executable.execute(Boolean.valueOf(z));
        }
    }

    public static final String removeBmCustomParams(String str) {
        p.g(str, "urlString");
        Uri uri = UrlUtilsKt.parseUri(str);
        if (uri == null) {
            return str;
        }
        String string = UrlUtilsKt.removeQueryParameters(uri, KEY_CUSTOM_PARAMS).toString();
        p.f(string, "uri.removeQueryParameter…CUSTOM_PARAMS).toString()");
        return string;
    }

    public static final Intent toIntent(Uri uri) {
        p.g(uri, "<this>");
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setFlags(268435456);
        return intent;
    }
}
