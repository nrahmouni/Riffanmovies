package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import com.unity3d.ads.IUnityAdsListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.mediation.IUnityAdsExtendedListener;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import com.unity3d.services.banners.BannerErrorCode;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerHide;
import com.unity3d.services.banners.BannerShow;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.BannerViewCache;
import com.unity3d.services.banners.IUnityBannerListener;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.banners.UnityBanners;
import com.unity3d.services.banners.api.Banner;
import com.unity3d.services.banners.api.BannerListener;
import com.unity3d.services.banners.configuration.BannersModuleConfiguration;
import com.unity3d.services.banners.properties.BannerProperties;
import com.unity3d.services.banners.view.BannerEvent;
import com.unity3d.services.banners.view.BannerPosition;
import com.unity3d.services.banners.view.BannerWebPlayerContainer;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.request.WebRequest;
import com.unity3d.services.core.request.WebRequestEvent;
import com.unity3d.services.core.webview.WebView;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.Invocation;
import com.unity3d.services.core.webview.bridge.NativeCallback;
import com.unity3d.services.monetization.UnityMonetization;
import com.unity3d.services.monetization.placementcontent.ads.ShowAdListenerAdapter;
import com.unity3d.services.monetization.placementcontent.core.CustomEvent;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class cc extends bg {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f349 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f351 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f352 = 29;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f354 = true;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f356 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f353 = {'J', 'r', 139, 134, 145, 150, '^', 129, 144, 'f', 'i', 130, 143, 'b', 149, 'q', '_', 't', 127, 's', 148, 141, 'o', 142, 146, 147, 'j', 140, 151, '~', '`', 138, 128, 'p', 133, 'e', 137, 131, 132, 'm', 'l', 'd', 'a', 'v', 'n', 'c'};

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char f348 = (char) 11262;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char f350 = (char) 13939;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char f347 = (char) 41215;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f355 = (char) 1009;

    public class a extends WebViewApp implements hg<WebViewApp> {

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        private static int f365 = 1;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static char f366 = 16526;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int f367 = 0;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static char f368 = 43528;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static char f369 = 6;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static char[] f370 = {'W', 'e', 'b', 'V', 'i', 'w', 'A', 'p', '.', 's', 't', 'F', 'a', 'l', 'u', 'r', 'M', 'g', 'C', 'o', 'd', 'I', 'n', 'z', 'v', 'k', 'h', 'c', 'm', 'E', 'S', 'X', 'Y', 'Z', '[', '\\'};

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static char f371 = 58902;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static char f372 = 5570;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private WebViewApp f374;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private ch f375;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final /* synthetic */ Object m415() {
            int i = f367 + 39;
            f365 = i % 128;
            int i2 = i % 2;
            WebViewApp webViewAppM412 = m412();
            int i3 = f367 + 17;
            f365 = i3 % 128;
            if (i3 % 2 != 0) {
                return webViewAppM412;
            }
            throw null;
        }

        public a(WebViewApp webViewApp, ch chVar) {
            this.f374 = webViewApp;
            this.f375 = chVar;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private WebViewApp m412() {
            int i = f367 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
            f365 = i % 128;
            if ((i % 2 == 0 ? 'F' : '%') != 'F') {
                return this.f374;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m413(String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (m.ﾒ) {
                char[] cArr2 = new char[cArr.length];
                m.ﾇ = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i2 = m.ﾇ;
                    if (i2 < cArr.length) {
                        cArr3[0] = cArr[i2];
                        cArr3[1] = cArr[i2 + 1];
                        int i3 = 58224;
                        for (int i4 = 0; i4 < 16; i4++) {
                            char c = cArr3[1];
                            char c2 = cArr3[0];
                            char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f368)) ^ ((c2 >>> 5) + f366)));
                            cArr3[1] = c3;
                            cArr3[0] = (char) (c2 - (((c3 >>> 5) + f371) ^ ((c3 + i3) ^ ((c3 << 4) + f372))));
                            i3 -= 40503;
                        }
                        int i5 = m.ﾇ;
                        cArr2[i5] = cArr3[0];
                        cArr2[i5 + 1] = cArr3[1];
                        m.ﾇ = i5 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i);
                    }
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m414(byte b, String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (i.ﻏ) {
                char[] cArr2 = f370;
                char c = f369;
                char[] cArr3 = new char[i];
                if (i % 2 != 0) {
                    i--;
                    cArr3[i] = (char) (cArr[i] - b);
                }
                if (i > 1) {
                    i.ﾒ = 0;
                    while (true) {
                        int i2 = i.ﾒ;
                        if (i2 >= i) {
                            break;
                        }
                        i.ﾇ = cArr[i2];
                        i.ﻛ = cArr[i.ﾒ + 1];
                        if (i.ﾇ == i.ﻛ) {
                            cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                            cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                        } else {
                            i.ｋ = i.ﾇ / c;
                            i.ﱟ = i.ﾇ % c;
                            i.ﻐ = i.ﻛ / c;
                            i.ﮐ = i.ﻛ % c;
                            if (i.ﱟ == i.ﮐ) {
                                i.ｋ = ((i.ｋ + c) - 1) % c;
                                i.ﻐ = ((i.ﻐ + c) - 1) % c;
                                int i3 = (i.ｋ * c) + i.ﱟ;
                                int i4 = (i.ﻐ * c) + i.ﮐ;
                                int i5 = i.ﾒ;
                                cArr3[i5] = cArr2[i3];
                                cArr3[i5 + 1] = cArr2[i4];
                            } else if (i.ｋ == i.ﻐ) {
                                i.ﱟ = ((i.ﱟ + c) - 1) % c;
                                i.ﮐ = ((i.ﮐ + c) - 1) % c;
                                int i6 = (i.ｋ * c) + i.ﱟ;
                                int i7 = (i.ﻐ * c) + i.ﮐ;
                                int i8 = i.ﾒ;
                                cArr3[i8] = cArr2[i6];
                                cArr3[i8 + 1] = cArr2[i7];
                            } else {
                                int i9 = (i.ｋ * c) + i.ﮐ;
                                int i10 = (i.ﻐ * c) + i.ﱟ;
                                int i11 = i.ﾒ;
                                cArr3[i11] = cArr2[i9];
                                cArr3[i11 + 1] = cArr2[i10];
                            }
                        }
                        i.ﾒ += 2;
                    }
                }
                str2 = new String(cArr3);
            }
            return str2;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x006d */
        public void addCallback(NativeCallback nativeCallback) {
            int i = f367 + 21;
            f365 = i % 128;
            if (!(i % 2 != 0)) {
                cc ccVar = cc.this;
                ch chVar = this.f375;
                String strIntern = m414((byte) (22 << View.MeasureSpec.makeMeasureSpec(0, 0)), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bßß\u0006\u000eÓÓ\u0018\u0012ÛÛ\u0000\u000e\u001c\u001a", ((byte) KeyEvent.getModifierMetaStateMask()) * 113).intern();
                Object[] objArr = new Object[0];
                objArr[0] = nativeCallback;
                ccVar.ﻛ(this, chVar, strIntern, objArr);
                if ((this.f374 != null ? '=' : (char) 25) == '=') {
                    this.f374.addCallback(nativeCallback);
                }
            } else {
                cc.this.ﻛ(this, this.f375, m414((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + R$styleable.AppCompatTheme_textColorSearchUrl), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bßß\u0006\u000eÓÓ\u0018\u0012ÛÛ\u0000\u000e\u001c\u001a", ((byte) KeyEvent.getModifierMetaStateMask()) + 23).intern(), new Object[]{nativeCallback});
                if (this.f374 != null) {
                    this.f374.addCallback(nativeCallback);
                }
            }
            int i2 = f367 + 59;
            f365 = i2 % 128;
            if (i2 % 2 != 0) {
            } else {
                throw null;
            }
        }

        public NativeCallback getCallback(String str) {
            int i = f367 + 25;
            f365 = i % 128;
            if ((i % 2 == 0 ? (char) 2 : ':') != 2) {
                cc.this.ﻛ(this, this.f375, m413("者뭇Ꮦ援햋緣䬬쐤ﭶ\uf891艐蚋絉盆鈒퇑ꐇ⠢\ueb4c⪕㓀늏", 22 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), new Object[]{str});
                if ((this.f374 != null ? '5' : '`') != '5') {
                    return null;
                }
            } else {
                cc ccVar = cc.this;
                ch chVar = this.f375;
                String strIntern = m413("者뭇Ꮦ援햋緣䬬쐤ﭶ\uf891艐蚋絉盆鈒퇑ꐇ⠢\ueb4c⪕㓀늏", R$styleable.AppCompatTheme_windowActionBar / (TypedValue.complexToFloat(0) > 1.0f ? 1 : (TypedValue.complexToFloat(0) == 1.0f ? 0 : -1))).intern();
                Object[] objArr = new Object[1];
                objArr[1] = str;
                ccVar.ﻛ(this, chVar, strIntern, objArr);
                if (this.f374 == null) {
                    return null;
                }
            }
            int i2 = f367 + 93;
            f365 = i2 % 128;
            int i3 = i2 % 2;
            NativeCallback callback = this.f374.getCallback(str);
            int i4 = f365 + 51;
            f367 = i4 % 128;
            if ((i4 % 2 != 0 ? '<' : '(') == '(') {
                return callback;
            }
            int i5 = 18 / 0;
            return callback;
        }

        public Configuration getConfiguration() {
            cc.this.ﻛ(this, this.f375, m413("者뭇Ꮦ援햋緣䬬쐤ﭶ\uf891艐蚋絉盆\ue894렶櫤\u0992枖뙹㡢李挫ᕕꧪ圪꿌럥", Color.rgb(0, 0, 0) + 16777243).intern(), new Object[0]);
            WebViewApp webViewApp = this.f374;
            if ((webViewApp != null ? (char) 3 : '@') != '@') {
                int i = f367 + 27;
                f365 = i % 128;
                int i2 = i % 2;
                return webViewApp.getConfiguration();
            }
            int i3 = f367 + 69;
            f365 = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }

        public ErrorState getErrorStateFromWebAppCode() {
            int i = f367 + 51;
            f365 = i % 128;
            int i2 = i % 2;
            cc.this.ﻛ(this, this.f375, m414((byte) (22 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b\u0085\u0085\u000b\u000e\u0004\u0007\u001b\u0011\r\u0015\f!\u0006\u0010\u0007\u0004\t\u0011\u0016\u0019\u0001\u0002\u0000\b\u0085\u0085\u0013\u0014\u0013\u0002", 38 - KeyEvent.getDeadChar(0, 0)).intern(), new Object[0]);
            WebViewApp webViewApp = this.f374;
            if ((webViewApp != null ? 'I' : 'S') != 'I') {
                int i3 = f367 + 67;
                f365 = i3 % 128;
                if (!(i3 % 2 == 0)) {
                    return null;
                }
                throw null;
            }
            int i4 = f367 + 17;
            f365 = i4 % 128;
            if (i4 % 2 != 0) {
                return webViewApp.getErrorStateFromWebAppCode();
            }
            webViewApp.getErrorStateFromWebAppCode();
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        
            if ((r6.f374 == null) != true) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
        
            if (r6.f374 != null) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
        
            r0 = com.ironsource.adqualitysdk.sdk.i.cc.a.f367 + 39;
            com.ironsource.adqualitysdk.sdk.i.cc.a.f365 = r0 % 128;
            r0 = r0 % 2;
            r0 = r6.f374.getWebAppFailureCode();
            r1 = com.ironsource.adqualitysdk.sdk.i.cc.a.f365 + 91;
            com.ironsource.adqualitysdk.sdk.i.cc.a.f367 = r1 % 128;
            r1 = r1 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0070, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
        
            return 0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int getWebAppFailureCode() {
            /*
                r6 = this;
                int r0 = com.ironsource.adqualitysdk.sdk.i.cc.a.f367
                int r0 = r0 + 15
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.cc.a.f365 = r1
                int r0 = r0 % 2
                r1 = 1
                r2 = 0
                if (r0 != 0) goto L10
                r0 = r1
                goto L11
            L10:
                r0 = r2
            L11:
                java.lang.String r3 = "者뭇Ꮦ援햋緣䬬쐤ﭶ\uf891艐蚋絉盆者뭇䌤\ue822ﭶ\uf891衍鋣裊鞹㡢李贘ȫ\uf7d6\uf4d0\uea28捔"
                if (r0 == r1) goto L38
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r4 = r6.f375
                int r5 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                int r5 = r5 >> 16
                int r5 = 31 - r5
                java.lang.String r3 = m413(r3, r5)
                java.lang.String r3 = r3.intern()
                java.lang.Object[] r5 = new java.lang.Object[r2]
                r0.ﻛ(r6, r4, r3, r5)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f374
                if (r0 == 0) goto L34
                r0 = r2
                goto L35
            L34:
                r0 = r1
            L35:
                if (r0 == r1) goto L71
                goto L56
            L38:
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r1 = r6.f375
                r4 = 41
                int r5 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                int r5 = r5 >> 10
                int r4 = r4 / r5
                java.lang.String r3 = m413(r3, r4)
                java.lang.String r3 = r3.intern()
                java.lang.Object[] r4 = new java.lang.Object[r2]
                r0.ﻛ(r6, r1, r3, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f374
                if (r0 == 0) goto L71
            L56:
                int r0 = com.ironsource.adqualitysdk.sdk.i.cc.a.f367
                int r0 = r0 + 39
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.cc.a.f365 = r1
                int r0 = r0 % 2
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f374
                int r0 = r0.getWebAppFailureCode()
                int r1 = com.ironsource.adqualitysdk.sdk.i.cc.a.f365
                int r1 = r1 + 91
                int r2 = r1 % 128
                com.ironsource.adqualitysdk.sdk.i.cc.a.f367 = r2
                int r1 = r1 % 2
                return r0
            L71:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.a.getWebAppFailureCode():int");
        }

        public String getWebAppFailureMessage() {
            int i = f367 + 71;
            f365 = i % 128;
            if (i % 2 == 0) {
                cc.this.ﻛ(this, this.f375, m413("者뭇Ꮦ援햋緣䬬쐤ﭶ\uf891艐蚋絉盆者뭇䌤\ue822ﭶ\uf891衍鋣裊鞹㡢李펿▋渴\ue99c䧍㣻銥뎼", 19 >> Gravity.getAbsoluteGravity(1, 0)).intern(), new Object[1]);
                if (this.f374 == null) {
                    return null;
                }
            } else {
                cc.this.ﻛ(this, this.f375, m413("者뭇Ꮦ援햋緣䬬쐤ﭶ\uf891艐蚋絉盆者뭇䌤\ue822ﭶ\uf891衍鋣裊鞹㡢李펿▋渴\ue99c䧍㣻銥뎼", Gravity.getAbsoluteGravity(0, 0) + 34).intern(), new Object[0]);
                if (this.f374 == null) {
                    return null;
                }
            }
            int i2 = f367 + 45;
            f365 = i2 % 128;
            if (i2 % 2 != 0) {
                return this.f374.getWebAppFailureMessage();
            }
            int i3 = 21 / 0;
            return this.f374.getWebAppFailureMessage();
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
        
            if ((r7.f374 != null) != true) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0064, code lost:
        
            r0 = com.ironsource.adqualitysdk.sdk.i.cc.a.f367 + 13;
            com.ironsource.adqualitysdk.sdk.i.cc.a.f365 = r0 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x006f, code lost:
        
            if ((r0 % 2) == 0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0071, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0072, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
        
            return r7.f374.getWebView();
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
        
            if (r7.f374 != null) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.unity3d.services.core.webview.WebView getWebView() {
            /*
                r7 = this;
                int r0 = com.ironsource.adqualitysdk.sdk.i.cc.a.f365
                int r0 = r0 + 49
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.cc.a.f367 = r1
                int r0 = r0 % 2
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L10
                r0 = r1
                goto L11
            L10:
                r0 = r2
            L11:
                java.lang.String r3 = "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bàà\u000b\u000e\u0004\u0007\u0001\u0002\u0003\u0004\u0005\u0002ç"
                if (r0 == 0) goto L3c
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r4 = r7.f375
                float r5 = android.media.AudioTrack.getMaxVolume()
                r6 = 1065353216(0x3f800000, float:1.0)
                int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
                int r5 = 105 - r5
                byte r5 = (byte) r5
                int r2 = android.view.KeyEvent.normalizeMetaState(r2)
                int r2 = 96 - r2
                java.lang.String r2 = m414(r5, r3, r2)
                java.lang.String r2 = r2.intern()
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r0.ﻛ(r7, r4, r2, r1)
                com.unity3d.services.core.webview.WebViewApp r0 = r7.f374
                if (r0 == 0) goto L64
                goto L75
            L3c:
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r4 = r7.f375
                float r5 = android.media.AudioTrack.getMaxVolume()
                r6 = 0
                int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
                int r5 = r5 + 111
                byte r5 = (byte) r5
                int r6 = android.view.KeyEvent.normalizeMetaState(r2)
                int r6 = 21 - r6
                java.lang.String r3 = m414(r5, r3, r6)
                java.lang.String r3 = r3.intern()
                java.lang.Object[] r5 = new java.lang.Object[r2]
                r0.ﻛ(r7, r4, r3, r5)
                com.unity3d.services.core.webview.WebViewApp r0 = r7.f374
                if (r0 == 0) goto L62
                r2 = r1
            L62:
                if (r2 == r1) goto L75
            L64:
                int r0 = com.ironsource.adqualitysdk.sdk.i.cc.a.f367
                int r0 = r0 + 13
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.cc.a.f365 = r1
                int r0 = r0 % 2
                r1 = 0
                if (r0 == 0) goto L72
                return r1
            L72:
                throw r1     // Catch: java.lang.Throwable -> L73
            L73:
                r0 = move-exception
                throw r0
            L75:
                com.unity3d.services.core.webview.WebViewApp r0 = r7.f374
                com.unity3d.services.core.webview.WebView r0 = r0.getWebView()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.a.getWebView():com.unity3d.services.core.webview.WebView");
        }

        public boolean invokeCallback(Invocation invocation) {
            cc.this.ﻛ(this, this.f375, m414((byte) (13 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b||\n\u0002\u0012\u001c\u0019\u001f\u0000\u0013\r\u000e\u000e\u0001\u000f\u0018w", ((byte) KeyEvent.getModifierMetaStateMask()) + 26).intern(), new Object[]{invocation});
            WebViewApp webViewApp = this.f374;
            if (webViewApp == null) {
                return false;
            }
            int i = f367 + R$styleable.AppCompatTheme_toolbarStyle;
            f365 = i % 128;
            if (i % 2 == 0) {
                webViewApp.invokeCallback(invocation);
                throw null;
            }
            boolean zInvokeCallback = webViewApp.invokeCallback(invocation);
            int i2 = f365 + 85;
            f367 = i2 % 128;
            int i3 = i2 % 2;
            return zInvokeCallback;
        }

        public boolean invokeMethod(String str, String str2, Method method, Object... objArr) {
            int i = f365 + 57;
            f367 = i % 128;
            int i2 = i % 2;
            cc.this.ﻛ(this, this.f375, m414((byte) (56 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b¨¨\n\u0002\u0012\u001c\u0019\u001f\u0004\r\u0004\u0007\u0019\u0014\u009c", 23 - Color.blue(0)).intern(), new Object[]{str, str2, method, Arrays.asList(objArr)});
            WebViewApp webViewApp = this.f374;
            if ((webViewApp != null ? (char) 1 : (char) 17) != 1) {
                return false;
            }
            int i3 = f367 + R$styleable.AppCompatTheme_switchStyle;
            f365 = i3 % 128;
            int i4 = i3 % 2;
            return webViewApp.invokeMethod(str, str2, method, objArr);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
        
            if ((r6.f374 == null) != false) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
        
            if (r6.f374 != null) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
        
            r0 = r6.f374.isWebAppInitialized();
            r1 = com.ironsource.adqualitysdk.sdk.i.cc.a.f365 + com.leaf.library.R$styleable.AppCompatTheme_textColorSearchUrl;
            com.ironsource.adqualitysdk.sdk.i.cc.a.f367 = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
        
            if ((r1 % 2) == 0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
        
            r1 = '1';
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
        
            r1 = 'N';
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        
            if (r1 != 'N') goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean isWebAppInitialized() {
            /*
                r6 = this;
                int r0 = com.ironsource.adqualitysdk.sdk.i.cc.a.f365
                int r0 = r0 + 77
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.cc.a.f367 = r1
                int r0 = r0 % 2
                r1 = 74
                if (r0 == 0) goto L11
                r0 = 15
                goto L12
            L11:
                r0 = r1
            L12:
                java.lang.String r2 = "者뭇Ꮦ援햋緣䬬쐤ﭶ\uf891\ud97d᱀ꌭ鉌淬顧ꫯ浡⩍촻\ud84dᾘ澝凒㢆ᥠ棙ₓἥ騦"
                r3 = 0
                if (r0 == r1) goto L39
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r1 = r6.f375
                r4 = 24
                int r5 = android.graphics.ImageFormat.getBitsPerPixel(r3)
                int r4 = r4 >>> r5
                java.lang.String r2 = m413(r2, r4)
                java.lang.String r2 = r2.intern()
                java.lang.Object[] r4 = new java.lang.Object[r3]
                r0.ﻛ(r6, r1, r2, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f374
                if (r0 == 0) goto L35
                r0 = r3
                goto L36
            L35:
                r0 = 1
            L36:
                if (r0 == 0) goto L54
                goto L73
            L39:
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r1 = r6.f375
                int r4 = android.graphics.ImageFormat.getBitsPerPixel(r3)
                int r4 = r4 + 31
                java.lang.String r2 = m413(r2, r4)
                java.lang.String r2 = r2.intern()
                java.lang.Object[] r4 = new java.lang.Object[r3]
                r0.ﻛ(r6, r1, r2, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f374
                if (r0 == 0) goto L73
            L54:
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f374
                boolean r0 = r0.isWebAppInitialized()
                int r1 = com.ironsource.adqualitysdk.sdk.i.cc.a.f365
                int r1 = r1 + 111
                int r2 = r1 % 128
                com.ironsource.adqualitysdk.sdk.i.cc.a.f367 = r2
                int r1 = r1 % 2
                r2 = 78
                if (r1 == 0) goto L6b
                r1 = 49
                goto L6c
            L6b:
                r1 = r2
            L6c:
                if (r1 != r2) goto L6f
                return r0
            L6f:
                r0 = 0
                throw r0     // Catch: java.lang.Throwable -> L71
            L71:
                r0 = move-exception
                throw r0
            L73:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.a.isWebAppInitialized():boolean");
        }

        public boolean isWebAppLoaded() {
            int i = f367 + 65;
            f365 = i % 128;
            int i2 = i % 2;
            cc.this.ﻛ(this, this.f375, m413("者뭇Ꮦ援햋緣䬬쐤ﭶ\uf891\ud97d᱀ꌭ鉌淬顧ꫯ浡₤િ䂶频㸂菒曡\uede7", (ViewConfiguration.getLongPressTimeout() >> 16) + 25).intern(), new Object[0]);
            WebViewApp webViewApp = this.f374;
            if (webViewApp == null) {
                int i3 = f365 + 97;
                f367 = i3 % 128;
                if (i3 % 2 == 0) {
                    return false;
                }
                throw null;
            }
            int i4 = f367 + R$styleable.AppCompatTheme_switchStyle;
            f365 = i4 % 128;
            if (i4 % 2 == 0) {
                webViewApp.isWebAppLoaded();
                throw null;
            }
            boolean zIsWebAppLoaded = webViewApp.isWebAppLoaded();
            int i5 = f367 + 9;
            f365 = i5 % 128;
            if ((i5 % 2 == 0 ? 'I' : (char) 21) != 'I') {
                return zIsWebAppLoaded;
            }
            int i6 = 3 / 0;
            return zIsWebAppLoaded;
        }

        public void removeCallback(NativeCallback nativeCallback) {
            int i = f367 + R$styleable.AppCompatTheme_textAppearanceListItem;
            f365 = i % 128;
            int i2 = i % 2;
            cc.this.ﻛ(this, this.f375, m414((byte) (125 - TextUtils.indexOf("", "")), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bíí\t\u000e\u0004\u0019\u0012\u0019\u0000\u0013\r\u000e\u000e\u0001\u000f\u0018è", 25 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), new Object[]{nativeCallback});
            WebViewApp webViewApp = this.f374;
            if (!(webViewApp != null)) {
                return;
            }
            webViewApp.removeCallback(nativeCallback);
            int i3 = f367 + R$styleable.AppCompatTheme_toolbarStyle;
            f365 = i3 % 128;
            int i4 = i3 % 2;
        }

        public void resetWebViewAppInitialization() {
            int i = f365 + 61;
            f367 = i % 128;
            int i2 = i % 2;
            cc.this.ﻛ(this, this.f375, m414((byte) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 92), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bËË\t\u000e\u0003\u0007\u0004\u0007\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bËË\u0016\u0017\n\u0010\u0000\u0010\u0010\u0001\u0012\u0011\u0010\n\u0014\u0017", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 40).intern(), new Object[0]);
            WebViewApp webViewApp = this.f374;
            if ((webViewApp != null ? '*' : (char) 31) != 31) {
                webViewApp.resetWebViewAppInitialization();
                int i3 = f367 + 53;
                f365 = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        public boolean sendEvent(Enum r8, Enum r9, Object... objArr) {
            int i = f367 + 75;
            f365 = i % 128;
            int i2 = i % 2;
            cc.this.ﻛ(this, this.f375, m413("者뭇Ꮦ援햋緣䬬쐤ﭶ\uf891텈\uf681礃뙰\uf479漨쏎扸ﶳ럥", 20 - Drawable.resolveOpacity(0, 0)).intern(), new Object[]{r8, r9, Arrays.asList(objArr)});
            WebViewApp webViewApp = this.f374;
            if ((webViewApp != null ? 'D' : (char) 29) != 'D') {
                return false;
            }
            boolean zSendEvent = webViewApp.sendEvent(r8, r9, objArr);
            int i3 = f367 + 7;
            f365 = i3 % 128;
            int i4 = i3 % 2;
            return zSendEvent;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x005c */
        public void setConfiguration(Configuration configuration) {
            int i = f365 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
            f367 = i % 128;
            if (i % 2 != 0) {
                cc ccVar = cc.this;
                ch chVar = this.f375;
                String strIntern = m413("者뭇Ꮦ援햋緣䬬쐤ﭶ\uf891텈\uf681絉盆\ue894렶櫤\u0992枖뙹㡢李挫ᕕꧪ圪꿌럥", R$styleable.AppCompatTheme_viewInflaterClass << (ViewConfiguration.getJumpTapTimeout() << 6)).intern();
                Object[] objArr = new Object[1];
                objArr[1] = configuration;
                ccVar.ﻛ(this, chVar, strIntern, objArr);
                if (!(this.f374 == null)) {
                    this.f374.setConfiguration(configuration);
                }
            } else {
                cc.this.ﻛ(this, this.f375, m413("者뭇Ꮦ援햋緣䬬쐤ﭶ\uf891텈\uf681絉盆\ue894렶櫤\u0992枖뙹㡢李挫ᕕꧪ圪꿌럥", 27 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern(), new Object[]{configuration});
                if ((this.f374 != null ? (char) 16 : (char) 17) == 16) {
                    this.f374.setConfiguration(configuration);
                }
            }
            int i2 = f367 + 71;
            f365 = i2 % 128;
            int i3 = i2 % 2;
        }

        public void setWebAppFailureCode(int i) {
            int i2 = f365 + 13;
            f367 = i2 % 128;
            int i3 = i2 % 2;
            cc.this.ﻛ(this, this.f375, m414((byte) (17 - (ViewConfiguration.getJumpTapTimeout() >> 16)), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b\u0081\u0081\t\n\u0004\u0007\u0001\u0002\u0000\b\u0081\u0081\u0006\u0011\u0001\u0010\u000f\u0010\u0000\u0013\u0014\u0015v", (Process.myTid() >> 22) + 31).intern(), new Object[]{Integer.valueOf(i)});
            WebViewApp webViewApp = this.f374;
            if ((webViewApp != null ? '^' : 'U') != 'U') {
                int i4 = f367 + 61;
                f365 = i4 % 128;
                int i5 = i4 % 2;
                webViewApp.setWebAppFailureCode(i);
            }
        }

        public void setWebAppFailureMessage(String str) {
            int i = f367 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
            f365 = i % 128;
            int i2 = i % 2;
            cc.this.ﻛ(this, this.f375, m414((byte) (View.combineMeasuredStates(0, 0) + 83), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bÃÃ\t\n\u0004\u0007\u0001\u0002\u0000\bÃÃ\u0006\u0011\u0001\u0010\u000f\u0010\u0004\r\u0003\u0007\u0006\u000f\r\u0005", Process.getGidForName("") + 35).intern(), new Object[]{str});
            WebViewApp webViewApp = this.f374;
            if (!(webViewApp == null)) {
                webViewApp.setWebAppFailureMessage(str);
            }
            int i3 = f367 + 51;
            f365 = i3 % 128;
            int i4 = i3 % 2;
        }

        public void setWebAppInitialized(boolean z) {
            int i = f365 + 55;
            f367 = i % 128;
            int i2 = i % 2;
            cc.this.ﻛ(this, this.f375, m414((byte) (TextUtils.getOffsetBefore("", 0) + 22), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b\u0086\u0086\t\n\u0004\u0007\u0001\u0002\u0000\b\u0086\u0086\u0016\u0017\n\u0010\u0000\u0010\u0010\u0001\u0013\u0005z", 30 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern(), new Object[]{Boolean.valueOf(z)});
            WebViewApp webViewApp = this.f374;
            if (webViewApp == null) {
                return;
            }
            webViewApp.setWebAppInitialized(z);
            int i3 = f367 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
            f365 = i3 % 128;
            int i4 = i3 % 2;
        }

        public void setWebAppLoaded(boolean z) {
            int i = f367 + 43;
            f365 = i % 128;
            int i2 = i % 2;
            cc.this.ﻛ(this, this.f375, m413("者뭇Ꮦ援햋緣䬬쐤ﭶ\uf891텈\uf681絉盆者뭇䌤\ue822ﭶ\uf891䥙\uf4e2覆⇎ἥ騦", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 25).intern(), new Object[]{Boolean.valueOf(z)});
            WebViewApp webViewApp = this.f374;
            if ((webViewApp != null ? '_' : 'Z') != 'Z') {
                webViewApp.setWebAppLoaded(z);
            }
            int i3 = f367 + 23;
            f365 = i3 % 128;
            if ((i3 % 2 == 0 ? 'L' : '0') != 'L') {
            } else {
                throw null;
            }
        }

        public void setWebView(WebView webView) {
            int i = f367 + 63;
            f365 = i % 128;
            int i2 = i % 2;
            cc.this.ﻛ(this, this.f375, m414((byte) (View.getDefaultSize(0, 0) + 27), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b\u008b\u008b\t\n\u0004\u0007\u0001\u0002\u0003\u0004\u0005\u0002\u0092", 21 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), new Object[]{webView});
            WebViewApp webViewApp = this.f374;
            if (!(webViewApp == null)) {
                int i3 = f365 + 83;
                f367 = i3 % 128;
                boolean z = i3 % 2 != 0;
                webViewApp.setWebView(webView);
                if (z) {
                    throw null;
                }
            }
            int i4 = f367 + 45;
            f365 = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static class e extends bg {

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f376 = 0;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static int f377 = 1;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static int f378 = 1031895675;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static byte[] f379 = {5, 11, -13, 13, -11, 17, 34, -51, 11, -5, 25, -15, 35, 5, 11, -13, 13, -11, 17, 34, -51, 11, -5, 25, -15, 35, 19, -70, 11, -5, -7, 17, 3, 51, -69, 15, 3, 51, -69, 14, 2, -6, -13, 4, 13, -14, 69, -54, 49, -70, 5, 11, -5, -7, 71, -63, -2, 12, 18, -4, 19, -28, 13, -9, 0, 13, 31, 18, -4, 19, -28, 13, -9, 0, 13, 31, 20, -69, 1, 13, -9, 0, 13, -1, 52, -69, 14, 2, -6, -13, 4, 13, -14, 69, -54, 49, -70, 5, 11, -5, -7, 71, -63, -2, 12, 0, 0, 0, 0, 0};

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f380 = 122;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f381 = -2092926391;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static short[] f382;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final Class m418(String str) {
            int i = f376 + R$styleable.AppCompatTheme_textAppearanceListItem;
            f377 = i % 128;
            byte b = 0;
            if (i % 2 == 0) {
                str.hashCode();
                try {
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            switch (str.hashCode()) {
                case 252148886:
                    if (!(!str.equals(m416((byte) (ViewConfiguration.getScrollBarFadeDuration() >> 16), (short) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + (-1)), TextUtils.indexOf("", "", 0, 0) + (-108), (-1031895674) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 2092926456 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern()))) {
                        int i2 = f376 + 23;
                        f377 = i2 % 128;
                        int i3 = i2 % 2;
                    } else {
                        b = -1;
                    }
                    break;
                case 961844241:
                    b = !str.equals(m416((byte) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), (short) (ViewConfiguration.getLongPressTimeout() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 112, View.resolveSizeAndState(0, 0, 0) - 1031895617, 2092926458 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern()) ? (byte) -1 : (byte) 2;
                    break;
                case 1067215379:
                    if (!str.equals(m416((byte) ((-1) - TextUtils.lastIndexOf("", '0')), (short) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), (-83) - TextUtils.indexOf("", "", 0, 0), (-1031895609) - TextUtils.indexOf((CharSequence) "", '0'), 2092926490 - ExpandableListView.getPackedPositionGroup(0L)).intern())) {
                        b = -1;
                    } else {
                        int i4 = f376 + 27;
                        f377 = i4 % 128;
                        b = i4 % 2 != 0 ? (byte) 3 : (byte) 5;
                    }
                    break;
                case 1531208100:
                    if ((str.equals(m416((byte) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), (short) (Process.myPid() >> 22), (-76) - TextUtils.getOffsetAfter("", 0), (-1031895662) - View.MeasureSpec.getMode(0), 2092926490 - (KeyEvent.getMaxKeyCode() >> 16)).intern()) ? 'X' : (char) 4) == 4) {
                        b = -1;
                    } else {
                        int i5 = f376 + R$styleable.AppCompatTheme_windowMinWidthMinor;
                        f377 = i5 % 128;
                        int i6 = i5 % 2;
                        b = 1;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0 || b == 1) {
                return AdUnitActivity.class;
            }
            if (b == 2 || b == 3) {
                return BannerView.class;
            }
            return null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final Map<String, bg.b> m417() {
            HashMap map = new HashMap();
            int i = f376 + 33;
            f377 = i % 128;
            if (i % 2 != 0) {
                return map;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final String m419() {
            String version;
            int i = f376 + 79;
            f377 = i % 128;
            if ((i % 2 == 0 ? '?' : 'R') != 'R') {
                version = UnityAds.getVersion();
                int i2 = 91 / 0;
                if ((version != null ? '\f' : (char) 14) != '\f') {
                    return null;
                }
            } else {
                version = UnityAds.getVersion();
                if (!(version != null)) {
                    return null;
                }
            }
            int i3 = f377 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
            f376 = i3 % 128;
            int i4 = i3 % 2;
            String str = version.split(m416((byte) Color.green(0), (short) (ImageFormat.getBitsPerPixel(0) + 1), (-121) - (ViewConfiguration.getTouchSlop() >> 8), (-1031895674) - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 2092926437 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern())[0];
            int i5 = f376 + 99;
            f377 = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            int i6 = 73 / 0;
            return str;
        }

        public e(String str) {
            super(str);
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m416(byte b, short s, int i, int i2, int i3) {
            String string;
            synchronized (k.ﮐ) {
                StringBuilder sb = new StringBuilder();
                int i4 = f380;
                int i5 = i + i4;
                boolean z = i5 == -1;
                if (z) {
                    byte[] bArr = f379;
                    if (bArr != null) {
                        i5 = (byte) (bArr[f378 + i2] + i4);
                    } else {
                        i5 = (short) (f382[f378 + i2] + i4);
                    }
                }
                if (i5 > 0) {
                    k.ｋ = ((i2 + i5) - 2) + f378 + (z ? 1 : 0);
                    k.ﻐ = b;
                    char c = (char) (i3 + f381);
                    k.ﾇ = c;
                    sb.append(c);
                    k.ﻛ = k.ﾇ;
                    k.ﾒ = 1;
                    while (k.ﾒ < i5) {
                        byte[] bArr2 = f379;
                        if (bArr2 != null) {
                            int i6 = k.ｋ;
                            k.ｋ = i6 - 1;
                            k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                        } else {
                            short[] sArr = f382;
                            int i7 = k.ｋ;
                            k.ｋ = i7 - 1;
                            k.ﾇ = (char) (k.ﻛ + (((short) (sArr[i7] + s)) ^ k.ﻐ));
                        }
                        sb.append(k.ﾇ);
                        k.ﻛ = k.ﾇ;
                        k.ﾒ++;
                    }
                }
                string = sb.toString();
            }
            return string;
        }
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static Object m378() {
        int i = f351 + 11;
        f349 = i % 128;
        int i2 = i % 2;
        WebViewApp currentApp = WebViewApp.getCurrentApp();
        int i3 = f351 + 29;
        f349 = i3 % 128;
        int i4 = i3 % 2;
        return currentApp;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ void m381(IUnityAdsListener iUnityAdsListener) {
        int i = f351 + 77;
        f349 = i % 128;
        char c = i % 2 == 0 ? 'F' : (char) 15;
        m379(iUnityAdsListener);
        if (c != 15) {
            throw null;
        }
        int i2 = f349 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f351 = i2 % 128;
        if (i2 % 2 == 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m384(IUnityAdsListener iUnityAdsListener) {
        int i = f349 + 25;
        f351 = i % 128;
        int i2 = i % 2;
        m393(iUnityAdsListener);
        int i3 = f349 + 33;
        f351 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return;
        }
        int i4 = 41 / 0;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m386(IUnityAdsListener iUnityAdsListener) {
        int i = f351 + 69;
        f349 = i % 128;
        char c = i % 2 == 0 ? 'Q' : 'Z';
        m391(iUnityAdsListener);
        if (c == 'Z') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ BannerView.IListener m388(BannerView bannerView) {
        int i = f349 + 23;
        f351 = i % 128;
        if (!(i % 2 == 0)) {
            m380(bannerView);
            throw null;
        }
        BannerView.IListener iListenerM380 = m380(bannerView);
        int i2 = f351 + 15;
        f349 = i2 % 128;
        if ((i2 % 2 == 0 ? '8' : '\n') == '\n') {
            return iListenerM380;
        }
        int i3 = 53 / 0;
        return iListenerM380;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ String m392(BannerView bannerView) {
        int i = f351 + 23;
        f349 = i % 128;
        int i2 = i % 2;
        String strM382 = m382(bannerView);
        int i3 = f351 + 63;
        f349 = i3 % 128;
        int i4 = i3 % 2;
        return strM382;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static Object m374() {
        int i = f351 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f349 = i % 128;
        if ((i % 2 == 0 ? '\b' : ')') != ')') {
            UnityAds.getListener();
            throw null;
        }
        IUnityAdsListener listener = UnityAds.getListener();
        int i2 = f349 + 97;
        f351 = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 14 : (char) 5) != 14) {
            return listener;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static /* synthetic */ Object m375() {
        Object objM374;
        int i = f351 + 61;
        f349 = i % 128;
        if ((i % 2 == 0 ? '\n' : 'R') != '\n') {
            objM374 = m374();
        } else {
            objM374 = m374();
            int i2 = 54 / 0;
        }
        int i3 = f351 + 33;
        f349 = i3 % 128;
        int i4 = i3 % 2;
        return objM374;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static String m376() {
        int i = f349 + 79;
        f351 = i % 128;
        if (!(i % 2 != 0)) {
            return ClientProperties.getGameId();
        }
        ClientProperties.getGameId();
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static Enum m377(String str) {
        byte b = -1;
        int iHashCode = str.hashCode();
        if (iHashCode == 183181625) {
            if ((str.equals(m383(null, null, 128 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), "\u008e\u0090\u008e\u008b¨\u009b©\u009f").intern()) ? 'V' : '\"') == 'V') {
                int i = f351 + 39;
                f349 = i % 128;
                int i2 = i % 2;
                b = 0;
            }
        } else if (iHashCode == 2066319421 && str.equals(m383(null, null, 127 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), "«\u008e\u008b\u008a\u0087®").intern())) {
            int i3 = f349 + 65;
            f351 = i3 % 128;
            int i4 = i3 % 2;
            b = 1;
        }
        if (b == 0) {
            return WebRequestEvent.COMPLETE;
        }
        if (b != 1) {
            return null;
        }
        return WebRequestEvent.FAILED;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static void m379(IUnityAdsListener iUnityAdsListener) {
        int i = f349 + 81;
        f351 = i % 128;
        boolean z = i % 2 == 0;
        UnityAds.removeListener(iUnityAdsListener);
        if (!z) {
            int i2 = 70 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m391(IUnityAdsListener iUnityAdsListener) {
        int i = f349 + 29;
        f351 = i % 128;
        boolean z = i % 2 != 0;
        UnityAds.setListener(iUnityAdsListener);
        if (z) {
            throw null;
        }
        int i2 = f349 + 17;
        f351 = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 6 : (char) 3) == 3) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ void m394(BannerView bannerView, BannerView.IListener iListener) {
        int i = f351 + 63;
        f349 = i % 128;
        int i2 = i % 2;
        m387(bannerView, iListener);
        int i3 = f351 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f349 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 19 : (char) 6) != 19) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final Object m395(Object obj, ch chVar) {
        a aVar = new a((WebViewApp) obj, chVar);
        int i = f349 + 47;
        f351 = i % 128;
        int i2 = i % 2;
        return aVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m396() {
        HashMap map = new HashMap();
        map.put(m383(null, null, (ViewConfiguration.getJumpTapTimeout() >> 16) + 127, "\u0096\u0096\u0087\u0095\u008c\u0084\u0094\u0093\u008c\u0092\u0085\u0083\u008c\u008d\u008d\u0099\u009f\u0085\u008c§").intern(), new bg.b(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cc.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m406(List<Object> list, ch chVar) {
                return cc.m378();
            }
        });
        map.put(m383(null, null, TextUtils.indexOf("", "") + 127, "\u0096\u0096\u0087\u0095\u008c\u0084\u0094\u0093\u008c\u0092\u0091\u0090\u008c\u0085\u009e\u008c\u008d¡").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.7
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m409(List<Object> list, ch chVar) {
                return cc.this.m395(list.get(0), chVar);
            }
        });
        map.put(m390("昧ۻׅพⵖ˃箱毁隫뭏⨩治\ud8e3讒各젔Ϫ恎ᆄ㸷", KeyEvent.keyCodeFromString("") + 20).intern(), new bg.b(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cc.9
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m411(List<Object> list, ch chVar) {
                cc.m385(list.get(0));
                return null;
            }
        });
        map.put(m383(null, null, (ViewConfiguration.getTouchSlop() >> 8) + 127, "\u0088\u008a\u008c \u009eª\u0085\u008c§").intern(), new bg.b(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cc.10
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m400(List<Object> list, ch chVar) {
                return cc.m376();
            }
        });
        map.put(m390("䲽៥濪\uf508앇\ude3c⯓澹쉉⨒\ueb3c\ue2f0뿗\uf2a5⺟\ued75錒⫏럗\uda36", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.8
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m410(List<Object> list, ch chVar) {
                return cc.m375();
            }
        });
        map.put(m383(null, null, TextUtils.getTrimmedLength("") + 127, "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0085\u008c\u0089").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.6
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m408(List<Object> list, ch chVar) {
                cc.m386((IUnityAdsListener) list.get(0));
                return null;
            }
        });
        map.put(m383(null, null, TextUtils.getOffsetAfter("", 0) + 127, "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0088\u0088\u009e").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.11
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m401(List<Object> list, ch chVar) {
                cc.m384((IUnityAdsListener) list.get(0));
                return null;
            }
        });
        map.put(m383(null, null, TextUtils.lastIndexOf("", '0', 0) + 128, "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u008c\u009a\u009c \u008c\u008d").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.15
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m403(List<Object> list, ch chVar) {
                cc.m381((IUnityAdsListener) list.get(0));
                return null;
            }
        });
        map.put(m390("䲽៥\uef6f؋鍟ﴫ慗⠧行\uf512竘Ỏ鱳햩ׅพ暳ᨶ㇂嘏㜉⊄풤볬", 23 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), new bg.b(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cc.13
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m402(List<Object> list, ch chVar) {
                return cc.m389((String) list.get(0));
            }
        });
        map.put(m390("䲽៥\uef6f؋鍟ﴫ⟃灜遶甑㘧욞\uf2d8在⩁왥隫뭏", View.MeasureSpec.makeMeasureSpec(0, 0) + 18).intern(), new bg.b(this) { // from class: com.ironsource.adqualitysdk.sdk.i.cc.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m404(List<Object> list, ch chVar) {
                return cc.m377((String) list.get(0));
            }
        });
        map.put(m383(null, null, View.MeasureSpec.getSize(0) + 127, "\u0088\u008a\u0085\u0083\u008c \u008c¡\u009e¥¨\u0085\u008c§").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m405(List<Object> list, ch chVar) {
                return cc.m392((BannerView) list.get(0));
            }
        });
        map.put(m390("䲽៥\u0bc4몵讳ꠌ錒⫏覡\uf60a뿗\uf2a5⺟\ued75錒⫏럗\uda36", 17 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m407(List<Object> list, ch chVar) {
                return cc.m388((BannerView) list.get(0));
            }
        });
        map.put(m383(null, null, 127 - (Process.myTid() >> 22), "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u008d\u008c\u0083\u0083\u009e\u0091\u0085\u008c\u0089").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m399(List<Object> list, ch chVar) {
                cc.m394((BannerView) list.get(0), (BannerView.IListener) list.get(1));
                return null;
            }
        });
        int i = f351 + 55;
        f349 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02e1 */
    /* JADX WARN: Code duplicated, block: B:102:0x02e5 */
    /* JADX WARN: Code duplicated, block: B:104:0x02fc */
    /* JADX WARN: Code duplicated, block: B:105:0x0309 */
    /* JADX WARN: Code duplicated, block: B:107:0x0321 */
    /* JADX WARN: Code duplicated, block: B:108:0x0324 */
    /* JADX WARN: Code duplicated, block: B:111:0x033d */
    /* JADX WARN: Code duplicated, block: B:113:0x0340 */
    /* JADX WARN: Code duplicated, block: B:114:0x0343 */
    /* JADX WARN: Code duplicated, block: B:116:0x035b */
    /* JADX WARN: Code duplicated, block: B:117:0x035e */
    /* JADX WARN: Code duplicated, block: B:120:0x0364 */
    /* JADX WARN: Code duplicated, block: B:121:0x0370 */
    /* JADX WARN: Code duplicated, block: B:123:0x0388 */
    /* JADX WARN: Code duplicated, block: B:124:0x038b */
    /* JADX WARN: Code duplicated, block: B:126:0x03a1 */
    /* JADX WARN: Code duplicated, block: B:127:0x03a4 */
    /* JADX WARN: Code duplicated, block: B:129:0x03ba */
    /* JADX WARN: Code duplicated, block: B:132:0x03bf */
    /* JADX WARN: Code duplicated, block: B:133:0x03c3 */
    /* JADX WARN: Code duplicated, block: B:135:0x03d9 */
    /* JADX WARN: Code duplicated, block: B:136:0x03dd */
    /* JADX WARN: Code duplicated, block: B:138:0x03f4 */
    /* JADX WARN: Code duplicated, block: B:139:0x03f7 */
    /* JADX WARN: Code duplicated, block: B:141:0x040d */
    /* JADX WARN: Code duplicated, block: B:144:0x041b */
    /* JADX WARN: Code duplicated, block: B:145:0x041e */
    /* JADX WARN: Code duplicated, block: B:147:0x0436 */
    /* JADX WARN: Code duplicated, block: B:148:0x0439 */
    /* JADX WARN: Code duplicated, block: B:14:0x0041 */
    /* JADX WARN: Code duplicated, block: B:152:0x0441 */
    /* JADX WARN: Code duplicated, block: B:153:0x0443 */
    /* JADX WARN: Code duplicated, block: B:155:0x0459 */
    /* JADX WARN: Code duplicated, block: B:16:0x0058 */
    /* JADX WARN: Code duplicated, block: B:17:0x005c */
    /* JADX WARN: Code duplicated, block: B:19:0x0072 */
    /* JADX WARN: Code duplicated, block: B:224:? */
    /* JADX WARN: Code duplicated, block: B:225:? */
    /* JADX WARN: Code duplicated, block: B:226:? */
    /* JADX WARN: Code duplicated, block: B:227:? */
    /* JADX WARN: Code duplicated, block: B:228:? */
    /* JADX WARN: Code duplicated, block: B:229:? */
    /* JADX WARN: Code duplicated, block: B:22:0x007f */
    /* JADX WARN: Code duplicated, block: B:230:? */
    /* JADX WARN: Code duplicated, block: B:231:? */
    /* JADX WARN: Code duplicated, block: B:232:? */
    /* JADX WARN: Code duplicated, block: B:233:? */
    /* JADX WARN: Code duplicated, block: B:234:? */
    /* JADX WARN: Code duplicated, block: B:235:? */
    /* JADX WARN: Code duplicated, block: B:236:? */
    /* JADX WARN: Code duplicated, block: B:237:? */
    /* JADX WARN: Code duplicated, block: B:238:? */
    /* JADX WARN: Code duplicated, block: B:239:? */
    /* JADX WARN: Code duplicated, block: B:23:0x0083 */
    /* JADX WARN: Code duplicated, block: B:240:? */
    /* JADX WARN: Code duplicated, block: B:241:? */
    /* JADX WARN: Code duplicated, block: B:242:? */
    /* JADX WARN: Code duplicated, block: B:243:? */
    /* JADX WARN: Code duplicated, block: B:244:? */
    /* JADX WARN: Code duplicated, block: B:245:? */
    /* JADX WARN: Code duplicated, block: B:246:? */
    /* JADX WARN: Code duplicated, block: B:247:? */
    /* JADX WARN: Code duplicated, block: B:248:? */
    /* JADX WARN: Code duplicated, block: B:249:? */
    /* JADX WARN: Code duplicated, block: B:250:? */
    /* JADX WARN: Code duplicated, block: B:251:? */
    /* JADX WARN: Code duplicated, block: B:252:? */
    /* JADX WARN: Code duplicated, block: B:253:? */
    /* JADX WARN: Code duplicated, block: B:255:? */
    /* JADX WARN: Code duplicated, block: B:256:? */
    /* JADX WARN: Code duplicated, block: B:257:? */
    /* JADX WARN: Code duplicated, block: B:258:? */
    /* JADX WARN: Code duplicated, block: B:25:0x009b */
    /* JADX WARN: Code duplicated, block: B:26:0x009e */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:32:0x00bd */
    /* JADX WARN: Code duplicated, block: B:33:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:35:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:36:0x00da */
    /* JADX WARN: Code duplicated, block: B:38:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:39:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:41:0x010d */
    /* JADX WARN: Code duplicated, block: B:42:0x0119 */
    /* JADX WARN: Code duplicated, block: B:44:0x012f */
    /* JADX WARN: Code duplicated, block: B:46:0x013a */
    /* JADX WARN: Code duplicated, block: B:47:0x013d */
    /* JADX WARN: Code duplicated, block: B:48:0x0140 */
    /* JADX WARN: Code duplicated, block: B:50:0x0158 */
    /* JADX WARN: Code duplicated, block: B:51:0x015c */
    /* JADX WARN: Code duplicated, block: B:53:0x0174 */
    /* JADX WARN: Code duplicated, block: B:54:0x0178 */
    /* JADX WARN: Code duplicated, block: B:56:0x0190 */
    /* JADX WARN: Code duplicated, block: B:57:0x019d */
    /* JADX WARN: Code duplicated, block: B:59:0x01b5 */
    /* JADX WARN: Code duplicated, block: B:60:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:63:0x01be */
    /* JADX WARN: Code duplicated, block: B:64:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:67:0x01d9 */
    /* JADX WARN: Code duplicated, block: B:69:0x01dc */
    /* JADX WARN: Code duplicated, block: B:70:0x01e9 */
    /* JADX WARN: Code duplicated, block: B:72:0x01fe */
    /* JADX WARN: Code duplicated, block: B:73:0x0202 */
    /* JADX WARN: Code duplicated, block: B:75:0x0219 */
    /* JADX WARN: Code duplicated, block: B:76:0x021c */
    /* JADX WARN: Code duplicated, block: B:78:0x0234 */
    /* JADX WARN: Code duplicated, block: B:79:0x0238 */
    /* JADX WARN: Code duplicated, block: B:82:0x0250 */
    /* JADX WARN: Code duplicated, block: B:84:0x0266 */
    /* JADX WARN: Code duplicated, block: B:85:0x026a */
    /* JADX WARN: Code duplicated, block: B:87:0x0280 */
    /* JADX WARN: Code duplicated, block: B:88:0x0283 */
    /* JADX WARN: Code duplicated, block: B:90:0x029b */
    /* JADX WARN: Code duplicated, block: B:91:0x029e */
    /* JADX WARN: Code duplicated, block: B:95:0x02a6 */
    /* JADX WARN: Code duplicated, block: B:96:0x02b2 */
    /* JADX WARN: Code duplicated, block: B:98:0x02c9 */
    /* JADX WARN: Code duplicated, block: B:99:0x02cc */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m397(String str) {
        char c;
        int i;
        char c2;
        char c3;
        char c4;
        int i2;
        char c5;
        int i3;
        int i4 = f349 + 11;
        f351 = i4 % 128;
        byte b = 1;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
            switch (str.hashCode()) {
                case -2043984616:
                    if (str.equals(m383(null, null, View.getDefaultSize(0, 0) + 127, "\u008d\u008c\u0083\u0084\u009e\u0085\u0083\u009c\u009f\u008d\u008c\u0086\u009e¥¨\u0093\u008c\u0092\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        b = 23;
                    }
                    break;
                case -1797664962:
                    if (str.equals(m383(null, null, 128 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), "\u0083\u009c\u0084\u0085\u009e\u009d\u0084\u0085\u008c\u0083\u009c\u009b\u0086\u0085\u0084\u0083\u0082").intern())) {
                        c = '\b';
                    } else {
                        c = '\\';
                    }
                    if (c != '\b') {
                        b = 7;
                    } else {
                        b = -1;
                    }
                    break;
                case -1719935914:
                    if (str.equals(m383(null, null, MotionEvent.axisFromString("") + 128, "\u0088¥©\u0095\u008c\u0084\u0094\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        i = f351 + 45;
                        f349 = i % 128;
                        if (i % 2 == 0) {
                            b = 32;
                        } else {
                            b = 12;
                        }
                    }
                    break;
                case -1673897431:
                    if (str.equals(m390("᪂볰뀶\ud7ad誺喢귝\uf197ﭼ恝肹삅桁\uedc6逤諤", 15 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern())) {
                        b = -1;
                    } else {
                        b = 24;
                    }
                    break;
                case -1673719574:
                    if (str.equals(m383(null, null, TextUtils.indexOf("", "", 0) + 127, "\u009c¦\u0083\u008a\u008d\u009c\u008d\u008d\u008e\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        b = 25;
                    }
                    break;
                case -1627944928:
                    if ((str.equals(m383(null, null, KeyEvent.keyCodeFromString("") + 127, "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u008d\u008c\u0083\u0083\u009e\u0091").intern()) ? (byte) 0 : (byte) 1) != 0) {
                        b = 19;
                    } else {
                        b = -1;
                    }
                    break;
                case -1543737546:
                    if (str.equals(m383(null, null, Color.green(0) + 127, "\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082").intern())) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case -1347165098:
                    if (str.equals(m383(null, null, 127 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "\u0096\u0096\u0087\u0095\u008c\u0084\u0094\u0093\u008c\u0092\u0091\u0090").intern())) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                case -1251710408:
                    if (str.equals(m390("桨✻\ue862䤮\uf564㠆糛髆㌗ڞ̓盲昧ۻ࣐풪㎞\ue695㘧욞몞㢤讳ꠌ錒⫏鷇\ud8fe\ue0daᬘ各젔\ueb71ᣝ᪂볰뀶\ud7ad誺喢慗⠧行\uf512", 44 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                        c2 = 'W';
                    } else {
                        c2 = '-';
                    }
                    if (c2 != '-') {
                        b = -1;
                    } else {
                        int i6 = f349 + 1;
                        f351 = i6 % 128;
                        int i7 = i6 % 2;
                        b = 33;
                    }
                    break;
                case -858834302:
                    if (!(str.equals(m383(null, null, 127 - (KeyEvent.getMaxKeyCode() >> 16), "\u008c\u009d\u0084¢\u008d\u008c\u0083\u0083\u009e\u0091\u0086\u0085\u0084\u0083\u0082").intern()) ? false : true)) {
                        b = -1;
                    } else {
                        b = 15;
                    }
                    break;
                case -800280637:
                    if (str.equals(m383(null, null, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 127, "\u0083\u009c\u0084\u0085\u009e\u008d\u0099§\u0084¦\u0083\u009c\u009f\u008c¥\u0099\u0088\u009c\u009b\u0089\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        b = 20;
                    }
                    break;
                case -618035586:
                    if (str.equals(m390("栗쮬糛髆㙒\ue1da隕\uf563⨩治\ud8e3讒各젔ᐵ䔟", ((byte) KeyEvent.getModifierMetaStateMask()) + 16).intern())) {
                        b = -1;
                    } else {
                        int i8 = f351 + 59;
                        f349 = i8 % 128;
                        int i9 = i8 % 2;
                        b = 10;
                    }
                    break;
                case -598903877:
                    if (str.equals(m390("뙑乘䭏ꐺ쉉⨒\uf407矮鰚欕鱳햩誺喢쉉⨒枭즈⺟\ued75럗\uda36", TextUtils.getTrimmedLength("") + 21).intern())) {
                        b = -1;
                    } else {
                        b = 8;
                    }
                    break;
                case -327500225:
                    if (str.equals(m390("⨩治\ud8e3讒各젔漗☜⩁왥隫뭏镨\ued5f⺟\ued75큊ꏅ꽬갽", 20 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern())) {
                        b = -1;
                    } else {
                        b = 6;
                    }
                    break;
                case -324012869:
                    if (str.equals(m383(null, null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "\u0085\u0089\u008c\u0099\u0098\u008c\u0097\u0093\u008c\u0092").intern())) {
                        c3 = '+';
                    } else {
                        c3 = 31;
                    }
                    if (c3 != '+') {
                        int i10 = f349 + 21;
                        f351 = i10 % 128;
                        int i11 = i10 % 2;
                        b = 11;
                    } else {
                        b = -1;
                    }
                    break;
                case -262912338:
                    if (str.equals(m383(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0), "\u0085\u0083\u008c\u009a\u008e\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        b = 18;
                    }
                    break;
                case -133620343:
                    if (str.equals(m383(null, null, 127 - ExpandableListView.getPackedPositionGroup(0L), "\u0085\u0083\u008c\u009a\u008e \u009c\u0085\u0089\u0099\u009f").intern())) {
                        b = -1;
                    } else {
                        b = 9;
                    }
                    break;
                case -30759555:
                    if (!str.equals(m383(null, null, Color.green(0) + 127, "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082").intern())) {
                        b = -1;
                    }
                    break;
                case 252148886:
                    if (str.equals(m383(null, null, 128 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), "\u0086\u0085\u0084\u009a\u0084\u0085¡\u0087\u0085\u0084\u0083\u0082\u0088\u0087").intern())) {
                        b = -1;
                    } else {
                        b = 12;
                    }
                    break;
                case 626721475:
                    if (str.equals(m390("栗쮬糛髆㙒\ue1da隕\uf563⨩治\ud8e3讒各젔Ϫ恎ᆄ㸷", 18 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern())) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case 692588017:
                    if (str.equals(m390("᪂볰뀶\ud7ad誺喢慗⠧行\uf512镨\ued5f袡ꟽ逤諤", 14 - ExpandableListView.getPackedPositionChild(0L)).intern())) {
                        b = -1;
                    } else {
                        b = 28;
                    }
                    break;
                case 819533772:
                    if (!(str.equals(m383(null, null, 126 - TextUtils.lastIndexOf("", '0', 0), "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u008d\u008c\u0083\u0083\u009e\u0091\u0086\u0085\u0084\u0083\u0082\u008a").intern()) ? false : true)) {
                        b = -1;
                    } else {
                        int i12 = f351 + 85;
                        f349 = i12 % 128;
                        int i13 = i12 % 2;
                        b = 29;
                    }
                    break;
                case 961427118:
                    if (str.equals(m383(null, null, 127 - (Process.myTid() >> 22), "\u008c\u0088\u0084¤\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        c4 = ' ';
                    } else {
                        c4 = 'a';
                    }
                    if (c4 != 'a') {
                        b = -1;
                    } else {
                        b = 17;
                    }
                    break;
                case 961754217:
                    if (str.equals(m383(null, null, (ViewConfiguration.getJumpTapTimeout() >> 16) + 127, "\u0095\u009c£¢\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        int i14 = f351 + 75;
                        f349 = i14 % 128;
                        int i15 = i14 % 2;
                        b = 16;
                    }
                    break;
                case 961844241:
                    if (str.equals(m383(null, null, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 127, "\u0095\u008c\u0084\u0094\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        b = 26;
                    }
                    break;
                case 1067215379:
                    if (str.equals(m390("桨✻\ue862䤮\uf564㠆糛髆㌗ڞ̓盲昧ۻ࣐풪㎞\ue695㘧욞몞㢤讳ꠌ錒⫏鷇\u4f82d\ueeb1讳ꠌ錒⫏䖌뮆各젔ᐵ䔟", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 39).intern())) {
                        b = -1;
                    } else {
                        b = 27;
                    }
                    break;
                case 1246120607:
                    if (str.equals(m383(null, null, 127 - TextUtils.indexOf("", "", 0, 0), "\u0085\u0083\u008c\u009a\u008e\u0085\u0089\u008c\u0099\u0098\u008c\u0097\u0093\u008c\u0092").intern())) {
                        b = -1;
                    } else {
                        i2 = f349 + 89;
                        f351 = i2 % 128;
                        if (i2 % 2 != 0) {
                            b = 5;
                        } else {
                            b = 2;
                        }
                    }
                    break;
                case 1326268204:
                    if (str.equals(m383(null, null, 127 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u008a\u0095\u008c\u0084\u0094\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        int i16 = f351 + 15;
                        f349 = i16 % 128;
                        int i17 = i16 % 2;
                        b = 30;
                    }
                    break;
                case 1374920114:
                    if (str.equals(m383(null, null, 127 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "\u0089\u008d\u008c\u0083\u0083\u009e\u0091\u0086\u0085\u0084\u0083\u0082").intern())) {
                        b = -1;
                    } else {
                        b = 14;
                    }
                    break;
                case 1407526303:
                    if (str.equals(m383(null, null, Process.getGidForName("") + 128, "\u0089\u008c\u0084\u0085\u008d\u008c\u0096\u009c\u008d¨\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        b = 21;
                    }
                    break;
                case 1646468069:
                    if (str.equals(m390("᪂볰뀶\ud7ad誺喢慗⠧行\uf512\uf407矮鰚欕鱳햩誺喢", (-16777198) - Color.rgb(0, 0, 0)).intern())) {
                        b = -1;
                    } else {
                        b = 31;
                    }
                    break;
                case 1658279126:
                    if (str.equals(m383(null, null, 127 - (ViewConfiguration.getScrollDefaultDelay() >> 16), "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u0088\u008c\u0088\u0083\u008c\u0085\u008f\u008e\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082").intern())) {
                        c5 = 'A';
                    } else {
                        c5 = 'T';
                    }
                    if (c5 != 'A') {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    break;
                case 1982491468:
                    if (str.equals(m390("᪂볰뀶\ud7ad誺喢", TextUtils.getOffsetBefore("", 0) + 6).intern())) {
                        b = -1;
                    } else {
                        i3 = f351 + 93;
                        f349 = i3 % 128;
                        if (i3 % 2 == 0) {
                            b = 13;
                        } else {
                            b = 12;
                        }
                    }
                    break;
                case 2068667541:
                    if (str.equals(m390("᪂볰뀶\ud7ad誺喢颂丑\uf174ᨫ彖మ埻\uf7ee", (ViewConfiguration.getJumpTapTimeout() >> 16) + 14).intern())) {
                        b = -1;
                    } else {
                        b = 22;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
        } else {
            switch (str.hashCode()) {
                case -2043984616:
                    if (str.equals(m383(null, null, View.getDefaultSize(0, 0) + 127, "\u008d\u008c\u0083\u0084\u009e\u0085\u0083\u009c\u009f\u008d\u008c\u0086\u009e¥¨\u0093\u008c\u0092\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        b = 23;
                    }
                    break;
                case -1797664962:
                    if (str.equals(m383(null, null, 128 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), "\u0083\u009c\u0084\u0085\u009e\u009d\u0084\u0085\u008c\u0083\u009c\u009b\u0086\u0085\u0084\u0083\u0082").intern())) {
                        c = '\b';
                    } else {
                        c = '\\';
                    }
                    if (c != '\b') {
                        b = 7;
                    } else {
                        b = -1;
                    }
                    break;
                case -1719935914:
                    if (str.equals(m383(null, null, MotionEvent.axisFromString("") + 128, "\u0088¥©\u0095\u008c\u0084\u0094\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        i = f351 + 45;
                        f349 = i % 128;
                        if (i % 2 == 0) {
                            b = 32;
                        } else {
                            b = 12;
                        }
                    }
                    break;
                case -1673897431:
                    if (str.equals(m390("᪂볰뀶\ud7ad誺喢귝\uf197ﭼ恝肹삅桁\uedc6逤諤", 15 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern())) {
                        b = -1;
                    } else {
                        b = 24;
                    }
                    break;
                case -1673719574:
                    if (str.equals(m383(null, null, TextUtils.indexOf("", "", 0) + 127, "\u009c¦\u0083\u008a\u008d\u009c\u008d\u008d\u008e\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        b = 25;
                    }
                    break;
                case -1627944928:
                    if ((str.equals(m383(null, null, KeyEvent.keyCodeFromString("") + 127, "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u008d\u008c\u0083\u0083\u009e\u0091").intern()) ? (byte) 0 : (byte) 1) != 0) {
                        b = 19;
                    } else {
                        b = -1;
                    }
                    break;
                case -1543737546:
                    if (str.equals(m383(null, null, Color.green(0) + 127, "\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082").intern())) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case -1347165098:
                    if (str.equals(m383(null, null, 127 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "\u0096\u0096\u0087\u0095\u008c\u0084\u0094\u0093\u008c\u0092\u0091\u0090").intern())) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                case -1251710408:
                    if (str.equals(m390("桨✻\ue862䤮\uf564㠆糛髆㌗ڞ̓盲昧ۻ࣐풪㎞\ue695㘧욞몞㢤讳ꠌ錒⫏鷇\ud8fe\ue0daᬘ各젔\ueb71ᣝ᪂볰뀶\ud7ad誺喢慗⠧行\uf512", 44 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                        c2 = 'W';
                    } else {
                        c2 = '-';
                    }
                    if (c2 != '-') {
                        b = -1;
                    } else {
                        int i18 = f349 + 1;
                        f351 = i18 % 128;
                        int i19 = i18 % 2;
                        b = 33;
                    }
                    break;
                case -858834302:
                    if (!(str.equals(m383(null, null, 127 - (KeyEvent.getMaxKeyCode() >> 16), "\u008c\u009d\u0084¢\u008d\u008c\u0083\u0083\u009e\u0091\u0086\u0085\u0084\u0083\u0082").intern()) ? false : true)) {
                        b = -1;
                    } else {
                        b = 15;
                    }
                    break;
                case -800280637:
                    if (str.equals(m383(null, null, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 127, "\u0083\u009c\u0084\u0085\u009e\u008d\u0099§\u0084¦\u0083\u009c\u009f\u008c¥\u0099\u0088\u009c\u009b\u0089\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        b = 20;
                    }
                    break;
                case -618035586:
                    if (str.equals(m390("栗쮬糛髆㙒\ue1da隕\uf563⨩治\ud8e3讒各젔ᐵ䔟", ((byte) KeyEvent.getModifierMetaStateMask()) + 16).intern())) {
                        b = -1;
                    } else {
                        int i20 = f351 + 59;
                        f349 = i20 % 128;
                        int i21 = i20 % 2;
                        b = 10;
                    }
                    break;
                case -598903877:
                    if (str.equals(m390("뙑乘䭏ꐺ쉉⨒\uf407矮鰚欕鱳햩誺喢쉉⨒枭즈⺟\ued75럗\uda36", TextUtils.getTrimmedLength("") + 21).intern())) {
                        b = -1;
                    } else {
                        b = 8;
                    }
                    break;
                case -327500225:
                    if (str.equals(m390("⨩治\ud8e3讒各젔漗☜⩁왥隫뭏镨\ued5f⺟\ued75큊ꏅ꽬갽", 20 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern())) {
                        b = -1;
                    } else {
                        b = 6;
                    }
                    break;
                case -324012869:
                    if (str.equals(m383(null, null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "\u0085\u0089\u008c\u0099\u0098\u008c\u0097\u0093\u008c\u0092").intern())) {
                        c3 = '+';
                    } else {
                        c3 = 31;
                    }
                    if (c3 != '+') {
                        int i110 = f349 + 21;
                        f351 = i110 % 128;
                        int i111 = i110 % 2;
                        b = 11;
                    } else {
                        b = -1;
                    }
                    break;
                case -262912338:
                    if (str.equals(m383(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0), "\u0085\u0083\u008c\u009a\u008e\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        b = 18;
                    }
                    break;
                case -133620343:
                    if (str.equals(m383(null, null, 127 - ExpandableListView.getPackedPositionGroup(0L), "\u0085\u0083\u008c\u009a\u008e \u009c\u0085\u0089\u0099\u009f").intern())) {
                        b = -1;
                    } else {
                        b = 9;
                    }
                    break;
                case -30759555:
                    if (!str.equals(m383(null, null, Color.green(0) + 127, "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082").intern())) {
                        b = -1;
                    }
                    break;
                case 252148886:
                    if (str.equals(m383(null, null, 128 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), "\u0086\u0085\u0084\u009a\u0084\u0085¡\u0087\u0085\u0084\u0083\u0082\u0088\u0087").intern())) {
                        b = -1;
                    } else {
                        b = 12;
                    }
                    break;
                case 626721475:
                    if (str.equals(m390("栗쮬糛髆㙒\ue1da隕\uf563⨩治\ud8e3讒各젔Ϫ恎ᆄ㸷", 18 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern())) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case 692588017:
                    if (str.equals(m390("᪂볰뀶\ud7ad誺喢慗⠧行\uf512镨\ued5f袡ꟽ逤諤", 14 - ExpandableListView.getPackedPositionChild(0L)).intern())) {
                        b = -1;
                    } else {
                        b = 28;
                    }
                    break;
                case 819533772:
                    if (!(str.equals(m383(null, null, 126 - TextUtils.lastIndexOf("", '0', 0), "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u008d\u008c\u0083\u0083\u009e\u0091\u0086\u0085\u0084\u0083\u0082\u008a").intern()) ? false : true)) {
                        b = -1;
                    } else {
                        int i112 = f351 + 85;
                        f349 = i112 % 128;
                        int i113 = i112 % 2;
                        b = 29;
                    }
                    break;
                case 961427118:
                    if (str.equals(m383(null, null, 127 - (Process.myTid() >> 22), "\u008c\u0088\u0084¤\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        c4 = ' ';
                    } else {
                        c4 = 'a';
                    }
                    if (c4 != 'a') {
                        b = -1;
                    } else {
                        b = 17;
                    }
                    break;
                case 961754217:
                    if (str.equals(m383(null, null, (ViewConfiguration.getJumpTapTimeout() >> 16) + 127, "\u0095\u009c£¢\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        int i114 = f351 + 75;
                        f349 = i114 % 128;
                        int i115 = i114 % 2;
                        b = 16;
                    }
                    break;
                case 961844241:
                    if (str.equals(m383(null, null, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 127, "\u0095\u008c\u0084\u0094\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        b = 26;
                    }
                    break;
                case 1067215379:
                    if (str.equals(m390("桨✻\ue862䤮\uf564㠆糛髆㌗ڞ̓盲昧ۻ࣐풪㎞\ue695㘧욞몞㢤讳ꠌ錒⫏鷇\u4f82d\ueeb1讳ꠌ錒⫏䖌뮆各젔ᐵ䔟", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 39).intern())) {
                        b = -1;
                    } else {
                        b = 27;
                    }
                    break;
                case 1246120607:
                    if (str.equals(m383(null, null, 127 - TextUtils.indexOf("", "", 0, 0), "\u0085\u0083\u008c\u009a\u008e\u0085\u0089\u008c\u0099\u0098\u008c\u0097\u0093\u008c\u0092").intern())) {
                        b = -1;
                    } else {
                        i2 = f349 + 89;
                        f351 = i2 % 128;
                        if (i2 % 2 != 0) {
                            b = 5;
                        } else {
                            b = 2;
                        }
                    }
                    break;
                case 1326268204:
                    if (str.equals(m383(null, null, 127 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u008a\u0095\u008c\u0084\u0094\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        int i116 = f351 + 15;
                        f349 = i116 % 128;
                        int i117 = i116 % 2;
                        b = 30;
                    }
                    break;
                case 1374920114:
                    if (str.equals(m383(null, null, 127 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "\u0089\u008d\u008c\u0083\u0083\u009e\u0091\u0086\u0085\u0084\u0083\u0082").intern())) {
                        b = -1;
                    } else {
                        b = 14;
                    }
                    break;
                case 1407526303:
                    if (str.equals(m383(null, null, Process.getGidForName("") + 128, "\u0089\u008c\u0084\u0085\u008d\u008c\u0096\u009c\u008d¨\u008d\u008c\u0083\u0083\u009e\u0091").intern())) {
                        b = -1;
                    } else {
                        b = 21;
                    }
                    break;
                case 1646468069:
                    if (str.equals(m390("᪂볰뀶\ud7ad誺喢慗⠧行\uf512\uf407矮鰚欕鱳햩誺喢", (-16777198) - Color.rgb(0, 0, 0)).intern())) {
                        b = -1;
                    } else {
                        b = 31;
                    }
                    break;
                case 1658279126:
                    if (str.equals(m383(null, null, 127 - (ViewConfiguration.getScrollDefaultDelay() >> 16), "\u008d\u008c\u0083\u008c\u0085\u0089\u0084\u008b\u0088\u008c\u0088\u0083\u008c\u0085\u008f\u008e\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082").intern())) {
                        c5 = 'A';
                    } else {
                        c5 = 'T';
                    }
                    if (c5 != 'A') {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    break;
                case 1982491468:
                    if (str.equals(m390("᪂볰뀶\ud7ad誺喢", TextUtils.getOffsetBefore("", 0) + 6).intern())) {
                        b = -1;
                    } else {
                        i3 = f351 + 93;
                        f349 = i3 % 128;
                        if (i3 % 2 == 0) {
                            b = 13;
                        } else {
                            b = 12;
                        }
                    }
                    break;
                case 2068667541:
                    if (str.equals(m390("᪂볰뀶\ud7ad誺喢颂丑\uf174ᨫ彖మ埻\uf7ee", (ViewConfiguration.getJumpTapTimeout() >> 16) + 14).intern())) {
                        b = -1;
                    } else {
                        b = 22;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
        }
        switch (b) {
            case 0:
                return UnityAds.class;
            case 1:
                return IUnityAdsListener.class;
            case 2:
                return IUnityAdsExtendedListener.class;
            case 3:
                return WebViewApp.class;
            case 4:
                return a.class;
            case 5:
                return WebRequestEvent.class;
            case 6:
                return WebViewEventCategory.class;
            case 7:
                return UnityMonetization.class;
            case 8:
                return ShowAdListenerAdapter.class;
            case 9:
                return CustomEvent.class;
            case 10:
                return WebView.class;
            case 11:
                return WebRequest.class;
            case 12:
                return AdUnitActivity.class;
            case 13:
                return Banner.class;
            case 14:
                return UnityBanners.class;
            case 15:
                return UnityBannerSize.class;
            case 16:
                return BannerShow.class;
            case 17:
                return BannerHide.class;
            case 18:
                return BannerEvent.class;
            case 19:
                return BannerListener.class;
            case 20:
                return BannersModuleConfiguration.class;
            case 21:
                return BannerProperties.class;
            case 22:
                return BannerPosition.class;
            case 23:
                return BannerWebPlayerContainer.class;
            case 24:
                return BannerErrorCode.class;
            case 25:
                return BannerErrorInfo.class;
            case 26:
            case 27:
                return BannerView.class;
            case 28:
                return BannerViewCache.class;
            case 29:
                return IUnityBannerListener.class;
            case 30:
                return BannerView.IListener.class;
            case 31:
                return BannerView.Listener.class;
            case 32:
            case 33:
                return com.unity3d.services.banners.view.BannerView.class;
            default:
                return null;
        }
    }

    public cc(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static BannerView.IListener m380(BannerView bannerView) {
        int i = f351 + 29;
        f349 = i % 128;
        int i2 = i % 2;
        BannerView.IListener listener = bannerView.getListener();
        int i3 = f349 + 3;
        f351 = i3 % 128;
        int i4 = i3 % 2;
        return listener;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Enum m389(String str) {
        byte b = -1;
        switch (str.hashCode()) {
            case -1810696374:
                if (str.equals(m383(null, null, 127 - View.getDefaultSize(0, 0), "\u008e\u008b\u009f¬\u009f\u008e®\u008a\u008b").intern())) {
                    b = 8;
                }
                break;
            case -1166291365:
                if ((str.equals(m383(null, null, Color.alpha(0) + 127, "\u008eª\u0087\u0097©\u0090¢").intern()) ? '#' : 'R') != 'R') {
                    int i = f351 + 77;
                    f349 = i % 128;
                    b = i % 2 != 0 ? (byte) 6 : (byte) 87;
                }
                break;
            case -276710660:
                if (!(str.equals(m383(null, null, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + R$styleable.AppCompatTheme_windowNoTitle, "\u0097\u008e¬\u0087\u008b¨©\u008e«\u008a\u0094").intern()) ? false : true)) {
                    int i2 = f349;
                    int i3 = i2 + 37;
                    f351 = i3 % 128;
                    int i4 = i3 % 2;
                    int i5 = i2 + 77;
                    f351 = i5 % 128;
                    int i6 = i5 % 2;
                    b = 1;
                }
                break;
            case -54373961:
                if (str.equals(m390("\ueb21쑥ต棔䅼\uf6a4犗贅뀒戍맩\ued7a", 11 - MotionEvent.axisFromString("")).intern())) {
                    b = 5;
                }
                break;
            case 63879010:
                if (str.equals(m390("\udd68䮑姧߮\u0010ꁴ", 5 - ExpandableListView.getPackedPositionType(0L)).intern())) {
                    b = 4;
                }
                break;
            case 1167718561:
                if ((str.equals(m383(null, null, 127 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "\u0090¢\u0087\u009f«\u0087©\u0097\u0091").intern()) ? '?' : (char) 17) == '?') {
                    b = 7;
                }
                break;
            case 1813675631:
                if ((str.equals(m383(null, null, Color.blue(0) + 127, "\u0090¢\u008e\u0082\u00ad\u008e\u0097").intern()) ? 'H' : (char) 19) != 19) {
                    int i7 = f349 + 27;
                    f351 = i7 % 128;
                    int i8 = i7 % 2;
                    b = 2;
                }
                break;
            case 1815350732:
                if (str.equals(m390("ꆻᄮᝤశ௴ꑖ\u0010ꁴ", 7 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b = 3;
                }
                break;
            case 1926303783:
                if (str.equals(m390("ಈ賞鑰\uec05⹃ག", (ViewConfiguration.getFadingEdgeLength() >> 16) + 6).intern())) {
                    int i9 = f349 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
                    f351 = i9 % 128;
                    int i10 = i9 % 2;
                    b = 0;
                }
                break;
        }
        switch (b) {
            case 0:
                return WebViewEventCategory.ADUNIT;
            case 1:
                return WebViewEventCategory.VIDEOPLAYER;
            case 2:
                return WebViewEventCategory.REQUEST;
            case 3:
                return WebViewEventCategory.RESOLVE;
            case 4:
                return WebViewEventCategory.CACHE;
            case 5:
                return WebViewEventCategory.CONNECTIVITY;
            case 6:
                return WebViewEventCategory.STORAGE;
            case 7:
                return WebViewEventCategory.BROADCAST;
            case 8:
                return WebViewEventCategory.LIFECYCLE;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m398() {
        int i = f349 + 63;
        f351 = i % 128;
        int i2 = i % 2;
        String version = UnityAds.getVersion();
        if (version != null) {
            int i3 = f351 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
            f349 = i3 % 128;
            return (i3 % 2 == 0 ? 'M' : 'J') != 'J' ? version.split(m383(null, null, 99 / (ViewConfiguration.getScrollBarFadeDuration() % 75), "\u0081").intern())[0] : version.split(m383(null, null, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 127, "\u0081").intern())[0];
        }
        int i4 = f349 + 99;
        f351 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m393(IUnityAdsListener iUnityAdsListener) {
        int i = f351 + 11;
        f349 = i % 128;
        int i2 = i % 2;
        UnityAds.addListener(iUnityAdsListener);
        int i3 = f349 + 85;
        f351 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m385(Object obj) {
        int i = f349 + 71;
        f351 = i % 128;
        boolean z = i % 2 == 0;
        WebViewApp.setCurrentApp((a) obj);
        if (!z) {
            int i2 = 17 / 0;
        }
        int i3 = f349 + 49;
        f351 = i3 % 128;
        if ((i3 % 2 != 0 ? 'V' : '0') != 'V') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m382(BannerView bannerView) {
        int i = f351 + 21;
        f349 = i % 128;
        char c = i % 2 == 0 ? 'P' : (char) 15;
        String placementId = bannerView.getPlacementId();
        if (c == 'P') {
            int i2 = 69 / 0;
        }
        return placementId;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m383(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
            char[] cArr2 = f353;
            int i2 = f352;
            if (f356) {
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
            if (f354) {
                int length2 = cArr.length;
                o.ﾇ = length2;
                char[] cArr4 = new char[length2];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i6 = o.ﾒ;
                    int i7 = o.ﾇ - 1;
                    int i8 = o.ﾒ;
                    cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                    o.ﾒ = i8 + 1;
                }
                return new String(cArr4);
            }
            int length3 = iArr.length;
            o.ﾇ = length3;
            char[] cArr5 = new char[length3];
            o.ﾒ = 0;
            while (o.ﾒ < o.ﾇ) {
                int i9 = o.ﾒ;
                int i10 = o.ﾇ - 1;
                int i11 = o.ﾒ;
                cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                o.ﾒ = i11 + 1;
            }
            return new String(cArr5);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m390(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (m.ﾒ) {
            char[] cArr2 = new char[cArr.length];
            m.ﾇ = 0;
            char[] cArr3 = new char[2];
            while (true) {
                int i2 = m.ﾇ;
                if (i2 < cArr.length) {
                    cArr3[0] = cArr[i2];
                    cArr3[1] = cArr[i2 + 1];
                    int i3 = 58224;
                    for (int i4 = 0; i4 < 16; i4++) {
                        char c = cArr3[1];
                        char c2 = cArr3[0];
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f348)) ^ ((c2 >>> 5) + f347)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f350) ^ ((c3 + i3) ^ ((c3 << 4) + f355))));
                        i3 -= 40503;
                    }
                    int i5 = m.ﾇ;
                    cArr2[i5] = cArr3[0];
                    cArr2[i5 + 1] = cArr3[1];
                    m.ﾇ = i5 + 2;
                } else {
                    str2 = new String(cArr2, 0, i);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m387(BannerView bannerView, BannerView.IListener iListener) {
        int i = f349 + 33;
        f351 = i % 128;
        int i2 = i % 2;
        bannerView.setListener(iListener);
        int i3 = f349 + 73;
        f351 = i3 % 128;
        if (i3 % 2 == 0) {
        } else {
            throw null;
        }
    }
}
