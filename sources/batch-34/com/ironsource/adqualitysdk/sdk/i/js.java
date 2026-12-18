package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class js {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static boolean f172 = true;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f173 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f174 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static boolean f175 = true;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f176 = {142, 156, 153, 141, 160, 174, '|', 175, 171, 165, 170, 166, 169, 'W', 158, 'z', 163, 159, 164};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f177 = 55;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private WeakReference<bb.e> f178;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean f179;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private WeakReference<WebView> f180;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m202(bb.e eVar) {
        this.f178 = new WeakReference<>(eVar);
        int i = f174 + 99;
        f173 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final bb.e m203() {
        WeakReference<bb.e> weakReference = this.f178;
        if (!(weakReference != null)) {
            return null;
        }
        int i = f173 + 61;
        f174 = i % 128;
        int i2 = i % 2;
        bb.e eVar = weakReference.get();
        int i3 = f174 + 21;
        f173 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return eVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m201(bb.e eVar) {
        new WeakReference(eVar);
        int i = f173 + 53;
        f174 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m205() {
        int i = f174;
        int i2 = i + 43;
        f173 = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.f179;
        int i4 = i + 41;
        f173 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final WebView m206() {
        WebView webView;
        int i = f173 + 21;
        f174 = i % 128;
        if (i % 2 != 0) {
            webView = this.f180.get();
        } else {
            webView = this.f180.get();
            int i2 = 90 / 0;
        }
        int i3 = f173 + 59;
        f174 = i3 % 128;
        if ((i3 % 2 == 0 ? '\f' : 'S') == 'S') {
            return webView;
        }
        int i4 = 16 / 0;
        return webView;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m207(WebChromeClient webChromeClient) {
        WebView webViewM206 = m206();
        if ((webViewM206 != null ? '0' : 'J') == '0') {
            int i = f173 + 85;
            f174 = i % 128;
            int i2 = i % 2;
            try {
                WebChromeClient webChromeClient2 = kh.ｋ(webViewM206);
                if (!(webChromeClient2 != null)) {
                    return;
                }
                int i3 = f174 + 73;
                f173 = i3 % 128;
                int i4 = i3 % 2;
                if (webChromeClient2 instanceof WebChromeClient) {
                    return;
                }
                hl hlVar = new hl(webChromeClient2, webChromeClient);
                m201(hlVar);
                webViewM206.setWebChromeClient(hlVar);
                int i5 = f173 + 45;
                f174 = i5 % 128;
                int i6 = i5 % 2;
                return;
            } catch (Exception e) {
                kb.m280(m200(null, null, (PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (PointF.length(StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) + 127, "\u008a\u008c\u0085\u008b\u008a\u0082\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern(), m200(null, null, (ViewConfiguration.getEdgeSlop() >> 16) + 127, "\u0089\u008a\u0082\u0085\u0091\u0090\u0082\u0093\u008c\u008d\u0092\u0090\u0083\u0082\u0081\u008e\u008f\u008a\u0085\u0089\u0089\u0082\u008f\u008e\u008d\u008c\u008d\u008d\u0087").intern(), (Throwable) e, false);
            }
        }
        int i7 = f173 + 111;
        f174 = i7 % 128;
        int i9 = i7 % 2;
    }

    public js(WebView webView) {
        this.f180 = new WeakReference<>(webView);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m204(WebViewClient webViewClient) {
        int i = f174 + 123;
        f173 = i % 128;
        if (i % 2 == 0) {
            WebView webViewM206 = m206();
            if (webViewM206 != null) {
                try {
                    hh hhVar = new hh(kh.ﾇ(webViewM206), webViewClient);
                    m202(hhVar);
                    webViewM206.setWebViewClient(hhVar);
                    this.f179 = true;
                    int i2 = f173 + 69;
                    f174 = i2 % 128;
                    if ((i2 % 2 == 0 ? (char) 7 : 'H') != 7) {
                        return;
                    } else {
                        throw null;
                    }
                } catch (Exception e) {
                    kb.m280(m200(null, null, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 126, "\u008a\u008c\u0085\u008b\u008a\u0082\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern(), m200(null, null, 127 - (TypedValue.complexToFloat(0) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFloat(0) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)), "\u0089\u008a\u0082\u0085\u0091\u0090\u0086\u0082\u0085\u0084\u0083\u0082\u0081\u008e\u008f\u008a\u0085\u0089\u0089\u0082\u008f\u008e\u008d\u008c\u008d\u008d\u0087").intern(), (Throwable) e, false);
                }
            }
            this.f179 = false;
            return;
        }
        m206();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m200(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (o.ｋ) {
            char[] cArr2 = f176;
            int i2 = f177;
            if (f172) {
                int length = bArr.length;
                o.ﾇ = length;
                char[] cArr3 = new char[length];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i3 = o.ﾒ;
                    int i4 = o.ﾇ - 1;
                    int i5 = o.ﾒ;
                    cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                    o.ﾒ = i5 + 1;
                }
                return new String(cArr3);
            }
            if (f175) {
                int length2 = cArr.length;
                o.ﾇ = length2;
                char[] cArr4 = new char[length2];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i6 = o.ﾒ;
                    int i7 = o.ﾇ - 1;
                    int i9 = o.ﾒ;
                    cArr4[i6] = (char) (cArr2[cArr[i7 - i9] - i] - i2);
                    o.ﾒ = i9 + 1;
                }
                return new String(cArr4);
            }
            int length3 = iArr.length;
            o.ﾇ = length3;
            char[] cArr5 = new char[length3];
            o.ﾒ = 0;
            while (o.ﾒ < o.ﾇ) {
                int i10 = o.ﾒ;
                int i11 = o.ﾇ - 1;
                int i12 = o.ﾒ;
                cArr5[i10] = (char) (cArr2[iArr[i11 - i12] - i] - i2);
                o.ﾒ = i12 + 1;
            }
            return new String(cArr5);
        }
    }
}
