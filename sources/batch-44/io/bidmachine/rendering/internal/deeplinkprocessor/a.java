package io.bidmachine.rendering.internal.deeplinkprocessor;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import io.bidmachine.iab.utils.CommonLog;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.rendering.utils.UrlHandler;
import io.bidmachine.util.Executable;
import io.bidmachine.util.Utils;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a implements io.bidmachine.rendering.internal.deeplinkprocessor.b {
    public static final C0002a a = new C0002a(null);

    public static final class b implements Executable {
        private final Uri a;
        private final Executable b;

        public b(Uri uri, Executable executable) {
            p.g(uri, "baseUri");
            this.a = uri;
            this.b = executable;
        }

        public void a(boolean z) {
            if (z) {
                UrlHandler.track$bidmachine_android_rendering_d_2_5_2(this.a.getQueryParameter("fallbackTrackingUrl"));
            }
            UiUtils.onUiThreadWithArgSafely(Boolean.valueOf(z), this.b);
        }

        public /* bridge */ /* synthetic */ void execute(Object obj) {
            a(((Boolean) obj).booleanValue());
        }

        public /* bridge */ /* synthetic */ boolean executeSafely(Object obj) {
            return super.executeSafely(obj);
        }
    }

    public static final class c implements Executable {
        private final Uri a;
        private final Executable b;
        private final Context c;

        public c(Context context, Uri uri, Executable executable) {
            p.g(context, "context");
            p.g(uri, "baseUri");
            this.a = uri;
            this.b = executable;
            Context applicationContext = context.getApplicationContext();
            p.f(applicationContext, "context.applicationContext");
            this.c = applicationContext;
        }

        public void a(boolean z) {
            if (z) {
                UrlHandler.track$bidmachine_android_rendering_d_2_5_2(this.a.getQueryParameter("primaryTrackingUrl"));
                UiUtils.onUiThreadWithArgSafely(Boolean.TRUE, this.b);
                return;
            }
            String queryParameter = this.a.getQueryParameter("fallbackUrl");
            if (queryParameter == null || queryParameter.length() == 0) {
                UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, this.b);
                return;
            }
            Uri validUri = Utils.getValidUri(queryParameter);
            if (validUri == null) {
                UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, this.b);
            } else {
                UrlHandler.openBrowser(this.c, validUri, new b(this.a, this.b));
            }
        }

        public /* bridge */ /* synthetic */ void execute(Object obj) {
            a(((Boolean) obj).booleanValue());
        }

        public /* bridge */ /* synthetic */ boolean executeSafely(Object obj) {
            return super.executeSafely(obj);
        }
    }

    @Override // io.bidmachine.rendering.internal.deeplinkprocessor.b
    public boolean a(Uri uri) {
        p.g(uri, "uri");
        return p.b("bmlink", uri.getScheme());
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.deeplinkprocessor.a$a, reason: collision with other inner class name */
    public static final class C0002a {
        private C0002a() {
        }

        public /* synthetic */ C0002a(i iVar) {
            this();
        }
    }

    @Override // io.bidmachine.rendering.internal.deeplinkprocessor.b
    public void a(Context context, Uri uri, Executable executable) {
        p.g(context, "context");
        p.g(uri, "uri");
        String queryParameter = uri.getQueryParameter("primaryUrl");
        if (TextUtils.isEmpty(queryParameter)) {
            CommonLog.e("BMDeeplinkProcessor", "processUrl (primaryUrl is null or empty)", new Object[0]);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, executable);
            return;
        }
        Uri validUri = Utils.getValidUri(queryParameter);
        if (validUri != null) {
            UrlHandler.openBrowser(context, validUri, new c(context, uri, executable));
        } else {
            CommonLog.e("BMDeeplinkProcessor", "processUrl (primaryUri is null)", new Object[0]);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, executable);
        }
    }

    @Override // io.bidmachine.rendering.internal.deeplinkprocessor.b
    public void a(Context context, String str, Executable executable) {
        io.bidmachine.rendering.internal.deeplinkprocessor.b.a.a(this, context, str, executable);
    }
}
