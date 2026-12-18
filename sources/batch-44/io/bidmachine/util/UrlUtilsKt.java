package io.bidmachine.util;

import android.net.Uri;
import fi.y;
import java.util.Iterator;
import java.util.Set;
import jh.n;
import wh.p;

/* JADX INFO: compiled from: UrlUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class UrlUtilsKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0049 */
    public static final Uri parseUri(String str) {
        Uri validUri;
        p.g(str, "<this>");
        try {
            Uri uri = Uri.parse(str);
            p.f(uri, "parse(this)");
            String scheme = uri.getScheme();
            boolean z = true;
            if ((scheme == null || scheme.length() == 0) && !y.O(str, "/", false, 2, null) && (validUri = Utils.getValidUri(str)) != null) {
                String scheme2 = validUri.getScheme();
                if (scheme2 != null) {
                    p.f(scheme2, "scheme");
                    if (!(scheme2.length() > 0)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    String string = validUri.toString();
                    p.f(string, "newUri.toString()");
                    if (y.O(string, "/", false, 2, null)) {
                    }
                }
                return validUri;
            }
            return uri;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final Uri removeQueryParameters(Uri uri, String... strArr) {
        p.g(uri, "<this>");
        p.g(strArr, "parameterNames");
        if (strArr.length == 0) {
            return uri;
        }
        Set setA0 = n.a0(strArr);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (!setA0.contains(str)) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str, it.next());
                }
            }
        }
        Uri uriBuild = builderClearQuery.build();
        p.f(uriBuild, "builder.build()");
        return uriBuild;
    }
}
