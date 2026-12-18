package io.bidmachine.util.appintents;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import io.bidmachine.util.Executable;
import java.util.Iterator;
import java.util.List;
import wh.p;

/* JADX INFO: compiled from: IntentUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class IntentUtils {
    public static final IntentUtils INSTANCE = new IntentUtils();
    private static final String STORE_PACKAGE = "com.android.vending";

    private IntentUtils() {
    }

    public static final boolean findAndSetIntentComponent(Context context, Intent intent) {
        p.g(context, "context");
        p.g(intent, "intent");
        return IntentUtilsKt.findAndSetIntentComponent(context, intent);
    }

    public static final ComponentName findComponentName(Context context, Intent intent) {
        p.g(context, "context");
        p.g(intent, "intent");
        return IntentUtilsKt.findComponentName(context, intent);
    }

    public static final boolean findEndpointAndOpenUrl(Context context, String str, Executable<Boolean> executable) {
        p.g(context, "context");
        return IntentUtilsKt.findEndpointAndOpenUrl(context, str, executable);
    }

    public static final ComponentName findStoreComponentName(List<? extends ResolveInfo> list) {
        Object next;
        p.g(list, "resolveInfoList");
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!p.b(((ResolveInfo) next).activityInfo.packageName, STORE_PACKAGE));
        ResolveInfo resolveInfo = (ResolveInfo) next;
        if (resolveInfo == null) {
            return null;
        }
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        return new ComponentName(activityInfo.packageName, activityInfo.name);
    }

    public static final boolean openUrl(Context context, String str) {
        p.g(context, "context");
        return IntentUtilsKt.openUrl(context, str);
    }

    public static final Intent uriToIntent(Uri uri) {
        p.g(uri, "uri");
        return IntentUtilsKt.toIntent(uri);
    }

    public static final Intent urlToIntent(String str) {
        p.g(str, "url");
        Uri uri = Uri.parse(str);
        p.f(uri, "parse(url)");
        return uriToIntent(uri);
    }
}
