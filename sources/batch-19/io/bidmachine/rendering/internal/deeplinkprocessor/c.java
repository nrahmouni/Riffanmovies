package io.bidmachine.rendering.internal.deeplinkprocessor;

import android.content.Context;
import android.net.Uri;
import io.bidmachine.iab.mraid.MraidCalendarEvent;
import io.bidmachine.iab.mraid.MraidNativeFeatureUrlParser;
import io.bidmachine.iab.utils.CommonLog;
import io.bidmachine.rendering.internal.l;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.Executable;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c implements b {
    public static final a c = new a(null);
    private final MraidNativeFeatureUrlParser a;
    private final l b;

    public c(MraidNativeFeatureUrlParser mraidNativeFeatureUrlParser, l lVar) {
        p.g(mraidNativeFeatureUrlParser, "mraidNativeFeatureUrlParser");
        p.g(lVar, "intentLauncher");
        this.a = mraidNativeFeatureUrlParser;
        this.b = lVar;
    }

    public boolean a(Uri uri) {
        p.g(uri, "uri");
        return p.b("calendar", uri.getScheme());
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }
    }

    public void a(Context context, Uri uri, Executable executable) {
        p.g(context, "context");
        p.g(uri, "uri");
        MraidCalendarEvent calendarEvent = this.a.parseCalendarEvent(uri);
        if (calendarEvent != null) {
            this.b.a(context, calendarEvent, executable);
        } else {
            CommonLog.e("MraidCalendarDeeplinkProcessor", "processUrl (mraidCalendarEvent is null)", new Object[0]);
            UiUtils.onUiThreadWithArgSafely(Boolean.FALSE, executable);
        }
    }

    public void a(Context context, String str, Executable executable) {
        b.a.a(this, context, str, executable);
    }
}
