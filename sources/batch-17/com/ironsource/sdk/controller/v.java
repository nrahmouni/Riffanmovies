package com.ironsource.sdk.controller;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.CountDownTimer;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.ironsource.a4;
import com.ironsource.a9;
import com.ironsource.d9;
import com.ironsource.db;
import com.ironsource.fh;
import com.ironsource.g9;
import com.ironsource.h9;
import com.ironsource.hp;
import com.ironsource.i1;
import com.ironsource.ih;
import com.ironsource.ip;
import com.ironsource.ir;
import com.ironsource.jh;
import com.ironsource.jr;
import com.ironsource.k9;
import com.ironsource.kh;
import com.ironsource.l0;
import com.ironsource.lg;
import com.ironsource.lk;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.ms;
import com.ironsource.n9;
import com.ironsource.nh;
import com.ironsource.nk;
import com.ironsource.ov;
import com.ironsource.p9;
import com.ironsource.ph;
import com.ironsource.q3;
import com.ironsource.qm;
import com.ironsource.r9;
import com.ironsource.rf;
import com.ironsource.rh;
import com.ironsource.s3;
import com.ironsource.s9;
import com.ironsource.sa;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.sm;
import com.ironsource.sw;
import com.ironsource.t9;
import com.ironsource.ta;
import com.ironsource.to;
import com.ironsource.tw;
import com.ironsource.u8;
import com.ironsource.u9;
import com.ironsource.ue;
import com.ironsource.uk;
import com.ironsource.vv;
import com.ironsource.w8;
import com.ironsource.wa;
import com.ironsource.wo;
import com.ironsource.x2;
import com.ironsource.x8;
import com.ironsource.x9;
import com.ironsource.xe;
import com.ironsource.xo;
import com.ironsource.y2;
import com.ironsource.ye;
import com.ironsource.yk;
import com.ironsource.yo;
import com.ironsource.zg;
import com.ironsource.zh;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class v implements com.ironsource.sdk.controller.l, to, DownloadListener {
    private static final String b0 = "about:blank";
    public static int c0 = 0;
    public static String d0 = "is_store";
    public static String e0 = "external_url";
    public static String f0 = "secondary_web_view";
    private static String g0 = "success";
    private static String h0 = "fail";
    private String A;
    private com.ironsource.sdk.controller.d B;
    private vv C;
    private y2 D;
    private ta G;
    private com.ironsource.sdk.controller.o H;
    private com.ironsource.sdk.controller.q I;
    private com.ironsource.sdk.controller.u J;
    private com.ironsource.sdk.controller.i K;
    private com.ironsource.sdk.controller.a L;
    private com.ironsource.sdk.controller.j M;
    private q3 N;
    private x9 O;
    private sw P;
    private com.ironsource.sdk.controller.c Q;
    private u8 R;
    private JSONObject S;
    private com.ironsource.sdk.controller.l.a T;
    private com.ironsource.sdk.controller.l.b U;
    private k9 V;
    private boolean W;
    public d9 Y;
    public final nk Z;
    private final lg a;
    private wo a0;
    private g9 b;
    private String f;
    private String g;
    private final db h;
    private boolean i;
    private p j;
    private boolean k;
    private CountDownTimer l;
    public CountDownTimer m;
    private final o q;
    private View r;
    private FrameLayout s;
    private WebChromeClient.CustomViewCallback t;
    private FrameLayout u;
    private u v;
    private String w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private u9 f450x;
    private t9 y;
    private s9 z;
    private String c = v.class.getSimpleName();
    private String d = "IronSource";
    private final String e = "We're sorry, some error occurred. we will investigate it";
    private int n = 50;
    private int o = 50;
    private String p = "top-right";
    private Object E = new Object();
    private boolean F = false;
    private final rf X = qm.S().f();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.a(1);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ jh a;

        public b(jh jhVar) {
            this.a = jhVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.Q.b("controller html - failed to download - " + this.a.b());
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ Context a;

        public c(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.e(this.a);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ Context a;

        public d(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.f(this.a);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ ih.e a;
        public final /* synthetic */ String b;

        public e(ih.e eVar, String str) {
            this.a = eVar;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            r9 r9VarA;
            ih.e eVar = this.a;
            if ((eVar == ih.e.c || eVar == ih.e.b) && (r9VarA = v.this.a(eVar)) != null) {
                r9VarA.a(this.a, this.b);
            }
        }
    }

    public class f extends u8 {
        public f(JSONObject jSONObject, Context context) {
            super(jSONObject, context);
        }

        public void a() {
            if (v.this.i) {
                v.this.m("none");
            }
        }

        public void a(String str, JSONObject jSONObject) {
            if (v.this.i) {
                v.this.m(str);
            }
        }

        public void b(String str, JSONObject jSONObject) {
            if (jSONObject == null || !v.this.i) {
                return;
            }
            try {
                jSONObject.put("connectionType", str);
                v.this.e(jSONObject);
            } catch (JSONException e) {
                n9.d().a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public class g implements sw {
        public g() {
        }

        public void a(String str, JSONObject jSONObject) {
            v.this.i(v.this.e(str, jSONObject.toString()));
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ WebView b;
        public final /* synthetic */ String c;

        public h(JSONObject jSONObject, WebView webView, String str) {
            this.a = jSONObject;
            this.b = webView;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.a(this.a, this.b);
            v.this.l(v.b0);
            v.this.l(this.c);
        }
    }

    public class i extends CountDownTimer {
        public final /* synthetic */ int a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.Q.b("controller html - failed to load into web-view");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(long j, long j2, int i) {
            super(j, j2);
            this.a = i;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.i(v.this.c, "Loading Controller Timer Finish");
            int i = this.a;
            if (i == 3) {
                v.this.b(new a());
            } else {
                v.this.a(i + 1);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            Logger.i(v.this.c, "Loading Controller Timer Tick " + j);
        }
    }

    public class j implements s {
        public j() {
        }

        @Override // com.ironsource.sdk.controller.v.s
        public void a(String str, ih.e eVar, sa saVar) {
            v.this.a(str, eVar, saVar);
        }
    }

    public class k implements s {
        public k() {
        }

        @Override // com.ironsource.sdk.controller.v.s
        public void a(String str, ih.e eVar, sa saVar) {
            v.this.a(str, eVar, saVar);
        }
    }

    public class l implements s {
        public l() {
        }

        @Override // com.ironsource.sdk.controller.v.s
        public void a(String str, ih.e eVar, sa saVar) {
            v.this.a(str, eVar, saVar);
        }
    }

    public class m implements Runnable {
        public final /* synthetic */ ih.e a;
        public final /* synthetic */ sa b;
        public final /* synthetic */ String c;

        public m(ih.e eVar, sa saVar, String str) {
            this.a = eVar;
            this.b = saVar;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            sa saVar;
            ih.e eVar = ih.e.c;
            ih.e eVar2 = this.a;
            if ((eVar != eVar2 && ih.e.b != eVar2 && ih.e.a != eVar2) || (saVar = this.b) == null || TextUtils.isEmpty(saVar.h())) {
                return;
            }
            r9 r9VarA = v.this.a(this.a);
            Log.d(v.this.c, "onAdProductInitFailed (message:" + this.c + ")(" + this.a + ")");
            if (r9VarA != null) {
                r9VarA.a(this.a, this.b.h(), this.c);
            }
        }
    }

    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.a(1);
        }
    }

    public class o extends WebChromeClient {
        private o() {
        }

        public /* synthetic */ o(v vVar, f fVar) {
            this();
        }

        @Override // android.webkit.WebChromeClient
        public View getVideoLoadingProgressView() {
            FrameLayout frameLayout = new FrameLayout(v.this.Z.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Logger.i("MyApplication", consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebChromeClient(this);
            webView2.setWebViewClient(new q(v.this, null));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            Logger.i("onCreateWindow", "onCreateWindow");
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            Logger.i("Test", "onHideCustomView");
            if (v.this.r == null) {
                return;
            }
            v.this.r.setVisibility(8);
            v.this.s.removeView(v.this.r);
            v.this.r = null;
            v.this.s.setVisibility(8);
            v.this.t.onCustomViewHidden();
            v.this.Z.setVisibility(0);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            Logger.i("Test", "onShowCustomView");
            v.this.Z.setVisibility(8);
            if (v.this.r != null) {
                Logger.i("Test", "mCustomView != null");
                customViewCallback.onCustomViewHidden();
                return;
            }
            Logger.i("Test", "mCustomView == null");
            v.this.s.addView(view);
            v.this.r = view;
            v.this.t = customViewCallback;
            v.this.s.setVisibility(0);
        }
    }

    public static class p {
        public ih.e a;
        public String b;

        public p(ih.e eVar, String str) {
            this.a = eVar;
            this.b = str;
        }

        public String a() {
            return this.b;
        }

        public ih.e b() {
            return this.a;
        }
    }

    public class q extends WebViewClient {
        private q() {
        }

        public /* synthetic */ q(v vVar, f fVar) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.supersonicads");
            p0.startActivity(p1);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.supersonicads", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            CreativeInfoManager.onWebViewPageFinished("com.supersonicads", view, url);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.e(v.this.c, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            return true;
        }

        public boolean safedk_v$q_shouldOverrideUrlLoading_680acaebe0aa5248a467f75da7c82dcd(WebView p0, String p1) {
            Context contextQ = v.this.q();
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(contextQ, new OpenUrlActivity.e(new com.ironsource.sdk.controller.k.b()).a(p1).b(false).a(contextQ));
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders("com.supersonicads", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse("com.supersonicads", view, url, super.shouldInterceptRequest(view, url));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            com.safedk.android.utils.Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/v$q;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean zSafedk_v$q_shouldOverrideUrlLoading_680acaebe0aa5248a467f75da7c82dcd = safedk_v$q_shouldOverrideUrlLoading_680acaebe0aa5248a467f75da7c82dcd(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading("com.supersonicads", webView, str, zSafedk_v$q_shouldOverrideUrlLoading_680acaebe0aa5248a467f75da7c82dcd);
            return zSafedk_v$q_shouldOverrideUrlLoading_680acaebe0aa5248a467f75da7c82dcd;
        }
    }

    public class r {

        public class a implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;

            public a(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(v.this.c, "onRVShowFail(message:" + this.a + ")");
                v.this.f450x.d(this.b, str);
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ String a;

            public b(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(v.this.c, "onInterstitialInitSuccess()");
                v.this.y.a(ih.e.b, this.a, null);
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;

            public c(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(v.this.c, "onInterstitialInitFail(message:" + str + ")");
                v.this.y.a(ih.e.b, this.b, str);
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ r9 a;
            public final /* synthetic */ ih.e b;
            public final /* synthetic */ String c;

            public d(r9 r9Var, ih.e eVar, String str) {
                this.a = r9Var;
                this.b = eVar;
                this.c = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.c(this.b, this.c);
            }
        }

        public class e implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ JSONObject b;

            public e(String str, JSONObject jSONObject) {
                this.a = str;
                this.b = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.y.a(this.a, this.b);
            }
        }

        public class f implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;

            public f(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                v.this.y.c(this.b, str);
            }
        }

        public class g implements Runnable {
            public final /* synthetic */ String a;

            public g(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(v.this.c, "onBannerInitSuccess()");
                v.this.z.a(ih.e.a, this.a, null);
            }
        }

        public class h implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;

            public h(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(v.this.c, "onBannerInitFail(message:" + str + ")");
                v.this.z.a(ih.e.a, this.b, str);
            }
        }

        public class i implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ zg b;

            public i(String str, zg zgVar) {
                this.a = str;
                this.b = zgVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(v.this.c, "onBannerLoadSuccess()");
                v.this.z.a(this.a, this.b);
            }
        }

        public class j implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;

            public j(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(v.this.c, "onLoadBannerFail()");
                String str = this.a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                v.this.z.a(this.b, str);
            }
        }

        public class k implements Runnable {
            public k() {
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.F();
            }
        }

        public class l implements Runnable {
            public final /* synthetic */ String a;

            public l(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (IronSourceVideoBridge.jsonObjectInit(this.a).has("msgId")) {
                        v.this.T.a(com.ironsource.sdk.controller.f.a.a(this.a));
                    } else {
                        v.this.U.a(sm.a(this.a));
                    }
                } catch (JSONException e) {
                    n9.d().a(e);
                    Logger.e(v.this.c, "failed to parse received message");
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        }

        public class m implements Runnable {
            public final /* synthetic */ ih.e a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ JSONObject d;

            public m(ih.e eVar, String str, String str2, JSONObject jSONObject) {
                this.a = eVar;
                this.b = str;
                this.c = str2;
                this.d = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                r9 r9VarA;
                ih.e eVar = this.a;
                if ((eVar == ih.e.b || eVar == ih.e.c || eVar == ih.e.a) && (r9VarA = v.this.a(eVar)) != null) {
                    r9VarA.a(this.a, this.b, this.c, this.d);
                }
            }
        }

        public class n implements Runnable {
            public final /* synthetic */ String a;

            public n(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.i(v.this.c, "omidAPI(" + this.a + ")");
                    v.this.H.a(new jr(this.a).toString(), r.this.new w());
                } catch (Exception e) {
                    n9.d().a(e);
                    IronLog.INTERNAL.error(e.toString());
                    Logger.i(v.this.c, "omidAPI failed with exception " + e.getMessage());
                }
            }
        }

        public class o implements Runnable {
            public o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.B();
            }
        }

        public class p implements Runnable {
            public p() {
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.Z.removeJavascriptInterface("GenerateTokenForMessaging");
            }
        }

        public class q implements Runnable {
            public q() {
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.Z.getSettings().setMixedContentMode(0);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$r, reason: collision with other inner class name */
        public class RunnableC0007r implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;
            public final /* synthetic */ x2 c;

            public RunnableC0007r(int i, String str, x2 x2Var) {
                this.a = i;
                this.b = str;
                this.c = x2Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a <= 0) {
                    v.this.f450x.c(this.b);
                } else {
                    Log.d(v.this.c, "onRVInitSuccess()");
                    v.this.f450x.a(ih.e.c, this.b, this.c);
                }
            }
        }

        public class s implements Runnable {
            public final /* synthetic */ String a;

            public s(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    v.this.M.a(IronSourceVideoBridge.jsonObjectInit(this.a), r.this.new w());
                } catch (Exception e) {
                    n9.d().a(e);
                    IronLog.INTERNAL.error(e.toString());
                    Logger.i(v.this.c, "fileSystemAPI failed with exception " + e.getMessage());
                }
            }
        }

        public class t implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;

            public t(String str, String str2, int i) {
                this.a = str;
                this.b = str2;
                this.c = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.equalsIgnoreCase(ih.e.c.toString())) {
                    v.this.f450x.a(this.b, this.c);
                }
            }
        }

        public class u implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ int b;

            public u(String str, int i) {
                this.a = str;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.y.onInterstitialAdRewarded(this.a, this.b);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$v, reason: collision with other inner class name */
        public class RunnableC0008v implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;

            public RunnableC0008v(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(v.this.c, "onRVInitFail(message:" + str + ")");
                v.this.f450x.a(ih.e.c, this.b, str);
            }
        }

        public class w implements uk {
            public w() {
            }

            public void a(boolean z, String str, jr jrVar) {
                jrVar.b(z ? v.g0 : v.h0, str);
                v.this.a(jrVar.toString(), z, (String) null, (String) null);
            }

            public void a(boolean z, String str, String str2) {
                jr jrVar = new jr();
                jrVar.b(z ? v.g0 : v.h0, str);
                jrVar.b("data", str2);
                v.this.a(jrVar.toString(), z, (String) null, (String) null);
            }

            public void a(boolean z, String str, JSONObject jSONObject) {
                try {
                    jSONObject.put(z ? v.g0 : v.h0, str);
                    v.this.a(jSONObject.toString(), z, (String) null, (String) null);
                } catch (JSONException e) {
                    n9.d().a(e);
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        }

        public r() {
        }

        private void a(String str, int i2) {
            sa saVarA;
            v vVar = v.this;
            ih.e eVar = ih.e.b;
            if (vVar.q(eVar.toString()) && (saVarA = v.this.G.a(eVar, str)) != null && saVarA.k()) {
                v.this.b(new u(str, i2));
            }
        }

        private void a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            v.this.i(v.this.e(str, str2));
        }

        private void a(String str, boolean z) {
            sa saVarA = v.this.G.a(ih.e.b, str);
            if (saVarA != null) {
                saVarA.a(z);
            }
        }

        private void a(JSONObject jSONObject) {
            try {
                jSONObject.put("controllerSourceData", v.this.B.f());
            } catch (Exception e2) {
                n9.d().a(e2);
                Logger.d(v.this.c, "Unable to add controller source data into controllerConfig");
            }
        }

        private void a(JSONObject jSONObject, String str) {
            if (a(str)) {
                try {
                    JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
                    jSONObject.putOpt("testerABGroup", jSONObjectJsonObjectInit.get("testerABGroup"));
                    jSONObject.putOpt("testFriendlyName", jSONObjectJsonObjectInit.get("testFriendlyName"));
                } catch (JSONException e2) {
                    n9.d().a(e2);
                    Logger.d(v.this.c, "getControllerConfig Error while parsing Tester AB Group parameters");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(boolean z, String str) {
            if (z) {
                v.this.y.b(ih.e.b, str);
                v.this.y.b(str);
            }
            a(str, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(boolean z, String str, String str2) {
            if (z) {
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                v.this.y.b(str2, str);
            }
            a(str2, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(String str) {
            try {
                q3.a aVarA = v.this.N.a(v.this.Z.getContext(), s3.a(str));
                v.this.i(v.this.e(aVarA.f(), aVarA.i().toString()));
            } catch (Exception e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        private void b(JSONObject jSONObject) {
            try {
                FeaturesManager featuresManager = FeaturesManager.getInstance();
                if (featuresManager.a().isEmpty()) {
                    return;
                }
                jSONObject.put("nativeFeatures", new JSONArray((Collection) featuresManager.a()));
            } catch (Exception e2) {
                n9.d().a(e2);
                ph.a(ir.p, new kh().a("callfailreason", e2.getMessage()).a());
                Logger.d(v.this.c, "getControllerConfig Error while adding supported features data from FeaturesManager");
            }
        }

        private void c(JSONObject jSONObject) {
            b(jSONObject);
            a(jSONObject, SDKUtils.getTesterParameters());
            if (v.this.W) {
                return;
            }
            a(jSONObject);
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.supersonicads");
            p0.startActivity(p1);
        }

        public boolean a(String str) {
            if (TextUtils.isEmpty(str) || str.contains("-1")) {
                return false;
            }
            try {
                JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
                return (jSONObjectJsonObjectInit.getString("testerABGroup").isEmpty() || jSONObjectJsonObjectInit.getString("testFriendlyName").isEmpty()) ? false : true;
            } catch (JSONException e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
                return false;
            }
        }

        @JavascriptInterface
        public void adClicked(String str) {
            Logger.i(v.this.c, "adClicked(" + str + ")");
            jr jrVar = new jr(str);
            String strD = jrVar.d("productType");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                return;
            }
            ih.e eVarG = v.this.g(strD);
            r9 r9VarA = v.this.a(eVarG);
            if (eVarG == null || r9VarA == null) {
                return;
            }
            v.this.b(new d(r9VarA, eVarG, strFetchDemandSourceId));
        }

        @JavascriptInterface
        public void adCredited(String str) {
            Log.d(v.this.d, "adCredited(" + str + ")");
            jr jrVar = new jr(str);
            String strD = jrVar.d("credits");
            int i2 = strD != null ? Integer.parseInt(strD) : 0;
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            String strD2 = jrVar.d("productType");
            if (TextUtils.isEmpty(strD2)) {
                Log.d(v.this.d, "adCredited | product type is missing");
            }
            if (ih.e.b.toString().equalsIgnoreCase(strD2)) {
                a(strFetchDemandSourceId, i2);
            } else if (v.this.q(strD2)) {
                v.this.b(new t(strD2, strFetchDemandSourceId, i2));
            }
        }

        @JavascriptInterface
        public void adUnitsReady(String str) {
            Logger.i(v.this.c, "adUnitsReady(" + str + ")");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(new jr(str));
            x2 x2Var = new x2(str);
            if (!x2Var.g()) {
                v.this.a(str, false, "Num Of Ad Units Do Not Exist", (String) null);
                return;
            }
            v.this.a(str, true, (String) null, (String) null);
            String strD = x2Var.d();
            if (ih.e.c.toString().equalsIgnoreCase(strD) && v.this.q(strD)) {
                v.this.b(new RunnableC0007r(Integer.parseInt(x2Var.c()), strFetchDemandSourceId, x2Var));
            }
        }

        @JavascriptInterface
        public void adViewAPI(String str) {
            try {
                Logger.i(v.this.c, "adViewAPI(" + str + ")");
                v.this.L.a(new jr(str).toString(), new w());
            } catch (Exception e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
                Logger.i(v.this.c, "adViewAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void androidSandboxApi(String str) {
            lg.a.b(new f0(this, str));
        }

        @JavascriptInterface
        public void bannerViewAPI(String str) {
            Logger.i(v.this.c, "bannerViewAPI is not supported in this native version, only adview API");
        }

        public void c(String str) {
            v.this.i(v.this.a("unauthorizedMessage", str, (String) null, (String) null));
        }

        @JavascriptInterface
        public void cleanAdInstance(String str) {
            ih.e eVarG;
            try {
                Logger.i(v.this.c, "cleanAdInstance(" + str + ")");
                jr jrVar = new jr(str);
                String strD = jrVar.d("productType");
                String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
                if (TextUtils.isEmpty(strFetchDemandSourceId) || (eVarG = v.this.g(strD)) == null) {
                    return;
                }
                v.this.G.b(eVarG, strFetchDemandSourceId);
            } catch (Exception e2) {
                n9.d().a(e2);
                v.this.a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void clearLastUpdateTimeData(String str) {
            try {
                ArrayList arrayListA = lk.e().a();
                jr jrVar = new jr(str);
                if (!arrayListA.isEmpty()) {
                    jrVar.b("removedAdsLastUpdateTime", arrayListA.toString());
                }
                v.this.a(jrVar.toString(), true, (String) null, (String) null);
            } catch (Exception e2) {
                n9.d().a(e2);
                v.this.a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        public void d(String str) {
            v.this.i(v.this.a("unhandledNativeException", str, (String) null, (String) null));
        }

        @JavascriptInterface
        public void deleteFile(String str) {
            try {
                Logger.i(v.this.c, "deleteFile(" + str + ")");
                jr jrVar = new jr(str);
                String strD = jrVar.d("file");
                String strD2 = jrVar.d("path");
                if (strD2 != null && !TextUtils.isEmpty(strD)) {
                    rh rhVar = new rh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(v.this.A, strD2), strD);
                    IronSourceStorageUtils.ensurePathSafety(rhVar, v.this.A);
                    if (!rhVar.exists()) {
                        v.this.a(str, false, "File not exist", "1");
                        return;
                    } else {
                        v.this.a(str, IronSourceStorageUtils.deleteFile(rhVar), (String) null, (String) null);
                        return;
                    }
                }
                v.this.a(str, false, "Missing parameters for file", "1");
            } catch (Exception e2) {
                n9.d().a(e2);
                v.this.a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void deleteFolder(String str) {
            try {
                Logger.i(v.this.c, "deleteFolder(" + str + ")");
                String strD = new jr(str).d("path");
                if (strD == null) {
                    v.this.a(str, false, "Missing parameters for file", "1");
                    return;
                }
                rh rhVar = new rh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(v.this.A, strD));
                IronSourceStorageUtils.ensurePathSafety(rhVar, v.this.A);
                if (!rhVar.exists()) {
                    v.this.a(str, false, "Folder not exist", "1");
                } else {
                    v.this.a(str, IronSourceStorageUtils.deleteFolder(rhVar.getPath()), (String) null, (String) null);
                }
            } catch (Exception e2) {
                n9.d().a(e2);
                v.this.a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void deviceDataAPI(String str) {
            try {
                Logger.i(v.this.c, "deviceDataAPI(" + str + ")");
                v.this.K.a(new jr(str).toString(), new w());
            } catch (Exception e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
                Logger.i(v.this.c, "deviceDataAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void displayWebView(String str) {
            Logger.i(v.this.c, "displayWebView(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
            jr jrVar = new jr(str);
            boolean zBooleanValue = ((Boolean) jrVar.b("display")).booleanValue();
            String strD = jrVar.d("productType");
            boolean zC = jrVar.c("standaloneView");
            String strD2 = jrVar.d("adViewId");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            boolean zC2 = jrVar.c("ctrWVPauseResume");
            if (!zBooleanValue) {
                v.this.a(u.Gone);
                v.this.o();
                return;
            }
            v.this.F = jrVar.c("immersive");
            boolean zC3 = jrVar.c("activityThemeTranslucent");
            u uVarV = v.this.v();
            u uVar = u.Display;
            if (uVarV == uVar) {
                Logger.i(v.this.c, "State: " + v.this.v);
                return;
            }
            v.this.a(uVar);
            Logger.i(v.this.c, "State: " + v.this.v);
            Context contextQ = v.this.q();
            String strT = v.this.t();
            int iL = v.this.X.L(contextQ);
            if (zC) {
                com.ironsource.sdk.controller.h hVar = new com.ironsource.sdk.controller.h(contextQ);
                hVar.addView(v.this.u);
                hVar.a(v.this);
                return;
            }
            Intent intent = zC3 ? new Intent(contextQ, (Class<?>) InterstitialActivity.class) : new Intent(contextQ, (Class<?>) ControllerActivity.class);
            ih.e eVar = ih.e.c;
            if (eVar.toString().equalsIgnoreCase(strD)) {
                if ("application".equals(strT)) {
                    strT = SDKUtils.translateRequestedOrientation(v.this.X.N(contextQ));
                }
                intent.putExtra("productType", eVar.toString());
                v.this.D.a(eVar.ordinal());
                v.this.D.f(strFetchDemandSourceId);
                if (v.this.q(eVar.toString())) {
                    v.this.f450x.b(eVar, strFetchDemandSourceId);
                }
            } else {
                ih.e eVar2 = ih.e.b;
                if (eVar2.toString().equalsIgnoreCase(strD)) {
                    if ("application".equals(strT)) {
                        strT = SDKUtils.translateRequestedOrientation(v.this.X.N(contextQ));
                    }
                    intent.putExtra("productType", eVar2.toString());
                }
            }
            if (strD2 != null) {
                intent.putExtra("adViewId", strD2);
            }
            intent.putExtra("ctrWVPauseResume", zC2);
            intent.setFlags(536870912);
            intent.putExtra("immersive", v.this.F);
            intent.putExtra("orientation_set_flag", strT);
            intent.putExtra("rotation_set_flag", iL);
            v vVar = v.this;
            vVar.j = new p(vVar.g(strD), strFetchDemandSourceId);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(contextQ, intent);
        }

        @JavascriptInterface
        public void dsSharedSignalsAPI(String str) {
            try {
                Logger.i(v.this.c, "dsSharedSignalsAPI(" + str + ")");
                v.this.O.a(new jr(str).toString(), new w());
            } catch (Exception e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
                Logger.i(v.this.c, "dsSharedSignalsAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void fileSystemAPI(String str) {
            Logger.i(v.this.c, "fileSystemAPI(" + str + ")");
            v.this.a(new s(str));
        }

        /* JADX WARN: Code duplicated, block: B:10:0x005f */
        @JavascriptInterface
        public void getApplicationInfo(String str) {
            Logger.i(v.this.c, "getApplicationInfo(" + str + ")");
            String strE = v.this.e(str);
            String strD = v.this.d(str);
            jr jrVar = new jr(str);
            Object[] objArrF = v.this.f(jrVar.d("productType"), SDKUtils.fetchDemandSourceId(jrVar));
            String str2 = (String) objArrF[0];
            if (((Boolean) objArrF[1]).booleanValue()) {
                if (TextUtils.isEmpty(strD)) {
                    strE = null;
                } else {
                    strE = strD;
                }
            } else if (TextUtils.isEmpty(strE)) {
                strE = null;
            }
            if (TextUtils.isEmpty(strE)) {
                return;
            }
            v.this.i(v.this.a(strE, str2, "onGetApplicationInfoSuccess", "onGetApplicationInfoFail"));
        }

        @JavascriptInterface
        public void getCachedFilesMap(String str) {
            v vVar;
            String str2;
            Logger.i(v.this.c, "getCachedFilesMap(" + str + ")");
            String strE = v.this.e(str);
            if (TextUtils.isEmpty(strE)) {
                return;
            }
            jr jrVar = new jr(str);
            if (jrVar.a("path")) {
                String str3 = (String) jrVar.b("path");
                if (IronSourceStorageUtils.isPathExist(v.this.A, str3)) {
                    v.this.i(v.this.a(strE, IronSourceStorageUtils.getCachedFilesMap(v.this.A, str3), "onGetCachedFilesMapSuccess", "onGetCachedFilesMapFail"));
                    return;
                }
                vVar = v.this;
                str2 = "path file does not exist on disk";
            } else {
                vVar = v.this;
                str2 = "path key does not exist";
            }
            vVar.a(str, false, str2, (String) null);
        }

        @JavascriptInterface
        public void getConnectivityInfo(String str) {
            String strE;
            Logger.i(v.this.c, "getConnectivityInfo(" + str + ")");
            jr jrVar = new jr(str);
            String strD = jrVar.d(v.g0);
            String strD2 = jrVar.d(v.h0);
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
            if (v.this.R != null) {
                jSONObjectJsonObjectInit = v.this.R.a(v.this.Z.getContext());
            }
            if (jSONObjectJsonObjectInit.length() > 0) {
                strE = v.this.e(strD, jSONObjectJsonObjectInit.toString());
            } else {
                strE = v.this.e(strD2, v.this.a("errMsg", "failed to retrieve connection info", null, null, null, null, null, null, null, false));
            }
            v.this.i(strE);
        }

        @JavascriptInterface
        public void getControllerConfig(String str) {
            Logger.i(v.this.c, "getControllerConfig(" + str + ")");
            String strD = new jr(str).d(v.g0);
            if (TextUtils.isEmpty(strD)) {
                return;
            }
            JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
            c(controllerConfigAsJSONObject);
            v.this.i(v.this.e(strD, controllerConfigAsJSONObject.toString()));
        }

        @JavascriptInterface
        public void getDemandSourceState(String str) {
            String strD;
            Logger.i(v.this.c, "getMediationState(" + str + ")");
            jr jrVar = new jr(str);
            String strD2 = jrVar.d("demandSourceName");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            String strD3 = jrVar.d("productType");
            if (strD3 == null || strD2 == null) {
                return;
            }
            try {
                ih.e productType = SDKUtils.getProductType(strD3);
                if (productType != null) {
                    sa saVarA = v.this.G.a(productType, strFetchDemandSourceId);
                    JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
                    jSONObjectJsonObjectInit.put("productType", strD3);
                    jSONObjectJsonObjectInit.put("demandSourceName", strD2);
                    jSONObjectJsonObjectInit.put("demandSourceId", strFetchDemandSourceId);
                    if (saVarA == null || saVarA.a(-1)) {
                        strD = v.this.d(str);
                    } else {
                        strD = v.this.e(str);
                        jSONObjectJsonObjectInit.put("state", saVarA.j());
                    }
                    a(strD, jSONObjectJsonObjectInit.toString());
                }
            } catch (Exception e2) {
                n9.d().a(e2);
                v.this.a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0056 */
        @JavascriptInterface
        public void getDeviceStatus(String str) {
            Logger.i(v.this.c, "getDeviceStatus(" + str + ")");
            String strE = v.this.e(str);
            String strD = v.this.d(str);
            v vVar = v.this;
            Object[] objArrD = vVar.d(vVar.Z.getContext());
            String str2 = (String) objArrD[0];
            if (((Boolean) objArrD[1]).booleanValue()) {
                if (TextUtils.isEmpty(strD)) {
                    strE = null;
                } else {
                    strE = strD;
                }
            } else if (TextUtils.isEmpty(strE)) {
                strE = null;
            }
            if (TextUtils.isEmpty(strE)) {
                return;
            }
            v.this.i(v.this.a(strE, str2, "onGetDeviceStatusSuccess", "onGetDeviceStatusFail"));
        }

        @JavascriptInterface
        public void getDeviceVolume(String str) {
            Logger.i(v.this.c, "getDeviceVolume(" + str + ")");
            try {
                Context context = v.this.Z.getContext();
                float fA = wa.b(context).a(context);
                jr jrVar = new jr(str);
                jrVar.b("deviceVolume", String.valueOf(fA));
                v.this.a(jrVar.toString(), true, (String) null, (String) null);
            } catch (Exception e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void getInitSummery(String str) {
            Logger.i(v.this.c, "getInitSummery(" + str + ")");
            jr jrVar = new jr(str);
            jrVar.a("recoveryInfo", v.this.S);
            v.this.a(jrVar.toString(), true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void getOrientation(String str) {
            ph.a(ir.z, new kh().a("generalmessage", str).a());
            String strE = v.this.e(str);
            String string = SDKUtils.getOrientation(v.this.Z.getContext()).toString();
            if (TextUtils.isEmpty(strE)) {
                return;
            }
            v.this.i(v.this.a(strE, string, "onGetOrientationSuccess", "onGetOrientationFail"));
        }

        @JavascriptInterface
        public void getUserData(String str) {
            Logger.i(v.this.c, "getUserData(" + str + ")");
            jr jrVar = new jr(str);
            if (!jrVar.a("key")) {
                v.this.a(str, false, "key does not exist", (String) null);
                return;
            }
            String strE = v.this.e(str);
            String strD = jrVar.d("key");
            v.this.i(v.this.e(strE, v.this.a(strD, lk.e().a(strD), null, null, null, null, null, null, null, false)));
        }

        @JavascriptInterface
        public void iabTokenAPI(String str) {
            try {
                Logger.i(v.this.c, "iabTokenAPI(" + str + ")");
                v.this.J.a(new jr(str).toString(), new w());
            } catch (Exception e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
                Logger.i(v.this.c, "iabTokenAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void initController(String str) {
            Logger.i(v.this.c, "initController(" + str + ")");
            jr jrVar = new jr(str);
            CountDownTimer countDownTimer = v.this.m;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                v.this.m = null;
            }
            if (jrVar.a("stage")) {
                String strD = jrVar.d("stage");
                if ("ready".equalsIgnoreCase(strD)) {
                    v.this.i = true;
                    v.this.Q.c();
                    return;
                }
                if ("loaded".equalsIgnoreCase(strD)) {
                    v.this.Q.b();
                    return;
                }
                if (!"failed".equalsIgnoreCase(strD)) {
                    Logger.i(v.this.c, "No STAGE mentioned! should not get here!");
                    return;
                }
                String strD2 = jrVar.d("errMsg");
                v.this.Q.b("controller js failed to initialize : " + strD2);
            }
        }

        @JavascriptInterface
        public void omidAPI(String str) {
            v.this.c(new n(str));
        }

        @JavascriptInterface
        public void onAdWindowsClosed(String str) {
            Logger.i(v.this.c, "onAdWindowsClosed(" + str + ")");
            v.this.D.a();
            v.this.D.f(null);
            v.this.j = null;
            jr jrVar = new jr(str);
            String strD = jrVar.d("productType");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            ih.e eVarG = v.this.g(strD);
            Log.d(v.this.d, "onAdClosed() with type " + eVarG);
            if (v.this.q(strD)) {
                v.this.a(eVarG, strFetchDemandSourceId);
            }
        }

        @JavascriptInterface
        public void onCleanUpNonDisplayBannersSuccess(String str) {
            Logger.i(v.this.c, "onCleanUpNonDisplayBannersSuccess() value=" + str);
        }

        @JavascriptInterface
        public void onGetApplicationInfoFail(String str) {
            Logger.i(v.this.c, "onGetApplicationInfoFail(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetApplicationInfoSuccess(String str) {
            Logger.i(v.this.c, "onGetApplicationInfoSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapFail(String str) {
            Logger.i(v.this.c, "onGetCachedFilesMapFail(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapSuccess(String str) {
            Logger.i(v.this.c, "onGetCachedFilesMapSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetDeviceStatusFail(String str) {
            Logger.i(v.this.c, "onGetDeviceStatusFail(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetDeviceStatusSuccess(String str) {
            Logger.i(v.this.c, "onGetDeviceStatusSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitBannerFail(String str) {
            Logger.i(v.this.c, "onInitBannerFail(" + str + ")");
            jr jrVar = new jr(str);
            String strD = jrVar.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.i(v.this.c, "onInitBannerFail failed with no demand source");
                return;
            }
            ta taVar = v.this.G;
            ih.e eVar = ih.e.a;
            sa saVarA = taVar.a(eVar, strFetchDemandSourceId);
            if (saVarA != null) {
                saVarA.b(3);
            }
            if (v.this.q(eVar.toString())) {
                v.this.b(new h(strD, strFetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitBannerSuccess(String str) {
            Logger.i(v.this.c, "onInitBannerSuccess()");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(new jr(str));
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.i(v.this.c, "onInitBannerSuccess failed with no demand source");
            } else if (v.this.q(ih.e.a.toString())) {
                v.this.b(new g(strFetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitInterstitialFail(String str) {
            Logger.i(v.this.c, "onInitInterstitialFail(" + str + ")");
            jr jrVar = new jr(str);
            String strD = jrVar.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.i(v.this.c, "onInitInterstitialSuccess failed with no demand source");
                return;
            }
            ta taVar = v.this.G;
            ih.e eVar = ih.e.b;
            sa saVarA = taVar.a(eVar, strFetchDemandSourceId);
            if (saVarA != null) {
                saVarA.b(3);
            }
            if (v.this.q(eVar.toString())) {
                v.this.b(new c(strD, strFetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitInterstitialSuccess(String str) {
            Logger.i(v.this.c, "onInitInterstitialSuccess()");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(new jr(str));
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.i(v.this.c, "onInitInterstitialSuccess failed with no demand source");
            } else if (v.this.q(ih.e.b.toString())) {
                v.this.b(new b(strFetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitRewardedVideoFail(String str) {
            Logger.i(v.this.c, "onInitRewardedVideoFail(" + str + ")");
            jr jrVar = new jr(str);
            String strD = jrVar.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            ta taVar = v.this.G;
            ih.e eVar = ih.e.c;
            sa saVarA = taVar.a(eVar, strFetchDemandSourceId);
            if (saVarA != null) {
                saVarA.b(3);
            }
            if (v.this.q(eVar.toString())) {
                v.this.b(new RunnableC0008v(strD, strFetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onLoadBannerFail(String str) {
            Logger.i(v.this.c, "onLoadBannerFail()");
            jr jrVar = new jr(str);
            String strD = jrVar.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            v.this.a(str, true, (String) null, (String) null);
            if (!TextUtils.isEmpty(strFetchDemandSourceId) && v.this.q(ih.e.a.toString())) {
                v.this.b(new j(strD, strFetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onLoadBannerSuccess(String str) {
            Logger.i(v.this.c, "onLoadBannerSuccess()");
            jr jrVar = new jr(str);
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            String strD = jrVar.d("adViewId");
            v.this.a(str, true, (String) null, (String) null);
            zh zhVarA = fh.a().a(strD);
            if (zhVarA == null) {
                v.this.z.a(strFetchDemandSourceId, "not found view for the current adViewId= " + strD);
                return;
            }
            if (zhVarA instanceof zg) {
                zg zgVar = (zg) zhVarA;
                if (v.this.q(ih.e.a.toString())) {
                    v.this.b(new i(strFetchDemandSourceId, zgVar));
                }
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialFail(String str) {
            Logger.i(v.this.c, "onLoadInterstitialFail(" + str + ")");
            jr jrVar = new jr(str);
            String strD = jrVar.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            v.this.a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                return;
            }
            a(strFetchDemandSourceId, false);
            if (v.this.q(ih.e.b.toString())) {
                v.this.b(new f(strD, strFetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialSuccess(String str) {
            Logger.i(v.this.c, "onLoadInterstitialSuccess(" + str + ")");
            jr jrVar = new jr(str);
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            JSONObject jSONObjectA = jrVar.a();
            a(strFetchDemandSourceId, true);
            v.this.a(str, true, (String) null, (String) null);
            if (v.this.q(ih.e.b.toString())) {
                v.this.b(new e(strFetchDemandSourceId, jSONObjectA));
            }
        }

        @JavascriptInterface
        public void onReceivedMessage(String str) {
            Logger.i(v.this.c, "onReceivedMessage(" + str + ")");
            lg.a.b(new l(str));
        }

        @JavascriptInterface
        public void onShowInterstitialFail(String str) {
            Logger.i(v.this.c, "onShowInterstitialFail(" + str + ")");
            jr jrVar = new jr(str);
            String strD = jrVar.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            v.this.a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                return;
            }
            v.this.b(new d0(this, v.this.q(ih.e.b.toString()), strD, strFetchDemandSourceId));
        }

        @JavascriptInterface
        public void onShowInterstitialSuccess(String str) {
            Logger.i(v.this.c, "onShowInterstitialSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(new jr(str));
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.i(v.this.c, "onShowInterstitialSuccess called with no demand");
                return;
            }
            y2 y2Var = v.this.D;
            ih.e eVar = ih.e.b;
            y2Var.a(eVar.ordinal());
            v.this.D.f(strFetchDemandSourceId);
            v.this.b(new e0(this, v.this.q(eVar.toString()), strFetchDemandSourceId));
        }

        @JavascriptInterface
        public void onShowRewardedVideoFail(String str) {
            Logger.i(v.this.c, "onShowRewardedVideoFail(" + str + ")");
            jr jrVar = new jr(str);
            String strD = jrVar.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
            if (v.this.q(ih.e.c.toString())) {
                v.this.b(new a(strD, strFetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onShowRewardedVideoSuccess(String str) {
            Logger.i(v.this.c, "onShowRewardedVideoSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onVideoStatusChanged(String str) {
            Log.d(v.this.c, "onVideoStatusChanged(" + str + ")");
            jr jrVar = new jr(str);
            String strD = jrVar.d("productType");
            if (v.this.C == null || TextUtils.isEmpty(strD)) {
                return;
            }
            String strD2 = jrVar.d("status");
            if ("started".equalsIgnoreCase(strD2)) {
                v.this.C.onVideoStarted();
                return;
            }
            if ("paused".equalsIgnoreCase(strD2)) {
                v.this.C.onVideoPaused();
                return;
            }
            if ("playing".equalsIgnoreCase(strD2)) {
                v.this.C.onVideoResumed();
                return;
            }
            if ("ended".equalsIgnoreCase(strD2)) {
                v.this.C.onVideoEnded();
                return;
            }
            if ("stopped".equalsIgnoreCase(strD2)) {
                v.this.C.onVideoStopped();
                return;
            }
            Logger.i(v.this.c, "onVideoStatusChanged: unknown status: " + strD2);
        }

        @JavascriptInterface
        public void openUrl(String str) {
            try {
                Logger.i(v.this.c, "openUrl(" + str + ")");
                jr jrVar = new jr(str);
                com.ironsource.sdk.controller.p.c cVarA = new com.ironsource.sdk.controller.p.a(jrVar.d("method"), new yo(v.this.F, 805306368)).a(jrVar.c("app_context") ? v.this.Z.getContext() : v.this.q(), new xo(jrVar.d("url"), jrVar.d("package_name")));
                if (cVarA instanceof com.ironsource.sdk.controller.p.c.a) {
                    v.this.a(str, false, ((com.ironsource.sdk.controller.p.c.a) cVarA).b(), (String) null);
                } else {
                    v.this.a(str, true, (String) null, (String) null);
                }
            } catch (Exception e2) {
                v.this.a(str, false, e2.getLocalizedMessage(), (String) null);
            }
        }

        @JavascriptInterface
        public void pauseControllerWebview() {
            v.this.c(new o());
        }

        @JavascriptInterface
        public void permissionsAPI(String str) {
            try {
                Logger.i(v.this.c, "permissionsAPI(" + str + ")");
                v.this.I.a(new jr(str).toString(), new w());
            } catch (Exception e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
                Logger.i(v.this.c, "permissionsAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void postAdEventNotification(String str) {
            try {
                Logger.i(v.this.c, "postAdEventNotification(" + str + ")");
                jr jrVar = new jr(str);
                String strD = jrVar.d("eventName");
                if (TextUtils.isEmpty(strD)) {
                    v.this.a(str, false, "eventName does not exist", (String) null);
                    return;
                }
                String strD2 = jrVar.d("dsName");
                String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jrVar);
                String str2 = !TextUtils.isEmpty(strFetchDemandSourceId) ? strFetchDemandSourceId : strD2;
                JSONObject jSONObject = (JSONObject) jrVar.b("extData");
                String strD3 = jrVar.d("productType");
                ih.e eVarG = v.this.g(strD3);
                if (!v.this.q(strD3)) {
                    v.this.a(str, false, "productType does not exist", (String) null);
                    return;
                }
                String strE = v.this.e(str);
                if (!TextUtils.isEmpty(strE)) {
                    v.this.i(v.this.a(strE, v.this.a("productType", strD3, "eventName", strD, "demandSourceName", strD2, "demandSourceId", str2, null, false), "postAdEventNotificationSuccess", "postAdEventNotificationFail"));
                }
                v.this.b(new m(eVarG, str2, strD, jSONObject));
            } catch (Exception e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void removeCloseEventHandler(String str) {
            Logger.i(v.this.c, "removeCloseEventHandler(" + str + ")");
            if (v.this.l != null) {
                v.this.l.cancel();
            }
            v.this.k = true;
        }

        @JavascriptInterface
        public void removeMessagingInterface(String str) {
            v.this.c(new p());
        }

        @JavascriptInterface
        public void requestToDestroyBanner(String str) {
            Logger.i(v.this.c, "onCleanUpNonDisplayBannersFail() value=" + str);
        }

        @JavascriptInterface
        public void resumeControllerWebview() {
            v.this.c(new k());
        }

        @JavascriptInterface
        public void saveFile(String str) {
            try {
                Logger.i(v.this.c, "saveFile(" + str + ")");
                jr jrVar = new jr(str);
                String strD = jrVar.d("path");
                String strD2 = jrVar.d("file");
                if (TextUtils.isEmpty(strD2)) {
                    v.this.a(str, false, "Missing parameters for file", "1");
                    return;
                }
                rh rhVar = new rh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(v.this.A, strD), SDKUtils.getFileName(strD2));
                IronSourceStorageUtils.ensurePathSafety(rhVar, v.this.A);
                if (v.this.X.a(v.this.A) <= 0) {
                    v.this.a(str, false, "no_disk_space", (String) null);
                    return;
                }
                if (rhVar.exists()) {
                    v.this.a(str, false, "file_already_exist", (String) null);
                    return;
                }
                if (!w8.h(v.this.Z.getContext())) {
                    v.this.a(str, false, "no_network_connection", (String) null);
                    return;
                }
                v.this.a(str, true, (String) null, (String) null);
                v.this.h.a(rhVar, strD2, jrVar.a("connectionTimeout", 0), jrVar.a("readTimeout", 0));
            } catch (Exception e2) {
                n9.d().a(e2);
                v.this.a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void setBackButtonState(String str) {
            Logger.i(v.this.c, "setBackButtonState(" + str + ")");
            lk.e().c(new jr(str).d("state"));
        }

        @JavascriptInterface
        public void setForceClose(String str) {
            Logger.i(v.this.c, "setForceClose(" + str + ")");
            jr jrVar = new jr(str);
            String strD = jrVar.d("width");
            String strD2 = jrVar.d("height");
            v.this.n = Integer.parseInt(strD);
            v.this.o = Integer.parseInt(strD2);
            v.this.p = jrVar.d("position");
        }

        @JavascriptInterface
        public void setMixedContentAlwaysAllow(String str) {
            Logger.i(v.this.c, "setMixedContentAlwaysAllow(" + str + ")");
            v.this.c(new q());
        }

        @JavascriptInterface
        public void setOrientation(String str) {
            try {
                Logger.i(v.this.c, "setOrientation(" + str + ")");
                String strD = new jr(str).d("orientation");
                v.this.n(strD);
                if (v.this.a0 != null) {
                    v.this.a0.onOrientationChanged(strD, v.this.X.L(v.this.Z.getContext()));
                }
            } catch (Exception e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void setStoreSearchKeys(String str) {
            Logger.i(v.this.c, "setStoreSearchKeys(" + str + ")");
            lk.e().e(str);
        }

        @JavascriptInterface
        public void setUserData(String str) {
            Logger.i(v.this.c, "setUserData(" + str + ")");
            jr jrVar = new jr(str);
            if (!jrVar.a("key")) {
                v.this.a(str, false, "key does not exist", (String) null);
                return;
            }
            if (!jrVar.a("value")) {
                v.this.a(str, false, "value does not exist", (String) null);
                return;
            }
            String strD = jrVar.d("key");
            String strD2 = jrVar.d("value");
            lk.e().a(strD, strD2);
            v.this.i(v.this.e(v.this.e(str), v.this.a(strD, strD2, null, null, null, null, null, null, null, false)));
        }

        @JavascriptInterface
        public void setWebviewBackgroundColor(String str) {
            Logger.i(v.this.c, "setWebviewBackgroundColor(" + str + ")");
            v.this.p(str);
        }

        @JavascriptInterface
        public void stillAlive(String str) {
            Logger.i(v.this.c, "stillAlive(" + str + ")");
            v.this.b.a();
        }
    }

    public interface s {
        void a(String str, ih.e eVar, sa saVar);
    }

    public static class t {
        public String a;
        public String b;
    }

    public enum u {
        Display,
        Gone
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$v, reason: collision with other inner class name */
    public class C0009v extends WebViewClient {
        private C0009v() {
        }

        public /* synthetic */ C0009v(v vVar, f fVar) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.supersonicads", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            com.safedk.android.utils.Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/v$v;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished("com.supersonicads", webView, str);
            safedk_v$v_onPageFinished_0744fe5b193fadbba4c5f244a35a6708(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Logger.i("onPageStarted", str);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            Logger.i("onReceivedError", str2 + " " + str);
            if (str2.contains("mobileController.html") && v.this.Q != null) {
                v.this.Q.b("controller html - web-view receivedError on loading - " + str + " (errorCode: " + i + ")");
            }
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.e(v.this.c, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            String str = renderProcessGoneDetail.didCrash() ? "Render process was observed to crash" : "Render process was killed by the system";
            if (v.this.Q != null) {
                v.this.Q.c(str);
            }
            v.this.w();
            return true;
        }

        public void safedk_v$v_onPageFinished_0744fe5b193fadbba4c5f244a35a6708(WebView p0, String p1) {
            Logger.i("onPageFinished", p1);
            if (p1.contains("adUnit") || p1.contains("index.html")) {
                v.this.A();
            }
            super.onPageFinished(p0, p1);
        }

        public WebResourceResponse safedk_v$v_shouldInterceptRequest_5c461aa1e9e69284a9030fd53419845e(WebView p0, String p1) {
            boolean zContains;
            Logger.i("shouldInterceptRequest", p1);
            try {
                zContains = new URL(p1).getFile().contains("mraid.js");
            } catch (MalformedURLException e) {
                n9.d().a(e);
                zContains = false;
            }
            if (zContains) {
                String str = "file://" + v.this.A + File.separator + "mraid.js";
                try {
                    new FileInputStream(new File(str));
                    return new WebResourceResponse("text/javascript", C.UTF8_NAME, getClass().getResourceAsStream(str));
                } catch (FileNotFoundException e2) {
                    n9.d().a(e2);
                }
            }
            return super.shouldInterceptRequest(p0, p1);
        }

        public boolean safedk_v$v_shouldOverrideUrlLoading_4b37c78883c9cf18ce250534c1de11cd(WebView p0, String p1) {
            Logger.i("shouldOverrideUrlLoading", p1);
            try {
                if (v.this.h(p1)) {
                    v.this.z();
                    return true;
                }
            } catch (Exception e) {
                n9.d().a(e);
                IronLog.INTERNAL.error(e.toString());
            }
            return super.shouldOverrideUrlLoading(p0, p1);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders("com.supersonicads", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            com.safedk.android.utils.Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/v$v;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
            return CreativeInfoManager.onWebViewResponse("com.supersonicads", webView, str, safedk_v$v_shouldInterceptRequest_5c461aa1e9e69284a9030fd53419845e(webView, str));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            com.safedk.android.utils.Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/v$v;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean zSafedk_v$v_shouldOverrideUrlLoading_4b37c78883c9cf18ce250534c1de11cd = safedk_v$v_shouldOverrideUrlLoading_4b37c78883c9cf18ce250534c1de11cd(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading("com.supersonicads", webView, str, zSafedk_v$v_shouldOverrideUrlLoading_4b37c78883c9cf18ce250534c1de11cd);
            return zSafedk_v$v_shouldOverrideUrlLoading_4b37c78883c9cf18ce250534c1de11cd;
        }
    }

    public v(Context context, ta taVar, d9 d9Var, com.ironsource.sdk.controller.c cVar, lg lgVar, int i2, db dbVar, String str, com.ironsource.sdk.controller.l.a aVar, com.ironsource.sdk.controller.l.b bVar, String str2, String str3) throws Throwable {
        nk nkVar = new nk(context, new yk.a());
        this.Z = nkVar;
        Logger.i(this.c, "C'tor");
        this.Y = d9Var;
        this.Q = cVar;
        this.a = lgVar;
        this.G = taVar;
        a(context, nkVar);
        this.A = str;
        this.D = new y2();
        this.S = IronSourceVideoBridge.jsonObjectInit();
        this.h = dbVar;
        this.T = aVar;
        this.U = bVar;
        boolean zOptBoolean = SDKUtils.getNetworkConfiguration().optBoolean("useVersionedHtml", false);
        this.W = zOptBoolean;
        if (zOptBoolean) {
            this.V = new k9(new h9(SDKUtils.getControllerUrl(), this.A, SDKUtils.getNetworkConfiguration().optBoolean("useWebViewUserAgent", false), new ip(SDKUtils.getControllerUrl())), new c0(this), dbVar, new p9.a());
        } else {
            dbVar.a(this);
            this.B = new com.ironsource.sdk.controller.d(SDKUtils.getNetworkConfiguration(), this.A, SDKUtils.getControllerUrl(), dbVar);
        }
        f fVar = null;
        o oVar = new o(this, fVar);
        this.q = oVar;
        nkVar.setWebViewClient(new C0009v(this, fVar));
        nkVar.setWebChromeClient(oVar);
        tw.a(nkVar);
        a(nkVar);
        nkVar.setDownloadListener(this);
        this.R = c(context);
        b(context);
        b(i2);
        this.f = str2;
        this.g = str3;
        this.b = g9.a(FeaturesManager.getInstance().getFeatureFlagHealthCheck());
    }

    @SuppressLint({"NewApi"})
    private void G() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public r9 a(ih.e eVar) {
        if (eVar == ih.e.b) {
            return this.y;
        }
        if (eVar == ih.e.c) {
            return this.f450x;
        }
        if (eVar == ih.e.a) {
            return this.z;
        }
        return null;
    }

    private t a(ih.e eVar, sa saVar) {
        t tVar = new t();
        if (eVar == ih.e.c || eVar == ih.e.b || eVar == ih.e.a) {
            HashMap map = new HashMap();
            map.put("applicationKey", this.f);
            if (!TextUtils.isEmpty(this.g)) {
                map.put("applicationUserId", this.g);
            }
            if (saVar != null) {
                if (saVar.g() != null) {
                    map.putAll(saVar.g());
                    map.put("loadStartTime", String.valueOf(l0.a.c(saVar.h())));
                }
                map.put("demandSourceName", saVar.f());
                map.put("demandSourceId", saVar.h());
            }
            String strFlatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(map);
            a9.g gVarA = a9.g.a(eVar);
            String strA = a(gVarA.a, strFlatMapToJsonAsString, gVarA.b, gVarA.c);
            tVar.a = gVarA.a;
            tVar.b = strA;
        }
        return tVar;
    }

    private String a(ih.e eVar, JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("sessionDepth", Integer.toString(jSONObject.optInt("sessionDepth")));
        String strOptString = jSONObject.optString("demandSourceName");
        String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jSONObject);
        sa saVarA = this.G.a(eVar, strFetchDemandSourceId);
        if (saVarA != null) {
            if (saVarA.g() != null) {
                map.putAll(saVarA.g());
            }
            if (!TextUtils.isEmpty(strOptString)) {
                map.put("demandSourceName", strOptString);
            }
            if (!TextUtils.isEmpty(strFetchDemandSourceId)) {
                map.put("demandSourceId", strFetchDemandSourceId);
            }
        }
        String strFlatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(map);
        a9.g gVarB = a9.g.b(eVar);
        return a(gVarB.a, strFlatMapToJsonAsString, gVarB.b, gVarB.c);
    }

    private String a(String str, String str2) {
        return a(str, str2, "errCode");
    }

    private String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            return IronSourceVideoBridge.jsonObjectInit(str).put(str3, str2).toString();
        } catch (JSONException e2) {
            n9.d().a(e2);
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, String str2, String str3, String str4) {
        return new com.ironsource.sdk.controller.m.a(str, str2, str3, str4).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z) {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                jSONObjectJsonObjectInit.put(str, SDKUtils.encodeString(str2));
            }
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                jSONObjectJsonObjectInit.put(str3, SDKUtils.encodeString(str4));
            }
            if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                jSONObjectJsonObjectInit.put(str5, SDKUtils.encodeString(str6));
            }
            if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                jSONObjectJsonObjectInit.put(str7, SDKUtils.encodeString(str8));
            }
            if (!TextUtils.isEmpty(str9)) {
                jSONObjectJsonObjectInit.put(str9, z);
            }
        } catch (JSONException e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
        return jSONObjectJsonObjectInit.toString();
    }

    private void a(Context context, WebView webView) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.u = new FrameLayout(context);
        this.s = new FrameLayout(context);
        this.s.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.s.setVisibility(8);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(webView);
        this.u.addView(this.s, layoutParams);
        this.u.addView(frameLayout);
    }

    @SuppressLint({"NewApi"})
    private void a(WebSettings webSettings) {
        webSettings.setMediaPlaybackRequiresUserGesture(false);
    }

    @SuppressLint({"AddJavascriptInterface"})
    private void a(WebView webView) {
        com.ironsource.sdk.controller.s sVar = new com.ironsource.sdk.controller.s(com.ironsource.sdk.controller.s.a());
        IronSourceNetworkBridge.onAddedJavascriptInterface(webView, a(sVar), "Android");
        IronSourceNetworkBridge.onAddedJavascriptInterface(webView, b(sVar), "GenerateTokenForMessaging");
    }

    private void a(sa saVar, Map<String, String> map) {
        Map mapMergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, saVar.b()});
        if (map.containsKey("adm")) {
            this.b.a(new z(this));
        }
        this.D.d(saVar.h(), true);
        i(a("loadInterstitial", SDKUtils.flatMapToJsonAsString(mapMergeHashMaps), "onLoadInterstitialSuccess", "onLoadInterstitialFail"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ue ueVar) {
        try {
            this.Q.a(ueVar);
        } catch (Exception e2) {
            n9.d().a(e2);
            Logger.e(this.c, "handleLoadAd: " + e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(xe xeVar) {
        xeVar.a(new ye() { // from class: com.ironsource.sdk.controller.b0
            public final void a(ue ueVar) {
                this.a.a(ueVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, ih.e eVar, sa saVar) {
        if (q(eVar.toString())) {
            b(new m(eVar, saVar, str));
        }
    }

    private void a(String str, ih.e eVar, sa saVar, s sVar) {
        if (TextUtils.isEmpty(str)) {
            sVar.a("Application key are missing", eVar, saVar);
        } else {
            i(a(eVar, saVar).b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, boolean z, String str2, String str3) {
        String strD = new jr(str).d(z ? g0 : h0);
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        i(e(strD, a(b(str, str2), str3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, WebView webView) {
        boolean zOptBoolean = jSONObject.optBoolean("inspectWebview");
        if (zOptBoolean) {
            WebView.setWebContentsDebuggingEnabled(zOptBoolean);
        }
    }

    private String b(String str) {
        String str2 = this.A + File.separator;
        return str.contains(str2) ? str.substring(str2.length()) : str;
    }

    private String b(String str, String str2) {
        return a(str, str2, "errMsg");
    }

    private u8 c(Context context) {
        return new f(SDKUtils.getControllerConfigAsJSONObject(), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object c(rh rhVar) {
        this.h.a(this);
        if (rhVar == null || !rhVar.exists()) {
            a(new rh("mobileController.html"), new jh(1, "Unable to download Html file"));
            return null;
        }
        a(rhVar);
        return null;
    }

    private String c(String str, String str2, String str3) {
        return new com.ironsource.sdk.controller.m.a(str, null, str2, str3).a();
    }

    private void c(JSONObject jSONObject) throws JSONException {
        jSONObject.put(SDKUtils.encodeString("gpi"), hp.d(this.Z.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(String str) {
        return new jr(str).d(h0);
    }

    private String d(JSONObject jSONObject) {
        wa waVarB = wa.b(this.Z.getContext());
        StringBuilder sb = new StringBuilder();
        String sDKVersion = SDKUtils.getSDKVersion();
        if (!TextUtils.isEmpty(sDKVersion)) {
            sb.append("SDKVersion");
            sb.append("=");
            sb.append(sDKVersion);
            sb.append("&");
        }
        String strE = waVarB.e();
        if (!TextUtils.isEmpty(strE)) {
            sb.append("deviceOs");
            sb.append("=");
            sb.append(strE);
        }
        Uri uri = Uri.parse(SDKUtils.getControllerUrl());
        if (uri != null) {
            String str = uri.getScheme() + ":";
            String host = uri.getHost();
            int port = uri.getPort();
            if (port != -1) {
                host = host + ":" + port;
            }
            sb.append("&");
            sb.append("protocol");
            sb.append("=");
            sb.append(str);
            sb.append("&");
            sb.append("domain");
            sb.append("=");
            sb.append(host);
            if (jSONObject.keys().hasNext()) {
                try {
                    String string = new JSONObject(jSONObject, new String[]{"isSecured", "applicationKey"}).toString();
                    if (!TextUtils.isEmpty(string)) {
                        sb.append("&");
                        sb.append("controllerConfig");
                        sb.append("=");
                        sb.append(string);
                    }
                } catch (JSONException e2) {
                    n9.d().a(e2);
                    IronLog.INTERNAL.error(e2.toString());
                }
            }
            sb.append("&");
            sb.append("debug");
            sb.append("=");
            sb.append(r());
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] d(Context context) {
        JSONException e2;
        boolean z;
        wa waVarB = wa.b(context);
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            jSONObjectJsonObjectInit.put("appOrientation", "none");
            jSONObjectJsonObjectInit.put("deviceOrientation", SDKUtils.translateDeviceOrientation(this.X.H(context)));
            String strD = waVarB.d();
            if (strD != null) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceOEM"), SDKUtils.encodeString(strD));
            }
            String strC = waVarB.c();
            if (strC != null) {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceModel"), SDKUtils.encodeString(strC));
                z = false;
            } else {
                z = true;
            }
            try {
                SDKUtils.loadGoogleAdvertiserInfo(context);
                String advertiserId = SDKUtils.getAdvertiserId();
                if (!TextUtils.isEmpty(advertiserId)) {
                    Logger.i(this.c, "add AID");
                    jSONObjectJsonObjectInit.put("deviceIds[AID]", SDKUtils.encodeString(advertiserId));
                }
                String limitAdTracking = SDKUtils.getLimitAdTracking();
                if (!TextUtils.isEmpty(limitAdTracking)) {
                    Logger.i(this.c, "add LAT");
                    jSONObjectJsonObjectInit.put("isLimitAdTrackingEnabled", Boolean.parseBoolean(limitAdTracking));
                }
                String strE = waVarB.e();
                if (strE != null) {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceOs"), SDKUtils.encodeString(strE));
                } else {
                    z = true;
                }
                String strF = waVarB.f();
                if (strF != null) {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceOSVersion"), strF.replaceAll("[^0-9/.]", ""));
                } else {
                    z = true;
                }
                String strF2 = waVarB.f();
                if (strF2 != null) {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceOSVersionFull"), SDKUtils.encodeString(strF2));
                }
                String strValueOf = String.valueOf(waVarB.a());
                if (strValueOf != null) {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceApiLevel"), strValueOf);
                } else {
                    z = true;
                }
                jSONObjectJsonObjectInit.put("asel", String.valueOf(i1.a()));
                String sDKVersion = SDKUtils.getSDKVersion();
                if (sDKVersion != null) {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("SDKVersion"), SDKUtils.encodeString(sDKVersion));
                }
                if (waVarB.b() != null && waVarB.b().length() > 0) {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("mobileCarrier"), SDKUtils.encodeString(waVarB.b()));
                }
                String strB = x8.b(context);
                if (strB.equals("none")) {
                    z = true;
                } else {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("connectionType"), SDKUtils.encodeString(strB));
                }
                String strD2 = x8.d(context);
                if (strD2 != null) {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("rawConnectionType"), SDKUtils.encodeString(strD2));
                } else {
                    z = true;
                }
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("hasVPN"), x8.e(context));
                jSONObjectJsonObjectInit.put("uxt", IronSourceStorageUtils.isUxt());
                String language = context.getResources().getConfiguration().locale.getLanguage();
                if (!TextUtils.isEmpty(language)) {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceLanguage"), SDKUtils.encodeString(language.toUpperCase(Locale.getDefault())));
                }
                jSONObjectJsonObjectInit.put("diskFreeSize", SDKUtils.encodeString(String.valueOf(this.X.a(this.A))));
                String strValueOf2 = String.valueOf(this.X.s());
                if (TextUtils.isEmpty(strValueOf2)) {
                    z = true;
                } else {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceScreenSize") + "[" + SDKUtils.encodeString("width") + "]", SDKUtils.encodeString(strValueOf2));
                }
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceScreenSize") + "[" + SDKUtils.encodeString("height") + "]", SDKUtils.encodeString(String.valueOf(this.X.a())));
                String strG = a4.g(this.Z.getContext());
                if (!TextUtils.isEmpty(strG)) {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(strG));
                }
                String strValueOf3 = String.valueOf(this.X.h());
                if (!TextUtils.isEmpty(strValueOf3)) {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceScreenScale"), SDKUtils.encodeString(strValueOf3));
                }
                String strValueOf4 = String.valueOf(this.X.f());
                if (!TextUtils.isEmpty(strValueOf4)) {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("unLocked"), SDKUtils.encodeString(strValueOf4));
                }
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("deviceVolume"), wa.b(context).a(context));
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("batteryLevel"), this.X.y(context));
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("mcc"), w8.b(context));
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("mnc"), w8.c(context));
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("phoneType"), w8.f(context));
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("simOperator"), SDKUtils.encodeString(w8.g(context)));
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("lastUpdateTime"), a4.f(context));
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("firstInstallTime"), a4.d(context));
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("appVersion"), SDKUtils.encodeString(a4.b(context)));
                String strE2 = a4.e(context);
                if (!TextUtils.isEmpty(strE2)) {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString("installerPackageName"), SDKUtils.encodeString(strE2));
                }
                c(jSONObjectJsonObjectInit);
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("screenBrightness"), this.X.C(context));
            } catch (JSONException e3) {
                e2 = e3;
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        } catch (JSONException e4) {
            e2 = e4;
            z = false;
        }
        return new Object[]{jSONObjectJsonObjectInit.toString(), Boolean.valueOf(z)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(String str) {
        return new jr(str).d(g0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(String str, String str2) {
        return new com.ironsource.sdk.controller.m.a(str, str2).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Context context) {
        try {
            u8 u8Var = this.R;
            if (u8Var == null) {
                return;
            }
            u8Var.b(context);
        } catch (Throwable th) {
            n9.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    private String f(String str) {
        return new com.ironsource.sdk.controller.m.a(str).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Context context) {
        try {
            u8 u8Var = this.R;
            if (u8Var == null) {
                return;
            }
            u8Var.c(context);
        } catch (Throwable th) {
            n9.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] f(String str, String str2) {
        boolean z;
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        Map mapG = null;
        if (TextUtils.isEmpty(str)) {
            z = true;
        } else {
            sa saVarA = this.G.a(g(str), str2);
            if (saVarA != null) {
                mapG = saVarA.g();
                mapG.put("demandSourceName", saVarA.f());
                mapG.put("demandSourceId", saVarA.h());
            }
            try {
                jSONObjectJsonObjectInit.put("productType", str);
            } catch (JSONException e2) {
                n9.d().a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
            try {
                Map initSDKParams = SDKUtils.getInitSDKParams();
                if (initSDKParams != null) {
                    jSONObjectJsonObjectInit = SDKUtils.mergeJSONObjects(jSONObjectJsonObjectInit, new JSONObject(initSDKParams));
                }
            } catch (Exception e3) {
                n9.d().a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
            z = false;
        }
        if (!TextUtils.isEmpty(this.g)) {
            try {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("applicationUserId"), SDKUtils.encodeString(this.g));
            } catch (JSONException e4) {
                n9.d().a(e4);
                IronLog.INTERNAL.error(e4.toString());
            }
        }
        if (TextUtils.isEmpty(this.f)) {
            z = true;
        } else {
            try {
                jSONObjectJsonObjectInit.put(SDKUtils.encodeString("applicationKey"), SDKUtils.encodeString(this.f));
            } catch (JSONException e5) {
                n9.d().a(e5);
                IronLog.INTERNAL.error(e5.toString());
            }
        }
        if (mapG != null && !mapG.isEmpty()) {
            for (Map.Entry entry : mapG.entrySet()) {
                if (((String) entry.getKey()).equalsIgnoreCase("sdkWebViewCache")) {
                    o((String) entry.getValue());
                }
                try {
                    jSONObjectJsonObjectInit.put(SDKUtils.encodeString((String) entry.getKey()), SDKUtils.encodeString((String) entry.getValue()));
                } catch (JSONException e6) {
                    n9.d().a(e6);
                    IronLog.INTERNAL.error(e6.toString());
                }
            }
        }
        return new Object[]{jSONObjectJsonObjectInit.toString(), Boolean.valueOf(z)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ih.e g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ih.e eVar = ih.e.b;
        if (str.equalsIgnoreCase(eVar.toString())) {
            return eVar;
        }
        ih.e eVar2 = ih.e.c;
        if (str.equalsIgnoreCase(eVar2.toString())) {
            return eVar2;
        }
        ih.e eVar3 = ih.e.a;
        if (str.equalsIgnoreCase(eVar3.toString())) {
            return eVar3;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c(new Runnable() { // from class: com.ironsource.sdk.controller.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.j(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(String str) {
        this.Z.a(new com.ironsource.sdk.controller.m.b(str, r()).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(String str) {
        try {
            Logger.i(this.c, "load(): " + str);
            IronSourceNetworkBridge.webviewLoadUrl(this.Z, str);
        } catch (Throwable th) {
            n9.d().a(th);
            Logger.e(this.c, "WebViewController::load: " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        wo woVar = this.a0;
        if (woVar != null) {
            woVar.onCloseRequested();
        }
    }

    private void o(String str) {
        WebSettings settings;
        int i2;
        if (str.equalsIgnoreCase("0")) {
            settings = this.Z.getSettings();
            i2 = 2;
        } else {
            settings = this.Z.getSettings();
            i2 = -1;
        }
        settings.setCacheMode(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str) {
        WebView presentingView;
        jr jrVar = new jr(str);
        String strD = jrVar.d("color");
        String strD2 = jrVar.d("adViewId");
        int color = !"transparent".equalsIgnoreCase(strD) ? Color.parseColor(strD) : 0;
        if (strD2 != null) {
            presentingView = fh.a().a(strD2).getPresentingView();
            if (presentingView == null) {
                return;
            }
        } else {
            presentingView = this.Z;
        }
        presentingView.setBackgroundColor(color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            Logger.d(this.c, "Trying to trigger a listener - no product was found");
            return false;
        }
        if (!str.equalsIgnoreCase(ih.e.b.toString()) ? !(!str.equalsIgnoreCase(ih.e.c.toString()) ? !str.equalsIgnoreCase(ih.e.a.toString()) || this.z == null : this.f450x == null) : this.y != null) {
            z = true;
        }
        if (!z) {
            Logger.d(this.c, "Trying to trigger a listener - no listener was found for product " + str);
        }
        return z;
    }

    public void A() {
        i(f("pageFinished"));
    }

    public void B() {
        try {
            this.Z.onPause();
        } catch (Throwable th) {
            n9.d().a(th);
            Logger.i(this.c, "WebViewController: onPause() - " + th);
        }
    }

    public void C() {
        this.C = null;
    }

    public void D() {
        this.Z.a();
        this.a0 = null;
    }

    public void E() {
        this.Z.requestFocus();
    }

    public void F() {
        try {
            this.Z.onResume();
        } catch (Throwable th) {
            n9.d().a(th);
            Logger.i(this.c, "WebViewController: onResume() - " + th);
        }
    }

    public com.ironsource.sdk.controller.g a(com.ironsource.sdk.controller.s sVar) {
        return new com.ironsource.sdk.controller.g(new com.ironsource.sdk.controller.b(new r()), sVar);
    }

    public void a() {
        if (this.W) {
            this.V.a();
            return;
        }
        this.B.a(new kh());
        if (this.B.k()) {
            a(1);
        }
    }

    public void a(int i2) {
        if (!this.W && !this.B.m()) {
            Logger.i(this.c, "load(): Mobile Controller HTML Does not exist");
            return;
        }
        JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
        String strD = d(controllerConfigAsJSONObject);
        Map initSDKParams = SDKUtils.getInitSDKParams();
        if (initSDKParams != null && initSDKParams.containsKey("sessionid")) {
            strD = String.format("%s&sessionid=%s", strD, initSDKParams.get("sessionid"));
        }
        this.a.d(new h(controllerConfigAsJSONObject, this.Z, (this.W ? this.V.b() : this.B.g()).toURI().toString() + "?" + strD));
        this.m = new i(50000L, 1000L, i2).start();
    }

    public void a(Activity activity) {
        this.Y.a(activity);
    }

    public void a(Context context) {
        a(new d(context));
    }

    public void a(ih.e eVar, String str) {
        b(new e(eVar, str));
    }

    public void a(q3 q3Var) {
        this.N = q3Var;
    }

    public void a(rh rhVar) {
        if (this.W && this.V.a(rhVar)) {
            a(1);
        } else if (rhVar.getName().contains("mobileController.html")) {
            this.B.a(new n());
        } else {
            c(rhVar.getName(), rhVar.getParent());
        }
    }

    public void a(rh rhVar, jh jhVar) {
        if (!this.W || !this.V.a(rhVar)) {
            if (rhVar.getName().contains("mobileController.html")) {
                this.B.a(new a(), new b(jhVar));
                return;
            } else {
                b(rhVar.getName(), rhVar.getParent(), jhVar.b());
                return;
            }
        }
        this.Q.b("controller html - failed to download - " + jhVar.b());
    }

    public void a(sa saVar) {
        Map mapB = saVar.b();
        if (mapB != null) {
            i(a("destroyBanner", SDKUtils.flatMapToJsonAsString(mapB), "onDestroyBannersSuccess", "onDestroyBannersFail"));
        }
        this.G.b(ih.e.a, saVar.h());
    }

    public void a(sa saVar, Map<String, String> map, s9 s9Var) {
        Map mapMergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, saVar.b()});
        if (map != null) {
            i(a("loadBanner", SDKUtils.flatMapToJsonAsString(mapMergeHashMaps), "onLoadBannerSuccess", "onLoadBannerFail"));
        }
    }

    public void a(sa saVar, Map<String, String> map, t9 t9Var) {
        i(a(ih.e.b, new JSONObject(SDKUtils.mergeHashMaps(new Map[]{map, saVar.b()}))));
    }

    public void a(com.ironsource.sdk.controller.a aVar) {
        this.L = aVar;
        aVar.a(p());
    }

    public void a(com.ironsource.sdk.controller.f.c cVar, com.ironsource.sdk.controller.l.a aVar) {
        i(a(cVar.e(), cVar.h(), "onReceivedMessage", "onReceivedMessage"));
    }

    public void a(com.ironsource.sdk.controller.i iVar) {
        this.K = iVar;
    }

    public void a(com.ironsource.sdk.controller.j jVar) {
        this.M = jVar;
    }

    public void a(com.ironsource.sdk.controller.o oVar) {
        this.H = oVar;
    }

    public void a(com.ironsource.sdk.controller.q qVar) {
        this.I = qVar;
    }

    public void a(com.ironsource.sdk.controller.u uVar) {
        this.J = uVar;
    }

    public void a(u uVar) {
        this.v = uVar;
    }

    public void a(vv vvVar) {
        this.C = vvVar;
    }

    public void a(wo woVar) {
        this.a0 = woVar;
        this.Z.a(woVar);
    }

    public void a(x9 x9Var) {
        this.O = x9Var;
    }

    public void a(y2 y2Var) {
        String strB;
        r9 r9VarA;
        synchronized (this.E) {
            if (y2Var.j() && this.i) {
                Log.d(this.c, "restoreState(state:" + y2Var + ")");
                int iC = y2Var.c();
                if (iC != -1) {
                    ih.e eVar = ih.e.c;
                    if (iC == eVar.ordinal()) {
                        Log.d(this.c, "onRVAdClosed()");
                        strB = y2Var.b();
                        r9VarA = a(eVar);
                        if (r9VarA != null && !TextUtils.isEmpty(strB)) {
                            r9VarA.a(eVar, strB);
                        }
                    } else {
                        eVar = ih.e.b;
                        if (iC == eVar.ordinal()) {
                            Log.d(this.c, "onInterstitialAdClosed()");
                            strB = y2Var.b();
                            r9VarA = a(eVar);
                            if (r9VarA != null && !TextUtils.isEmpty(strB)) {
                                r9VarA.a(eVar, strB);
                            }
                        }
                    }
                    y2Var.a(-1);
                    y2Var.f(null);
                } else {
                    Log.d(this.c, "No ad was opened");
                }
                String strD = y2Var.d();
                String strF = y2Var.f();
                for (sa saVar : this.G.a(ih.e.b)) {
                    if (saVar.e() == 2) {
                        Log.d(this.c, "initInterstitial(appKey:" + strD + ", userId:" + strF + ", demandSource:" + saVar.f() + ")");
                        a(strD, strF, saVar, this.y);
                    }
                }
                String strG = y2Var.g();
                String strH = y2Var.h();
                for (sa saVar2 : this.G.a(ih.e.c)) {
                    if (saVar2.e() == 2) {
                        String strF2 = saVar2.f();
                        Log.d(this.c, "onRVNoMoreOffers()");
                        this.f450x.c(strF2);
                        Log.d(this.c, "initRewardedVideo(appKey:" + strG + ", userId:" + strH + ", demandSource:" + strF2 + ")");
                        a(strG, strH, saVar2, this.f450x);
                    }
                }
                y2Var.a(false);
            }
            this.D = y2Var;
        }
    }

    public void a(Runnable runnable) {
        lg lgVar = this.a;
        if (lgVar != null) {
            lgVar.b(runnable);
        }
    }

    public void a(String str, t9 t9Var) {
        HashMap map = new HashMap();
        map.put("demandSourceName", str);
        String strFlatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(map);
        this.D.d(str, true);
        i(a("loadInterstitial", strFlatMapToJsonAsString, "onLoadInterstitialSuccess", "onLoadInterstitialFail"));
    }

    public void a(String str, String str2, sa saVar, s9 s9Var) {
        this.f = str;
        this.g = str2;
        this.z = s9Var;
        a(str, ih.e.a, saVar, new l());
    }

    public void a(String str, String str2, sa saVar, t9 t9Var) {
        this.f = str;
        this.g = str2;
        this.y = t9Var;
        this.D.g(str);
        this.D.h(this.g);
        a(this.f, ih.e.b, saVar, new k());
    }

    public void a(String str, String str2, sa saVar, u9 u9Var) {
        this.f = str;
        this.g = str2;
        this.f450x = u9Var;
        this.D.i(str);
        this.D.j(str2);
        a(str, ih.e.c, saVar, new j());
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.S = jSONObject;
        }
    }

    public void a(JSONObject jSONObject, s9 s9Var) {
        i(a("loadBanner", jSONObject.toString(), "onLoadBannerSuccess", "onLoadBannerFail"));
    }

    public void a(JSONObject jSONObject, t9 t9Var) {
        i(a(ih.e.b, jSONObject));
    }

    public void a(JSONObject jSONObject, u9 u9Var) {
        i(a(ih.e.c, jSONObject));
    }

    public void a(boolean z, String str) {
        i(e("viewableChange", a("webview", str, null, null, null, null, null, null, "isViewable", z)));
    }

    public boolean a(String str) {
        sa saVarA = this.G.a(ih.e.b, str);
        return saVarA != null && saVarA.d();
    }

    public com.ironsource.sdk.controller.r b(com.ironsource.sdk.controller.s sVar) {
        return new com.ironsource.sdk.controller.r(sVar);
    }

    public void b(int i2) {
        c0 = i2;
    }

    public void b(Context context) {
        a(new c(context));
    }

    public void b(sa saVar) {
        Map mapB = saVar.b();
        if (mapB != null) {
            i(e("destroyInterstitial", SDKUtils.flatMapToJsonAsString(mapB)));
        }
        this.G.b(ih.e.b, saVar.h());
    }

    public void b(sa saVar, Map<String, String> map, t9 t9Var) {
        a(saVar, map);
    }

    public void b(Runnable runnable) {
        lg lgVar = this.a;
        if (lgVar != null) {
            lgVar.c(runnable);
        }
    }

    public void b(String str, String str2, String str3) {
        try {
            i(e("assetCachedFailed", a("file", str, "path", b(str2), "errMsg", str3, null, null, null, false)));
        } catch (Exception e2) {
            n9.d().a(e2);
        }
    }

    public void b(JSONObject jSONObject) {
        i(e("updateConsentInfo", jSONObject != null ? jSONObject.toString() : null));
    }

    public void c(Runnable runnable) {
        lg lgVar = this.a;
        if (lgVar != null) {
            lgVar.d(runnable);
        }
    }

    public void c(String str) {
        if (str.equals("forceClose")) {
            o();
        }
        i(e("engageEnd", a("action", str, null, null, null, null, null, null, null, false)));
    }

    public void c(String str, String str2) {
        try {
            i(e("assetCached", a("file", str, "path", b(str2), null, null, null, null, null, false)));
        } catch (Exception e2) {
            n9.d().a(e2);
            b(str, str2, e2.getMessage());
        }
    }

    public void d() {
        i(f("enterBackground"));
    }

    public void d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "unknown url";
        }
        i(e("failedToStartStoreActivity", a("errMsg", str, "url", str2, null, null, null, null, null, false)));
    }

    public void destroy() {
        this.Z.destroy();
        db dbVar = this.h;
        if (dbVar != null) {
            dbVar.d();
        }
        u8 u8Var = this.R;
        if (u8Var != null) {
            u8Var.b();
        }
        CountDownTimer countDownTimer = this.m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public void e() {
        a(this.D);
    }

    public void e(JSONObject jSONObject) {
        Logger.i(this.c, "device connection info changed: " + jSONObject.toString());
        i(e("connectionInfoChanged", a("connectionInfo", jSONObject.toString(), null, null, null, null, null, null, null, false)));
    }

    public void f() {
        i(f("enterForeground"));
    }

    public ih.c g() {
        return ih.c.a;
    }

    public void g(String str, String str2) {
        i(e("onNativeLifeCycleEvent", a("lifeCycleEvent", str2, "productType", str, null, null, null, null, null, false)));
    }

    public boolean h(String str) {
        try {
            if (!new ms(str, lk.e().d(), FeaturesManager.getInstance().getFeatureFlagClickCheck().c()).a()) {
                return false;
            }
            ov.a(q(), str);
            return true;
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
            return false;
        }
    }

    public void k(String str) {
        i(e("nativeNavigationPressed", a("action", str, null, null, null, null, null, null, null, false)));
    }

    public void m(String str) {
        try {
            String strD = x8.d(this.Z.getContext());
            Logger.i(this.c, "device status changed, connection type " + str);
            nh.a(str);
            nh.b(strD);
            i(e("deviceStatusChanged", a("connectionType", str, "rawConnectionType", strD, null, null, null, null, null, false)));
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error("Exception: " + Log.getStackTraceString(e2));
        }
    }

    public void n(String str) {
        this.w = str;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
        Logger.i(this.c, str + " " + str4);
    }

    public sw p() {
        if (this.P == null) {
            this.P = new g();
        }
        return this.P;
    }

    public Context q() {
        return this.Y.a();
    }

    public int r() {
        return c0;
    }

    public FrameLayout s() {
        return this.u;
    }

    public String t() {
        return this.w;
    }

    public y2 u() {
        return this.D;
    }

    public u v() {
        return this.v;
    }

    public void w() {
        if (this.j == null) {
            return;
        }
        o();
        ih.e eVarB = this.j.b();
        String strA = this.j.a();
        if (q(eVarB.toString())) {
            a(eVarB, strA);
        }
    }

    public void x() {
        this.q.onHideCustomView();
    }

    public boolean y() {
        return this.r != null;
    }

    public void z() {
        i(f("interceptedUrlToStore"));
    }
}
