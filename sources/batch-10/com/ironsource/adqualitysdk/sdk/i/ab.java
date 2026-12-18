package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ab<T> extends x<WebView, T> implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f22 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int[] f23 = {-1062384603, -323842024, -497061888, -559740433, -357214044, 1630483275, -1153396497, 1233357459, 996759772, -347832069, 1669280728, -501863502, 2117746409, 1931318882, -1949263467, 581231776, 904858614, -131371034};

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f24;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private jp f25;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private Map<WebView, jq> f26 = new WeakHashMap();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private List<jk> f27 = new ArrayList();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean f28;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private jq f29;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f30;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private List<String> f31;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean f32;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ab$3, reason: invalid class name */
    public class AnonymousClass3 implements jk {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static char f33 = 19704;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int f34 = 0;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static int f35 = 1;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static char f36 = 52629;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static char f37 = 15142;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static long f38 = 4386436876627656361L;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static char f39 = 338;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public static /* synthetic */ void m39(AnonymousClass3 anonymousClass3, WebView webView, String str, boolean z) {
            int i = f35 + 75;
            f34 = i % 128;
            int i2 = i % 2;
            anonymousClass3.m38(webView, str, z);
            int i3 = f35 + 115;
            f34 = i3 % 128;
            int i4 = i3 % 2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final void m42(WebView webView, String str, String str2) {
            String strSubstring = str2.substring(0, str2.indexOf(63));
            String strSubstring2 = str2.substring(str2.indexOf(63) + 1);
            if (strSubstring.equals(m37("뻚娶眝ဋⵤ왛", View.resolveSize(0, 0) + 58603).intern())) {
                ab.m15(ab.this, webView);
                return;
            }
            if ((strSubstring.equals(m36("\ue930橵享ﴥ꼷ꎾ", (ViewConfiguration.getWindowTouchSlop() >> 8) + 6).intern()) ? (char) 17 : 'S') != 'S') {
                JSONObject jSONObjectM20 = ab.m20(strSubstring2);
                ab abVar = ab.this;
                abVar.m25(jSONObjectM20, webView, abVar.m27(webView));
                return;
            }
            if (strSubstring.equals(m36("\ue930橵享ﴥ 갞", (ViewConfiguration.getWindowTouchSlop() >> 8) + 6).intern())) {
                JSONObject jSONObjectM21 = ab.m20(strSubstring2);
                ab abVar2 = ab.this;
                abVar2.ﾒ(jSONObjectM21, webView, ab.m16(abVar2), ab.this.m27(webView));
                return;
            }
            if (!strSubstring.equals(m36("\ue930橵享ﴥ\ud7a7䩘", (ViewConfiguration.getWindowTouchSlop() >> 8) + 6).intern())) {
                if (strSubstring.equals(m36("\ue930橵享ﴥ俦哱", 5 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                    JSONObject jSONObjectM22 = ab.m20(strSubstring2);
                    kb.ﻐ(jSONObjectM22.optString(m37("뻝㍍ꗄ", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 36228).intern()), jSONObjectM22.optString(m36("䰡퓶\ufae5챾杹棦", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 5).intern()), jSONObjectM22.optString(m36("䰡퓶䘰嘌㚳뮦", 6 - Drawable.resolveOpacity(0, 0)).intern()), jSONObjectM22.optString(m37("뻌褎텰ᦢ憖", (ViewConfiguration.getLongPressTimeout() >> 16) + 14293).intern()));
                }
                int i = f34 + 9;
                f35 = i % 128;
                if (i % 2 != 0) {
                    return;
                } else {
                    throw null;
                }
            }
            int i2 = f34 + 115;
            f35 = i2 % 128;
            int i3 = i2 % 2;
            JSONObject jSONObjectM23 = ab.m20(strSubstring2);
            jSONObjectM23.remove(ik.ﱟ);
            ab abVar3 = ab.this;
            abVar3.ﾇ(jSONObjectM23, webView, abVar3.m27(webView));
            int i4 = f34 + 47;
            f35 = i4 % 128;
            int i5 = i4 % 2;
        }

        public AnonymousClass3() {
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m36(String str, int i) {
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
                            char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f39)) ^ ((c2 >>> 5) + f33)));
                            cArr3[1] = c3;
                            cArr3[0] = (char) (c2 - (((c3 >>> 5) + f37) ^ ((c3 + i3) ^ ((c3 << 4) + f36))));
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
        private void m38(final WebView webView, final String str, final boolean z) {
            s.ﾇ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ab.3.2
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m44() {
                    final String originalUrl = webView.getOriginalUrl();
                    final Object objM27 = ab.this.m27(webView);
                    s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ab.3.2.3

                        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                        private static int f45 = 1;

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        private static long f46 = 7815998009041492461L;

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static int f47;

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        private static String m45(String str2, int i) {
                            String str3;
                            Object charArray = str2;
                            if (str2 != null) {
                                charArray = str2.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            synchronized (g.ﾇ) {
                                g.ﾒ = i;
                                char[] cArr2 = new char[cArr.length];
                                g.ｋ = 0;
                                while (true) {
                                    int i2 = g.ｋ;
                                    if (i2 < cArr.length) {
                                        cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f46);
                                        g.ｋ++;
                                    } else {
                                        str3 = new String(cArr2);
                                    }
                                }
                            }
                            return str3;
                        }

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m46() {
                            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
                            try {
                                jSONObjectJsonObjectInit.put(ik.טּ, str);
                                jSONObjectJsonObjectInit.put(ik.סּ, m45("ᦚᓎ̤", KeyEvent.keyCodeFromString("") + 3413).intern());
                                jSONObjectJsonObjectInit.put(ik.ﮐ, originalUrl);
                                if (!(!z)) {
                                    int i = f47 + 17;
                                    f45 = i % 128;
                                    if ((i % 2 == 0 ? (char) 16 : '*') != 16) {
                                        jSONObjectJsonObjectInit.put(ik.ﺙ, true);
                                    } else {
                                        jSONObjectJsonObjectInit.put(ik.ﺙ, false);
                                    }
                                }
                                int i2 = f47 + 45;
                                f45 = i2 % 128;
                                int i3 = i2 % 2;
                            } catch (JSONException e) {
                                String strIntern = m45("ᦺ얷ꇱ贆楸咳ムᰕ\uf871Ꞓ菺漶䭽㚲ዺ︮", 56383 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
                                StringBuilder sb = new StringBuilder();
                                sb.append(m45("ᦨ㠚媕納龋빔킐\uf33cᖠ㐡嚫椳访ꩋ첋\uef45Ǒ⁑䋔教螩ꙮ\uf8f0᭱㷻尪繏", 8581 - TextUtils.getTrimmedLength("")).intern());
                                sb.append(e.getLocalizedMessage());
                                n.ｋ(strIntern, sb.toString());
                            }
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            ab abVar = ab.this;
                            abVar.ｋ(jSONObjectJsonObjectInit, webView, ab.m16(abVar), objM27);
                        }
                    });
                }
            });
            int i = f34 + 69;
            f35 = i % 128;
            if ((i % 2 == 0 ? '0' : 'Q') == 'Q') {
            } else {
                throw null;
            }
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final void m40(final WebView webView, final String str, final boolean z) {
            s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ab.3.5
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m47() {
                    if (ab.m24(ab.this)) {
                        if (ab.m13(ab.this) == null || ab.m13(ab.this).isEmpty()) {
                            AnonymousClass3.m39(AnonymousClass3.this, webView, str, z);
                            return;
                        }
                        Iterator it = ab.m13(ab.this).iterator();
                        while (it.hasNext()) {
                            if (str.startsWith((String) it.next())) {
                                AnonymousClass3.m39(AnonymousClass3.this, webView, str, z);
                                return;
                            }
                        }
                    }
                }
            });
            int i = f34 + 5;
            f35 = i % 128;
            int i2 = i % 2;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final void m43(WebView webView, String str) {
            try {
                JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
                jSONObjectJsonObjectInit.put(ik.ﱡ, str);
                jSONObjectJsonObjectInit.put(ik.ﮉ, ik.ﮌ);
                JSONObject jSONObjectJsonObjectInit2 = IronSourceVideoBridge.jsonObjectInit();
                jSONObjectJsonObjectInit2.put(ik.ﻏ, jSONObjectJsonObjectInit);
                ab abVar = ab.this;
                abVar.ﾇ(jSONObjectJsonObjectInit2, webView, this, abVar.m27(webView));
                int i = f35 + 85;
                f34 = i % 128;
                if ((i % 2 != 0 ? 'K' : '\\') == '\\') {
                } else {
                    throw null;
                }
            } catch (Exception e) {
                kb.ﾇ(m37("뻾䖹䠡䲠匔垅婠廛敥槼汚烀瞱稴纪Ԁ", 64373 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), m37("뻬屜篕ᥓ㓇툪\uf1e0轪ꫴ䡷枛ԍₓ㸕\uddeb\ufb37隺됽号滉\u0c53⯟쥝\ue4fc舡ꇬ뽬嫻砃", 57991 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), e, false);
            }
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m37(String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (g.ﾇ) {
                g.ﾒ = i;
                char[] cArr2 = new char[cArr.length];
                g.ｋ = 0;
                while (true) {
                    int i2 = g.ｋ;
                    if (i2 < cArr.length) {
                        cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f38);
                        g.ｋ++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final void m41(WebView webView) {
            int i = f35 + 113;
            f34 = i % 128;
            int i2 = i % 2;
            ab.m15(ab.this, webView);
            int i3 = f35 + 119;
            f34 = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ List m13(ab abVar) {
        int i = f24;
        int i2 = i + 107;
        f22 = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = abVar.f31;
        int i4 = i + 39;
        f22 = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ bb.e m16(ab abVar) {
        int i = f22 + 107;
        f24 = i % 128;
        int i2 = i % 2;
        bb.e eVarM18 = abVar.m18();
        int i3 = f22 + 21;
        f24 = i3 % 128;
        if ((i3 % 2 != 0 ? '0' : (char) 15) != '0') {
            return eVarM18;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ JSONObject m20(String str) {
        int i = f22 + 13;
        f24 = i % 128;
        int i2 = i % 2;
        JSONObject jSONObjectM17 = m17(str);
        int i3 = f24 + 87;
        f22 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 14 : '9') == '9') {
            return jSONObjectM17;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m23(WebView webView) {
        int i = f22 + 121;
        f24 = i % 128;
        if ((i % 2 != 0 ? 'K' : (char) 20) != 'K') {
            this.f25.ﾒ(webView);
        } else {
            this.f25.ﾒ(webView);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ boolean m24(ab abVar) {
        int i = f24 + 9;
        f22 = i % 128;
        boolean z = i % 2 != 0;
        boolean z2 = abVar.f32;
        if (z) {
            return z2;
        }
        throw null;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            if (!(view instanceof WebView)) {
                return;
            }
            WebView webView = (WebView) view;
            if (this.f26.containsKey(webView)) {
                int i9 = f24 + 93;
                f22 = i9 % 128;
                int i10 = i9 % 2;
                m14(webView);
                int i11 = f22 + 109;
                f24 = i11 % 128;
                int i12 = i11 % 2;
            }
        } catch (Throwable th) {
            kb.ﾇ(m19(new int[]{-1215712433, 1764370700, 700568335, 623014170, 231519827, 1130197701, -1853310940, 1150806973}, 17 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), m19(new int[]{1595330199, -347820987, 1024045471, 897041808, 135806228, -589683021, -1841525177, -1539661940, 32349091, 798512107, -1275768687, 1339724219}, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 22).intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public abstract T m27(WebView webView);

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ void m15(ab abVar, WebView webView) {
        int i = f24 + 101;
        f22 = i % 128;
        int i2 = i % 2;
        abVar.m14(webView);
        int i3 = f22 + 85;
        f24 = i3 % 128;
        if ((i3 % 2 != 0 ? 'N' : 'W') == 'W') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m28() {
        Iterator<WebView> it = this.f26.keySet().iterator();
        while (true) {
            if ((it.hasNext() ? 'R' : '?') != 'R') {
                this.f27.clear();
                this.f29 = null;
                this.f26.clear();
                return;
            }
            int i = f24 + 63;
            f22 = i % 128;
            int i2 = i % 2;
            WebView next = it.next();
            next.removeOnLayoutChangeListener(this);
            jq jqVar = this.f26.get(next);
            Iterator<jk> it2 = this.f27.iterator();
            while (true) {
                if ((it2.hasNext() ? (char) 31 : ' ') != 31) {
                    break;
                }
                int i3 = f22 + 71;
                f24 = i3 % 128;
                if (i3 % 2 != 0) {
                    jqVar.ﻐ(it2.next());
                    throw null;
                }
                jqVar.ﻐ(it2.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ void m33(JSONObject jSONObject, Object obj, Object obj2) {
        int i = f22 + 35;
        f24 = i % 128;
        int i2 = i % 2;
        m25(jSONObject, (WebView) obj, obj2);
        int i3 = f24 + 27;
        f22 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m34(String str) {
        int i = f24 + 97;
        int i2 = i % 128;
        f22 = i2;
        int i3 = i % 2;
        this.f30 = str;
        int i4 = i2 + 75;
        f24 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final WebView m35() {
        jq jqVar = this.f29;
        if ((jqVar != null ? (char) 4 : '1') == '1') {
            int i = f24 + 3;
            f22 = i % 128;
            int i2 = i % 2;
            return null;
        }
        int i3 = f24 + 69;
        f22 = i3 % 128;
        int i4 = i3 % 2;
        WebView webView = jqVar.ｋ();
        int i5 = f24 + 93;
        f22 = i5 % 128;
        if ((i5 % 2 == 0 ? '\f' : (char) 15) == 15) {
            return webView;
        }
        int i6 = 57 / 0;
        return webView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ void m26(JSONObject jSONObject, Object obj, Object obj2) {
        int i = f22 + 47;
        f24 = i % 128;
        int i2 = i % 2;
        m22(jSONObject, (WebView) obj, obj2);
        int i3 = f22 + 19;
        f24 = i3 % 128;
        if ((i3 % 2 != 0 ? 'H' : '#') != 'H') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m31(String str, List<String> list, boolean z, boolean z2, boolean z3) {
        this.f28 = z;
        this.f25 = new jp(str, z3);
        this.f32 = z2;
        this.f31 = list;
        int i = f24 + 49;
        f22 = i % 128;
        if ((i % 2 == 0 ? 'E' : (char) 31) != 'E') {
            return;
        }
        int i2 = 62 / 0;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private jk m12() {
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        int i = f22 + 65;
        f24 = i % 128;
        if ((i % 2 != 0 ? '/' : 'M') != '/') {
            return anonymousClass3;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m14(WebView webView) {
        jq jqVar = this.f26.get(webView);
        if (this.f28) {
            int i = f22 + 91;
            f24 = i % 128;
            int i2 = i % 2;
            if (!(!jqVar.ﾇ())) {
                int i3 = f22 + 45;
                f24 = i3 % 128;
                int i4 = i3 % 2;
                if (!(kh.ﻐ(webView))) {
                    int i5 = f24 + 103;
                    f22 = i5 % 128;
                    int i6 = i5 % 2;
                    jqVar.ﻛ();
                }
                m23(webView);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if ((r4.f29 != null ? 26 : 6) != 26) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        if (r4.f29 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        return r4.f29.ﻐ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        r0 = r0 + 109;
        com.ironsource.adqualitysdk.sdk.i.ab.f22 = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        if ((r0 % 2) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
    
        r0 = 81 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003e, code lost:
    
        return null;
     */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.ironsource.adqualitysdk.sdk.i.bb.e m18() {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.ab.f24
            int r1 = r0 + 87
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.ab.f22 = r2
            int r1 = r1 % 2
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L10
            r1 = r2
            goto L11
        L10:
            r1 = r3
        L11:
            if (r1 == r2) goto L1f
            com.ironsource.adqualitysdk.sdk.i.jq r1 = r4.f29
            r2 = 26
            if (r1 == 0) goto L1b
            r1 = r2
            goto L1c
        L1b:
            r1 = 6
        L1c:
            if (r1 == r2) goto L26
            goto L2d
        L1f:
            com.ironsource.adqualitysdk.sdk.i.jq r1 = r4.f29
            r2 = 89
            int r2 = r2 / r3
            if (r1 == 0) goto L2d
        L26:
            com.ironsource.adqualitysdk.sdk.i.jq r0 = r4.f29
            com.ironsource.adqualitysdk.sdk.i.bb$e r0 = r0.ﻐ()
            return r0
        L2d:
            r1 = 0
            int r0 = r0 + 109
            int r2 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ab.f22 = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L3e
            r0 = 81
            int r0 = r0 / r3
            return r1
        L3c:
            r0 = move-exception
            throw r0
        L3e:
            return r1
        L3f:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ab.m18():com.ironsource.adqualitysdk.sdk.i.bb$e");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c */
    /* JADX WARN: Code duplicated, block: B:18:0x004c */
    /* JADX WARN: Code duplicated, block: B:19:0x004e */
    /* JADX WARN: Code duplicated, block: B:22:0x0053 */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m30(WebView webView) {
        jq jqVar;
        char c;
        if (webView != null) {
            int i = f24 + 71;
            f22 = i % 128;
            if (i % 2 != 0) {
                if (!(this.f26.containsKey(webView))) {
                    jqVar = jq.ﻐ(webView, m19(new int[]{-1955287396, -1128866343, -334314632, -1786782952, -331857369, 855412766}, 9 - (KeyEvent.getMaxKeyCode() >> 16)).intern());
                    if (this.f29 == null) {
                        c = '(';
                    } else {
                        c = '=';
                    }
                    if (c == '(') {
                        this.f29 = jqVar;
                        int i2 = f24 + 5;
                        f22 = i2 % 128;
                        int i3 = i2 % 2;
                    }
                    this.f26.put(webView, jqVar);
                    jk jkVarM12 = m12();
                    this.f27.add(jkVarM12);
                    jqVar.ﾇ(jkVarM12);
                    m14(webView);
                    webView.addOnLayoutChangeListener(this);
                }
            } else {
                int i4 = 65 / 0;
                if (!this.f26.containsKey(webView)) {
                    jqVar = jq.ﻐ(webView, m19(new int[]{-1955287396, -1128866343, -334314632, -1786782952, -331857369, 855412766}, 9 - (KeyEvent.getMaxKeyCode() >> 16)).intern());
                    if (this.f29 == null) {
                        c = '(';
                    } else {
                        c = '=';
                    }
                    if (c == '(') {
                        this.f29 = jqVar;
                        int i5 = f24 + 5;
                        f22 = i5 % 128;
                        int i6 = i5 % 2;
                    }
                    this.f26.put(webView, jqVar);
                    jk jkVarM13 = m12();
                    this.f27.add(jkVarM13);
                    jqVar.ﾇ(jkVarM13);
                    m14(webView);
                    webView.addOnLayoutChangeListener(this);
                }
            }
        }
        int i7 = f22 + 5;
        f24 = i7 % 128;
        int i8 = i7 % 2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m25(JSONObject jSONObject, WebView webView, T t) {
        int i = f22 + 101;
        f24 = i % 128;
        int i2 = i % 2;
        m21(jSONObject, webView);
        super.ｋ(jSONObject, (Object) webView, (Object) t);
        int i3 = f22 + 61;
        f24 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 39 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x006b, code lost:
    
        if (android.text.TextUtils.isEmpty(r11) == false) goto L13;
     */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static org.json.JSONObject m17(java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ab.m17(java.lang.String):org.json.JSONObject");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m32(List<WebView> list) {
        int i = f24 + 47;
        f22 = i % 128;
        if (i % 2 == 0) {
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (list == null) {
            return;
        }
        Iterator<WebView> it = list.iterator();
        int i2 = f22 + 65;
        f24 = i2 % 128;
        int i3 = i2 % 2;
        while (true) {
            if (!(it.hasNext())) {
                return;
            }
            int i4 = f22 + 37;
            f24 = i4 % 128;
            int i5 = i4 % 2;
            m30(it.next());
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m29(T t) {
        int i = f22 + 43;
        f24 = i % 128;
        if (!(i % 2 != 0)) {
            return this.f30;
        }
        int i2 = 34 / 0;
        return this.f30;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m21(JSONObject jSONObject, WebView webView) {
        int i;
        boolean z = true;
        int i2 = f24 + 1;
        int i3 = i2 % 128;
        f22 = i3;
        int i4 = i2 % 2;
        if (webView != null) {
            int i5 = i3 + 1;
            f24 = i5 % 128;
            int i6 = i5 % 2;
            try {
                String str = ik.ᖸ;
                if (webView.getWindowToken() != null) {
                    i = f22 + 65;
                } else {
                    z = false;
                    i = f22 + 61;
                }
                f24 = i % 128;
                int i7 = i % 2;
                jSONObject.put(str, z);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m22(JSONObject jSONObject, WebView webView, T t) {
        int i = f24 + 19;
        f22 = i % 128;
        if (i % 2 != 0) {
            jSONObject.remove(ik.ﱟ);
            super.ﻐ(jSONObject, (Object) webView, (Object) t);
            int i2 = f22 + 117;
            f24 = i2 % 128;
            if ((i2 % 2 != 0 ? '(' : (char) 23) != '(') {
                return;
            } else {
                throw null;
            }
        }
        jSONObject.remove(ik.ﱟ);
        super.ﻐ(jSONObject, (Object) webView, (Object) t);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m19(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f23.clone();
            d.ﻛ = 0;
            while (true) {
                int i2 = d.ﻛ;
                if (i2 < iArr.length) {
                    int i3 = iArr[i2];
                    char c = (char) (i3 >> 16);
                    cArr[0] = c;
                    char c2 = (char) i3;
                    cArr[1] = c2;
                    char c3 = (char) (iArr[i2 + 1] >> 16);
                    cArr[2] = c3;
                    char c4 = (char) iArr[i2 + 1];
                    cArr[3] = c4;
                    d.ﾒ = (c << 16) + c2;
                    d.ｋ = (c3 << 16) + c4;
                    d.ﾒ(iArr2);
                    for (int i4 = 0; i4 < 16; i4++) {
                        int i5 = d.ﾒ ^ iArr2[i4];
                        d.ﾒ = i5;
                        d.ｋ = d.ｋ(i5) ^ d.ｋ;
                        int i6 = d.ﾒ;
                        d.ﾒ = d.ｋ;
                        d.ｋ = i6;
                    }
                    int i7 = d.ﾒ;
                    d.ﾒ = d.ｋ;
                    d.ｋ = i7;
                    d.ｋ = i7 ^ iArr2[16];
                    d.ﾒ ^= iArr2[17];
                    int i8 = d.ﻛ;
                    int i9 = d.ﾒ;
                    cArr[0] = (char) (i9 >>> 16);
                    cArr[1] = (char) i9;
                    int i10 = d.ｋ;
                    cArr[2] = (char) (i10 >>> 16);
                    cArr[3] = (char) i10;
                    d.ﾒ(iArr2);
                    int i11 = d.ﻛ;
                    cArr2[i11 << 1] = cArr[0];
                    cArr2[(i11 << 1) + 1] = cArr[1];
                    cArr2[(i11 << 1) + 2] = cArr[2];
                    cArr2[(i11 << 1) + 3] = cArr[3];
                    d.ﻛ = i11 + 2;
                } else {
                    str = new String(cArr2, 0, i);
                }
            }
        }
        return str;
    }
}
