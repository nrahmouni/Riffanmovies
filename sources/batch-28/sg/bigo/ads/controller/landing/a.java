package sg.bigo.ads.controller.landing;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import java.util.HashMap;
import sg.bigo.ads.core.h.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a {

    @NonNull
    public final sg.bigo.ads.api.core.c a;

    @NonNull
    public final sg.bigo.ads.api.core.c.b b;
    public final int c;
    public boolean d = false;
    public String e = "";
    public e f;
    public long g;

    /* JADX INFO: renamed from: sg.bigo.ads.controller.landing.a$3, reason: invalid class name */
    public class AnonymousClass3 implements InterfaceC0025a {
        public AnonymousClass3() {
        }

        @Override // sg.bigo.ads.controller.landing.a.InterfaceC0025a
        public final void a(String str) {
            sg.bigo.ads.common.t.a.a(0, 3, "Preload", "preloadWebView onStart preloadType = " + a.this.c + ", url = " + str);
        }

        @Override // sg.bigo.ads.controller.landing.a.InterfaceC0025a
        public final void a(String str, long j, boolean z, int i) {
            a.this.d = z;
            HashMap map = new HashMap();
            map.put("land_way", String.valueOf(i));
            sg.bigo.ads.core.d.b.a(a.this.a, "preload_cost", j, z ? 1 : 0, map);
            sg.bigo.ads.common.t.a.a(0, 3, "Preload", "preload landing page onComplete preloadType=" + a.this.c + ", success = " + z + ", cost = " + j + ", url = " + str);
            if (z) {
                return;
            }
            a.this.a();
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.controller.landing.a$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ int c;
        public final /* synthetic */ InterfaceC0025a d;
        public final /* synthetic */ String e;

        public AnonymousClass4(String str, Context context, int i, InterfaceC0025a interfaceC0025a, String str2) {
            this.a = str;
            this.b = context;
            this.c = i;
            this.d = interfaceC0025a;
            this.e = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            int i = aVar.c;
            if (i != 1) {
                if (i == 4 || i == 5) {
                    a.a(aVar, this.b, this.e, this.c, this.d);
                    return;
                }
                return;
            }
            Uri uri = Uri.parse(this.a);
            a.a(a.this, this.b, uri.getScheme() + "://" + uri.getHost(), this.c, this.d);
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.controller.landing.a$a, reason: collision with other inner class name */
    public interface InterfaceC0025a {
        void a(String str);

        void a(String str, long j, boolean z, int i);
    }

    public a(@NonNull sg.bigo.ads.api.core.c cVar) {
        this.a = cVar;
        sg.bigo.ads.api.core.c.b bVarN = cVar.N();
        this.b = bVarN;
        this.c = bVarN.f();
    }

    public static /* synthetic */ void a(a aVar, Context context, final String str, int i, final InterfaceC0025a interfaceC0025a) {
        if (i == 0) {
            aVar.a(context, str, interfaceC0025a);
            return;
        }
        if (i != 2) {
            sg.bigo.ads.common.t.a.a(0, "Preload", "PreloadLand: error open type.");
            return;
        }
        aVar.g = SystemClock.elapsedRealtime();
        sg.bigo.ads.a.a.a aVar2 = new sg.bigo.ads.a.a.a();
        aVar2.a = str;
        sg.bigo.ads.a.a aVarA = aVar2.a();
        sg.bigo.ads.a.c.a(context, aVarA.a, new sg.bigo.ads.a.a.b() { // from class: sg.bigo.ads.controller.landing.a.1
            public final void a(Context context2, String str2, final int i2, String str3) {
                sg.bigo.ads.common.t.a.a(0, 3, "Preload", "Preload by chrome tabs failed, using webView.");
                a.this.a(context2, str2, new InterfaceC0025a() { // from class: sg.bigo.ads.controller.landing.a.1.1
                    @Override // sg.bigo.ads.controller.landing.a.InterfaceC0025a
                    public final void a(String str4) {
                        InterfaceC0025a interfaceC0025a2 = interfaceC0025a;
                        if (interfaceC0025a2 != null) {
                            interfaceC0025a2.a(str4);
                        }
                    }

                    @Override // sg.bigo.ads.controller.landing.a.InterfaceC0025a
                    public final void a(String str4, long j, boolean z, int i3) {
                        InterfaceC0025a interfaceC0025a2 = interfaceC0025a;
                        if (interfaceC0025a2 != null) {
                            interfaceC0025a2.a(str4, j, z, d.a(i2));
                        }
                    }
                });
            }

            public final void a(String str2, String str3, String str4) {
                InterfaceC0025a interfaceC0025a2 = interfaceC0025a;
                if (interfaceC0025a2 != null) {
                    interfaceC0025a2.a(str, SystemClock.elapsedRealtime() - a.this.g, true, 2);
                }
            }
        });
    }

    public final void a() {
        sg.bigo.ads.common.t.a.a(0, 3, "Preload", "recycleLandWebView isPreloadWebViewReady=" + this.d);
        e eVar = this.f;
        if (eVar != null) {
            eVar.destroy();
            this.f = null;
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void a(Context context, final String str, @NonNull final InterfaceC0025a interfaceC0025a) {
        this.g = SystemClock.elapsedRealtime();
        interfaceC0025a.a(str);
        e eVarA = e.a(context);
        this.f = eVarA;
        if (eVarA == null) {
            return;
        }
        eVarA.setWebChromeClient(new sg.bigo.ads.core.h.c());
        this.f.setWebViewClient(new sg.bigo.ads.core.h.d() { // from class: sg.bigo.ads.controller.landing.a.2
            public final void a(RenderProcessGoneDetail renderProcessGoneDetail) {
                a.this.f = null;
                interfaceC0025a.a(str, SystemClock.elapsedRealtime() - a.this.g, false, 0);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                sg.bigo.ads.common.t.a.a(0, 3, "Preload", "onPageFinished: url=" + webView.getUrl());
                interfaceC0025a.a(str2, SystemClock.elapsedRealtime() - a.this.g, true, 0);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                sg.bigo.ads.common.t.a.b("Preload", "onReceivedError: " + i + " " + str2);
                interfaceC0025a.a(str, SystemClock.elapsedRealtime() - a.this.g, false, 0);
            }

            @Override // android.webkit.WebViewClient
            @TargetApi(23)
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest.isForMainFrame()) {
                    onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
                }
            }

            @Override // android.webkit.WebViewClient
            @TargetApi(23)
            public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    onReceivedError(webView, webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), webResourceRequest.getUrl().toString());
                }
            }
        });
        this.f.setLeft(0);
        this.f.setTop(0);
        this.f.setRight(sg.bigo.ads.common.utils.e.b(context));
        this.f.setBottom(sg.bigo.ads.common.utils.e.c(context) - sg.bigo.ads.common.utils.e.a(context, 55));
        this.f.loadUrl(str);
    }

    public final boolean b() {
        int i = this.c;
        return i == 3 || i == 4;
    }
}
