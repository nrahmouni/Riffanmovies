package io.bidmachine.rendering.internal.deeplinkprocessor;

import android.content.Context;
import android.net.Uri;
import io.bidmachine.iab.mraid.MraidNativeFeatureUrlParser;
import io.bidmachine.iab.utils.CommonLog;
import io.bidmachine.rendering.internal.r;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.Executable;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d implements b {
    public static final a c = new a(null);
    private final MraidNativeFeatureUrlParser a;
    private final r b;

    public d(MraidNativeFeatureUrlParser mraidNativeFeatureUrlParser, r rVar) {
        p.g(mraidNativeFeatureUrlParser, "mraidNativeFeatureUrlParser");
        p.g(rVar, "pictureDownloader");
        this.a = mraidNativeFeatureUrlParser;
        this.b = rVar;
    }

    @Override // io.bidmachine.rendering.internal.deeplinkprocessor.b
    public boolean a(Uri uri) {
        p.g(uri, "uri");
        return p.b("storePicture", uri.getScheme());
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }
    }

    @Override // io.bidmachine.rendering.internal.deeplinkprocessor.b
    public void a(Context context, Uri uri, Executable executable) {
        p.g(context, "context");
        p.g(uri, "uri");
        Uri storePictureUri = this.a.parseStorePictureUri(uri);
        if (storePictureUri == null) {
            CommonLog.e("MraidStorePictureDeeplinkProcessor", "processUrl (storePictureUri is null)", new Object[0]);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, executable);
        } else {
            r rVar = this.b;
            Context applicationContext = context.getApplicationContext();
            p.f(applicationContext, "context.applicationContext");
            rVar.a(applicationContext, storePictureUri, executable);
        }
    }

    @Override // io.bidmachine.rendering.internal.deeplinkprocessor.b
    public void a(Context context, String str, Executable executable) {
        b.a.a(this, context, str, executable);
    }
}
