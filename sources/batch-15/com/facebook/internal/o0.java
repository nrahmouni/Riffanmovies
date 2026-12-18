package com.facebook.internal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.VisibleForTesting;
import com.facebook.AccessToken;
import com.facebook.FacebookDialogException;
import com.facebook.FacebookException;
import com.facebook.FacebookGraphResponseException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.GraphRequest;
import com.facebook.common.R;
import com.facebook.login.LoginTargetApp;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: WebDialog.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class o0 extends Dialog {
    public static final b m = new b(null);
    public static final int n = R.style.com_facebook_activity_theme;
    public static volatile int o;
    public static d p;
    public String a;
    public String b;
    public e c;
    public WebView d;
    public ProgressDialog e;
    public ImageView f;
    public FrameLayout g;
    public f h;
    public boolean i;
    public boolean j;
    public boolean k;
    public WindowManager.LayoutParams l;

    /* JADX INFO: compiled from: WebDialog.kt */
    public static class a {
        public Context a;
        public String b;
        public String c;
        public int d;
        public e e;
        public Bundle f;
        public AccessToken g;

        public a(Context context, String str, Bundle bundle) {
            wh.p.g(context, "context");
            wh.p.g(str, "action");
            AccessToken.c cVar = AccessToken.l;
            this.g = cVar.e();
            if (!cVar.g()) {
                String strF = j0.F(context);
                if (strF == null) {
                    throw new FacebookException("Attempted to create a builder without a valid access token or a valid default Application ID.");
                }
                this.b = strF;
            }
            b(context, str, bundle);
        }

        public o0 a() {
            AccessToken accessToken = this.g;
            if (accessToken != null) {
                Bundle bundle = this.f;
                if (bundle != null) {
                    bundle.putString("app_id", accessToken == null ? null : accessToken.c());
                }
                Bundle bundle2 = this.f;
                if (bundle2 != null) {
                    AccessToken accessToken2 = this.g;
                    bundle2.putString("access_token", accessToken2 != null ? accessToken2.l() : null);
                }
            } else {
                Bundle bundle3 = this.f;
                if (bundle3 != null) {
                    bundle3.putString("app_id", this.b);
                }
            }
            b bVar = o0.m;
            Context context = this.a;
            if (context != null) {
                return bVar.c(context, this.c, this.f, this.d, this.e);
            }
            throw new IllegalStateException("Required value was null.".toString());
        }

        public final void b(Context context, String str, Bundle bundle) {
            this.a = context;
            this.c = str;
            if (bundle != null) {
                this.f = bundle;
            } else {
                this.f = new Bundle();
            }
        }

        public final String c() {
            return this.b;
        }

        public final e d() {
            return this.e;
        }

        public final Bundle e() {
            return this.f;
        }

        public final int f() {
            return this.d;
        }

        public final a g(e eVar) {
            this.e = eVar;
            return this;
        }

        public final Context getContext() {
            return this.a;
        }

        public a(Context context, String str, String str2, Bundle bundle) {
            wh.p.g(context, "context");
            wh.p.g(str2, "action");
            this.b = k0.l(str == null ? j0.F(context) : str, "applicationId");
            b(context, str2, bundle);
        }
    }

    /* JADX INFO: compiled from: WebDialog.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(wh.i iVar) {
            this();
        }

        public final void b(Context context) {
            if (context == null) {
                return;
            }
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                if ((applicationInfo == null ? null : applicationInfo.metaData) != null && o0.o == 0) {
                    e(applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }

        public final o0 c(Context context, String str, Bundle bundle, int i, e eVar) {
            wh.p.g(context, "context");
            o0.s(context);
            return new o0(context, str, bundle, i, LoginTargetApp.FACEBOOK, eVar, null);
        }

        public final o0 d(Context context, String str, Bundle bundle, int i, LoginTargetApp loginTargetApp, e eVar) {
            wh.p.g(context, "context");
            wh.p.g(loginTargetApp, "targetApp");
            o0.s(context);
            return new o0(context, str, bundle, i, loginTargetApp, eVar, null);
        }

        public final void e(int i) {
            if (i == 0) {
                i = o0.n;
            }
            o0.o = i;
        }

        public final int a() {
            k0.m();
            return o0.o;
        }
    }

    /* JADX INFO: compiled from: WebDialog.kt */
    public final class c extends WebViewClient {
        public final /* synthetic */ o0 a;

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.facebook");
            p0.startActivity(p1);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.facebook", view, url);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders("com.facebook", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse("com.facebook", view, url, super.shouldInterceptRequest(view, url));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.d("Facebook|SafeDK: Execution> Lcom/facebook/internal/o0$c;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean zSafedk_o0$c_shouldOverrideUrlLoading_4a0802f8d93072593392e5b60146d919 = safedk_o0$c_shouldOverrideUrlLoading_4a0802f8d93072593392e5b60146d919(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading("com.facebook", webView, str, zSafedk_o0$c_shouldOverrideUrlLoading_4a0802f8d93072593392e5b60146d919);
            return zSafedk_o0$c_shouldOverrideUrlLoading_4a0802f8d93072593392e5b60146d919;
        }

        public c(o0 o0Var) {
            wh.p.g(o0Var, "this$0");
            this.a = o0Var;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            ProgressDialog progressDialog;
            wh.p.g(webView, "view");
            wh.p.g(str, "url");
            super.onPageFinished(webView, str);
            if (!this.a.j && (progressDialog = this.a.e) != null) {
                progressDialog.dismiss();
            }
            FrameLayout frameLayout = this.a.g;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(0);
            }
            WebView webViewR = this.a.r();
            if (webViewR != null) {
                webViewR.setVisibility(0);
            }
            ImageView imageView = this.a.f;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            this.a.k = true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            ProgressDialog progressDialog;
            wh.p.g(webView, "view");
            wh.p.g(str, "url");
            j0 j0Var = j0.a;
            j0.e0("FacebookSDK.WebDialog", wh.p.p("Webview loading URL: ", str));
            super.onPageStarted(webView, str, bitmap);
            if (this.a.j || (progressDialog = this.a.e) == null) {
                return;
            }
            progressDialog.show();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            wh.p.g(webView, "view");
            wh.p.g(str, "description");
            wh.p.g(str2, "failingUrl");
            super.onReceivedError(webView, i, str, str2);
            this.a.y(new FacebookDialogException(str, i, str2));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            wh.p.g(webView, "view");
            wh.p.g(sslErrorHandler, "handler");
            wh.p.g(sslError, "error");
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            sslErrorHandler.cancel();
            this.a.y(new FacebookDialogException(null, -11, null));
        }

        public boolean safedk_o0$c_shouldOverrideUrlLoading_4a0802f8d93072593392e5b60146d919(WebView p0, String p1) {
            int i;
            wh.p.g(p0, "view");
            wh.p.g(p1, "url");
            j0 j0Var = j0.a;
            j0.e0("FacebookSDK.WebDialog", wh.p.p("Redirect URL: ", p1));
            Uri uri = Uri.parse(p1);
            boolean z = uri.getPath() != null && Pattern.matches("^/(v\\d+\\.\\d+/)??dialog/.*", uri.getPath());
            if (!fi.y.O(p1, this.a.b, false, 2, null)) {
                if (fi.y.O(p1, "fbconnect://cancel", false, 2, null)) {
                    this.a.cancel();
                    return true;
                }
                if (z || fi.b0.U(p1, "touch", false, 2, null)) {
                    return false;
                }
                try {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.a.getContext(), new Intent("android.intent.action.VIEW", Uri.parse(p1)));
                    return true;
                } catch (ActivityNotFoundException unused) {
                    return false;
                }
            }
            Bundle bundleW = this.a.w(p1);
            String p2 = bundleW.getString("error");
            if (p2 == null) {
                p2 = bundleW.getString("error_type");
            }
            String string = bundleW.getString("error_msg");
            if (string == null) {
                string = bundleW.getString("error_message");
            }
            if (string == null) {
                string = bundleW.getString("error_description");
            }
            String string2 = bundleW.getString("error_code");
            if (string2 == null || j0.X(string2)) {
                i = -1;
            } else {
                try {
                    i = Integer.parseInt(string2);
                } catch (NumberFormatException unused2) {
                    i = -1;
                }
            }
            if (j0.X(p2) && j0.X(string) && i == -1) {
                this.a.z(bundleW);
            } else if ((p2 == null || !(wh.p.b(p2, "access_denied") || wh.p.b(p2, "OAuthAccessDeniedException"))) && i != 4201) {
                this.a.y(new FacebookServiceException(new FacebookRequestError(i, p2, string), string));
            } else {
                this.a.cancel();
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: WebDialog.kt */
    public interface d {
        void a(WebView webView);
    }

    /* JADX INFO: compiled from: WebDialog.kt */
    public interface e {
        void a(Bundle bundle, FacebookException facebookException);
    }

    /* JADX INFO: compiled from: WebDialog.kt */
    public final class f extends AsyncTask<Void, Void, String[]> {
        public final String a;
        public final Bundle b;
        public Exception[] c;
        public final /* synthetic */ o0 d;

        public f(o0 o0Var, String str, Bundle bundle) {
            wh.p.g(o0Var, "this$0");
            wh.p.g(str, "action");
            wh.p.g(bundle, "parameters");
            this.d = o0Var;
            this.a = str;
            this.b = bundle;
            this.c = new Exception[0];
        }

        public static final void c(String[] strArr, int i, f fVar, CountDownLatch countDownLatch, o1.z zVar) {
            wh.p.g(strArr, "$results");
            wh.p.g(fVar, "this$0");
            wh.p.g(countDownLatch, "$latch");
            wh.p.g(zVar, "response");
            try {
                FacebookRequestError facebookRequestErrorB = zVar.b();
                String str = "Error staging photo.";
                if (facebookRequestErrorB != null) {
                    String strC = facebookRequestErrorB.c();
                    if (strC != null) {
                        str = strC;
                    }
                    throw new FacebookGraphResponseException(zVar, str);
                }
                JSONObject jSONObjectC = zVar.c();
                if (jSONObjectC == null) {
                    throw new FacebookException("Error staging photo.");
                }
                String strOptString = jSONObjectC.optString("uri");
                if (strOptString == null) {
                    throw new FacebookException("Error staging photo.");
                }
                strArr[i] = strOptString;
                countDownLatch.countDown();
            } catch (Exception e) {
                fVar.c[i] = e;
            }
        }

        public String[] b(Void... voidArr) {
            if (g2.a.d(this)) {
                return null;
            }
            try {
                if (g2.a.d(this)) {
                    return null;
                }
                try {
                    wh.p.g(voidArr, "p0");
                    String[] stringArray = this.b.getStringArray("media");
                    if (stringArray == null) {
                        return null;
                    }
                    final String[] strArr = new String[stringArray.length];
                    this.c = new Exception[stringArray.length];
                    final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                    ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    AccessToken accessTokenE = AccessToken.l.e();
                    final int i = 0;
                    try {
                        int length = stringArray.length - 1;
                        if (length >= 0) {
                            while (true) {
                                int i2 = i + 1;
                                if (isCancelled()) {
                                    Iterator it = concurrentLinkedQueue.iterator();
                                    while (it.hasNext()) {
                                        ((o1.x) it.next()).cancel(true);
                                    }
                                    return null;
                                }
                                Uri uri = Uri.parse(stringArray[i]);
                                if (j0.Z(uri)) {
                                    strArr[i] = uri.toString();
                                    countDownLatch.countDown();
                                } else {
                                    GraphRequest.b bVar = new GraphRequest.b() { // from class: com.facebook.internal.p0
                                        public final void a(o1.z zVar) {
                                            o0.f.c(strArr, i, this, countDownLatch, zVar);
                                        }
                                    };
                                    m2.a aVar = m2.a.a;
                                    wh.p.f(uri, "uri");
                                    concurrentLinkedQueue.add(m2.a.a(accessTokenE, uri, bVar).l());
                                }
                                if (i2 <= length) {
                                    i = i2;
                                }
                            }
                        }
                        countDownLatch.await();
                        return strArr;
                    } catch (Exception unused) {
                        Iterator it2 = concurrentLinkedQueue.iterator();
                        while (it2.hasNext()) {
                            ((o1.x) it2.next()).cancel(true);
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    g2.a.b(th, this);
                    return null;
                }
            } catch (Throwable th2) {
                g2.a.b(th2, this);
                return null;
            }
        }

        public void d(String[] strArr) {
            if (g2.a.d(this)) {
                return;
            }
            try {
                if (!g2.a.d(this)) {
                    try {
                        ProgressDialog progressDialog = this.d.e;
                        if (progressDialog != null) {
                            progressDialog.dismiss();
                        }
                        Exception[] excArr = this.c;
                        int i = 0;
                        int length = excArr.length;
                        while (i < length) {
                            Exception exc = excArr[i];
                            i++;
                            if (exc != null) {
                                this.d.y(exc);
                                return;
                            }
                        }
                        if (strArr == null) {
                            this.d.y(new FacebookException("Failed to stage photos for web dialog"));
                            return;
                        }
                        List listD = jh.l.d(strArr);
                        if (listD.contains(null)) {
                            this.d.y(new FacebookException("Failed to stage photos for web dialog"));
                            return;
                        }
                        j0 j0Var = j0.a;
                        j0.k0(this.b, "media", new JSONArray((Collection) listD));
                        this.d.a = j0.g(g0.b(), o1.t.w() + "/dialog/" + this.a, this.b).toString();
                        ImageView imageView = this.d.f;
                        if (imageView != null) {
                            this.d.C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
                            return;
                        }
                        throw new IllegalStateException("Required value was null.".toString());
                    } catch (Throwable th) {
                        g2.a.b(th, this);
                    }
                }
            } catch (Throwable th2) {
                g2.a.b(th2, this);
            }
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ String[] doInBackground(Void[] voidArr) {
            if (g2.a.d(this)) {
                return null;
            }
            try {
                if (g2.a.d(this)) {
                    return null;
                }
                try {
                    return b(voidArr);
                } catch (Throwable th) {
                    g2.a.b(th, this);
                    return null;
                }
            } catch (Throwable th2) {
                g2.a.b(th2, this);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ void onPostExecute(String[] strArr) {
            if (g2.a.d(this)) {
                return;
            }
            try {
                if (g2.a.d(this)) {
                    return;
                }
                try {
                    d(strArr);
                } catch (Throwable th) {
                    g2.a.b(th, this);
                }
            } catch (Throwable th2) {
                g2.a.b(th2, this);
            }
        }
    }

    /* JADX INFO: compiled from: WebDialog.kt */
    public /* synthetic */ class g {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoginTargetApp.valuesCustom().length];
            iArr[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o0(Context context, String str) {
        this(context, str, m.a());
        wh.p.g(context, "context");
        wh.p.g(str, "url");
    }

    public /* synthetic */ o0(Context context, String str, Bundle bundle, int i, LoginTargetApp loginTargetApp, e eVar, wh.i iVar) {
        this(context, str, bundle, i, loginTargetApp, eVar);
    }

    public static final void s(Context context) {
        m.b(context);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        WindowManager.LayoutParams attributes;
        this.j = false;
        j0 j0Var = j0.a;
        Context context = getContext();
        wh.p.f(context, "context");
        if (j0.i0(context) && (layoutParams = this.l) != null) {
            if ((layoutParams == null ? null : layoutParams.token) == null) {
                if (layoutParams != null) {
                    Activity ownerActivity = getOwnerActivity();
                    Window window = ownerActivity == null ? null : ownerActivity.getWindow();
                    layoutParams.token = (window == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                }
                WindowManager.LayoutParams layoutParams2 = this.l;
                j0.e0("FacebookSDK.WebDialog", wh.p.p("Set token on onAttachedToWindow(): ", layoutParams2 != null ? layoutParams2.token : null));
            }
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.j = true;
        super.onDetachedFromWindow();
    }

    public final int q(int i, float f2, int i2, int i3) {
        int i5 = (int) (i / f2);
        double d2 = 0.5d;
        if (i5 <= i2) {
            d2 = 1.0d;
        } else if (i5 < i3) {
            d2 = 0.5d + ((((double) (i3 - i5)) / ((double) (i3 - i2))) * 0.5d);
        }
        return (int) (((double) i) * d2);
    }

    /* JADX INFO: compiled from: WebDialog.kt */
    public static final class h extends WebView {
        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent me) {
            DetectTouchUtils.viewOnTouch("com.facebook", this, me);
            return super.dispatchTouchEvent(me);
        }

        @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (1 == 0) {
                setMeasuredDimension(0, 0);
            } else {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            }
        }

        public h(Context context) {
            super(context);
        }

        @Override // android.webkit.WebView, android.view.View
        public void onWindowFocusChanged(boolean z) {
            try {
                super.onWindowFocusChanged(z);
            } catch (NullPointerException unused) {
            }
        }
    }

    public o0(Context context, String str, int i) {
        super(context, i == 0 ? m.a() : i);
        this.b = "fbconnect://success";
        this.a = str;
    }

    public static final void p(o0 o0Var, View view) {
        wh.p.g(o0Var, "this$0");
        o0Var.cancel();
    }

    public static final void v(o0 o0Var, DialogInterface dialogInterface) {
        wh.p.g(o0Var, "this$0");
        o0Var.cancel();
    }

    public final void A(String str) {
        wh.p.g(str, "expectedRedirectUrl");
        this.b = str;
    }

    public final void B(e eVar) {
        this.c = eVar;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void C(int i) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.d = new h(getContext());
        d dVar = p;
        if (dVar != null) {
            dVar.a(r());
        }
        WebView webView = this.d;
        if (webView != null) {
            webView.setVerticalScrollBarEnabled(false);
        }
        WebView webView2 = this.d;
        if (webView2 != null) {
            webView2.setHorizontalScrollBarEnabled(false);
        }
        WebView webView3 = this.d;
        if (webView3 != null) {
            webView3.setWebViewClient(new c(this));
        }
        WebView webView4 = this.d;
        WebSettings settings = webView4 == null ? null : webView4.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        WebView webView5 = this.d;
        if (webView5 != null) {
            String str = this.a;
            if (str == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            webView5.loadUrl(str);
        }
        WebView webView6 = this.d;
        if (webView6 != null) {
            webView6.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        WebView webView7 = this.d;
        if (webView7 != null) {
            webView7.setVisibility(4);
        }
        WebView webView8 = this.d;
        WebSettings settings2 = webView8 == null ? null : webView8.getSettings();
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        WebView webView9 = this.d;
        WebSettings settings3 = webView9 != null ? webView9.getSettings() : null;
        if (settings3 != null) {
            settings3.setSaveFormData(false);
        }
        WebView webView10 = this.d;
        if (webView10 != null) {
            webView10.setFocusable(true);
        }
        WebView webView11 = this.d;
        if (webView11 != null) {
            webView11.setFocusableInTouchMode(true);
        }
        WebView webView12 = this.d;
        if (webView12 != null) {
            webView12.setOnTouchListener(new View.OnTouchListener() { // from class: com.facebook.internal.m0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return o0.D(view, motionEvent);
                }
            });
        }
        linearLayout.setPadding(i, i, i, i);
        linearLayout.addView(this.d);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.g;
        if (frameLayout == null) {
            return;
        }
        frameLayout.addView(linearLayout);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.c == null || this.i) {
            return;
        }
        y(new FacebookOperationCanceledException());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ProgressDialog progressDialog;
        WebView webView = this.d;
        if (webView != null) {
            webView.stopLoading();
        }
        if (!this.j && (progressDialog = this.e) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    public final void o() {
        ImageView imageView = new ImageView(getContext());
        this.f = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.internal.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o0.p(this.a, view);
            }
        });
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.com_facebook_close);
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.f;
        if (imageView3 == null) {
            return;
        }
        imageView3.setVisibility(4);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        wh.p.g(keyEvent, "event");
        if (i == 4) {
            WebView webView = this.d;
            if (webView != null) {
                if (wh.p.b(webView == null ? null : Boolean.valueOf(webView.canGoBack()), Boolean.TRUE)) {
                    WebView webView2 = this.d;
                    if (webView2 == null) {
                        return true;
                    }
                    webView2.goBack();
                    return true;
                }
            }
            cancel();
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog
    public void onStop() {
        f fVar = this.h;
        if (fVar != null) {
            fVar.cancel(true);
            ProgressDialog progressDialog = this.e;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        wh.p.g(layoutParams, "params");
        if (layoutParams.token == null) {
            this.l = layoutParams;
        }
        super.onWindowAttributesChanged(layoutParams);
    }

    public final WebView r() {
        return this.d;
    }

    public final boolean t() {
        return this.i;
    }

    public final boolean u() {
        return this.k;
    }

    public final void y(Throwable th) {
        if (this.c == null || this.i) {
            return;
        }
        this.i = true;
        FacebookException facebookException = th instanceof FacebookException ? (FacebookException) th : new FacebookException(th);
        e eVar = this.c;
        if (eVar != null) {
            eVar.a(null, facebookException);
        }
        dismiss();
    }

    public final void z(Bundle bundle) {
        e eVar = this.c;
        if (eVar == null || this.i) {
            return;
        }
        this.i = true;
        if (eVar != null) {
            eVar.a(bundle, null);
        }
        dismiss();
    }

    public static final boolean D(View view, MotionEvent motionEvent) {
        if (!view.hasFocus()) {
            view.requestFocus();
            return false;
        }
        return false;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.e = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.e;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(R.string.com_facebook_loading));
        }
        ProgressDialog progressDialog3 = this.e;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.e;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.facebook.internal.l0
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    o0.v(this.a, dialogInterface);
                }
            });
        }
        requestWindowFeature(1);
        this.g = new FrameLayout(getContext());
        x();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(16);
        }
        o();
        if (this.a != null) {
            ImageView imageView = this.f;
            if (imageView != null) {
                C((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            frameLayout.addView(this.f, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.g;
        if (frameLayout2 != null) {
            setContentView(frameLayout2);
            return;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // android.app.Dialog
    public void onStart() {
        AsyncTask.Status status;
        super.onStart();
        f fVar = this.h;
        if (fVar != null) {
            if (fVar == null) {
                status = null;
            } else {
                status = fVar.getStatus();
            }
            if (status == AsyncTask.Status.PENDING) {
                f fVar2 = this.h;
                if (fVar2 != null) {
                    fVar2.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.e;
                if (progressDialog != null) {
                    progressDialog.show();
                    return;
                }
                return;
            }
        }
        x();
    }

    @VisibleForTesting(otherwise = 4)
    public Bundle w(String str) {
        Uri uri = Uri.parse(str);
        j0 j0Var = j0.a;
        Bundle bundleJ0 = j0.j0(uri.getQuery());
        bundleJ0.putAll(j0.j0(uri.getFragment()));
        return bundleJ0;
    }

    public final void x() {
        int i;
        Object systemService = getContext().getSystemService("window");
        if (systemService != null) {
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i2 = displayMetrics.widthPixels;
            int i3 = displayMetrics.heightPixels;
            if (i2 < i3) {
                i = i2;
            } else {
                i = i3;
            }
            if (i2 < i3) {
                i2 = i3;
            }
            int iMin = Math.min(q(i, displayMetrics.density, 480, 800), displayMetrics.widthPixels);
            int iMin2 = Math.min(q(i2, displayMetrics.density, 800, 1280), displayMetrics.heightPixels);
            Window window = getWindow();
            if (window != null) {
                window.setLayout(iMin, iMin2);
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
    }

    public o0(Context context, String str, Bundle bundle, int i, LoginTargetApp loginTargetApp, e eVar) {
        Uri uriG;
        super(context, i == 0 ? m.a() : i);
        this.b = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = j0.R(context) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.b = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString("display", "touch");
        bundle.putString("client_id", o1.t.m());
        wh.v vVar = wh.v.a;
        String str3 = String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{o1.t.B()}, 1));
        wh.p.f(str3, "java.lang.String.format(locale, format, *args)");
        bundle.putString("sdk", str3);
        this.c = eVar;
        if (wh.p.b(str, "share") && bundle.containsKey("media")) {
            this.h = new f(this, str, bundle);
            return;
        }
        if (g.$EnumSwitchMapping$0[loginTargetApp.ordinal()] == 1) {
            uriG = j0.g(g0.k(), "oauth/authorize", bundle);
        } else {
            uriG = j0.g(g0.b(), o1.t.w() + "/dialog/" + ((Object) str), bundle);
        }
        this.a = uriG.toString();
    }
}
