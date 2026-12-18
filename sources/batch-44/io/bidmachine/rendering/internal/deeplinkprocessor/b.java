package io.bidmachine.rendering.internal.deeplinkprocessor;

import android.content.Context;
import android.net.Uri;
import io.bidmachine.rendering.utils.UrlHandler;
import io.bidmachine.util.Executable;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface b {

    public static final class a {
        public static void a(b bVar, Context context, String str, Executable executable) {
            p.g(context, "context");
            p.g(str, "url");
            bVar.a(context, UrlHandler.parseUrl(str), executable);
        }
    }

    void a(Context context, Uri uri, Executable executable);

    void a(Context context, String str, Executable executable);

    boolean a(Uri uri);
}
