package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ExpandableListView;
import androidx.annotation.RequiresApi;
import com.leaf.library.R$styleable;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class kh {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f943 = 0;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static d f944 = null;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f945 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static d f946;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f947;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f948;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean f949;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f950;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean f951;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f952;

    public static class d {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private boolean f954;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private boolean f955;

        private d() {
            this.f955 = false;
            this.f954 = false;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final void m1054() {
            this.f955 = true;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final void m1057() {
            this.f954 = true;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private boolean m1053() {
            return this.f955;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final boolean m1055() {
            return this.f954;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final boolean m1056() {
            if (!m1053() && !m1055()) {
                return false;
            }
            return true;
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static boolean m1034(WebView webView) {
        int i = f945 + 51;
        f947 = i % 128;
        int i2 = i % 2;
        boolean z = m1042(webView) instanceof hh;
        int i3 = f945 + 25;
        f947 = i3 % 128;
        if ((i3 % 2 != 0 ? '!' : 'F') == 'F') {
            return z;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m1036() {
        f943 = 71;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m1041(WebView webView, String str) {
        int i = f947;
        int i2 = i + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f945 = i2 % 128;
        int i3 = i2 % 2;
        if (!(webView == null)) {
            int i4 = i + 11;
            f945 = i4 % 128;
            int i5 = i4 % 2;
            if ((webView.getHandler() != null) || webView.getRootView() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(m1040((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 15, 22 - ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getJumpTapTimeout() >> 16) + 166, "\r\u0002\u0017\u0006ￛ\u0015\u0011\n\u0013\u0004\u0014\u0002\u0017\u0002\u000bￃ\uffc9\u0003\u0010\u0015\u0002\uffc9", true).intern());
                sb.append(str);
                sb.append(m1040(3 - TextUtils.getOffsetAfter("", 0), 5 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + R$styleable.AppCompatTheme_toolbarStyle, "\ufffe\ufffe\ufff7\u0010", true).intern());
                IronSourceNetworkBridge.webviewLoadUrl(webView, sb.toString());
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static synchronized av m1043() {
        av avVarMo231;
        int i = f947 + 43;
        f945 = i % 128;
        int i2 = i % 2;
        avVarMo231 = as.m218().mo231();
        int i3 = f947 + 61;
        f945 = i3 % 128;
        int i4 = i3 % 2;
        return avVarMo231;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static ht<WebChromeClient> m1045(WebView webView) {
        int i = f947 + 15;
        f945 = i % 128;
        if (i % 2 != 0) {
            m1044(webView.getContext());
            return m1046(webView, m1039(), f946);
        }
        m1044(webView.getContext());
        m1046(webView, m1039(), f946);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028 */
    @RequiresApi(api = 26)
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean m1033(Context context) {
        boolean z;
        if (f948) {
            try {
                f948 = false;
                WebView webView = new WebView(context);
                hh hhVar = new hh(null, new WebViewClient() { // from class: com.ironsource.adqualitysdk.sdk.i.kh.4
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
                    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
                        return CreativeInfoManager.onWebViewResponseWithHeaders("com.supersonicads", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
                    }

                    @Override // android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                        return CreativeInfoManager.onWebViewResponse("com.supersonicads", view, url, super.shouldInterceptRequest(view, url));
                    }
                });
                webView.setWebViewClient(hhVar);
                if (hhVar != androidx.webkit.internal.d.a(webView)) {
                    z = false;
                } else {
                    int i = f945 + 95;
                    f947 = i % 128;
                    if ((i % 2 != 0 ? '\b' : '=') != '\b') {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                f952 = z;
            } catch (Throwable th) {
                kb.ﾇ(m1040(4 - ImageFormat.getBitsPerPixel(0), 12 - (ViewConfiguration.getTouchSlop() >> 8), 174 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), "\uffef\u000e\u0003\u0006\r\ufff1\uffff￼\ufff0\u0003\uffff\u0011", false).intern(), m1040(((Process.getThreadPriority(0) + 20) >> 6) + 24, ExpandableListView.getPackedPositionGroup(0L) + 36, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 164, "\ufff9ￂ\u0007\u000f\u0003\u0015ￂ\b\u000bￂ\t\u0010\u000b\r\u0005\u0007\n\u0005ￂ\u0014\u0011\u0014\u0014\uffe7\u0016\u0010\u0007\u000b\u000e￥\u0019\u0007\u000b\ufff8\u0004\u0007", true).intern(), th, false);
            }
        }
        boolean z2 = f952;
        int i2 = f945 + R$styleable.AppCompatTheme_switchStyle;
        f947 = i2 % 128;
        int i3 = i2 % 2;
        return z2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static ht<WebViewClient> m1035(WebView webView) {
        int i = f945 + 91;
        f947 = i % 128;
        int i2 = i % 2;
        m1044(webView.getContext());
        ht<WebViewClient> htVarM1046 = m1046(webView, m1031(), f944);
        int i3 = f945 + 47;
        f947 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        return htVarM1046;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003b */
    /* JADX WARN: Code duplicated, block: B:24:0x004f */
    /* JADX WARN: Code duplicated, block: B:27:0x005a */
    /* JADX WARN: Code duplicated, block: B:30:0x006b */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static WebViewClient m1042(WebView webView) {
        ht<WebViewClient> htVarM1035;
        WebViewClient webViewClientA;
        if (Build.VERSION.SDK_INT >= 26) {
            int i = f947 + 19;
            f945 = i % 128;
            if (i % 2 == 0) {
                int i2 = 57 / 0;
                if ((m1043().m316() ? '_' : 'T') != 'T') {
                    int i3 = f945 + 33;
                    f947 = i3 % 128;
                    int i4 = i3 % 2;
                    if (m1033(webView.getContext())) {
                        webViewClientA = androidx.webkit.internal.d.a(webView);
                    }
                }
            } else {
                if (!(!m1043().m316())) {
                    int i5 = f945 + 33;
                    f947 = i5 % 128;
                    int i6 = i5 % 2;
                    if (m1033(webView.getContext())) {
                        webViewClientA = androidx.webkit.internal.d.a(webView);
                    }
                }
            }
            htVarM1035 = m1035(webView);
            if (htVarM1035 != null) {
                throw new RuntimeException(m1040(11 - TextUtils.lastIndexOf("", '0', 0), 33 - (ViewConfiguration.getWindowTouchSlop() >> 8), 165 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), "￦\u000f\f\b\u0011\u0017ￃ\t\f\b\u000f\u0007￦\u0012\u0018\u000f\u0007\u0011ￊ\u0017ￃ\t\f\u0011\u0007ￃ\ufffa\b\u0005\ufff9\f\b\u001a", false).intern());
            }
            webViewClientA = (WebViewClient) htVarM1035.ｋ();
        } else {
            htVarM1035 = m1035(webView);
            if (htVarM1035 != null) {
                throw new RuntimeException(m1040(11 - TextUtils.lastIndexOf("", '0', 0), 33 - (ViewConfiguration.getWindowTouchSlop() >> 8), 165 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), "￦\u000f\f\b\u0011\u0017ￃ\t\f\b\u000f\u0007￦\u0012\u0018\u000f\u0007\u0011ￊ\u0017ￃ\t\f\u0011\u0007ￃ\ufffa\b\u0005\ufff9\f\b\u001a", false).intern());
            }
            webViewClientA = (WebViewClient) htVarM1035.ｋ();
        }
        int i7 = f947 + 33;
        f945 = i7 % 128;
        int i8 = i7 % 2;
        return webViewClientA;
    }

    static {
        char c;
        m1036();
        f949 = true;
        f948 = true;
        f951 = true;
        byte b = 0;
        f952 = false;
        f950 = false;
        f944 = new d(b);
        f946 = new d(b);
        int i = f947 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f945 = i % 128;
        if (i % 2 == 0) {
            c = ':';
        } else {
            c = '=';
        }
        if (c != '=') {
            int i2 = 44 / 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b */
    /* JADX WARN: Code duplicated, block: B:15:0x0041 */
    /* JADX WARN: Code duplicated, block: B:27:0x0062 */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static WebChromeClient m1037(WebView webView) {
        ht<WebChromeClient> htVarM1045;
        WebChromeClient webChromeClientA;
        int i = f945 + 15;
        f947 = i % 128;
        int i2 = i % 2;
        if (Build.VERSION.SDK_INT >= 26) {
            int i3 = f945 + R$styleable.AppCompatTheme_switchStyle;
            f947 = i3 % 128;
            int i4 = i3 % 2;
            if (m1043().m311()) {
                if (m1049(webView.getContext())) {
                    webChromeClientA = androidx.webkit.internal.c.a(webView);
                } else {
                    htVarM1045 = m1045(webView);
                    if (htVarM1045 != null) {
                        webChromeClientA = (WebChromeClient) htVarM1045.ｋ();
                    } else {
                        throw new RuntimeException(m1040(View.MeasureSpec.getSize(0) + 29, KeyEvent.getDeadChar(0, 0) + 35, Process.getGidForName("") + 166, "\u0016\u0010\u0007\u000b\u000e￥\u0007\u000f\u0011\u0014\n￥\u0004\u0007\ufff9ￂ\u0006\u0010\u000b\bￂ\u0016\uffc9\u0010\u0006\u000e\u0017\u0011￥\u0006\u000e\u0007\u000b\bￂ", true).intern());
                    }
                }
            } else {
                htVarM1045 = m1045(webView);
                if (htVarM1045 != null) {
                    webChromeClientA = (WebChromeClient) htVarM1045.ｋ();
                } else {
                    throw new RuntimeException(m1040(View.MeasureSpec.getSize(0) + 29, KeyEvent.getDeadChar(0, 0) + 35, Process.getGidForName("") + 166, "\u0016\u0010\u0007\u000b\u000e￥\u0007\u000f\u0011\u0014\n￥\u0004\u0007\ufff9ￂ\u0006\u0010\u000b\bￂ\u0016\uffc9\u0010\u0006\u000e\u0017\u0011￥\u0006\u000e\u0007\u000b\bￂ", true).intern());
                }
            }
        } else {
            htVarM1045 = m1045(webView);
            if (htVarM1045 != null) {
                webChromeClientA = (WebChromeClient) htVarM1045.ｋ();
            } else {
                throw new RuntimeException(m1040(View.MeasureSpec.getSize(0) + 29, KeyEvent.getDeadChar(0, 0) + 35, Process.getGidForName("") + 166, "\u0016\u0010\u0007\u000b\u000e￥\u0007\u000f\u0011\u0014\n￥\u0004\u0007\ufff9ￂ\u0006\u0010\u000b\bￂ\u0016\uffc9\u0010\u0006\u000e\u0017\u0011￥\u0006\u000e\u0007\u000b\bￂ", true).intern());
            }
        }
        int i5 = f947 + R$styleable.AppCompatTheme_windowActionBar;
        f945 = i5 % 128;
        if ((i5 % 2 == 0 ? '+' : '0') != '+') {
            return webChromeClientA;
        }
        int i6 = 87 / 0;
        return webChromeClientA;
    }

    @RequiresApi(api = 26)
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m1049(Context context) {
        if (f951) {
            boolean z = false;
            f951 = false;
            WebView webView = new WebView(context);
            hl hlVar = new hl(null, new WebChromeClient() { // from class: com.ironsource.adqualitysdk.sdk.i.kh.2
            });
            webView.setWebChromeClient(hlVar);
            if ((hlVar == androidx.webkit.internal.c.a(webView) ? (char) 15 : '0') != 15) {
                int i = f947 + 85;
                f945 = i % 128;
                int i2 = i % 2;
            } else {
                int i3 = f945 + 21;
                f947 = i3 % 128;
                int i4 = i3 % 2;
                z = true;
            }
            f950 = z;
        }
        return f950;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static <T> d m1032(WebView webView, T t, hy hyVar) {
        d dVar = new d((byte) 0);
        ht htVarM1047 = m1047(webView, hyVar, m1043().m315(), m1043().m313());
        if (htVarM1047 != null) {
            int i = f947 + 59;
            f945 = i % 128;
            int i2 = i % 2;
            Object obj = htVarM1047.ｋ();
            if (obj == t) {
                int i3 = f945 + 95;
                f947 = i3 % 128;
                byte b = i3 % 2 != 0 ? (byte) 1 : (byte) 0;
                dVar.m1054();
                if (b != 0) {
                    throw null;
                }
            } else {
                ht htVarM1038 = m1038(obj, hyVar, m1043().m314(), m1043().m312());
                if (htVarM1038 != null) {
                    if ((htVarM1038.ｋ() == t ? (char) 19 : ']') == 19) {
                        int i4 = f947 + 89;
                        f945 = i4 % 128;
                        int i5 = i4 % 2;
                        dVar.m1057();
                    }
                }
            }
        }
        return dVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m1044(Context context) {
        int i = f947 + 67;
        f945 = i % 128;
        int i2 = i % 2;
        if (f949) {
            f949 = false;
            try {
                WebView webView = new WebView(context);
                hh hhVar = new hh(null, new WebViewClient() { // from class: com.ironsource.adqualitysdk.sdk.i.kh.3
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
                    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
                        return CreativeInfoManager.onWebViewResponseWithHeaders("com.supersonicads", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
                    }

                    @Override // android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                        return CreativeInfoManager.onWebViewResponse("com.supersonicads", view, url, super.shouldInterceptRequest(view, url));
                    }
                });
                webView.setWebViewClient(hhVar);
                hl hlVar = new hl(null, new WebChromeClient() { // from class: com.ironsource.adqualitysdk.sdk.i.kh.1
                });
                webView.setWebChromeClient(hlVar);
                f944 = m1032(webView, hhVar, m1031());
                f946 = m1032(webView, hlVar, m1039());
                int i3 = f947 + 43;
                f945 = i3 % 128;
                int i4 = i3 % 2;
            } catch (Throwable th) {
                kb.ﾇ(m1040(5 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getScrollBarSize() >> 8) + 12, ImageFormat.getBitsPerPixel(0) + 174, "\uffef\u000e\u0003\u0006\r\ufff1\uffff￼\ufff0\u0003\uffff\u0011", false).intern(), m1040((ViewConfiguration.getWindowTouchSlop() >> 8) + 11, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 31, Gravity.getAbsoluteGravity(0, 0) + 167, "\u000b\u0003\u0005\b\u0003\uffc0\u0012\u000f\u0012\u0012￥\u0013\u0014\u000e\u0005\t\f\u0003\uffc0\u0012\u0005\u000e\u000e\t\uffc0\u0012\u000f\u0006\uffc0\u0007\u000e\t", true).intern(), th, false);
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static <T> ht<T> m1038(T t, hy hyVar, List<String> list, int i) {
        int i2 = f945 + 87;
        f947 = i2 % 128;
        int i3 = i2 % 2;
        ht<T> htVarM1048 = m1048(t, hyVar, list, i);
        int i4 = f947 + 57;
        f945 = i4 % 128;
        if (i4 % 2 != 0) {
            return htVarM1048;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static hy m1039() {
        hy hyVar = new hy() { // from class: com.ironsource.adqualitysdk.sdk.i.kh.9
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final boolean m1052(ht htVar) {
                return WebChromeClient.class.equals(htVar.ﾇ().getType());
            }
        };
        int i = f947 + 65;
        f945 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        return hyVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static <T> ht<T> m1046(WebView webView, hy hyVar, d dVar) {
        int i = f947 + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f945 = i % 128;
        try {
            if (i % 2 != 0) {
                if (dVar.m1056()) {
                    int i2 = f945 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
                    f947 = i2 % 128;
                    if (i2 % 2 == 0) {
                        ht<T> htVarM1047 = m1047(webView, hyVar, m1043().m315(), m1043().m313());
                        if ((dVar.m1055() ? (char) 28 : '[') != '[' && htVarM1047 != null) {
                            Object obj = htVarM1047.ｋ();
                            if (obj != null) {
                                if ((obj.getClass().equals(htVarM1047.ﾇ().getType()) ? 'a' : (char) 6) != 'a') {
                                    htVarM1047 = m1038(obj, hyVar, m1043().m314(), m1043().m312());
                                }
                            }
                            return htVarM1047;
                        }
                        int i3 = f945 + 71;
                        f947 = i3 % 128;
                        if (i3 % 2 == 0) {
                            return htVarM1047;
                        }
                        throw null;
                    }
                    m1047(webView, hyVar, m1043().m315(), m1043().m313());
                    dVar.m1055();
                    throw null;
                }
                int i4 = f945 + 37;
                f947 = i4 % 128;
                if (i4 % 2 == 0) {
                    return null;
                }
                throw null;
            }
            dVar.m1056();
            throw null;
        } catch (Throwable th) {
            kb.ﾇ(m1040((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 5, 12 - TextUtils.getOffsetAfter("", 0), 173 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "\uffef\u000e\u0003\u0006\r\ufff1\uffff￼\ufff0\u0003\uffff\u0011", false).intern(), m1040(1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 26 - (ViewConfiguration.getTouchSlop() >> 8), 169 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), "￤\u0003\u000b\u0004\b\u0005\uffbf\u0013\r\u0004\b\u000b\u0002\uffbf\u0006\r\b\u0013\u0013\u0004\u0006\uffbf\u0011\u000e\u0011\u0011", true).intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m1040(int i, int i2, int i3, String str, boolean z) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.ﻛ) {
            char[] cArr2 = new char[i2];
            b.ｋ = 0;
            while (true) {
                int i4 = b.ｋ;
                if (i4 >= i2) {
                    break;
                }
                b.ﻐ = cArr[i4];
                cArr2[b.ｋ] = (char) (b.ﻐ + i3);
                int i5 = b.ｋ;
                cArr2[i5] = (char) (cArr2[i5] - f943);
                b.ｋ = i5 + 1;
            }
            if (i > 0) {
                b.ﾇ = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i6 = b.ﾇ;
                System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                int i7 = b.ﾇ;
                System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                b.ｋ = 0;
                while (true) {
                    int i8 = b.ｋ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr4[i8] = cArr2[(i2 - i8) - 1];
                    b.ｋ = i8 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static hy m1031() {
        hy hyVar = new hy() { // from class: com.ironsource.adqualitysdk.sdk.i.kh.6
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final boolean m1051(ht htVar) {
                return WebViewClient.class.equals(htVar.ﾇ().getType());
            }
        };
        int i = f945 + 67;
        f947 = i % 128;
        if (!(i % 2 != 0)) {
            return hyVar;
        }
        int i2 = 38 / 0;
        return hyVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static <T> ht<T> m1047(WebView webView, hy hyVar, List<String> list, int i) {
        int i2 = f947 + 77;
        f945 = i2 % 128;
        int i3 = i2 % 2;
        ht<T> htVarM1048 = m1048((Object) webView, hyVar, list, i);
        int i4 = f945 + 89;
        f947 = i4 % 128;
        if (i4 % 2 == 0) {
            return htVarM1048;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static <T> ht<T> m1048(Object obj, hy hyVar, final List<String> list, int i) {
        ht<T> htVar = hr.ﻛ().ﾒ().ｋ(obj, hyVar, new hq() { // from class: com.ironsource.adqualitysdk.sdk.i.kh.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Field[] m1050(Object obj2) {
                hr.ﻛ().ｋ();
                return ho.ﾒ(obj2.getClass(), true, -1, list);
            }
        }, list, i);
        int i2 = f947 + 55;
        f945 = i2 % 128;
        int i3 = i2 % 2;
        return htVar;
    }
}
