package com.facebook.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FacebookWebFallbackDialog.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class m extends o0 {
    public static final a r = new a(null);
    public static final String s = m.class.getName();
    public boolean q;

    /* JADX INFO: compiled from: FacebookWebFallbackDialog.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final m a(Context context, String str, String str2) {
            wh.p.g(context, "context");
            wh.p.g(str, "url");
            wh.p.g(str2, "expectedRedirectUrl");
            o0.s(context);
            return new m(context, str, str2, null);
        }
    }

    public m(Context context, String str, String str2) {
        super(context, str);
        A(str2);
    }

    public /* synthetic */ m(Context context, String str, String str2, wh.i iVar) {
        this(context, str, str2);
    }

    public static final void F(m mVar) {
        wh.p.g(mVar, "this$0");
        super.cancel();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        WebView webViewR = r();
        if (u() && !t() && webViewR != null && webViewR.isShown()) {
            if (this.q) {
                return;
            }
            this.q = true;
            webViewR.loadUrl(wh.p.p("javascript:", "(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();"));
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.facebook.internal.l
                @Override // java.lang.Runnable
                public final void run() {
                    m.F(this.a);
                }
            }, 1500L);
            return;
        }
        super.cancel();
    }

    public Bundle w(String str) {
        Uri uri = Uri.parse(str);
        j0 j0Var = j0.a;
        Bundle bundleJ0 = j0.j0(uri.getQuery());
        String string = bundleJ0.getString("bridge_args");
        bundleJ0.remove("bridge_args");
        if (!j0.X(string)) {
            try {
                bundleJ0.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", c.a(new JSONObject(string)));
            } catch (JSONException e) {
                j0 j0Var2 = j0.a;
                j0.f0(s, "Unable to parse bridge_args JSON", e);
            }
        }
        String string2 = bundleJ0.getString("method_results");
        bundleJ0.remove("method_results");
        if (!j0.X(string2)) {
            try {
                bundleJ0.putBundle("com.facebook.platform.protocol.RESULT_ARGS", c.a(new JSONObject(string2)));
            } catch (JSONException e2) {
                j0 j0Var3 = j0.a;
                j0.f0(s, "Unable to parse bridge_args JSON", e2);
            }
        }
        bundleJ0.remove("version");
        bundleJ0.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", d0.u());
        return bundleJ0;
    }
}
