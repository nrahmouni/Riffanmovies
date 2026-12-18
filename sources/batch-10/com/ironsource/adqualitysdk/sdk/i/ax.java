package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ax {

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private static char f55 = 35991;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private static char f56 = 32552;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private static int f57 = 1;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    private static char[] f58 = {'$', 'H', 'H', 'H', 'H', 'H', 'H', 'H', 'H', 'H', 'H', 'H', 'H', 'H', 'A', '_', 136, 139, 137, '{', '|', 141, 142, 133, 127, ']', 'K', 'm', 'u', '~', 134, 129, 133, 137, 145, 'g', 16, '&', '-', '-', '-', '-', '-', '-', '-', '-', '-', '-', '-', '-', '-', 'r', 251, 272, 272, 267, 262, 269, 275, 274, 257, 249, 265, 265, 262, 264, 269, 143, 285, 285, 278, 'd', 222, 245, 243, 243, 204, 195, 229, 231, 233, 238, 237, 198, 196, 236, 241, 241, 236, 231, 238, 244, 243, 204, 197, 238, 245, 243, 243, 245, 132, 269, 267, 261, 267, 268, 264, '+', 'i', 129, '}', 't', 'z', '}', '~', '}', 'V', ':', 'q', 'p', 'r', 'I', 'K', 'l', 'j', 'I', 'G', 'n', 'q', 'J', 'F', 'm', 'h', 'b', 'd', 'd', 'B', 'D', 'k', 'G', 'J', 'n', 'k', 'i', 'S', 'Z', 'J', 'F', 'h', 'c', 'j', 's', 'J', 'G', 'n', 'i', 'B', 'G', 'j', 'C', 'J', 'n', 'f', 'B', 'A', 'i', 'n', 'n', 'i', 'd'};

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static int f59 = 0;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static char f60 = 31667;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static char f61 = 35875;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private az f62;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private ix f63;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private ISAdQualityInitListener f64;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private String f66;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private bb f67;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean f70 = false;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private List<cn> f71 = new ArrayList();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private List<gi> f74 = new ArrayList();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Map<String, JSONObject> f72 = new HashMap();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Map<String, String> f73 = new HashMap();

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private de f65 = new de();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private dr f69 = dr.ﾇ();

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private Map<String, aw> f68 = new HashMap();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ax$5, reason: invalid class name */
    public class AnonymousClass5 extends it {

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private /* synthetic */ List f144;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private /* synthetic */ String f145;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private /* synthetic */ String f146;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final /* synthetic */ Context f147;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final /* synthetic */ Map f148;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final /* synthetic */ Runnable f150;

        public AnonymousClass5(String str, Context context, String str2, List list, Map map, Runnable runnable) {
            this.f146 = str;
            this.f147 = context;
            this.f145 = str2;
            this.f144 = list;
            this.f148 = map;
            this.f150 = runnable;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final void m145() {
            if (as.ﻐ().ﻛ(this.f146, ax.m60(ax.this))) {
                ax.m77(ax.this, this.f147, this.f145, this.f146, this.f144, new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.5.5
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m147() {
                        if (ax.m55(ax.this)) {
                            s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.5.5.1
                                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                                public final void m148() {
                                    AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                    ax.m104(ax.this, anonymousClass5.f147, anonymousClass5.f148, anonymousClass5.f150);
                                }
                            }, as.ﻐ().リ());
                        }
                    }
                });
                return;
            }
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
            ax.m78(ax.this, this.f146, jSONObjectJsonObjectInit);
            ax.m53(ax.this).put(this.f146, jSONObjectJsonObjectInit);
            s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.5.1
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m146() {
                    AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                    ax.m104(ax.this, anonymousClass5.f147, anonymousClass5.f148, anonymousClass5.f150);
                }
            }, as.ﻐ().リ());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if ((!m51()) != true) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
    
        if ((m51()) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0045, code lost:
    
        return true;
     */
    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean m48() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = com.ironsource.adqualitysdk.sdk.i.ax.f59     // Catch: java.lang.Throwable -> L48
            int r0 = r0 + 3
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ax.f57 = r1     // Catch: java.lang.Throwable -> L48
            int r0 = r0 % 2
            com.ironsource.adqualitysdk.sdk.i.as r0 = com.ironsource.adqualitysdk.sdk.i.as.ﻐ()     // Catch: java.lang.Throwable -> L48
            boolean r0 = r0.ヶ()     // Catch: java.lang.Throwable -> L48
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L19
            r0 = r1
            goto L1a
        L19:
            r0 = r2
        L1a:
            if (r0 == 0) goto L46
            int r0 = com.ironsource.adqualitysdk.sdk.i.ax.f57     // Catch: java.lang.Throwable -> L48
            int r0 = r0 + 73
            int r3 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ax.f59 = r3     // Catch: java.lang.Throwable -> L48
            int r0 = r0 % 2
            if (r0 == 0) goto L39
            boolean r0 = r4.m51()     // Catch: java.lang.Throwable -> L48
            r3 = 72
            int r3 = r3 / r2
            if (r0 == 0) goto L33
            r0 = r2
            goto L34
        L33:
            r0 = r1
        L34:
            if (r0 == r1) goto L46
            goto L44
        L37:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L48
        L39:
            boolean r0 = r4.m51()     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L41
            r0 = r1
            goto L42
        L41:
            r0 = r2
        L42:
            if (r0 == 0) goto L46
        L44:
            monitor-exit(r4)
            return r1
        L46:
            monitor-exit(r4)
            return r2
        L48:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ax.m48():boolean");
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private synchronized void m49() {
        int i = f57 + 63;
        f59 = i % 128;
        int i2 = i % 2;
        if (!(!this.f67.ﾇ())) {
            m108().adQualitySdkInitSuccess();
            return;
        }
        m108().adQualitySdkInitFailed(ISAdQualityInitError.CONNECTOR_LOAD_TIMEOUT, m63(false, new int[]{117, 53, 0, 27}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000").intern());
        int i3 = f57 + 113;
        f59 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private synchronized boolean m51() {
        int i = f59 + 27;
        f57 = i % 128;
        int i2 = i % 2;
        boolean z = as.ﻐ().ヮ();
        int i3 = f57 + 49;
        f59 = i3 % 128;
        if ((i3 % 2 != 0 ? ';' : 'Y') != ';') {
            return z;
        }
        int i4 = 77 / 0;
        return z;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ Map m53(ax axVar) {
        int i = f59 + 45;
        f57 = i % 128;
        char c = i % 2 == 0 ? 'N' : '%';
        Map<String, JSONObject> mapM61 = axVar.m61();
        if (c != '%') {
            int i2 = 24 / 0;
        }
        int i3 = f57 + 45;
        f59 = i3 % 128;
        if ((i3 % 2 != 0 ? '\"' : '\f') != '\"') {
            return mapM61;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static /* synthetic */ boolean m55(ax axVar) {
        int i = f57 + 7;
        f59 = i % 128;
        int i2 = i % 2;
        boolean zM51 = axVar.m51();
        int i3 = f59 + 31;
        f57 = i3 % 128;
        if (i3 % 2 != 0) {
            return zM51;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static /* synthetic */ List m57(ax axVar) {
        int i = f59 + 13;
        f57 = i % 128;
        int i2 = i % 2;
        List<gi> listM58 = axVar.m58();
        int i3 = f59 + 57;
        f57 = i3 % 128;
        int i4 = i3 % 2;
        return listM58;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static /* synthetic */ void m59(ax axVar) {
        int i = f57 + 1;
        f59 = i % 128;
        int i2 = i % 2;
        axVar.m74();
        int i3 = f59 + 71;
        f57 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static /* synthetic */ String m60(ax axVar) {
        int i = f57 + 121;
        int i2 = i % 128;
        f59 = i2;
        int i3 = i % 2;
        String str = axVar.f66;
        int i4 = i2 + 51;
        f57 = i4 % 128;
        if ((i4 % 2 == 0 ? '\r' : '/') == '/') {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ dr m62(ax axVar, dr drVar) {
        int i = f59 + 39;
        f57 = i % 128;
        char c = i % 2 == 0 ? '[' : 'N';
        axVar.f69 = drVar;
        if (c != '[') {
            return drVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ List m71(ax axVar) {
        int i = f59 + 85;
        f57 = i % 128;
        int i2 = i % 2;
        List<cn> listM50 = axVar.m50();
        int i3 = f57 + 13;
        f59 = i3 % 128;
        int i4 = i3 % 2;
        return listM50;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ bb m80(ax axVar) {
        int i = f57;
        int i2 = i + 39;
        f59 = i2 % 128;
        int i3 = i2 % 2;
        bb bbVar = axVar.f67;
        int i4 = i + 23;
        f59 = i4 % 128;
        if (i4 % 2 == 0) {
            return bbVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ cn m91(ax axVar, Context context, String str, bg bgVar) {
        int i = f59 + 41;
        f57 = i % 128;
        if (i % 2 == 0) {
            axVar.m70(context, str, bgVar);
            throw null;
        }
        cn cnVarM70 = axVar.m70(context, str, bgVar);
        int i2 = f59 + 17;
        f57 = i2 % 128;
        int i3 = i2 % 2;
        return cnVarM70;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ List m98(ax axVar) {
        int i = f57 + 67;
        f59 = i % 128;
        if ((i % 2 != 0 ? '\'' : (char) 17) == '\'') {
            axVar.m52();
            throw null;
        }
        List<cn> listM52 = axVar.m52();
        int i2 = f57 + 65;
        f59 = i2 % 128;
        int i3 = i2 % 2;
        return listM52;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private List<cn> m50() {
        int i = f57 + 7;
        f59 = i % 128;
        int i2 = i % 2;
        if (this.f71 == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(this.f71);
        int i3 = f57 + 123;
        f59 = i3 % 128;
        int i4 = i3 % 2;
        return arrayList;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private synchronized List<cn> m52() {
        List<cn> list;
        int i = f57;
        int i2 = i + 107;
        f59 = i2 % 128;
        if ((i2 % 2 != 0 ? 'T' : 'b') != 'b') {
            throw null;
        }
        list = this.f71;
        int i3 = i + 11;
        f59 = i3 % 128;
        int i4 = i3 % 2;
        return list;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private synchronized Map<String, String> m54() {
        Map<String, String> map;
        int i = f59 + 57;
        f57 = i % 128;
        if ((i % 2 == 0 ? (char) 24 : 'D') != 24) {
            map = this.f73;
        } else {
            map = this.f73;
            int i2 = 77 / 0;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static long m56() {
        if ((as.ﻐ().ﾒ() ? (char) 23 : 'O') != 23) {
            int i = f59 + 25;
            f57 = i % 128;
            int i2 = i % 2;
            return 0L;
        }
        int i3 = f57 + 89;
        f59 = i3 % 128;
        int i4 = i3 % 2;
        return 2000L;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private synchronized List<gi> m58() {
        List<gi> list;
        int i = f59 + 93;
        int i2 = i % 128;
        f57 = i2;
        if ((i % 2 == 0 ? '6' : 'Q') == '6') {
            throw null;
        }
        list = this.f74;
        int i3 = i2 + 59;
        f59 = i3 % 128;
        if ((i3 % 2 != 0 ? '\n' : (char) 23) == '\n') {
            throw null;
        }
        throw th;
        return list;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private synchronized Map<String, JSONObject> m61() {
        Map<String, JSONObject> map;
        int i = f59 + 5;
        int i2 = i % 128;
        f57 = i2;
        int i3 = i % 2;
        map = this.f72;
        int i4 = i2 + 67;
        f59 = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ Map m64(ax axVar) {
        int i = f59 + 47;
        f57 = i % 128;
        if (i % 2 == 0) {
            axVar.m54();
            throw null;
        }
        Map<String, String> mapM54 = axVar.m54();
        int i2 = f59 + 125;
        f57 = i2 % 128;
        if (!(i2 % 2 == 0)) {
            return mapM54;
        }
        int i3 = 59 / 0;
        return mapM54;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m77(ax axVar, Context context, String str, String str2, List list, it itVar) {
        int i = f57 + 39;
        f59 = i % 128;
        char c = i % 2 != 0 ? (char) 28 : '*';
        axVar.m65(context, str, str2, (List<gi>) list, itVar);
        if (c == '*') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ List m81(ax axVar, List list) {
        int i = f57 + 81;
        f59 = i % 128;
        boolean z = i % 2 == 0;
        axVar.f71 = list;
        if (!z) {
            int i2 = 7 / 0;
        }
        return list;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ void m97(ax axVar) {
        int i = f57 + 107;
        f59 = i % 128;
        int i2 = i % 2;
        axVar.m49();
        int i3 = f59 + 81;
        f57 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ void m102(ax axVar, Context context, String str, String str2, gi giVar, cn cnVar, boolean z, bg bgVar, it itVar) {
        int i = f57 + 35;
        f59 = i % 128;
        int i2 = i % 2;
        axVar.m75(context, str, str2, giVar, cnVar, z, bgVar, itVar);
        int i3 = f59 + 63;
        f57 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return;
        }
        int i4 = 53 / 0;
    }

    public ax(ix ixVar, ai aiVar, String str, bb bbVar, ISAdQualityInitListener iSAdQualityInitListener) {
        this.f63 = ixVar;
        az azVar = new az(s.ﻐ(), aiVar);
        this.f62 = azVar;
        kb.ﾇ(azVar);
        this.f62.ｋ(new in() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.1

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f75 = 0;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f76 = 1;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static char[] f77 = {343, 339, 322, 328, 341, 338};

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static boolean f78 = true;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f79 = 227;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static boolean f80 = true;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m116(String str2, int[] iArr, int i, String str3) throws UnsupportedEncodingException {
                Object bytes = str3;
                if (str3 != null) {
                    bytes = str3.getBytes("ISO-8859-1");
                }
                byte[] bArr = (byte[]) bytes;
                Object charArray = str2;
                if (str2 != null) {
                    charArray = str2.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (o.ｋ) {
                    char[] cArr2 = f77;
                    int i2 = f79;
                    if (f80) {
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
                    if (f78) {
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

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final JSONObject m117(String str2, JSONObject jSONObject) {
                int i = f75 + 21;
                f76 = i % 128;
                int i2 = i % 2;
                if ((str2.equals(m116(null, null, 127 - TextUtils.getTrimmedLength(""), "\u0085\u0086\u0085\u0085\u0084\u0083\u0082\u0081").intern()) ? (char) 2 : 'B') != 2) {
                    int i3 = f76 + 19;
                    f75 = i3 % 128;
                    int i4 = i3 % 2;
                    return null;
                }
                int i5 = f76 + 33;
                f75 = i5 % 128;
                if (!(i5 % 2 != 0)) {
                    return ax.this.m115();
                }
                int i6 = 48 / 0;
                return ax.this.m115();
            }
        });
        this.f66 = str;
        this.f67 = bbVar;
        this.f64 = iSAdQualityInitListener;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ void m67(ax axVar, Context context, List list, List list2, it itVar) {
        int i = f57 + 65;
        f59 = i % 128;
        int i2 = i % 2;
        axVar.m66(context, list, list2, itVar);
        int i3 = f57 + 27;
        f59 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m78(ax axVar, String str, JSONObject jSONObject) {
        int i = f59 + 95;
        f57 = i % 128;
        int i2 = i % 2;
        axVar.m106(str, jSONObject);
        int i3 = f57 + 43;
        f59 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ Map m82(ax axVar, Map map) {
        int i = f57 + 55;
        int i2 = i % 128;
        f59 = i2;
        int i3 = i % 2;
        axVar.f68 = map;
        int i4 = i2 + 117;
        f57 = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ void m103(ax axVar, Context context, String str, String str2, List list, it itVar) {
        int i = f57 + 31;
        f59 = i % 128;
        boolean z = i % 2 == 0;
        axVar.m101(context, str, str2, (List<gi>) list, itVar);
        if (z) {
            return;
        }
        int i2 = 84 / 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m114(ISAdQualityAdListener iSAdQualityAdListener) {
        int i = f59 + 67;
        f57 = i % 128;
        if ((i % 2 == 0 ? 'R' : (char) 25) != 'R') {
            this.f62.ﾇ(iSAdQualityAdListener);
        } else {
            this.f62.ﾇ(iSAdQualityAdListener);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ boolean m68(ax axVar, String str) {
        int i = f57 + 61;
        f59 = i % 128;
        int i2 = i % 2;
        boolean zM90 = axVar.m90(str);
        int i3 = f57 + 35;
        f59 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return zM90;
        }
        int i4 = 53 / 0;
        return zM90;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ JSONObject m83(ax axVar, cn cnVar) {
        int i = f59 + 47;
        f57 = i % 128;
        if (!(i % 2 != 0)) {
            m72(cnVar);
            throw null;
        }
        JSONObject jSONObjectM72 = m72(cnVar);
        int i2 = f59 + 3;
        f57 = i2 % 128;
        int i3 = i2 % 2;
        return jSONObjectM72;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ void m104(ax axVar, Context context, Map map, Runnable runnable) {
        int i = f59 + 95;
        f57 = i % 128;
        int i2 = i % 2;
        axVar.m76(context, (Map<String, List<gi>>) map, runnable);
        int i3 = f57 + 53;
        f59 = i3 % 128;
        if (i3 % 2 == 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized void m110(final Context context, final Runnable runnable) {
        if (this.f70) {
            s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.12
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m121() {
                    runnable.run();
                }
            });
            return;
        }
        String strIntern = m92("ﹳ꓁桀\uf7ccѡ䐼銛\uf63f텹ꑗ蠜Ͷ", (Process.myPid() >> 22) + 12).intern();
        StringBuilder sb = new StringBuilder();
        sb.append(m63(false, new int[]{0, 36, 27, 0}, "\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001").intern());
        sb.append(IronSourceAdQuality.getSDKVersion());
        sb.append(m63(false, new int[]{36, 15, 0, 0}, "\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000").intern());
        n.ﻛ(strIntern, sb.toString());
        it itVar = new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.10
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m118() {
                s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.10.5
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m119() {
                        runnable.run();
                    }
                });
                ax.m85(ax.this, context);
            }
        };
        if ((m48() ? '3' : '-') != '3') {
            m99(context, itVar);
            int i = f59 + 7;
            f57 = i % 128;
            int i2 = i % 2;
        } else {
            int i3 = f59 + 1;
            f57 = i3 % 128;
            if ((i3 % 2 == 0 ? (char) 30 : (char) 0) == 0) {
                m96(context, itVar);
            } else {
                m96(context, itVar);
                throw null;
            }
        }
        this.f70 = true;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized void m113() {
        s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.11
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m120() {
                Iterator it = ax.m71(ax.this).iterator();
                while (it.hasNext()) {
                    ((cn) it.next()).ｋ();
                }
                ax.m98(ax.this).clear();
                ax.m81(ax.this, (List) null);
            }
        });
        s.ｋ(new bb.4(this.f67));
        this.f67 = null;
        s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.15
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m127() throws Exception {
                ax.m62(ax.this, (dr) null);
            }
        });
        int i = f57 + 61;
        f59 = i % 128;
        if ((i % 2 != 0 ? 'N' : '+') == 'N') {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m66(final Context context, final List<gi> list, final List<String> list2, final it itVar) {
        int i = f57 + 45;
        f59 = i % 128;
        int i2 = i % 2;
        if (list.isEmpty()) {
            return;
        }
        gi giVarRemove = list.remove(0);
        String strRemove = list2.remove(0);
        if ((list.isEmpty() ? (char) 4 : '6') != '6') {
            int i3 = f57 + 113;
            f59 = i3 % 128;
            int i4 = i3 % 2;
        } else {
            itVar = new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.13
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m122() {
                    s.ﻛ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.13.4
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m123() {
                            AnonymousClass13 anonymousClass13 = AnonymousClass13.this;
                            ax.m67(ax.this, context, list, list2, itVar);
                        }
                    }, as.ﻐ().リ());
                }
            };
        }
        m95(context, giVarRemove, strRemove, itVar);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m85(ax axVar, Context context) {
        int i = f59 + 99;
        f57 = i % 128;
        char c = i % 2 == 0 ? '&' : '\f';
        axVar.m94(context);
        if (c == '\f') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final JSONObject m115() {
        int i = f59 + 117;
        f57 = i % 128;
        try {
            if ((i % 2 == 0 ? '.' : (char) 30) == 30) {
                JSONObject jSONObjectM84 = m84(m61());
                int i2 = f57 + 43;
                f59 = i2 % 128;
                int i3 = i2 % 2;
                return jSONObjectM84;
            }
            m84(m61());
            throw null;
        } catch (JSONException e) {
            n.ﻛ(m63(false, new int[]{51, 16, 162, 0}, "\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001").intern(), m92("餃ꤟ랝騟ࡪ셥㣦촢ﳹ䂘ꥵ㉙욚\uf8a8쒄䱼\uf77e㋽⻰띺鱖㳞\uf6e7뻖햶ﭛ\uf14f\uf69e쒄䱼ᐏ츆", 30 - ImageFormat.getBitsPerPixel(0)).intern(), e);
            return IronSourceVideoBridge.jsonObjectInit();
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m86(ax axVar, Context context, String str, String str2, gi giVar, it itVar) {
        int i = f57 + 13;
        f59 = i % 128;
        int i2 = i % 2;
        axVar.m100(context, str, str2, giVar, itVar);
        int i3 = f57 + 25;
        f59 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m87(ax axVar, cn cnVar, String str) {
        int i = f57 + 31;
        f59 = i % 128;
        boolean z = i % 2 == 0;
        axVar.m105(cnVar, str);
        if (!z) {
            int i2 = 46 / 0;
        }
        int i3 = f57 + 93;
        f59 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ boolean m88(cn cnVar) {
        int i = f57 + 31;
        f59 = i % 128;
        if (i % 2 == 0) {
            return m107(cnVar);
        }
        m107(cnVar);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ boolean m89(cn cnVar, String str) {
        int i = f59 + 69;
        f57 = i % 128;
        if ((i % 2 == 0 ? '4' : '=') == '=') {
            return m69(cnVar, str);
        }
        m69(cnVar, str);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m96(Context context, it itVar) {
        m66(context, new ArrayList(bc.ﻛ()), new ArrayList(bc.ﻐ()), itVar);
        int i = f59 + 59;
        f57 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final JSONObject m112() {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        JSONObject jSONObjectJsonObjectInit2 = IronSourceVideoBridge.jsonObjectInit();
        try {
            Iterator it = new HashSet(m54().keySet()).iterator();
            int i = f57 + 91;
            f59 = i % 128;
            int i2 = i % 2;
            while (true) {
                if ((it.hasNext() ? 'K' : (char) 7) == 7) {
                    break;
                }
                int i3 = f57 + 65;
                f59 = i3 % 128;
                if ((i3 % 2 != 0 ? 'a' : '@') != 'a') {
                    String str = (String) it.next();
                    jSONObjectJsonObjectInit2.put(str, m54().get(str));
                } else {
                    String str2 = (String) it.next();
                    jSONObjectJsonObjectInit2.put(str2, m54().get(str2));
                    int i4 = 0 / 0;
                }
            }
            jSONObjectJsonObjectInit.put(m63(true, new int[]{67, 4, 171, 0}, "\u0000\u0001\u0000\u0001").intern(), jSONObjectJsonObjectInit2);
        } catch (JSONException e) {
            n.ﻛ(m63(false, new int[]{51, 16, 162, 0}, "\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001").intern(), m63(false, new int[]{71, 29, 131, 0}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001").intern(), e);
        }
        return jSONObjectJsonObjectInit;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m95(final Context context, final gi giVar, final String str, final it itVar) {
        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.14
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m124() {
                final String lowerCase = str.toLowerCase();
                ax.m80(ax.this).ﾒ(lowerCase);
                s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.14.5

                    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                    private static int f99 = 1;

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    private static char f100 = 4;

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static int f101;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static char[] f102 = {'C', 'o', 'n', 'e', 'c', 't', 'r', 'M', 'a', 'g', 'I', 'i', 'l', 'z', ' ', 'E'};

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static String m125(byte b, String str2, int i) {
                        String str3;
                        Object charArray = str2;
                        if (str2 != null) {
                            charArray = str2.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (i.ﻏ) {
                            char[] cArr2 = f102;
                            char c = f100;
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
                            str3 = new String(cArr3);
                        }
                        return str3;
                    }

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m126() {
                        boolean z;
                        String strIntern = m125((byte) (63 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "\u0001\u0002¬¬\u0000\u0007\t\u0005\u0007\u0004\n\u0000\t\n\u0002\u0007", 15 - TextUtils.indexOf((CharSequence) "", '0')).intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m125((byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 104), "\u000e\u0006\t\u0007\b\t\u000f\b\u000f\t\u0001\n\f\u0006\u0002\u0003\u0003\u0000\u0005\u0006\u0002\u0005\u0089", (Process.myTid() >> 22) + 23).intern());
                        sb.append(lowerCase);
                        n.ﾒ(strIntern, sb.toString());
                        try {
                            AnonymousClass14 anonymousClass14 = AnonymousClass14.this;
                            ax.m86(ax.this, context, str, lowerCase, giVar, itVar);
                            int i = f99 + 91;
                            f101 = i % 128;
                            if (i % 2 != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z) {
                                int i2 = 77 / 0;
                            }
                        } catch (Throwable th) {
                            s.ｋ(new bb.3(ax.m80(ax.this), lowerCase, ba.b.ﻐ));
                            ax.m64(ax.this).put(str, kb.ﾒ(th).toString());
                            String strIntern2 = m125((byte) (Drawable.resolveOpacity(0, 0) + 62), "\u0001\u0002¬¬\u0000\u0007\t\u0005\u0007\u0004\n\u0000\t\n\u0002\u0007", 15 - MotionEvent.axisFromString("")).intern();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(m125((byte) (65 - View.getDefaultSize(0, 0)), "\u000e\u0007\u0005\u0002\n\u0002\u0005\u0007\u0000\u000b\u0007\t\u0001\n\f\u0006\u0002\u0003\u0003\u0000\u0005\u0006\u0002\u0005a", 25 - ExpandableListView.getPackedPositionGroup(0L)).intern());
                            sb2.append(lowerCase);
                            kb.ﾒ(strIntern2, sb2.toString(), th, true, true, true);
                        }
                    }
                });
            }
        });
        int i = f57 + 123;
        f59 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m99(Context context, it itVar) {
        int i = f57 + 91;
        f59 = i % 128;
        if (i % 2 == 0) {
            m95(context, bc.ｋ(), bc.ﾒ(), itVar);
            int i2 = f57 + 69;
            f59 = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        m95(context, bc.ｋ(), bc.ﾒ(), itVar);
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m65(final Context context, final String str, final String str2, final List<gi> list, final it itVar) {
        s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.3

            /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
            private static int f118 = 1;

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f119 = 0;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static long f120 = -6272247352762324575L;

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static char f121;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f122;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static String m136(int i, char c, String str3, String str4, String str5) {
                String str6;
                Object charArray = str5;
                if (str5 != null) {
                    charArray = str5.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                Object charArray2 = str4;
                if (str4 != null) {
                    charArray2 = str4.toCharArray();
                }
                char[] cArr2 = (char[]) charArray2;
                Object charArray3 = str3;
                if (str3 != null) {
                    charArray3 = str3.toCharArray();
                }
                char[] cArr3 = (char[]) charArray3;
                synchronized (j.ﾒ) {
                    char[] cArr4 = (char[]) cArr3.clone();
                    char[] cArr5 = (char[]) cArr.clone();
                    cArr4[0] = (char) (c ^ cArr4[0]);
                    cArr5[2] = (char) (cArr5[2] + ((char) i));
                    int length = cArr2.length;
                    char[] cArr6 = new char[length];
                    j.ﻐ = 0;
                    while (true) {
                        int i2 = j.ﻐ;
                        if (i2 < length) {
                            int i3 = (i2 + 2) % 4;
                            int i4 = (i2 + 3) % 4;
                            int i5 = cArr4[i2 % 4] * 32718;
                            char c2 = cArr5[i3];
                            char c3 = (char) ((i5 + c2) % 65535);
                            j.ｋ = c3;
                            cArr5[i4] = (char) (((cArr4[i4] * 32718) + c2) / 65535);
                            cArr4[i4] = c3;
                            int i6 = j.ﻐ;
                            cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f120) ^ ((long) f119)) ^ ((long) f121));
                            j.ﻐ = i6 + 1;
                        } else {
                            str6 = new String(cArr6);
                        }
                    }
                }
                return str6;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m137() {
                char c;
                String strIntern = m136((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (Color.blue(0) + 49089), "Ⴗ호섻調", "㬲炉퍄깑瓗뺑媿吘꣯\uf4dc归閤퀠\ufaf5嘌䏢", "ꦡ댷聃ꣴ").intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m136((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1209627490, (char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), "捠ᥳꁈ䌝", "ᕫᰏ驙냮芊䱉倂ᖺ莵\uee29ꮦ\ue1ac冄됣誛◃瓐輘县昬殖훚\uf519", "ꦡ댷聃ꣴ").intern());
                sb.append(str2);
                n.ﾒ(strIntern, sb.toString());
                try {
                    ax.m103(ax.this, context, str, str2, list, itVar);
                } catch (Throwable th) {
                    if (ax.m80(ax.this) != null) {
                        s.ｋ(new bb.3(ax.m80(ax.this), str2, ba.b.ﻐ));
                    }
                    ax.m64(ax.this).put(str, kb.ﾒ(th).toString());
                    String strIntern2 = m136(TextUtils.getTrimmedLength(""), (char) ((Process.myTid() >> 22) + 49089), "Ⴗ호섻調", "㬲炉퍄깑瓗뺑媿吘꣯\uf4dc归閤퀠\ufaf5嘌䏢", "ꦡ댷聃ꣴ").intern();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m136(View.getDefaultSize(0, 0) + 362923436, (char) Drawable.resolveOpacity(0, 0), "걂ꇅ\ueb15箿", "廮\udfc3좑◪ࣽվ蠢꿙ףּ橡芻㉶۴檣\uedceᩡ걝௨販⟨훆湒窘⪞鮸", "ꦡ댷聃ꣴ").intern());
                    sb2.append(str2);
                    kb.ﾒ(strIntern2, sb2.toString(), th, true, true, true);
                    int i = f122 + 115;
                    f118 = i % 128;
                    if (i % 2 == 0) {
                        c = 'K';
                    } else {
                        c = 16;
                    }
                    if (c != 'K') {
                    } else {
                        throw null;
                    }
                }
            }
        });
        int i = f59 + 61;
        f57 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m94(final Context context) {
        int i = f59 + 35;
        f57 = i % 128;
        int i2 = i % 2;
        if (!m51()) {
            s.ﻛ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.20
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m134() {
                    s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.20.1
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m135() {
                            ax.m97(ax.this);
                        }
                    });
                }
            }, as.ﻐ().爫());
        }
        final Map map = bc.ﾇ();
        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.19
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m128() {
                ax.m82(ax.this, as.ﻐ().ﾇ());
                ax.m104(ax.this, context, map, new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.19.4
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m131() {
                        if (ax.m55(ax.this)) {
                            ax.m97(ax.this);
                        }
                    }
                });
                as.ﻐ().ﾇ(new at() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.19.1

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static int f109 = 0;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static int f110 = 1;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static long f111 = 7143807921309903958L;

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static String m129(String str, int i3) {
                        String str2;
                        Object charArray = str;
                        if (str != null) {
                            charArray = str.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (f.ﾒ) {
                            char[] cArr2 = f.ﾒ(f111, cArr, i3);
                            f.ﾇ = 4;
                            while (true) {
                                int i4 = f.ﾇ;
                                if (i4 < cArr2.length) {
                                    f.ﻛ = i4 - 4;
                                    int i5 = f.ﾇ;
                                    cArr2[i5] = (char) (((long) (cArr2[i5] ^ cArr2[i5 % 4])) ^ (((long) f.ﻛ) * f111));
                                    f.ﾇ++;
                                } else {
                                    str2 = new String(cArr2, 4, cArr2.length - 4);
                                }
                            }
                        }
                        return str2;
                    }

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m130() {
                        int i3 = f109 + 105;
                        f110 = i3 % 128;
                        int i4 = i3 % 2;
                        ax.m82(ax.this, as.ﻐ().ﾇ());
                        n.ﾒ(m129("䌯䍬ᖐ禩ꢕ灗ꥁ\uec2d\uf212摤﨧ᨘ⇭뛢䭪䯱坆戀鲆땕", TextUtils.getCapsMode("", 0, 0)).intern(), m129("㌄㍀则㸦➯ｰౘ䤻舾⏤甝뼏凓\uf100쑅\ueee7❥브Ꭽၐ\uf608\u0ff9愆䌼䗘\udd08끷\uf2ee᭺ꨮﾩ⑊\uea18篷䴖圢", 1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern());
                        ax.m59(ax.this);
                        int i5 = f110 + 27;
                        f109 = i5 % 128;
                        if (i5 % 2 != 0) {
                            throw null;
                        }
                    }
                });
            }
        });
        int i3 = f59 + 101;
        f57 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
    
        if (com.ironsource.adqualitysdk.sdk.i.kd.ﾇ(r5, r4) > 0) goto L24;
     */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m69(com.ironsource.adqualitysdk.sdk.i.cn r4, java.lang.String r5) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.ax.f57
            int r0 = r0 + 101
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ax.f59 = r1
            int r0 = r0 % 2
            r0 = 4
            int[] r0 = new int[r0]
            r0 = {x007c: FILL_ARRAY_DATA , data: [100, 7, 196, 7} // fill-array
            r1 = 0
            java.lang.String r2 = "\u0001\u0001\u0001\u0001\u0000\u0001\u0001"
            java.lang.String r0 = m63(r1, r0, r2)
            java.lang.String r0 = r0.intern()
            boolean r0 = r0.equals(r5)
            r2 = 1
            if (r0 != 0) goto L24
            r0 = r2
            goto L25
        L24:
            r0 = r1
        L25:
            if (r0 == 0) goto L7a
            int r0 = com.ironsource.adqualitysdk.sdk.i.ax.f59
            int r0 = r0 + 107
            int r3 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ax.f57 = r3
            int r0 = r0 % 2
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L6f
            int r0 = com.ironsource.adqualitysdk.sdk.i.ax.f57
            int r0 = r0 + 7
            int r3 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ax.f59 = r3
            int r0 = r0 % 2
            java.lang.String r0 = r4.ﱡ()
            int r0 = com.ironsource.adqualitysdk.sdk.i.kd.ﾇ(r5, r0)
            if (r0 < 0) goto L4d
            r0 = r1
            goto L4e
        L4d:
            r0 = r2
        L4e:
            if (r0 == 0) goto L51
            goto L6f
        L51:
            int r0 = com.ironsource.adqualitysdk.sdk.i.ax.f59
            int r0 = r0 + 75
            int r3 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ax.f57 = r3
            int r0 = r0 % 2
            java.lang.String r4 = r4.ﱟ()
            if (r0 == 0) goto L68
            int r4 = com.ironsource.adqualitysdk.sdk.i.kd.ﾇ(r5, r4)
            if (r4 > 0) goto L6f
            goto L7a
        L68:
            com.ironsource.adqualitysdk.sdk.i.kd.ﾇ(r5, r4)
            r4 = 0
            throw r4     // Catch: java.lang.Throwable -> L6d
        L6d:
            r4 = move-exception
            throw r4
        L6f:
            int r4 = com.ironsource.adqualitysdk.sdk.i.ax.f59
            int r4 = r4 + 113
            int r5 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.ax.f57 = r5
            int r4 = r4 % 2
            return r1
        L7a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ax.m69(com.ironsource.adqualitysdk.sdk.i.cn, java.lang.String):boolean");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m76(Context context, Map<String, List<gi>> map, final Runnable runnable) {
        while (true) {
            if ((map != null ? '0' : 'K') == 'K') {
                break;
            }
            int i = f59 + 27;
            f57 = i % 128;
            int i2 = i % 2;
            if ((map.size() > 0 ? 'E' : (char) 31) != 'E') {
                break;
            }
            int i3 = f59 + 45;
            f57 = i3 % 128;
            int i4 = i3 % 2;
            String next = map.keySet().iterator().next();
            List<gi> listRemove = map.remove(next);
            String strM93 = m93(listRemove);
            if (strM93 != null) {
                this.f67.ﾒ(strM93);
                s.ﾇ(new AnonymousClass5(strM93, context, next, listRemove, map, runnable));
                if (!(!m51())) {
                    return;
                }
            }
        }
        s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m132() {
                s.ﾇ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.2.3
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m133() {
                        runnable.run();
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m106(String str, JSONObject jSONObject) {
        s.ｋ(new bb.1(this.f67, str, ba.c.ﻛ));
        if (!(jSONObject == null)) {
            int i = f57 + 43;
            f59 = i % 128;
            int i2 = i % 2;
            try {
                jSONObject.put(m92("寏蟭ᐏ츆", 3 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), true);
                int i3 = f57 + 17;
                f59 = i3 % 128;
                if (i3 % 2 != 0) {
                    try {
                        throw null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m93(List<gi> list) {
        if ((list != null ? (char) 14 : (char) 5) == 5) {
            return null;
        }
        int i = f57 + 65;
        f59 = i % 128;
        int i2 = i % 2;
        if (list.isEmpty()) {
            return null;
        }
        int i3 = f59 + 51;
        f57 = i3 % 128;
        if (i3 % 2 == 0) {
            if (list.get(0) == null) {
                return null;
            }
        } else if (list.get(0) == null) {
            return null;
        }
        return list.get(0).ﻛ();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m109(String str) {
        m111(str, new ArrayList());
        int i = f57 + 85;
        f59 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized ISAdQualityInitListener m108() {
        ISAdQualityInitListener iSAdQualityInitListener;
        int i = f57 + 17;
        int i2 = i % 128;
        f59 = i2;
        if ((i % 2 != 0 ? 'N' : 'P') != 'P') {
            iSAdQualityInitListener = this.f64;
            int i3 = 98 / 0;
        } else {
            iSAdQualityInitListener = this.f64;
        }
        int i4 = i2 + 49;
        f57 = i4 % 128;
        int i5 = i4 % 2;
        return iSAdQualityInitListener;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m63(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (h.ﾒ) {
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            int i4 = iArr[3];
            char[] cArr = new char[i2];
            System.arraycopy(f58, i, cArr, 0, i2);
            if (bArr != null) {
                char[] cArr2 = new char[i2];
                h.ﾇ = 0;
                char c = 0;
                while (true) {
                    int i5 = h.ﾇ;
                    if (i5 >= i2) {
                        break;
                    }
                    if (bArr[i5] == 1) {
                        cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                    } else {
                        cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                    }
                    c = cArr2[i5];
                    h.ﾇ = i5 + 1;
                }
                cArr = cArr2;
            }
            if (i4 > 0) {
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr, 0, cArr3, 0, i2);
                int i6 = i2 - i4;
                System.arraycopy(cArr3, 0, cArr, i6, i4);
                System.arraycopy(cArr3, i4, cArr, 0, i6);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                h.ﾇ = 0;
                while (true) {
                    int i7 = h.ﾇ;
                    if (i7 >= i2) {
                        break;
                    }
                    cArr4[i7] = cArr[(i2 - i7) - 1];
                    h.ﾇ = i7 + 1;
                }
                cArr = cArr4;
            }
            if (i3 > 0) {
                h.ﾇ = 0;
                while (true) {
                    int i8 = h.ﾇ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr[i8] = (char) (cArr[i8] - iArr[2]);
                    h.ﾇ = i8 + 1;
                }
            }
            str2 = new String(cArr);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private cn m70(Context context, String str, bg bgVar) {
        int i = f57;
        int i2 = i + 61;
        f59 = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 27 : 'D') == 27) {
            throw null;
        }
        if (str == null) {
            int i3 = i + 95;
            f59 = i3 % 128;
            if ((i3 % 2 != 0 ? ')' : ']') != ')') {
                return null;
            }
            throw null;
        }
        cn cnVar = new cn(context, new dj(str, this.f69), this.f62, this.f65, bgVar);
        int i4 = f59 + 85;
        f57 = i4 % 128;
        if (i4 % 2 != 0) {
            return cnVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m105(final cn cnVar, final String str) {
        final String str2 = cnVar.ﾒ();
        s.ｋ(new bb.1(this.f67, str2, ba.c.ﾇ));
        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.4

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f129 = 0;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f130 = 1;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static char[] f132 = {'l', 207, 'x', 243, 251, 247, 238, 244, 245, 241, 'F', 136, 131, 138, 144, 143, '~', 'v', 134, 134, 131, 133, 138, 'y', 'x', 141};

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static int f131 = 22;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void m140(Throwable th) {
                s.ｋ(new bb.3(ax.m80(ax.this), str2, ba.b.ﺙ));
                String strIntern = m138(false, new int[]{10, 16, 31, 13}, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001").intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m139(ExpandableListView.getPackedPositionType(0L) + 10, 30 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), Drawable.resolveOpacity(0, 0) + 121, "\u0011\u0006\u000b\u0006ﾽ\u000f\f\u000f\u000f￢ﾽ\u000f\f\u0011\u0000\u0002\u000b\u000b\f\u0000ﾽ\u0004\u000b\u0006\u0017\u0006\t\ufffe\u0006", true).intern());
                sb.append(str2);
                kb.ﾒ(strIntern, sb.toString(), th, true, true, true);
                int i = f129 + 97;
                f130 = i % 128;
                int i2 = i % 2;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static String m139(int i, int i2, int i3, String str3, boolean z) {
                String str4;
                Object charArray = str3;
                if (str3 != null) {
                    charArray = str3.toCharArray();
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
                        cArr2[i5] = (char) (cArr2[i5] - f131);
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
                    str4 = new String(cArr2);
                }
                return str4;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m141() throws Exception {
                int i = f130 + 47;
                f129 = i % 128;
                int i2 = i % 2;
                JSONObject jSONObjectM83 = ax.m83(ax.this, cnVar);
                jSONObjectM83.put(m138(true, new int[]{0, 2, 97, 0}, "\u0001\u0001").intern(), true);
                ax.m53(ax.this).put(cnVar.ﾒ(), jSONObjectM83);
                String str3 = cnVar.ﮐ();
                if (m138(false, new int[]{2, 8, 173, 0}, "\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001").intern().equals(str3)) {
                    String strIntern = m138(false, new int[]{10, 16, 31, 13}, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001").intern();
                    StringBuilder sb = new StringBuilder();
                    sb.append(cnVar.ﻛ());
                    sb.append(m139(View.combineMeasuredStates(0, 0) + 6, 22 - (ViewConfiguration.getJumpTapTimeout() >> 16), 117 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\u0014\u0002\u0003\r\u0006\u0005\uffc1\u0004\u0010\u000f\u000f\u0006\u0004\u0015\u0010\u0013\uffc1\n\u0014\uffc1\u0005\n", false).intern());
                    n.ﾒ(strIntern, sb.toString());
                    s.ｋ(new bb.1(ax.m80(ax.this), str2, ba.c.ﻛ));
                } else if (ax.m68(ax.this, str2)) {
                    String strIntern2 = m138(false, new int[]{10, 16, 31, 13}, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001").intern();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(cnVar.ﻛ());
                    sb2.append(m139((ViewConfiguration.getLongPressTimeout() >> 16) + 14, 39 - (ViewConfiguration.getScrollBarSize() >> 8), 117 - KeyEvent.normalizeMetaState(0), "\u0013\u0010\u000e\uffc1\u0015\t\u0006\uffc1\u0014\u0006\u0013\u0017\u0006\u0013\uffc1\u0004\u0010\u000f\u000f\u0006\u0004\u0015\u0010\u0013\uffc1\u0018\u0002\u0014\uffc1\u0005\n\u0014\u0002\u0003\r\u0006\u0005\uffc1\u0007", false).intern());
                    n.ﾒ(strIntern2, sb2.toString());
                    s.ｋ(new bb.1(ax.m80(ax.this), str2, ba.c.ﻛ));
                    jSONObjectM83.put(m139(3 - KeyEvent.keyCodeFromString(""), 3 - (ViewConfiguration.getJumpTapTimeout() >> 16), 126 - TextUtils.getTrimmedLength(""), "\u000b\ufffb￼", true).intern(), true);
                } else if (ax.m89(cnVar, str3)) {
                    s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.4.3

                        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                        private static int f137 = 0;

                        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                        private static int f138 = 1;

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        private static char f139 = 26239;

                        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                        private static char f140 = 54340;

                        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                        private static char f141 = 38473;

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        private static char f142 = 41735;

                        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                        private static String m142(String str4, int i3) {
                            String str5;
                            Object charArray = str4;
                            if (str4 != null) {
                                charArray = str4.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            synchronized (m.ﾒ) {
                                char[] cArr2 = new char[cArr.length];
                                m.ﾇ = 0;
                                char[] cArr3 = new char[2];
                                while (true) {
                                    int i4 = m.ﾇ;
                                    if (i4 < cArr.length) {
                                        cArr3[0] = cArr[i4];
                                        cArr3[1] = cArr[i4 + 1];
                                        int i5 = 58224;
                                        for (int i6 = 0; i6 < 16; i6++) {
                                            char c = cArr3[1];
                                            char c2 = cArr3[0];
                                            char c3 = (char) (c - (((c2 + i5) ^ ((c2 << 4) + f142)) ^ ((c2 >>> 5) + f140)));
                                            cArr3[1] = c3;
                                            cArr3[0] = (char) (c2 - (((c3 >>> 5) + f139) ^ ((c3 + i5) ^ ((c3 << 4) + f141))));
                                            i5 -= 40503;
                                        }
                                        int i7 = m.ﾇ;
                                        cArr2[i7] = cArr3[0];
                                        cArr2[i7 + 1] = cArr3[1];
                                        m.ﾇ = i7 + 2;
                                    } else {
                                        str5 = new String(cArr2, 0, i3);
                                    }
                                }
                            }
                            return str5;
                        }

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        public final void m143(Throwable th) {
                            try {
                                ((JSONObject) ax.m53(ax.this).get(cnVar.ﾒ())).put(m142("\ue0fbⅠ⊡ꇃ", (ViewConfiguration.getJumpTapTimeout() >> 16) + 4).intern(), false);
                                int i3 = f138 + 7;
                                f137 = i3 % 128;
                                int i4 = i3 % 2;
                            } catch (JSONException e) {
                                n.ﻛ(m142("簄햍仯ᕕ輸\uf194ࢅ酒흸▌㝬칆薸졲Ⱅ爜", 15 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern(), m142("蓛곊麹놃ꖴ굂겊씄캊浴\ue0fbⅠ\uea5b\uea75\ue0fbⅠ⊡ꇃ觍硳ᙧ\ue55e夓셈仯ᕕ輸\uf194ࢅ酒ꖴ굂䶸\u16fcﺩ님\uee71\udc52럩륮\u07beႠ䲆ᡆ", '\\' - AndroidCharacter.getMirror('0')).intern(), e);
                            }
                            s.ｋ(new bb.3(ax.m80(ax.this), str2, ba.b.ｋ));
                            String strIntern3 = m142("簄햍仯ᕕ輸\uf194ࢅ酒흸▌㝬칆薸졲Ⱅ爜", 16 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(m142("蓛곊麹놃ꖴ굂\ue0fbⅠ⊡ꇃ⏄鈺ે斋⋡䆖⟧綂\uf2ee苆", TextUtils.getOffsetBefore("", 0) + 19).intern());
                            sb3.append(cnVar.ﻛ());
                            sb3.append(m142("\ue6be㔃䲆ᡆ賚튛욀\u05fc漍ᬔ", 10 - KeyEvent.getDeadChar(0, 0)).intern());
                            kb.ﾒ(strIntern3, sb3.toString(), th, true, true, true);
                            String strIntern4 = m142("洋\ue506旁䁚ঢ璘⊡ꇃ盺☯茷\ue98d", 12 - TextUtils.getCapsMode("", 0, 0)).intern();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(m142("覩࿇煮诿\ue6c6\uf37f漍ᬔ\uf5d6껚\udd47㮜젴뿣Ꮌꎯ쏤㚄ⴉ❿䞱ᠢ뎭\ue9d9\ue0fbⅠ⊡ꇃ⏄鈺ે斋⋡䆖⟧綂\uab6dᠱ鯽․钳\u19cb㯮聦ે斋㒫蘥ᔪ뤂茷\ue98d\uf2ee苆", 53 - TextUtils.getOffsetBefore("", 0)).intern());
                            sb4.append(cnVar.ﻛ());
                            sb4.append(m142("\ue6be㔃䲆ᡆ賚튛욀\u05fc漍ᬔㇳ\udad1", 11 - (ViewConfiguration.getTouchSlop() >> 8)).intern());
                            n.ﻐ(strIntern4, sb4.toString());
                            int i5 = f137 + 125;
                            f138 = i5 % 128;
                            if ((i5 % 2 == 0 ? ')' : '\r') != ')') {
                            } else {
                                throw null;
                            }
                        }

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m144() {
                            cnVar.ﾇ();
                            s.ｋ(new bb.1(ax.m80(ax.this), str2, ba.c.ﾒ));
                            String strIntern3 = m142("簄햍仯ᕕ輸\uf194ࢅ酒흸▌㝬칆薸졲Ⱅ爜", Color.argb(0, 0, 0, 0) + 16).intern();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(cnVar.ﻛ());
                            sb3.append(m142("\ue6be㔃䲆ᡆ賚튛욀\u05fc漍ᬔ惿䜴첨諅镫뷈\ud8ab쉸\uf7b1∗ꖽ㔍\uf4f2ꖊ\ue0fbⅠ⊡ꇃ⏄鈺ે斋陆䇐奫뙃", 35 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
                            n.ﾒ(strIntern3, sb3.toString());
                            int i3 = f137 + 121;
                            f138 = i3 % 128;
                            if (i3 % 2 != 0) {
                                return;
                            }
                            int i4 = 36 / 0;
                        }
                    });
                    ax.m98(ax.this).add(cnVar);
                } else {
                    jSONObjectM83.put(m139(-((byte) KeyEvent.getModifierMetaStateMask()), 3 - (Process.myPid() >> 22), 138 - (ViewConfiguration.getDoubleTapTimeout() >> 16), "\uffff\uffff\u0002", true).intern(), false);
                    s.ｋ(new bb.3(ax.m80(ax.this), str2, ba.b.ﾇ));
                    String strIntern3 = m138(false, new int[]{10, 16, 31, 13}, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001").intern();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str);
                    sb3.append(m139(8 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 19 - Color.red(0), View.MeasureSpec.getMode(0) + 117, "\u0011\u0016\u0014\uffc1\u0015\u0010\u000f\uffc1\u0015\u0006\u001a\uffc1ￍ\u0005\u0006\u0015\u0013\u0010\u0011", true).intern());
                    kb.ﾒ(strIntern3, sb3.toString(), null, true, true, true);
                    ISAdQualityInitListener iSAdQualityInitListenerM108 = ax.this.m108();
                    ISAdQualityInitError iSAdQualityInitError = ISAdQualityInitError.AD_NETWORK_VERSION_NOT_SUPPORTED_YET;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(cnVar.ﻛ());
                    sb4.append(m139(ExpandableListView.getPackedPositionChild(0L) + 3, (ViewConfiguration.getTouchSlop() >> 8) + 13, 106 - (KeyEvent.getMaxKeyCode() >> 16), "\u001aￌￌ\uffff\ufff0\ufff7ￌ\"\u0011\u001e\u001f\u0015\u001b", false).intern());
                    sb4.append(cnVar.ﮐ());
                    sb4.append(m139(TextUtils.indexOf((CharSequence) "", '0', 0) + 35, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 38, TextUtils.indexOf("", "") + 117, "\u0006\u000f\u000f\u0010\u0004\uffc1\u0006\t\u0015\uffc1\u001a\u0003\uffc1\u0005\u0006\u0015\u0013\u0010\u0011\u0011\u0016\u0014\uffc1\u0015\u0006\u001a\uffc1\u0015\u0010\u000f\uffc1\u0014\n\uffc1\u0013\u0010\u0015\u0004", true).intern());
                    iSAdQualityInitListenerM108.adQualitySdkInitFailed(iSAdQualityInitError, sb4.toString());
                }
                jSONObjectM83.remove(m138(true, new int[]{0, 2, 97, 0}, "\u0001\u0001").intern());
                int i3 = f130 + 29;
                f129 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m138(boolean z, int[] iArr, String str3) throws UnsupportedEncodingException {
                String str4;
                Object bytes = str3;
                if (str3 != null) {
                    bytes = str3.getBytes("ISO-8859-1");
                }
                byte[] bArr = (byte[]) bytes;
                synchronized (h.ﾒ) {
                    int i = iArr[0];
                    int i2 = iArr[1];
                    int i3 = iArr[2];
                    int i4 = iArr[3];
                    char[] cArr = new char[i2];
                    System.arraycopy(f132, i, cArr, 0, i2);
                    if (bArr != null) {
                        char[] cArr2 = new char[i2];
                        h.ﾇ = 0;
                        char c = 0;
                        while (true) {
                            int i5 = h.ﾇ;
                            if (i5 >= i2) {
                                break;
                            }
                            if (bArr[i5] == 1) {
                                cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                            } else {
                                cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                            }
                            c = cArr2[i5];
                            h.ﾇ = i5 + 1;
                        }
                        cArr = cArr2;
                    }
                    if (i4 > 0) {
                        char[] cArr3 = new char[i2];
                        System.arraycopy(cArr, 0, cArr3, 0, i2);
                        int i6 = i2 - i4;
                        System.arraycopy(cArr3, 0, cArr, i6, i4);
                        System.arraycopy(cArr3, i4, cArr, 0, i6);
                    }
                    if (z) {
                        char[] cArr4 = new char[i2];
                        h.ﾇ = 0;
                        while (true) {
                            int i7 = h.ﾇ;
                            if (i7 >= i2) {
                                break;
                            }
                            cArr4[i7] = cArr[(i2 - i7) - 1];
                            h.ﾇ = i7 + 1;
                        }
                        cArr = cArr4;
                    }
                    if (i3 > 0) {
                        h.ﾇ = 0;
                        while (true) {
                            int i8 = h.ﾇ;
                            if (i8 >= i2) {
                                break;
                            }
                            cArr[i8] = (char) (cArr[i8] - iArr[2]);
                            h.ﾇ = i8 + 1;
                        }
                    }
                    str4 = new String(cArr);
                }
                return str4;
            }
        });
        int i = f57 + 97;
        f59 = i % 128;
        if ((i % 2 != 0 ? (char) 14 : '&') == '&') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean m90(String str) {
        if (!(!this.f68.containsKey(str))) {
            int i = f59 + 71;
            f57 = i % 128;
            if (i % 2 == 0) {
                this.f68.get(str).ﾒ(this.f66);
                throw null;
            }
            if (!(!this.f68.get(str).ﾒ(this.f66))) {
                int i2 = f59;
                int i3 = i2 + 29;
                f57 = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 121;
                f57 = i5 % 128;
                if (i5 % 2 != 0) {
                    return true;
                }
                throw null;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m92(String str, int i) {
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
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f55)) ^ ((c2 >>> 5) + f56)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f61) ^ ((c3 + i3) ^ ((c3 << 4) + f60))));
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
    private static JSONObject m84(Map<String, JSONObject> map) throws JSONException {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        JSONObject jSONObjectJsonObjectInit2 = IronSourceVideoBridge.jsonObjectInit();
        Iterator it = new HashSet(map.keySet()).iterator();
        while (true) {
            if ((it.hasNext() ? 'I' : (char) 4) != 4) {
                int i = f57 + 31;
                f59 = i % 128;
                if (i % 2 == 0) {
                    String str = (String) it.next();
                    jSONObjectJsonObjectInit2.put(str.toLowerCase(), map.get(str));
                } else {
                    String str2 = (String) it.next();
                    jSONObjectJsonObjectInit2.put(str2.toLowerCase(), map.get(str2));
                    int i2 = 19 / 0;
                }
            } else {
                jSONObjectJsonObjectInit.put(m92("\uea89捇㛮¥", ExpandableListView.getPackedPositionChild(0L) + 5).intern(), jSONObjectJsonObjectInit2);
                return jSONObjectJsonObjectInit;
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m101(Context context, String str, String str2, List<gi> list, it itVar) {
        int i = f57 + 63;
        f59 = i % 128;
        int i2 = i % 2;
        Iterator<gi> it = list.iterator();
        int i3 = f57 + 27;
        f59 = i3 % 128;
        int i4 = i3 % 2;
        while (true) {
            if (!it.hasNext()) {
                return;
            }
            int i5 = f59 + 69;
            f57 = i5 % 128;
            int i6 = i5 % 2;
            m100(context, str, str2, it.next(), itVar);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m75(final Context context, final String str, final String str2, final gi giVar, final cn cnVar, final boolean z, final bg bgVar, final it itVar) {
        s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.9

            /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
            private static char f170 = 0;

            /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
            private static int f171 = -816930986;

            /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
            private static int f172 = 1;

            /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
            private static int f173;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static long f174;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static String m152(int i, char c, String str3, String str4, String str5) {
                String str6;
                Object charArray = str5;
                if (str5 != null) {
                    charArray = str5.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                Object charArray2 = str4;
                if (str4 != null) {
                    charArray2 = str4.toCharArray();
                }
                char[] cArr2 = (char[]) charArray2;
                Object charArray3 = str3;
                if (str3 != null) {
                    charArray3 = str3.toCharArray();
                }
                char[] cArr3 = (char[]) charArray3;
                synchronized (j.ﾒ) {
                    char[] cArr4 = (char[]) cArr3.clone();
                    char[] cArr5 = (char[]) cArr.clone();
                    cArr4[0] = (char) (c ^ cArr4[0]);
                    cArr5[2] = (char) (cArr5[2] + ((char) i));
                    int length = cArr2.length;
                    char[] cArr6 = new char[length];
                    j.ﻐ = 0;
                    while (true) {
                        int i2 = j.ﻐ;
                        if (i2 < length) {
                            int i3 = (i2 + 2) % 4;
                            int i4 = (i2 + 3) % 4;
                            int i5 = cArr4[i2 % 4] * 32718;
                            char c2 = cArr5[i3];
                            char c3 = (char) ((i5 + c2) % 65535);
                            j.ｋ = c3;
                            cArr5[i4] = (char) (((cArr4[i4] * 32718) + c2) / 65535);
                            cArr4[i4] = c3;
                            int i6 = j.ﻐ;
                            cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f174) ^ ((long) f171)) ^ ((long) f170));
                            j.ﻐ = i6 + 1;
                        } else {
                            str6 = new String(cArr6);
                        }
                    }
                }
                return str6;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m153() {
                String strIntern;
                it itVar2;
                if ((cnVar == null) || ax.m57(ax.this).contains(giVar)) {
                    return;
                }
                s.ｋ(new bb.2(ax.m80(ax.this), str2, cnVar, z));
                if (!cnVar.ﮉ() && (itVar2 = itVar) != null) {
                    s.ﾒ(itVar2);
                }
                if (!ax.m88(cnVar)) {
                    s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.9.4

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        private static int f184 = 0;

                        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                        private static char[] f185 = {'9', 'j', 'k', '9', 'n', 'l', 'n', 'G', ' ', 'I', 'k', 'g', 'E', 'K', 'm', 'k', 16, 'G', 'n', 'l', 'n', 'r', 'k', 'm', 'K', 'E', 'g', 'k', 'I', '@', 'f', 'l', 'n', 'o', 'a', '9', 'I', 'l', 'k', 'm', 'o', 's', 'k', 'k', 'I', 24, 'W', 128, 'Y', 'W', 'y', '~', '~', '{', 'D', 136, 143, 149, 148, 131, '{', 139, 139, 136, 138, 143, '~', '}', 146, 146};

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        private static int f186 = 1;

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static String m154(boolean z2, int[] iArr, String str3) throws UnsupportedEncodingException {
                            String str4;
                            Object bytes = str3;
                            if (str3 != null) {
                                bytes = str3.getBytes("ISO-8859-1");
                            }
                            byte[] bArr = (byte[]) bytes;
                            synchronized (h.ﾒ) {
                                int i = iArr[0];
                                int i2 = iArr[1];
                                int i3 = iArr[2];
                                int i4 = iArr[3];
                                char[] cArr = new char[i2];
                                System.arraycopy(f185, i, cArr, 0, i2);
                                if (bArr != null) {
                                    char[] cArr2 = new char[i2];
                                    h.ﾇ = 0;
                                    char c = 0;
                                    while (true) {
                                        int i5 = h.ﾇ;
                                        if (i5 >= i2) {
                                            break;
                                        }
                                        if (bArr[i5] == 1) {
                                            cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                                        } else {
                                            cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                                        }
                                        c = cArr2[i5];
                                        h.ﾇ = i5 + 1;
                                    }
                                    cArr = cArr2;
                                }
                                if (i4 > 0) {
                                    char[] cArr3 = new char[i2];
                                    System.arraycopy(cArr, 0, cArr3, 0, i2);
                                    int i6 = i2 - i4;
                                    System.arraycopy(cArr3, 0, cArr, i6, i4);
                                    System.arraycopy(cArr3, i4, cArr, 0, i6);
                                }
                                if (z2) {
                                    char[] cArr4 = new char[i2];
                                    h.ﾇ = 0;
                                    while (true) {
                                        int i7 = h.ﾇ;
                                        if (i7 >= i2) {
                                            break;
                                        }
                                        cArr4[i7] = cArr[(i2 - i7) - 1];
                                        h.ﾇ = i7 + 1;
                                    }
                                    cArr = cArr4;
                                }
                                if (i3 > 0) {
                                    h.ﾇ = 0;
                                    while (true) {
                                        int i8 = h.ﾇ;
                                        if (i8 >= i2) {
                                            break;
                                        }
                                        cArr[i8] = (char) (cArr[i8] - iArr[2]);
                                        h.ﾇ = i8 + 1;
                                    }
                                }
                                str4 = new String(cArr);
                            }
                            return str4;
                        }

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m155() {
                            int i = f184 + 49;
                            f186 = i % 128;
                            int i2 = i % 2;
                            if (!ax.m64(ax.this).containsKey(cnVar.ﾒ())) {
                                s.ｋ(new bb.3(ax.m80(ax.this), cnVar.ﾒ(), ba.b.ﾒ));
                                AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                                JSONObject jSONObjectM83 = ax.m83(ax.this, cnVar);
                                try {
                                    jSONObjectM83.put(m154(false, new int[]{0, 3, 0, 1}, "\u0001\u0000\u0001").intern(), false);
                                } catch (JSONException unused) {
                                }
                                ax.m53(ax.this).put(cnVar.ﾒ(), jSONObjectM83);
                                String str3 = ax.m80(ax.this).ﻛ(cnVar.ﾒ());
                                ax.m64(ax.this).put(cnVar.ﾒ(), str3);
                                ISAdQualityInitListener iSAdQualityInitListenerM108 = ax.this.m108();
                                ISAdQualityInitError iSAdQualityInitError = ISAdQualityInitError.AD_NETWORK_SDK_REQUIRES_NEWER_AD_QUALITY_SDK;
                                StringBuilder sb = new StringBuilder();
                                sb.append(cnVar.ﻛ());
                                sb.append(m154(false, new int[]{3, 13, 0, 5}, "\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001").intern());
                                sb.append(cnVar.ﮐ());
                                sb.append(m154(true, new int[]{16, 29, 0, 0}, "\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000").intern());
                                sb.append(cnVar.ﻏ());
                                sb.append(m154(false, new int[]{45, 9, 16, 0}, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001").intern());
                                iSAdQualityInitListenerM108.adQualitySdkInitFailed(iSAdQualityInitError, sb.toString());
                                kb.ﾒ(m154(false, new int[]{54, 16, 36, 12}, "\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000").intern(), str3, null, true, true, true);
                                int i3 = f186 + 111;
                                f184 = i3 % 128;
                                int i4 = i3 % 2;
                            }
                            int i5 = f186 + 101;
                            f184 = i5 % 128;
                            int i6 = i5 % 2;
                        }
                    });
                    return;
                }
                String strIntern2 = m152(ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (char) (52796 - (Process.myPid() >> 22)), "᪅\u2e64㲴࿎", "섄邽㉡淋腶딪㠥挔ᅯ\udc3a䴕탿鷏㩿ꭊ䫗", "\u0000\u0000\u0000\u0000").intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m152(383071107 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 22017), "芯픳Ė퉖", "貫いꭒм軐憐옋뵍\uefe5훖ᔎ䊢\ud9e0", "\u0000\u0000\u0000\u0000").intern());
                sb.append(str);
                sb.append(m152(TextUtils.lastIndexOf("", '0', 0, 0) + 1, (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 34184), "鲮쯃蠉礪", "뱔ऒꆅ֛ꝥ湮﯃ꘌ㯤࢞쑭䳢훹뙲쯄矂熥┻", "\u0000\u0000\u0000\u0000").intern());
                if ((z ? 'I' : (char) 1) != 1) {
                    strIntern = m152(ViewConfiguration.getFadingEdgeLength() >> 16, (char) KeyEvent.normalizeMetaState(0), "撲\ue663䖺ػ", "\u18ff槿⧷⁌\uf5ae牑樘弯", "\u0000\u0000\u0000\u0000").intern();
                } else {
                    strIntern = m152((ViewConfiguration.getDoubleTapTimeout() >> 16) - 865976641, (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), "뾀戾擌\uf140", "ꠤ\ue651紦\ue238ꛌ筘铉␜误", "\u0000\u0000\u0000\u0000").intern();
                    int i = f172 + 99;
                    f173 = i % 128;
                    int i2 = i % 2;
                }
                sb.append(strIntern);
                cq.ﾇ(strIntern2, sb.toString());
                bgVar.ｋ();
                if (cnVar.ﮉ()) {
                    int i3 = f173 + 103;
                    f172 = i3 % 128;
                    int i4 = i3 % 2;
                    it itVar3 = itVar;
                    if (itVar3 != null) {
                        s.ﾒ(itVar3);
                    }
                }
                if (r.ﻛ().ｋ()) {
                    return;
                }
                int i5 = f172 + 59;
                f173 = i5 % 128;
                int i6 = i5 % 2;
                ax.m87(ax.this, cnVar, str);
                if (ax.m68(ax.this, cnVar.ﾒ())) {
                    return;
                }
                int i7 = f173 + 111;
                f172 = i7 % 128;
                if (i7 % 2 != 0) {
                    ax.m57(ax.this).add(giVar);
                } else {
                    ax.m57(ax.this).add(giVar);
                    int i8 = 93 / 0;
                }
            }
        });
        int i = f57 + 87;
        f59 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static JSONObject m72(cn cnVar) {
        int i = f57 + 125;
        f59 = i % 128;
        int i2 = i % 2;
        JSONObject jSONObjectM73 = m73(cnVar.ﮐ());
        try {
            jSONObjectM73.put(ik.ᖭ, cnVar.ﻐ());
        } catch (JSONException e) {
            n.ﻛ(m63(false, new int[]{51, 16, 162, 0}, "\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001").intern(), m92("餃ꤟ랝騟ࡪ셥补ኧ葜⭁鹙縔ꥵ㉙욚\uf8a8쒄䱼\uf77e㋽⻰띺鱖㳞\uf6e7뻖햶ﭛ\uf14f\uf69e쒄䱼⸽ఫ腬랠\udb86著", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 36).intern(), e);
        }
        int i3 = f57 + 87;
        f59 = i3 % 128;
        if ((i3 % 2 != 0 ? 'Z' : 'Q') == 'Q') {
            return jSONObjectM73;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m74() {
        ArrayList<cn> arrayList = new ArrayList();
        Iterator<cn> it = m50().iterator();
        while (it.hasNext()) {
            int i = f59 + 41;
            f57 = i % 128;
            if ((i % 2 == 0 ? '9' : ' ') != '9') {
                cn next = it.next();
                if (m90(next.ﾒ())) {
                    arrayList.add(next);
                    int i2 = f59 + 27;
                    f57 = i2 % 128;
                    int i3 = i2 % 2;
                }
                int i4 = f59 + 23;
                f57 = i4 % 128;
                int i5 = i4 % 2;
            } else {
                m90(it.next().ﾒ());
                throw null;
            }
        }
        for (final cn cnVar : arrayList) {
            String strIntern = m63(false, new int[]{51, 16, 162, 0}, "\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m63(false, new int[]{107, 10, 19, 10}, "\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001").intern());
            sb.append(cnVar.ﻛ());
            sb.append(m92("욚\uf8a8쒄䱼\uf77e㋽⻰띺鱖㳞", Gravity.getAbsoluteGravity(0, 0) + 10).intern());
            n.ﻛ(strIntern, sb.toString());
            String str = cnVar.ﾒ();
            m106(str, m61().get(str));
            s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.6
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m149() {
                    cnVar.ｋ();
                }
            });
            m52().remove(cnVar);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m100(final Context context, final String str, final String str2, final gi giVar, final it itVar) {
        jb.e eVar = giVar.ﾒ();
        final bg bgVar = giVar.ﾇ();
        m79(str2, bgVar);
        s.ｋ(new bb.1(this.f67, str2, ba.c.ｋ));
        final String str3 = this.f63.ﻐ(eVar, new ip() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.8
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void m151(String str4) {
                ax.m102(ax.this, context, str, str2, giVar, ax.m91(ax.this, context, str4, bgVar), false, bgVar, itVar);
            }
        });
        s.ﻛ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.7
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m150() {
                ax.m102(ax.this, context, str, str2, giVar, ax.m91(ax.this, context, str3, bgVar), true, bgVar, itVar);
            }
        }, m56());
        int i = f57 + 53;
        f59 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m107(cn cnVar) {
        int i = f57 + 95;
        f59 = i % 128;
        if ((i % 2 != 0 ? '9' : '5') != '9') {
            String str = cnVar.ﻏ();
            if (str == null || kd.ﾇ(IronSourceAdQuality.getSDKVersion(), str) >= 0) {
                return true;
            }
            int i2 = f57 + 101;
            f59 = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        cnVar.ﻏ();
        try {
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m79(String str, bg bgVar) {
        if (!(bgVar == null)) {
            int i = f59 + 9;
            f57 = i % 128;
            int i2 = i % 2;
            m61().put(str, m73(bgVar.ﻐ()));
        }
        int i3 = f57 + 101;
        f59 = i3 % 128;
        if (i3 % 2 == 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static JSONObject m73(String str) {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            jSONObjectJsonObjectInit.put(ik.ᖩ, str);
        } catch (JSONException e) {
            n.ﻛ(m63(false, new int[]{51, 16, 162, 0}, "\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001").intern(), m92("餃ꤟ랝騟ࡪ셥补ኧ葜⭁鹙縔ꥵ㉙욚\uf8a8쒄䱼\uf77e㋽⻰띺鱖㳞\uf6e7뻖햶ﭛ\uf14f\uf69e쒄䱼⸽ఫ腬랠\udb86著", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 37).intern(), e);
        }
        int i = f57 + 73;
        f59 = i % 128;
        if (i % 2 == 0) {
            return jSONObjectJsonObjectInit;
        }
        int i2 = 20 / 0;
        return jSONObjectJsonObjectInit;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m111(String str, List<Object> list) {
        int i = f59 + 77;
        f57 = i % 128;
        int i2 = i % 2;
        Iterator<cn> it = m50().iterator();
        int i3 = f59 + 3;
        f57 = i3 % 128;
        int i4 = i3 % 2;
        while (true) {
            if (!(it.hasNext())) {
                return;
            } else {
                it.next().ﻛ(str, list);
            }
        }
    }
}
