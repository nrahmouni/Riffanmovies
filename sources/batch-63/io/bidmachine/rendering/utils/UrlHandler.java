package io.bidmachine.rendering.utils;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import fi.y;
import io.bidmachine.iab.mraid.MraidNativeFeatureUrlParser;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.rendering.internal.deeplinkprocessor.a;
import io.bidmachine.rendering.internal.deeplinkprocessor.b;
import io.bidmachine.rendering.internal.deeplinkprocessor.c;
import io.bidmachine.rendering.internal.deeplinkprocessor.d;
import io.bidmachine.rendering.internal.l;
import io.bidmachine.rendering.internal.r;
import io.bidmachine.util.Executable;
import java.util.List;
import jh.s;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class UrlHandler {
    public static final UrlHandler INSTANCE = new UrlHandler();
    private static final l a;
    private static final b b;
    private static final b c;
    private static final List d;

    static {
        l lVar = new l();
        a = lVar;
        MraidNativeFeatureUrlParser mraidNativeFeatureUrlParser = new MraidNativeFeatureUrlParser();
        r rVar = new r();
        c cVar = new c(mraidNativeFeatureUrlParser, lVar);
        b = cVar;
        d dVar = new d(mraidNativeFeatureUrlParser, rVar);
        c = dVar;
        d = s.k(new b[]{cVar, dVar, new a()});
    }

    private UrlHandler() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getSUPPORTED_DEEPLINK_PROCESSORS$annotations() {
    }

    public static final void openBrowser(Context context, Uri uri, Executable<Boolean> executable) {
        p.g(context, "context");
        p.g(uri, "uri");
        a.a(context, uri, executable);
    }

    public static final void openCalendar(Context context, String str, Executable<Boolean> executable) {
        p.g(context, "context");
        p.g(str, "url");
        b.a(context, str, executable);
    }

    public static final void openUrl(Context context, String str, Executable<Boolean> executable) {
        p.g(context, "context");
        p.g(str, "url");
        Uri url = parseUrl(str);
        for (b bVar : d) {
            if (bVar.a(url)) {
                bVar.a(context, url, executable);
                return;
            }
        }
        openBrowser(context, url, executable);
    }

    public static final Uri parseUrl(String str) {
        Uri validUri;
        p.g(str, "url");
        Uri uri = Uri.parse(str);
        p.f(uri, "parse(url)");
        String scheme = uri.getScheme();
        if ((scheme == null || scheme.length() == 0) && !y.O(str, "/", false, 2, null) && (validUri = io.bidmachine.util.Utils.getValidUri(str)) != null) {
            String scheme2 = validUri.getScheme();
            if (scheme2 == null || scheme2.length() <= 0) {
                String string = validUri.toString();
                p.f(string, "newUri.toString()");
                if (y.O(string, "/", false, 2, null)) {
                }
            }
            return validUri;
        }
        return uri;
    }

    public static final void storePicture(Context context, String str, Executable<Boolean> executable) {
        p.g(context, "context");
        p.g(str, "url");
        c.a(context, str, executable);
    }

    public static final void track$bidmachine_android_rendering_d_2_5_2(String str) {
        String validUrl = io.bidmachine.util.Utils.getValidUrl(str);
        if (validUrl == null || validUrl.length() <= 0) {
            return;
        }
        new NetworkRequest.Builder(validUrl, NetworkRequest.Method.Get).setUserAgent(Rendering.getUserAgent()).send();
    }

    public final List<b> getSUPPORTED_DEEPLINK_PROCESSORS() {
        return d;
    }
}
