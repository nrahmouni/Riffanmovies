package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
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
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class cp {

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private static int f248 = 0;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static int f249 = 1;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static char f250 = 32023;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static char f251 = 35948;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static char f252 = 24829;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static long f253 = -2487500438217411902L;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static char f254 = 3666;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private jf f255 = null;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private cn f256;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private jm f257;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private JSONObject f258;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private y f259;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private hs f260;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ch f261;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private de f262;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private bg f263;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private dr f264;

    public class a<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cp$a$1, reason: invalid class name */
        public class AnonymousClass1 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f340;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private /* synthetic */ p f341;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ Object f342;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ Object f343;

            public AnonymousClass1(p pVar, JSONObject jSONObject, Object obj, Object obj2) {
                this.f341 = pVar;
                this.f340 = jSONObject;
                this.f343 = obj;
                this.f342 = obj2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m785() {
                this.f341.ﻛ(this.f340, this.f343, this.f342);
            }
        }
    }

    public class b<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cp$b$3, reason: invalid class name */
        public class AnonymousClass3 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ Object f344;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private /* synthetic */ Object f345;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f346;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ p f347;

            public AnonymousClass3(p pVar, JSONObject jSONObject, Object obj, Object obj2) {
                this.f347 = pVar;
                this.f346 = jSONObject;
                this.f345 = obj;
                this.f344 = obj2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m786() {
                this.f347.ﻐ(this.f346, this.f345, this.f344);
            }
        }
    }

    public class c<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cp$c$3, reason: invalid class name */
        public class AnonymousClass3 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ Object f348;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private /* synthetic */ Object f349;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private /* synthetic */ Object f350;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ p f351;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f352;

            public AnonymousClass3(p pVar, JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                this.f351 = pVar;
                this.f352 = jSONObject;
                this.f349 = obj;
                this.f350 = obj2;
                this.f348 = obj3;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m787() {
                this.f351.ﾒ(this.f352, this.f349, this.f350, this.f348);
            }
        }
    }

    public class d<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cp$d$3, reason: invalid class name */
        public class AnonymousClass3 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ Object f353;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private /* synthetic */ Object f354;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private /* synthetic */ Object f355;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f356;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ p f357;

            public AnonymousClass3(p pVar, JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                this.f357 = pVar;
                this.f356 = jSONObject;
                this.f353 = obj;
                this.f355 = obj2;
                this.f354 = obj3;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m788() {
                this.f357.ｋ(this.f356, this.f353, this.f355, this.f354);
            }
        }
    }

    public class e<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cp$e$5, reason: invalid class name */
        public class AnonymousClass5 extends it {

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private /* synthetic */ Object f358;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f359;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ Object f360;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ p f361;

            public AnonymousClass5(p pVar, JSONObject jSONObject, Object obj, Object obj2) {
                this.f361 = pVar;
                this.f359 = jSONObject;
                this.f360 = obj;
                this.f358 = obj2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m789() {
                this.f361.ｋ(this.f359, this.f360, this.f358);
            }
        }
    }

    public class f<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cp$f$1, reason: invalid class name */
        public class AnonymousClass1 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f362;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private /* synthetic */ Object f363;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ p f364;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ Object f365;

            public AnonymousClass1(p pVar, JSONObject jSONObject, Object obj, Object obj2) {
                this.f364 = pVar;
                this.f362 = jSONObject;
                this.f365 = obj;
                this.f363 = obj2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m790() {
                this.f364.ﾇ(this.f362, this.f365, this.f363);
            }
        }
    }

    public class g<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cp$g$5, reason: invalid class name */
        public class AnonymousClass5 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ Object f366;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f367;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ Object f368;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ p f369;

            public AnonymousClass5(p pVar, JSONObject jSONObject, Object obj, Object obj2) {
                this.f369 = pVar;
                this.f367 = jSONObject;
                this.f366 = obj;
                this.f368 = obj2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m791() {
                this.f369.ﾒ(this.f367, this.f366, this.f368);
            }
        }
    }

    public class j<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cp$j$3, reason: invalid class name */
        public class AnonymousClass3 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f370;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private /* synthetic */ p f371;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private /* synthetic */ Object f372;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ Object f373;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ Object f374;

            public AnonymousClass3(p pVar, JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                this.f371 = pVar;
                this.f370 = jSONObject;
                this.f373 = obj;
                this.f374 = obj2;
                this.f372 = obj3;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m792() {
                this.f371.ﾇ(this.f370, this.f373, this.f374, this.f372);
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ void m610(cp cpVar, String str, boolean z, boolean z2, List list) {
        int i = f248 + 81;
        f249 = i % 128;
        char c2 = i % 2 == 0 ? (char) 3 : '4';
        cpVar.m628(str, z, z2, list);
        if (c2 != 3) {
            return;
        }
        int i2 = 72 / 0;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ JSONObject m619(cp cpVar, Activity activity, Bundle bundle) {
        int i = f248 + 23;
        f249 = i % 128;
        int i2 = i % 2;
        JSONObject jSONObjectM618 = cpVar.m618(activity, bundle);
        int i3 = f249 + 101;
        f248 = i3 % 128;
        int i4 = i3 % 2;
        return jSONObjectM618;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m625(cp cpVar, io ioVar, boolean z) {
        int i = f249 + 109;
        f248 = i % 128;
        int i2 = i % 2;
        cpVar.m612(ioVar, z);
        int i3 = f248 + 75;
        f249 = i3 % 128;
        if ((i3 % 2 == 0 ? '^' : '>') != '^') {
            return;
        }
        int i4 = 17 / 0;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ dr m636(cp cpVar) {
        int i = f248 + 47;
        f249 = i % 128;
        char c2 = i % 2 == 0 ? 'T' : (char) 24;
        dr drVar = cpVar.f264;
        if (c2 != 'T') {
            return drVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final JSONObject m655() {
        int i = f249 + 121;
        int i2 = i % 128;
        f248 = i2;
        int i3 = i % 2;
        JSONObject jSONObject = this.f258;
        int i4 = i2 + 61;
        f249 = i4 % 128;
        if (i4 % 2 != 0) {
            return jSONObject;
        }
        int i5 = 2 / 0;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private jf m599() {
        jf jfVar = new jf() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                cp cpVar = cp.this;
                cpVar.m656(ik.Ὑ, cp.m619(cpVar, activity, null));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                cp cpVar = cp.this;
                cpVar.m656(ik.Ṿ, cp.m619(cpVar, activity, null));
            }
        };
        int i = f249 + 65;
        f248 = i % 128;
        if ((i % 2 != 0 ? '^' : (char) 0) != '^') {
            return jfVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private void m600() {
        int i = f249 + 27;
        f248 = i % 128;
        int i2 = i % 2;
        this.f259.ﻐ();
        int i3 = f248 + 123;
        f249 = i3 % 128;
        if ((i3 % 2 == 0 ? '8' : 'X') != '8') {
            return;
        }
        int i4 = 8 / 0;
    }

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private ch m601() {
        ch chVar = new ch() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.2
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void m762(final String str, final List<Object> list) {
                final boolean z = true;
                final boolean z2 = false;
                cp.m610(cp.this, str, true, false, list);
                cp.m625(cp.this, new io() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.2.5
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m763() {
                        cp.m610(cp.this, str, false, z2, list);
                    }
                }, false);
                cp.m625(cp.this, new io() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.2.5
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m763() {
                        cp.m610(cp.this, str, false, z, list);
                    }
                }, true);
            }
        };
        int i = f249 + 35;
        f248 = i % 128;
        int i2 = i % 2;
        return chVar;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private void m602() {
        int i = f249 + 101;
        f248 = i % 128;
        int i2 = i % 2;
        this.f259.ﾇ();
        int i3 = f248 + 79;
        f249 = i3 % 128;
        if ((i3 % 2 == 0 ? 'H' : '\r') != '\r') {
            int i4 = 30 / 0;
        }
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private void m603() {
        int i = f249 + 23;
        f248 = i % 128;
        int i2 = i % 2;
        this.f259.ｋ();
        int i3 = f248 + 53;
        f249 = i3 % 128;
        if (!(i3 % 2 == 0)) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private dl m604() {
        int i = f249 + 97;
        f248 = i % 128;
        if ((i % 2 != 0 ? '3' : '_') != '_') {
            m649().ﭸ();
            throw null;
        }
        dl dlVar = m649().ﭸ();
        int i2 = f248 + 53;
        f249 = i2 % 128;
        if (!(i2 % 2 == 0)) {
            return dlVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private void m605() {
        int i = f248 + 23;
        f249 = i % 128;
        int i2 = i % 2;
        Iterator it = m657().ｋ().iterator();
        while (true) {
            if (!(it.hasNext())) {
                int i3 = f248 + 51;
                f249 = i3 % 128;
                int i4 = i3 % 2;
                return;
            } else {
                dn dnVar = (dn) it.next();
                if (!(m630(dnVar) ? false : true)) {
                    int i5 = f248 + 5;
                    f249 = i5 % 128;
                    int i6 = i5 % 2;
                    m634(dnVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ boolean m614(Activity activity, List list) {
        int i = f248 + 73;
        f249 = i % 128;
        int i2 = i % 2;
        boolean zM622 = m622(activity, (List<String>) list);
        int i3 = f249 + 19;
        f248 = i3 % 128;
        int i4 = i3 % 2;
        return zM622;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m634(dn dnVar) {
        byte b2;
        int i = f248 + 47;
        f249 = i % 128;
        int i2 = i % 2;
        String str = dnVar.ﻛ();
        switch (str.hashCode()) {
            case -1825565413:
                b2 = !(str.equals(m639("둫麗嬹๓䀏ᘄ喃劉뇔\uf28cꕉ꼹듞\u0a58䑙梼ꘌ฿", TextUtils.getCapsMode("", 0, 0) + 17).intern())) ? (byte) -1 : (byte) 3;
                break;
            case -1655966961:
                b2 = (str.equals(m639("둫麗嬹๓䀏ᘄ喃劉", 7 - ImageFormat.getBitsPerPixel(0)).intern()) ? '`' : (char) 27) == 27 ? (byte) -1 : (byte) 0;
                break;
            case -787751952:
                b2 = !str.equals(m639("퓆웭熎杊䛡븀", ((byte) KeyEvent.getModifierMetaStateMask()) + 7).intern()) ? (byte) -1 : (byte) 2;
                break;
            case 3619493:
                b2 = !str.equals(m632("⭮⬘䟩ᢶ乧畂絗홖", ViewConfiguration.getTouchSlop() >> 8).intern()) ? (byte) -1 : (byte) 1;
                break;
            case 1144592183:
                b2 = (str.equals(m632("語諿\ue61eᝁ⣪풬犵냪䇹᮷➸䯗", ViewConfiguration.getMinimumFlingVelocity() >> 16).intern()) ? '1' : 'B') == 'B' ? (byte) -1 : (byte) 4;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            m611(dnVar);
            m626(m639("둫麗嬹๓䀏ᘄ喃劉", (ViewConfiguration.getWindowTouchSlop() >> 8) + 8).intern(), dnVar);
            return;
        }
        if (b2 == 1) {
            m640(dnVar);
            m626(m632("⭮⬘䟩ᢶ乧畂絗홖", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1).intern(), dnVar);
            return;
        }
        if (b2 == 2) {
            m621(dnVar);
            m626(m639("퓆웭熎杊䛡븀", 6 - TextUtils.getOffsetAfter("", 0)).intern(), dnVar);
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                return;
            }
            this.f257 = new jm(m606(m633((List<String>) dnVar.ﾇ())));
            return;
        }
        if (this.f255 != null) {
            return;
        }
        int i3 = f249 + 11;
        f248 = i3 % 128;
        if (i3 % 2 == 0) {
            this.f255 = m616(m633((List<String>) dnVar.ﾇ()));
            ji.ｋ().ﻛ(this.f255);
        } else {
            this.f255 = m616(m633((List<String>) dnVar.ﾇ()));
            ji.ｋ().ﻛ(this.f255);
            int i4 = 62 / 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034 */
    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public final void m643() {
        int i = f249 + 71;
        f248 = i % 128;
        if ((i % 2 != 0 ? 'P' : 'L') != 'P') {
            m600();
            m602();
            m603();
            if (this.f255 != null) {
                ji.ｋ().ﻐ(this.f255);
                this.f255 = null;
            }
        } else {
            m600();
            m602();
            m603();
            int i2 = 57 / 0;
            if (this.f255 != null) {
                ji.ｋ().ﻐ(this.f255);
                this.f255 = null;
            }
        }
        jm jmVar = this.f257;
        if (!(jmVar == null)) {
            jmVar.ﾇ();
            this.f257 = null;
        }
        this.f261 = null;
        int i3 = f248 + 105;
        f249 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final de m644() {
        int i = f249;
        int i2 = i + 49;
        f248 = i2 % 128;
        if (!(i2 % 2 == 0)) {
            throw null;
        }
        de deVar = this.f262;
        int i3 = i + 55;
        f248 = i3 % 128;
        if (i3 % 2 == 0) {
            return deVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final dr m645() {
        int i = f249;
        int i2 = i + 115;
        f248 = i2 % 128;
        int i3 = i2 % 2;
        dr drVar = this.f264;
        int i4 = i + 11;
        f248 = i4 % 128;
        if (i4 % 2 == 0) {
            return drVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final ch m646() {
        int i = f248 + 47;
        f249 = i % 128;
        if ((i % 2 == 0 ? 'A' : 'Y') == 'Y') {
            return this.f261;
        }
        int i2 = 96 / 0;
        return this.f261;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final String m647() {
        StringBuilder sb = new StringBuilder();
        sb.append(m649().ﻛ());
        sb.append(m639("셋웭", -TextUtils.lastIndexOf("", '0', 0)).intern());
        sb.append(m657().ﾒ());
        String string = sb.toString();
        int i = f248 + 5;
        f249 = i % 128;
        int i2 = i % 2;
        return string;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final bg m651() {
        int i = f248;
        int i2 = i + 3;
        f249 = i2 % 128;
        int i3 = i2 % 2;
        bg bgVar = this.f263;
        int i4 = i + 69;
        f249 = i4 % 128;
        if (!(i4 % 2 == 0)) {
            return bgVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Context m653() {
        int i = f248 + 27;
        f249 = i % 128;
        if (!(i % 2 != 0)) {
            m649().ﭴ();
            throw null;
        }
        Context context = m649().ﭴ();
        int i2 = f249 + 45;
        f248 = i2 % 128;
        int i3 = i2 % 2;
        return context;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m658(JSONObject jSONObject) {
        int i = f248 + 105;
        f249 = i % 128;
        int i2 = i % 2;
        this.f258 = kc.ﻐ(jSONObject, true);
        int i3 = f248 + 121;
        f249 = i3 % 128;
        if ((i3 % 2 == 0 ? '?' : '`') == '`') {
        } else {
            throw null;
        }
    }

    public cp(cn cnVar, de deVar, bg bgVar, hs hsVar, dr drVar) {
        this.f260 = hsVar;
        dr drVar2 = new dr(new HashMap(), drVar, true);
        this.f264 = drVar2;
        drVar2.ﻛ(m657().ﻐ());
        drVar.ﻐ(hsVar.ﾒ(), this);
        this.f262 = deVar;
        this.f263 = bgVar;
        this.f261 = m601();
        this.f256 = cnVar;
        this.f259 = new y();
        m627(m632("괋굙秥喈큮䭂ち䡇晷葊故덄㭗녞깯﹌챶\uea51鍱⥂脅❮쑂ᑡ婗偦ॅ彬潒赭牙", ViewConfiguration.getKeyRepeatDelay() >> 16).intern(), new ArrayList());
        m605();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private JSONObject m620(JSONObject jSONObject) {
        int i = f249 + 3;
        f248 = i % 128;
        int i2 = i % 2;
        JSONObject jSONObjectM648 = m648();
        kc.ﻐ(jSONObjectM648, jSONObject);
        int i3 = f248 + 43;
        f249 = i3 % 128;
        int i4 = i3 % 2;
        return jSONObjectM648;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final cn m649() {
        int i = f249 + 125;
        int i2 = i % 128;
        f248 = i2;
        int i3 = i % 2;
        cn cnVar = this.f256;
        int i4 = i2 + 39;
        f249 = i4 % 128;
        int i5 = i4 % 2;
        return cnVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final dt m654(String str) {
        int i = f248;
        int i2 = i + 113;
        f249 = i2 % 128;
        int i3 = i2 % 2;
        if ((str != null ? '2' : (char) 27) != 27) {
            return m657().ｋ(str);
        }
        int i4 = i + 101;
        f249 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final hs m657() {
        int i = f248;
        int i2 = i + 53;
        f249 = i2 % 128;
        int i3 = i2 % 2;
        hs hsVar = this.f260;
        int i4 = i + 51;
        f249 = i4 % 128;
        int i5 = i4 % 2;
        return hsVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m641(JSONObject jSONObject, l lVar, l lVar2, iq iqVar) {
        int i = f248 + 71;
        f249 = i % 128;
        if ((i % 2 == 0 ? (char) 2 : ':') != ':') {
            this.f259.ﾒ(jSONObject, m607(lVar, lVar2), m599(), iqVar);
            throw null;
        }
        this.f259.ﾒ(jSONObject, m607(lVar, lVar2), m599(), iqVar);
        int i2 = f248 + 37;
        f249 = i2 % 128;
        if ((i2 % 2 == 0 ? '(' : '.') != '.') {
            int i3 = 37 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m650(in inVar) {
        int i = f249 + 53;
        f248 = i % 128;
        int i2 = i % 2;
        this.f256.ﮌ().ｋ(inVar);
        int i3 = f249 + 67;
        f248 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m611(dn dnVar) {
        int i = f249 + 53;
        f248 = i % 128;
        iq iqVar = null;
        if ((i % 2 != 0 ? ')' : 'I') != ')') {
            JSONObject jSONObjectM624 = m624(dnVar.ﾒ());
            if (jSONObjectM624 != null) {
                int i2 = f249 + 33;
                f248 = i2 % 128;
                int i3 = i2 % 2;
                final String str = dnVar.ﺙ();
                if ((!TextUtils.isEmpty(str) ? (char) 17 : '[') != '[') {
                    int i4 = f248 + 113;
                    f249 = i4 % 128;
                    if ((i4 % 2 == 0 ? (char) 18 : 'U') == 'U') {
                        final dt dtVarM654 = m654(str);
                        if (dtVarM654 != null) {
                            iqVar = new iq() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.3

                                /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                                private static int f304 = 1;

                                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                                private static long f305 = 9123637211593282409L;

                                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                                private static int f306;

                                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                                public final List<WebView> m765(Object obj) {
                                    int i5 = f304 + 35;
                                    f306 = i5 % 128;
                                    int i6 = i5 % 2;
                                    try {
                                        List<WebView> list = (List) dtVarM654.ﾒ(cp.m636(cp.this), cp.this, Collections.singletonList(obj)).ﻐ();
                                        int i7 = f304 + 85;
                                        f306 = i7 % 128;
                                        if (i7 % 2 == 0) {
                                            return list;
                                        }
                                        throw null;
                                    } catch (Exception unused) {
                                        String strIntern = m764("\uf109\uf15b\uda3a䤶驶볉廟\ue48b볙ꡞ죾奤樍柮纠ନᦀ㔍댒ﶊ", -TextUtils.lastIndexOf("", '0', 0)).intern();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(m764("층칰ￆ泝쉍\ue4ed㘒豆菣跰郼ㆨ唉䈘⚞揿⚾Ⴈ\ueb24镐\uf8c7ꕲ맦욼䩶笳俋ࠛᾟ৳ᰪ먡", -TextUtils.lastIndexOf("", '0', 0, 0)).intern());
                                        sb.append(str);
                                        n.ｋ(strIntern, sb.toString());
                                        return null;
                                    }
                                }

                                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                                private static String m764(String str2, int i5) {
                                    String str3;
                                    Object charArray = str2;
                                    if (str2 != null) {
                                        charArray = str2.toCharArray();
                                    }
                                    char[] cArr = (char[]) charArray;
                                    synchronized (com.ironsource.adqualitysdk.sdk.i.f.ﾒ) {
                                        char[] cArr2 = com.ironsource.adqualitysdk.sdk.i.f.ﾒ(f305, cArr, i5);
                                        com.ironsource.adqualitysdk.sdk.i.f.ﾇ = 4;
                                        while (true) {
                                            int i6 = com.ironsource.adqualitysdk.sdk.i.f.ﾇ;
                                            if (i6 < cArr2.length) {
                                                com.ironsource.adqualitysdk.sdk.i.f.ﻛ = i6 - 4;
                                                int i7 = com.ironsource.adqualitysdk.sdk.i.f.ﾇ;
                                                cArr2[i7] = (char) (((long) (cArr2[i7] ^ cArr2[i7 % 4])) ^ (((long) com.ironsource.adqualitysdk.sdk.i.f.ﻛ) * f305));
                                                com.ironsource.adqualitysdk.sdk.i.f.ﾇ++;
                                            } else {
                                                str3 = new String(cArr2, 4, cArr2.length - 4);
                                            }
                                        }
                                    }
                                    return str3;
                                }
                            };
                        } else {
                            String strM647 = m647();
                            StringBuilder sb = new StringBuilder();
                            sb.append(m639("왫\ue208캸\ud9bcঅ譑\ue817똷儁즃㥆菱\udebdꀀ䱬뿊쥉\uf581\udefc溳夫䠫", 21 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
                            sb.append(str);
                            sb.append(m639("틣\u09c5湷쒢Ჟ믽ࣆ㰕熎杊", (ViewConfiguration.getTapTimeout() >> 16) + 10).intern());
                            cq.ﻐ(strM647, sb.toString(), null);
                        }
                    } else {
                        m654(str);
                        try {
                            throw null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                m641(jSONObjectM624, m637(false), m637(true), iqVar);
                return;
            }
            return;
        }
        m624(dnVar.ﾒ());
        try {
            throw null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m640(dn dnVar) {
        int i = f249 + 83;
        f248 = i % 128;
        if (i % 2 == 0) {
            JSONObject jSONObjectM624 = m624(dnVar.ﾒ());
            if (jSONObjectM624 != null) {
                String str = dnVar.ｋ();
                t tVarM631 = m631(true);
                t tVarM632 = m631(false);
                if (TextUtils.isEmpty(str)) {
                    m635(jSONObjectM624, tVarM632, tVarM631);
                } else {
                    final dt dtVarM654 = m654(str);
                    if (dtVarM654 != null) {
                        m613(jSONObjectM624, tVarM632, tVarM631, new is() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.7
                            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                            public final boolean m773(View view) {
                                return dtVarM654.ﾒ(cp.m636(cp.this), cp.this, Collections.singletonList(view)).ﾇ();
                            }
                        });
                        int i2 = f248 + 59;
                        f249 = i2 % 128;
                        int i3 = i2 % 2;
                        return;
                    }
                    String strM647 = m647();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m639("왫\ue208캸\ud9bcঅ譑\ue817똷儁즃㥆菱\udebdꀀ䱬뿊쥉\uf581\udefc溳夫䠫", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 22).intern());
                    sb.append(str);
                    sb.append(m639("틣\u09c5湷쒢Ჟ믽ࣆ㰕熎杊", 9 - ImageFormat.getBitsPerPixel(0)).intern());
                    cq.ﻐ(strM647, sb.toString(), null);
                    int i4 = f249 + 49;
                    f248 = i4 % 128;
                    int i5 = i4 % 2;
                    return;
                }
            }
            int i6 = f249 + 107;
            f248 = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 90 / 0;
                return;
            }
            return;
        }
        m624(dnVar.ﾒ());
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final JSONObject m648() {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            jSONObjectJsonObjectInit.put(ik.ｋ, m649().ﾒ());
            jSONObjectJsonObjectInit.put(ik.ᖩ, m649().ﺙ());
            jSONObjectJsonObjectInit.put(ik.ᖭ, m649().ﻐ());
            int i = f249 + 1;
            f248 = i % 128;
            int i2 = i % 2;
        } catch (JSONException e2) {
            String strIntern = m632("ႀგ鶃䤄紕꼤Ⳮ\ue53c\udbfc怬秉ḿ蛜唸닣匷燽ื追萹", Process.getGidForName("") + 1).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m639("䷎ᚮ\uf8a2駎夫䠫ꂈ먲珳뭺嬹๓僭䁓ꨚ䐆栵㴘簌櫵ᔕ겗䂖忌㙔᧒ٶ㹗", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 26).intern());
            sb.append(e2.getLocalizedMessage());
            n.ｋ(strIntern, sb.toString());
        }
        int i3 = f248 + 87;
        f249 = i3 % 128;
        int i4 = i3 % 2;
        return jSONObjectJsonObjectInit;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062 */
    /* JADX WARN: Code duplicated, block: B:22:0x007f */
    /* JADX WARN: Code duplicated, block: B:23:0x0081 */
    /* JADX WARN: Code duplicated, block: B:26:0x0085 */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m626(String str, dn dnVar) {
        jl.b bVar;
        String strM617;
        boolean z;
        int i = f249 + 107;
        f248 = i % 128;
        int i2 = i % 2;
        JSONObject jSONObjectM624 = m624(dnVar.ﾒ());
        if (!(jSONObjectM624 == null)) {
            int i3 = f249 + 125;
            f248 = i3 % 128;
            if (i3 % 2 == 0) {
                if ((jSONObjectM624.has(m639("ᬝ堐\uead0뢹㑑ګ∦ᨅ㱘鏶嬹๓弨末ꂟ焳袶坆", 17 - TextUtils.indexOf((CharSequence) "", '0')).intern()) ? '8' : (char) 15) == '8') {
                    bVar = jl.b.ﻐ(jSONObjectM624.optString(m639("ᬝ堐\uead0뢹㑑ګ∦ᨅ㱘鏶嬹๓弨末ꂟ焳袶坆", 17 - ImageFormat.getBitsPerPixel(0)).intern(), null));
                    strM617 = m617(str, jSONObjectM624);
                    if (bVar != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        int i4 = f249 + 1;
                        f248 = i4 % 128;
                        int i5 = i4 % 2;
                        jl.ﾒ().ﾒ(strM617, bVar);
                    }
                }
            } else if (jSONObjectM624.has(m639("ᬝ堐\uead0뢹㑑ګ∦ᨅ㱘鏶嬹๓弨末ꂟ焳袶坆", 115 - TextUtils.indexOf((CharSequence) "", (char) 1)).intern())) {
                bVar = jl.b.ﻐ(jSONObjectM624.optString(m639("ᬝ堐\uead0뢹㑑ګ∦ᨅ㱘鏶嬹๓弨末ꂟ焳袶坆", 17 - ImageFormat.getBitsPerPixel(0)).intern(), null));
                strM617 = m617(str, jSONObjectM624);
                if (bVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int i6 = f249 + 1;
                    f248 = i6 % 128;
                    int i7 = i6 % 2;
                    jl.ﾒ().ﾒ(strM617, bVar);
                }
            }
        }
        int i8 = f248 + 15;
        f249 = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 11 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m621(dn dnVar) {
        int i = f249 + 81;
        f248 = i % 128;
        if (i % 2 == 0) {
            JSONObject jSONObjectM624 = m624(dnVar.ﾒ());
            if ((jSONObjectM624 != null ? '$' : 'A') != 'A') {
                m629(jSONObjectM624, m623(false), m623(true));
            }
            int i2 = f248 + 59;
            f249 = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            } else {
                throw null;
            }
        }
        m624(dnVar.ﾒ());
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m629(JSONObject jSONObject, u uVar, u uVar2) {
        int i = f248 + 63;
        f249 = i % 128;
        if (!(i % 2 == 0)) {
            this.f259.ｋ(jSONObject, m638(uVar, uVar2));
        } else {
            this.f259.ｋ(jSONObject, m638(uVar, uVar2));
            int i2 = 95 / 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009b */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m617(String str, JSONObject jSONObject) {
        byte b2;
        int i = f249 + 45;
        f248 = i % 128;
        int i2 = i % 2;
        int iHashCode = str.hashCode();
        if (iHashCode == -1655966961) {
            if ((str.equals(m639("둫麗嬹๓䀏ᘄ喃劉", 8 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern()) ? (char) 24 : (char) 17) != 17) {
                b2 = 0;
            } else {
                b2 = -1;
            }
        } else if (iHashCode == -787751952) {
            if (str.equals(m639("퓆웭熎杊䛡븀", 6 - (ViewConfiguration.getTouchSlop() >> 8)).intern())) {
                int i3 = f248 + 69;
                f249 = i3 % 128;
                b2 = (i3 % 2 == 0 ? (char) 7 : '\"') != '\"' ? (byte) 3 : (byte) 2;
            } else {
                b2 = -1;
            }
        } else if (iHashCode == 3619493 && str.equals(m632("⭮⬘䟩ᢶ乧畂絗홖", TextUtils.indexOf((CharSequence) "", '0') + 1).intern())) {
            int i4 = f248 + 37;
            f249 = i4 % 128;
            int i5 = i4 % 2;
            b2 = 1;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            return jSONObject.optString(m632("楺椛荁撗혗뇧Œ串ꈆ绢呭따＞䯪齍\uf820ࠏჾ", ViewConfiguration.getEdgeSlop() >> 16).intern(), null);
        }
        if (b2 == 1) {
            return jSONObject.optString(m632("噵嘔羌塃誾䴪㶑ኑ鴘舱梌\ue99c쀄뜭ꎤ꒦㜌\uec3b麺", (-1) - TextUtils.lastIndexOf("", '0')).intern(), null);
        }
        if (b2 != 2) {
            return null;
        }
        return jSONObject.optString(m639("䀏ᘄ锃\uf7d7⣜熀誖\ud9fbｈ墟\u07bf砈ꘌ฿", 13 - View.MeasureSpec.getMode(0)).intern(), null);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean m630(dn dnVar) {
        List list = as.ﻐ().丫();
        ISAdQualityAdType iSAdQualityAdType = dnVar.ﻐ();
        if (!(list == null)) {
            if ((iSAdQualityAdType != ISAdQualityAdType.UNKNOWN ? 'X' : 'P') != 'P') {
                int i = f249 + 35;
                f248 = i % 128;
                int i2 = i % 2;
                if (!(!list.contains(iSAdQualityAdType))) {
                    return false;
                }
                int i3 = f248 + 111;
                f249 = i3 % 128;
                int i4 = i3 % 2;
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m635(JSONObject jSONObject, t tVar, t tVar2) {
        int i = f248 + 43;
        f249 = i % 128;
        int i2 = i % 2;
        this.f259.ﾒ(jSONObject, m608(tVar, tVar2));
        int i3 = f249 + 37;
        f248 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private List<String> m633(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                return arrayList;
            }
            int i = f248 + 29;
            f249 = i % 128;
            if ((i % 2 == 0 ? (char) 31 : 'L') != 31) {
                String next = it.next();
                if (m642(next) ? false : true) {
                    arrayList.add(next);
                    int i2 = f249 + 35;
                    f248 = i2 % 128;
                    int i3 = i2 % 2;
                } else {
                    String strM609 = m609(next);
                    if (strM609 != null) {
                        arrayList.add(strM609);
                    }
                }
            } else {
                m642(it.next());
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private JSONObject m624(JSONObject jSONObject) {
        int i = f249 + 49;
        f248 = i % 128;
        int i2 = i % 2;
        String strOptString = jSONObject.optString(m632("咰哚訲䋧ﷰ뢃✳旄鿝瞞爂黆", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern());
        jSONObject.remove(m632("咰哚訲䋧ﷰ뢃✳旄鿝瞞爂黆", ImageFormat.getBitsPerPixel(0) + 1).intern());
        if (jSONObject.optBoolean(m639("㥆菱㦰ꀄ\ud836\uf5be\uea22葨", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 7).intern())) {
            dl dlVarM604 = m604();
            if (!(dlVarM604 == null)) {
                int i3 = f248 + 77;
                f249 = i3 % 128;
                int i4 = i3 % 2;
                if (!TextUtils.isEmpty(dlVarM604.ﾒ())) {
                    jSONObject.remove(m639("㥆菱㦰ꀄ\ud836\uf5be\uea22葨", 8 - View.MeasureSpec.getSize(0)).intern());
                    try {
                        String strIntern = m639("쓱㜻瞧᜵Ԓ샪㦰ꀄ\ud836\uf5be", 10 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(strOptString);
                        sb.append(dlVarM604.ﾒ());
                        jSONObject.put(strIntern, sb.toString());
                    } catch (JSONException unused) {
                    }
                }
                if ((dlVarM604.ﾇ() ? (char) 28 : '/') != '/') {
                    try {
                        jSONObject.put(m639("袔踲糲ꬭ믴᳛闩\ud80d\uea22葨", TextUtils.indexOf("", "") + 10).intern(), true);
                    } catch (JSONException unused2) {
                    }
                }
            }
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            int i5 = f248 + 7;
            f249 = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 61 / 0;
                if (!m615(jSONObject, itKeys.next())) {
                    return null;
                }
            } else {
                if (!(m615(jSONObject, itKeys.next()))) {
                    return null;
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m613(JSONObject jSONObject, t tVar, t tVar2, is isVar) {
        int i = f248 + 79;
        f249 = i % 128;
        if ((i % 2 == 0 ? '*' : 'S') != '*') {
            this.f259.ﾇ(jSONObject, m608(tVar, tVar2), isVar);
        } else {
            this.f259.ﾇ(jSONObject, m608(tVar, tVar2), isVar);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m642(String str) {
        int i = f248 + 117;
        f249 = i % 128;
        return str.endsWith(m632("鿻鿕磥ኇא䩄睯鷷咀蕜", ExpandableListView.getPackedPositionType(i % 2 == 0 ? 1L : 0L)).intern());
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean m615(JSONObject jSONObject, String str) {
        int i = f249 + 69;
        f248 = i % 128;
        int i2 = i % 2;
        Object objOpt = jSONObject.opt(str);
        try {
            if (!(objOpt instanceof String)) {
                if (objOpt instanceof JSONArray) {
                    jSONObject.put(str, new JSONArray((Collection) m633(kc.ﻛ((JSONArray) objOpt))));
                }
            } else {
                String str2 = (String) objOpt;
                if ((m642(str2) ? 'B' : 'b') == 'B') {
                    int i3 = f248 + 103;
                    f249 = i3 % 128;
                    int i4 = i3 % 2;
                    String strM609 = m609(str2);
                    if ((strM609 != null ? 'U' : '*') != '*') {
                        jSONObject.put(str, strM609);
                    } else {
                        String strM647 = m647();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m639("⣜熀誖\ud9fb祐꺐", 5 - ((byte) KeyEvent.getModifierMetaStateMask())).intern());
                        sb.append(str2);
                        sb.append(m632("풨품焈䛳熀䎤⌘\ue9b2ᾀ貤瘐ኻ䋖릾뵇忻떐\ue2b3耍袱\uf8fa⾞휾떈⏧壂ᨳﺇ᛫薎愢⮘姵캀둯咍貍奄\ufb42腶", TextUtils.indexOf("", "", 0)).intern());
                        cq.ﾇ(strM647, sb.toString());
                        return false;
                    }
                }
            }
        } catch (JSONException unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private l m637(final boolean z) {
        l lVar = new l() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.11

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f269 = 1;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f270 = 0;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static char f271 = 8809;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static long f272;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f273;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final /* synthetic */ void m663(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f270 + 115;
                f269 = i % 128;
                boolean z2 = i % 2 != 0;
                ﾇ(jSONObject, (WebView) obj, (Activity) obj2);
                if (!z2) {
                    throw null;
                }
                int i2 = f270 + 81;
                f269 = i2 % 128;
                int i3 = i2 % 2;
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final /* synthetic */ void m666(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f269 + 119;
                f270 = i % 128;
                int i2 = i % 2;
                ｋ(jSONObject, (WebView) obj, (Activity) obj2);
                int i3 = f270 + 123;
                f269 = i3 % 128;
                if (!(i3 % 2 != 0)) {
                    int i4 = 44 / 0;
                }
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* synthetic */ void m668(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f270 + 21;
                f269 = i % 128;
                int i2 = i % 2;
                ﻛ(jSONObject, (WebView) obj, (Activity) obj2);
                int i3 = f270 + 97;
                f269 = i3 % 128;
                if (!(i3 % 2 == 0)) {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* synthetic */ void m672(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f270 + 83;
                f269 = i % 128;
                int i2 = i % 2;
                ﻐ(jSONObject, (WebView) obj, (Activity) obj2);
                int i3 = f270 + 121;
                f269 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m676(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f269 + 9;
                f270 = i % 128;
                int i2 = i % 2;
                ﾒ(jSONObject, (WebView) obj, (Activity) obj2);
                int i3 = f269 + 11;
                f270 = i3 % 128;
                if (!(i3 % 2 != 0)) {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void m662(JSONObject jSONObject, WebView webView, Activity activity) {
                int i = f269 + 57;
                f270 = i % 128;
                m660(((i % 2 != 0 ? '\n' : (char) 5) != 5 ? m661(Color.rgb(1, 1, 1) * (-1228698065), (char) (ExpandableListView.getPackedPositionForGroup(1) > 1L ? 1 : (ExpandableListView.getPackedPositionForGroup(1) == 1L ? 0 : -1)), "⼊쎎䂷⃒", "垽扔㘖㲵遐硪Ⴙ갡냻㌨踑", "\u0000\u0000\u0000\u0000") : m661((-1228698065) - Color.rgb(0, 0, 0), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "⼊쎎䂷⃒", "垽扔㘖㲵遐硪Ⴙ갡냻㌨踑", "\u0000\u0000\u0000\u0000")).intern(), jSONObject, webView, null, activity);
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m664(JSONObject jSONObject, WebView webView, Activity activity) {
                int i = f269 + 57;
                f270 = i % 128;
                m660(m661((i % 2 != 0 ? '\f' : 'K') != 'K' ? (-1336047436) << (PointF.length(0.0f, 1.0f) > 1.0f ? 1 : (PointF.length(0.0f, 1.0f) == 1.0f ? 0 : -1)) : (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 1336047436, (char) View.MeasureSpec.getSize(0), "뒻嶈ධホ", "㑡₋隂筠꯱뤯鬥ഡ\u0b80嬋贋", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, null, activity);
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* synthetic */ void m669(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f270 + 59;
                f269 = i % 128;
                int i2 = i % 2;
                ﾇ(jSONObject, (WebView) obj, obj2, (Activity) obj3);
                int i3 = f270 + 25;
                f269 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* synthetic */ void m673(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f270 + 53;
                f269 = i % 128;
                boolean z2 = i % 2 == 0;
                ﾒ(jSONObject, (WebView) obj, obj2, (Activity) obj3);
                if (z2) {
                    int i2 = 5 / 0;
                }
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final /* synthetic */ void m677(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f269 + 3;
                f270 = i % 128;
                char c2 = i % 2 != 0 ? '&' : (char) 31;
                ﻛ(jSONObject, (WebView) obj, obj2, (Activity) obj3);
                if (c2 != 31) {
                    throw null;
                }
                int i2 = f269 + 55;
                f270 = i2 % 128;
                int i3 = i2 % 2;
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private void m660(String str, JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                cp cpVar = cp.this;
                StringBuilder sb = new StringBuilder();
                sb.append(m661(1690122599 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 58099), "杹봹\uf364ꋢ", "䔶\u18adႻ䰗耲䩘燝ὦ⯶㵊玞捡끴锩쥂𤋮釾\ueb4c⃛", "\u0000\u0000\u0000\u0000").intern());
                sb.append(str);
                cp.m610(cpVar, sb.toString(), z, false, Arrays.asList(jSONObject, webView, obj, activity));
                int i = f270 + 75;
                f269 = i % 128;
                int i2 = i % 2;
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m665(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                int i = f269 + 23;
                f270 = i % 128;
                int i2 = i % 2;
                m660(m661((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 126652813, (char) (46941 - Color.red(0)), "踄貑崇㦷", "\ud8c5䲦붞敜橋맃쥾\uf720\ua62e륀㞀䪴﹜뙘ⴀ", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, obj, activity);
                int i3 = f270 + 117;
                f269 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void m667(JSONObject jSONObject, WebView webView, Activity activity) {
                int iIndexOf;
                char modifierMetaStateMask;
                int i = f269 + 87;
                f270 = i % 128;
                if (!(i % 2 == 0)) {
                    iIndexOf = TextUtils.indexOf("", "");
                    modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 0);
                } else {
                    iIndexOf = TextUtils.indexOf("", "");
                    modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                }
                m660(m661(iIndexOf, modifierMetaStateMask, "ꁣꐧ缷ʦ", "庴\ue1aaᓽᆇ좔Ƴ丌鷵", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, null, activity);
                int i2 = f270 + 1;
                f269 = i2 % 128;
                int i3 = i2 % 2;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void m670(JSONObject jSONObject, WebView webView, Activity activity) {
                int fadingEdgeLength;
                int iResolveSize;
                int i = f269 + 123;
                f270 = i % 128;
                if ((i % 2 != 0 ? (char) 20 : ')') != 20) {
                    fadingEdgeLength = ViewConfiguration.getFadingEdgeLength() >> 16;
                    iResolveSize = View.resolveSize(0, 0) + 59741;
                } else {
                    fadingEdgeLength = ViewConfiguration.getFadingEdgeLength() - 124;
                    iResolveSize = 59741 >> View.resolveSize(1, 0);
                }
                m660(m661(fadingEdgeLength, (char) iResolveSize, "專푃工맩", "䷥\uf3bf邀枏胖॒坹ﲪ憡뮹⬒臌ᒘﱗ뻗\udb0d", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, null, activity);
                int i2 = f269 + 27;
                f270 = i2 % 128;
                int i3 = i2 % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m674(JSONObject jSONObject, WebView webView, Activity activity) {
                int i = f269 + 93;
                f270 = i % 128;
                int i2 = i % 2;
                m660(m661((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getTouchSlop() >> 8), "㈡蠽漶烔", "\uec8b䉮먌瀠뀅℘權ꨚ㆝蓸鏠\uf8cb", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, null, activity);
                int i3 = f269 + 35;
                f270 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void m671(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                int i = f270 + 73;
                f269 = i % 128;
                int i2 = i % 2;
                m660(m661((-1576291188) - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) TextUtils.indexOf("", "", 0, 0), "賴ழ\ue9a2\ue2ad", "克࿖㭵Ṉ㓂\uf3ad쿶萮㘪", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, obj, activity);
                int i3 = f269 + 93;
                f270 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m675(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                int i = f270 + 65;
                f269 = i % 128;
                int i2 = i % 2;
                m660(m661(ViewConfiguration.getScrollDefaultDelay() >> 16, (char) TextUtils.indexOf("", "", 0), "⊮ᭉ\uf555\ue8be", "楊辂̺廸쥥ᢀᇴ꺊䭀䠅춴龨ᰌ禮\uaaff墲ݯ蔪娚┺", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, obj, activity);
                int i3 = f269 + 83;
                f270 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static String m661(int i, char c2, String str, String str2, String str3) {
                String str4;
                Object charArray = str3;
                if (str3 != null) {
                    charArray = str3.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                Object charArray2 = str2;
                if (str2 != null) {
                    charArray2 = str2.toCharArray();
                }
                char[] cArr2 = (char[]) charArray2;
                Object charArray3 = str;
                if (str != null) {
                    charArray3 = str.toCharArray();
                }
                char[] cArr3 = (char[]) charArray3;
                synchronized (com.ironsource.adqualitysdk.sdk.i.j.ﾒ) {
                    char[] cArr4 = (char[]) cArr3.clone();
                    char[] cArr5 = (char[]) cArr.clone();
                    cArr4[0] = (char) (c2 ^ cArr4[0]);
                    cArr5[2] = (char) (cArr5[2] + ((char) i));
                    int length = cArr2.length;
                    char[] cArr6 = new char[length];
                    com.ironsource.adqualitysdk.sdk.i.j.ﻐ = 0;
                    while (true) {
                        int i2 = com.ironsource.adqualitysdk.sdk.i.j.ﻐ;
                        if (i2 < length) {
                            int i3 = (i2 + 2) % 4;
                            int i4 = (i2 + 3) % 4;
                            int i5 = cArr4[i2 % 4] * 32718;
                            char c3 = cArr5[i3];
                            char c4 = (char) ((i5 + c3) % 65535);
                            com.ironsource.adqualitysdk.sdk.i.j.ｋ = c4;
                            cArr5[i4] = (char) (((cArr4[i4] * 32718) + c3) / 65535);
                            cArr4[i4] = c4;
                            int i6 = com.ironsource.adqualitysdk.sdk.i.j.ﻐ;
                            cArr6[i6] = (char) (((((long) (c4 ^ cArr2[i6])) ^ f272) ^ ((long) f273)) ^ ((long) f271));
                            com.ironsource.adqualitysdk.sdk.i.j.ﻐ = i6 + 1;
                        } else {
                            str4 = new String(cArr6);
                        }
                    }
                }
                return str4;
            }
        };
        int i = f249 + 87;
        f248 = i % 128;
        int i2 = i % 2;
        return lVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private jf m616(final List<String> list) {
        jf jfVar = new jf() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.9

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f331 = 1;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int f333;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int[] f334 = {-1839091908, -1280514251, 1409461631, -1736891650, -24849053, 1618061950, -303040059, 1846180772, -429116926, 2082118441, 2027566915, -145752514, 1476367641, -2060593147, 1802025704, -253270996, 1751524173, -194717286};

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f332 = 148;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private void m777(final String str, final List<Object> list2) {
                m778(str, true, list2);
                s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.9.3
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m784() {
                        AnonymousClass9.m780(AnonymousClass9.this, str, list2);
                    }
                });
                int i = f331 + 105;
                f333 = i % 128;
                int i2 = i % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public static /* synthetic */ void m780(AnonymousClass9 anonymousClass9, String str, List list2) {
                int i = f331 + 103;
                f333 = i % 128;
                int i2 = i % 2;
                anonymousClass9.m778(str, false, list2);
                int i3 = f333 + 19;
                f331 = i3 % 128;
                if ((i3 % 2 == 0 ? '\n' : '_') != '\n') {
                    return;
                }
                int i4 = 30 / 0;
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void m783(Activity activity) {
                int i = f331 + 115;
                f333 = i % 128;
                int i2 = i % 2;
                m781(m776(new int[]{-963949411, -1879449177, -28197108, 821160712, 816740549, 1982705414, 736819955, -1229756157, -897612722, -959070606, -2048370945, -1804537592}, 20 - ((byte) KeyEvent.getModifierMetaStateMask())).intern(), activity);
                int i3 = f333 + 29;
                f331 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private void m779(String str, Activity activity, Bundle bundle) {
                List<Object> listAsList;
                int i = f333 + 15;
                f331 = i % 128;
                if ((i % 2 == 0 ? (char) 11 : (char) 26) != 11) {
                    listAsList = Arrays.asList(activity, bundle);
                } else {
                    Object[] objArr = new Object[3];
                    objArr[1] = activity;
                    objArr[0] = bundle;
                    listAsList = Arrays.asList(objArr);
                }
                m777(str, listAsList);
                int i2 = f333 + 91;
                f331 = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 81 / 0;
                }
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private void m781(String str, Activity activity) {
                int i = f333 + 25;
                f331 = i % 128;
                int i2 = i % 2;
                m777(str, Collections.singletonList(activity));
                int i3 = f333 + 89;
                f331 = i3 % 128;
                if (i3 % 2 != 0) {
                } else {
                    throw null;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                if (cp.m614(activity, list)) {
                    int i = f331 + 79;
                    f333 = i % 128;
                    int i2 = i % 2;
                    m779(m776(new int[]{-80973140, 1688681073, -1937569007, -872291963, -1846443418, 1087948643, -1483697725, 1982416431, -2048370945, -1804537592}, KeyEvent.keyCodeFromString("") + 17).intern(), activity, bundle);
                    int i3 = f333 + 29;
                    f331 = i3 % 128;
                    int i4 = i3 % 2;
                }
                int i5 = f333 + 91;
                f331 = i5 % 128;
                if ((i5 % 2 == 0 ? '8' : '<') == '<') {
                } else {
                    throw null;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                int i = f331 + 63;
                f333 = i % 128;
                if (!(i % 2 == 0)) {
                    cp.m614(activity, list);
                    throw null;
                }
                if (cp.m614(activity, list)) {
                    m781(m775(4 - Color.blue(0), 19 - (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 253, "\ufffa\uffd8\u0005\u0006\ufffb￼\u0010\u0006\t\u000b\n￼ￛ\u0010\u000b\u0000\r\u0000\u000b", true).intern(), activity);
                }
                int i2 = f333 + 35;
                f331 = i2 % 128;
                if ((i2 % 2 == 0 ? '%' : 'P') == 'P') {
                } else {
                    throw null;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                if (!(!cp.m614(activity, list))) {
                    int i = f333 + 51;
                    f331 = i % 128;
                    m781((!(i % 2 == 0) ? m775(14 - (ViewConfiguration.getScrollDefaultDelay() >> 16), ExpandableListView.getPackedPositionGroup(0L) + 16, TextUtils.indexOf("", "", 0, 0) + 252, "\uffd9\ufffb\f\u0001\u000e\u0001\f\u0011￨\ufff9\r\u000b�￼\u0007\u0006", false) : m775(84 >>> (ViewConfiguration.getScrollDefaultDelay() << 105), 88 >>> ExpandableListView.getPackedPositionGroup(0L), 4141 % TextUtils.indexOf("", "", 1, 0), "\uffd9\ufffb\f\u0001\u000e\u0001\f\u0011￨\ufff9\r\u000b�￼\u0007\u0006", true)).intern(), activity);
                    int i2 = f333 + 89;
                    f331 = i2 % 128;
                    int i3 = i2 % 2;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                int i = f331 + 35;
                f333 = i % 128;
                if ((i % 2 != 0 ? ')' : 'I') == ')') {
                    cp.m614(activity, list);
                    try {
                        throw null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (cp.m614(activity, list)) {
                    int i2 = f331 + 17;
                    f333 = i2 % 128;
                    int i3 = i2 % 2;
                    m781(m776(new int[]{-80973140, 1688681073, -1937569007, -872291963, -2096761198, 74634952, 904198289, -248309523, -2048370945, -1804537592}, MotionEvent.axisFromString("") + 18).intern(), activity);
                    int i4 = f333 + 75;
                    f331 = i4 % 128;
                    int i5 = i4 % 2;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                int i = f333 + 117;
                f331 = i % 128;
                if ((i % 2 == 0 ? '_' : (char) 25) != 25) {
                    cp.m614(activity, list);
                    throw null;
                }
                if (cp.m614(activity, list)) {
                    m779(m775(5 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 27 - TextUtils.getOffsetAfter("", 0), 250 - TextUtils.lastIndexOf("", '0'), "￼ￚ\u0007\b\ufffe\r\ufffa\r￬\ufffe￼\u0007\ufffa\r\f\u0007￢\ufffe\u000f\ufffa￬\u0012\r\u0002\u000f\u0002\r", true).intern(), activity, bundle);
                    int i2 = f331 + 67;
                    f333 = i2 % 128;
                    int i3 = i2 % 2;
                }
                int i4 = f331 + 107;
                f333 = i4 % 128;
                int i5 = i4 % 2;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                int i = f331 + 69;
                f333 = i % 128;
                if (i % 2 != 0) {
                    cp.m614(activity, list);
                    throw null;
                }
                if ((cp.m614(activity, list) ? 'H' : 'O') == 'H') {
                    m781(m775(7 - (ViewConfiguration.getJumpTapTimeout() >> 16), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 17, TextUtils.getTrimmedLength("") + 253, "￪\u000b\ufff8\t\u000b￼\ufffb\u0006\u0005\uffd8\ufffa\u000b\u0000\r\u0000\u000b\u0010", false).intern(), activity);
                }
                int i2 = f331 + 67;
                f333 = i2 % 128;
                int i3 = i2 % 2;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                int i = f333 + 101;
                f331 = i % 128;
                int i2 = i % 2;
                if (!(!cp.m614(activity, list))) {
                    m781(m775(Color.red(0) + 11, 17 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 301 - AndroidCharacter.getMirror('0'), "\r\u0000\u000b\u0010￪\u000b\u0006\u0007\u0007￼\ufffb\u0006\u0005\uffd8\ufffa\u000b\u0000", false).intern(), activity);
                }
                int i3 = f331 + 117;
                f333 = i3 % 128;
                if (!(i3 % 2 != 0)) {
                    return;
                }
                int i4 = 80 / 0;
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m782(Activity activity) {
                int i = f331 + 55;
                f333 = i % 128;
                int i2 = i % 2;
                m781(m776(new int[]{-963949411, -1879449177, -627434334, -990181936, -753425393, 1587301696, -1303884069, 1501950017, 1135526252, -73105071, -897612722, -959070606, -2048370945, -1804537592}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 25).intern(), activity);
                int i3 = f331 + 115;
                f333 = i3 % 128;
                if ((i3 % 2 != 0 ? (char) 7 : 'b') != 7) {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private void m778(String str, boolean z, List<Object> list2) {
                cp cpVar = cp.this;
                StringBuilder sb = new StringBuilder();
                sb.append(m776(new int[]{674088814, 577980149, -55334248, 803399389, 565380066, -966354421, 982537540, -890297457, 279687512, -794981157}, (Process.myPid() >> 22) + 18).intern());
                sb.append(str);
                cp.m610(cpVar, sb.toString(), z, false, list2);
                int i = f331 + 41;
                f333 = i % 128;
                int i2 = i % 2;
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m776(int[] iArr, int i) {
                String str;
                synchronized (com.ironsource.adqualitysdk.sdk.i.d.ﾇ) {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) f334.clone();
                    com.ironsource.adqualitysdk.sdk.i.d.ﻛ = 0;
                    while (true) {
                        int i2 = com.ironsource.adqualitysdk.sdk.i.d.ﻛ;
                        if (i2 < iArr.length) {
                            int i3 = iArr[i2];
                            char c2 = (char) (i3 >> 16);
                            cArr[0] = c2;
                            char c3 = (char) i3;
                            cArr[1] = c3;
                            char c4 = (char) (iArr[i2 + 1] >> 16);
                            cArr[2] = c4;
                            char c5 = (char) iArr[i2 + 1];
                            cArr[3] = c5;
                            com.ironsource.adqualitysdk.sdk.i.d.ﾒ = (c2 << 16) + c3;
                            com.ironsource.adqualitysdk.sdk.i.d.ｋ = (c4 << 16) + c5;
                            com.ironsource.adqualitysdk.sdk.i.d.ﾒ(iArr2);
                            for (int i4 = 0; i4 < 16; i4++) {
                                int i5 = com.ironsource.adqualitysdk.sdk.i.d.ﾒ ^ iArr2[i4];
                                com.ironsource.adqualitysdk.sdk.i.d.ﾒ = i5;
                                com.ironsource.adqualitysdk.sdk.i.d.ｋ = com.ironsource.adqualitysdk.sdk.i.d.ｋ(i5) ^ com.ironsource.adqualitysdk.sdk.i.d.ｋ;
                                int i6 = com.ironsource.adqualitysdk.sdk.i.d.ﾒ;
                                com.ironsource.adqualitysdk.sdk.i.d.ﾒ = com.ironsource.adqualitysdk.sdk.i.d.ｋ;
                                com.ironsource.adqualitysdk.sdk.i.d.ｋ = i6;
                            }
                            int i7 = com.ironsource.adqualitysdk.sdk.i.d.ﾒ;
                            com.ironsource.adqualitysdk.sdk.i.d.ﾒ = com.ironsource.adqualitysdk.sdk.i.d.ｋ;
                            com.ironsource.adqualitysdk.sdk.i.d.ｋ = i7;
                            com.ironsource.adqualitysdk.sdk.i.d.ｋ = i7 ^ iArr2[16];
                            com.ironsource.adqualitysdk.sdk.i.d.ﾒ ^= iArr2[17];
                            int i8 = com.ironsource.adqualitysdk.sdk.i.d.ﻛ;
                            int i9 = com.ironsource.adqualitysdk.sdk.i.d.ﾒ;
                            cArr[0] = (char) (i9 >>> 16);
                            cArr[1] = (char) i9;
                            int i10 = com.ironsource.adqualitysdk.sdk.i.d.ｋ;
                            cArr[2] = (char) (i10 >>> 16);
                            cArr[3] = (char) i10;
                            com.ironsource.adqualitysdk.sdk.i.d.ﾒ(iArr2);
                            int i11 = com.ironsource.adqualitysdk.sdk.i.d.ﻛ;
                            cArr2[i11 << 1] = cArr[0];
                            cArr2[(i11 << 1) + 1] = cArr[1];
                            cArr2[(i11 << 1) + 2] = cArr[2];
                            cArr2[(i11 << 1) + 3] = cArr[3];
                            com.ironsource.adqualitysdk.sdk.i.d.ﻛ = i11 + 2;
                        } else {
                            str = new String(cArr2, 0, i);
                        }
                    }
                }
                return str;
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m775(int i, int i2, int i3, String str, boolean z) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (com.ironsource.adqualitysdk.sdk.i.b.ﻛ) {
                    char[] cArr2 = new char[i2];
                    com.ironsource.adqualitysdk.sdk.i.b.ｋ = 0;
                    while (true) {
                        int i4 = com.ironsource.adqualitysdk.sdk.i.b.ｋ;
                        if (i4 >= i2) {
                            break;
                        }
                        com.ironsource.adqualitysdk.sdk.i.b.ﻐ = cArr[i4];
                        cArr2[com.ironsource.adqualitysdk.sdk.i.b.ｋ] = (char) (com.ironsource.adqualitysdk.sdk.i.b.ﻐ + i3);
                        int i5 = com.ironsource.adqualitysdk.sdk.i.b.ｋ;
                        cArr2[i5] = (char) (cArr2[i5] - f332);
                        com.ironsource.adqualitysdk.sdk.i.b.ｋ = i5 + 1;
                    }
                    if (i > 0) {
                        com.ironsource.adqualitysdk.sdk.i.b.ﾇ = i;
                        char[] cArr3 = new char[i2];
                        System.arraycopy(cArr2, 0, cArr3, 0, i2);
                        int i6 = com.ironsource.adqualitysdk.sdk.i.b.ﾇ;
                        System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                        int i7 = com.ironsource.adqualitysdk.sdk.i.b.ﾇ;
                        System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
                    }
                    if (z) {
                        char[] cArr4 = new char[i2];
                        com.ironsource.adqualitysdk.sdk.i.b.ｋ = 0;
                        while (true) {
                            int i8 = com.ironsource.adqualitysdk.sdk.i.b.ｋ;
                            if (i8 >= i2) {
                                break;
                            }
                            cArr4[i8] = cArr2[(i2 - i8) - 1];
                            com.ironsource.adqualitysdk.sdk.i.b.ｋ = i8 + 1;
                        }
                        cArr2 = cArr4;
                    }
                    str2 = new String(cArr2);
                }
                return str2;
            }
        };
        int i = f248 + 31;
        f249 = i % 128;
        int i2 = i % 2;
        return jfVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private u m638(final u uVar, final u uVar2) {
        int i = f249 + 95;
        f248 = i % 128;
        if ((i % 2 != 0 ? '\b' : (char) 1) == 1) {
            if (uVar == null) {
                uVar = new u();
                int i2 = f249 + 39;
                f248 = i2 % 128;
                int i3 = i2 % 2;
            }
            if (uVar2 == null) {
                uVar2 = new u();
            }
            u uVar3 = new u() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.14
                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                public final /* synthetic */ void m713(JSONObject jSONObject, Object obj, Object obj2) {
                    ﾒ(jSONObject, (WebView) obj, (View) obj2);
                }

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final /* synthetic */ void m716(JSONObject jSONObject, Object obj, Object obj2) {
                    ﾇ(jSONObject, (WebView) obj, (View) obj2);
                }

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                public final /* synthetic */ void m718(JSONObject jSONObject, Object obj, Object obj2) {
                    ﻛ(jSONObject, (WebView) obj, (View) obj2);
                }

                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                public final /* synthetic */ void m722(JSONObject jSONObject, Object obj, Object obj2) {
                    ﻐ(jSONObject, (WebView) obj, (View) obj2);
                }

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final /* synthetic */ void m726(JSONObject jSONObject, Object obj, Object obj2) {
                    ｋ(jSONObject, (WebView) obj, (View) obj2);
                }

                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                public final void m712(JSONObject jSONObject, WebView webView, View view) {
                    uVar2.ﻐ(jSONObject, webView, view);
                    s.ﻐ(new f.AnonymousClass1(uVar, jSONObject, webView, view));
                }

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final void m714(JSONObject jSONObject, WebView webView, View view) {
                    uVar2.ﻛ(jSONObject, webView, view);
                    s.ﻐ(new e.AnonymousClass5(uVar, jSONObject, webView, view));
                }

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                public final /* synthetic */ void m719(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                    ﻛ(jSONObject, (WebView) obj, obj2, (View) obj3);
                }

                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                public final /* bridge */ /* synthetic */ void m723(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                    ﾇ(jSONObject, (WebView) obj, obj2, (View) obj3);
                }

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final /* bridge */ /* synthetic */ void m727(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                    ﾒ(jSONObject, (WebView) obj, obj2, (View) obj3);
                }

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                public final void m717(JSONObject jSONObject, WebView webView, View view) {
                    uVar2.ｋ(jSONObject, webView, view);
                    s.ﻐ(new g.AnonymousClass5(uVar, jSONObject, webView, view));
                }

                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                public final void m720(JSONObject jSONObject, WebView webView, View view) {
                    uVar2.ﾇ(jSONObject, webView, view);
                    s.ﻐ(new a.AnonymousClass1(uVar, jSONObject, webView, view));
                }

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m724(JSONObject jSONObject, WebView webView, View view) {
                    uVar2.ﾒ(jSONObject, webView, view);
                    s.ﻐ(new b.AnonymousClass3(uVar, jSONObject, webView, view));
                }

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final void m715(JSONObject jSONObject, WebView webView, Object obj, View view) {
                    uVar2.ﻛ(jSONObject, webView, obj, view);
                    s.ﻐ(new d.AnonymousClass3(uVar, jSONObject, webView, obj, view));
                }

                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                public final void m721(JSONObject jSONObject, WebView webView, Object obj, View view) {
                    uVar2.ﾇ(jSONObject, webView, obj, view);
                    s.ﻐ(new j.AnonymousClass3(uVar, jSONObject, webView, obj, view));
                }

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m725(JSONObject jSONObject, WebView webView, Object obj, View view) {
                    uVar2.ﾒ(jSONObject, webView, obj, view);
                    s.ﻐ(new c.AnonymousClass3(uVar, jSONObject, webView, obj, view));
                }
            };
            int i4 = f249 + 59;
            f248 = i4 % 128;
            int i5 = i4 % 2;
            return uVar3;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean m622(Activity activity, List<String> list) {
        int i = f249 + 15;
        f248 = i % 128;
        if (!(i % 2 == 0)) {
            list.isEmpty();
            throw null;
        }
        if ((!list.isEmpty() ? (char) 5 : 'R') == 5) {
            if (!(list.contains(activity.getClass().getName()))) {
                int i2 = f248 + 19;
                f249 = i2 % 128;
                if ((i2 % 2 == 0 ? 'P' : '\'') != 'P') {
                    return false;
                }
                throw null;
            }
        }
        int i3 = f249 + 91;
        f248 = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private JSONObject m618(Activity activity, Bundle bundle) {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            jSONObjectJsonObjectInit.put(ik.ｋ, m649().ﾒ());
            jSONObjectJsonObjectInit.put(ik.ᖭ, m649().ﻐ());
            jSONObjectJsonObjectInit.put(ik.ᖩ, m649().ﺙ());
            jSONObjectJsonObjectInit.put(m639("둫麗榾鲣\u07bf砈ꘌ฿", 7 - (ViewConfiguration.getTouchSlop() >> 8)).intern(), activity.getClass().getName());
            if ((bundle != null ? '\"' : (char) 3) != 3) {
                int i = f248 + 69;
                f249 = i % 128;
                jSONObjectJsonObjectInit.put(((i % 2 == 0 ? '7' : (char) 5) != 5 ? m632("嬳孒쎌檺泵\uf12dཊ\uf4e0遏㸧婂\u0fde", Color.green(0)) : m632("嬳孒쎌檺泵\uf12dཊ\uf4e0遏㸧婂\u0fde", Color.green(0))).intern(), true);
            }
        } catch (JSONException unused) {
            n.ｋ(m632("ႀგ鶃䤄紕꼤Ⳮ\ue53c\udbfc怬秉ḿ蛜唸닣匷燽ื追萹", KeyEvent.getMaxKeyCode() >> 16).intern(), m639("䷎ᚮ\uf8a2駎夫䠫ꂈ먲珳뭺嬹๓僭䁓麌쇎\ud836\uf5beᔕ겗䂖忌쥉\uf581\uf059勃㦰ꀄ\ud836\uf5be", 30 - KeyEvent.keyCodeFromString("")).intern());
        }
        return jSONObjectJsonObjectInit;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m639(String str, int i) {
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
                        char c2 = cArr3[1];
                        char c3 = cArr3[0];
                        char c4 = (char) (c2 - (((c3 + i3) ^ ((c3 << 4) + f252)) ^ ((c3 >>> 5) + f250)));
                        cArr3[1] = c4;
                        cArr3[0] = (char) (c3 - (((c4 >>> 5) + f254) ^ ((c4 + i3) ^ ((c4 << 4) + f251))));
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private t m631(final boolean z) {
        t tVar = new t() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.15

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static boolean f288 = true;

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f289 = 1;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f290 = 0;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f291 = 132;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static boolean f292 = true;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static char[] f293 = {229, 232, 200, 237, 247, 244, 240, 253, 233, 201, 252, 248, 246, 199, 231, 239, 202, 243, 241, 206, 250, 251, 197, 236, 230, 242, 249, 218, 208, 178};

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final /* synthetic */ void m731(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f289 + 27;
                f290 = i % 128;
                char c2 = i % 2 != 0 ? '@' : ' ';
                ﾇ(jSONObject, (View) obj, (Activity) obj2);
                if (c2 != ' ') {
                    int i2 = 0 / 0;
                }
                int i3 = f290 + 27;
                f289 = i3 % 128;
                if ((i3 % 2 == 0 ? (char) 11 : '#') == '#') {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final /* synthetic */ void m733(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f290 + 101;
                f289 = i % 128;
                int i2 = i % 2;
                ｋ(jSONObject, (View) obj, (Activity) obj2);
                int i3 = f289 + 65;
                f290 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* synthetic */ void m736(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f289 + 123;
                f290 = i % 128;
                char c2 = i % 2 != 0 ? '_' : (char) 21;
                ﻛ(jSONObject, (View) obj, (Activity) obj2);
                if (c2 != 21) {
                    int i2 = 12 / 0;
                }
                int i3 = f289 + 27;
                f290 = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
                int i4 = 14 / 0;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* synthetic */ void m740(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f290 + 99;
                f289 = i % 128;
                int i2 = i % 2;
                ﾒ(jSONObject, (View) obj, (Activity) obj2);
                int i3 = f289 + 57;
                f290 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final /* synthetic */ void m744(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f290 + 123;
                f289 = i % 128;
                int i2 = i % 2;
                ﻐ(jSONObject, (View) obj, (Activity) obj2);
                int i3 = f290 + 77;
                f289 = i3 % 128;
                if ((i3 % 2 == 0 ? '=' : 'b') != '=') {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void m730(JSONObject jSONObject, View view, Activity activity) {
                int i = f290 + 57;
                f289 = i % 128;
                m729(m728((String) null, (int[]) null, !(i % 2 == 0) ? (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 126 : 97 % (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), "\u0082\u0089\u0098\u008f\u0081\u008c\u008c\u0097\u0096\u0089\u0084\u0095").intern(), jSONObject, view, null, activity);
                int i2 = f290 + 47;
                f289 = i2 % 128;
                int i3 = i2 % 2;
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m732(JSONObject jSONObject, View view, Activity activity) {
                int i = f290 + 27;
                f289 = i % 128;
                int i2 = i % 2;
                m729(m728((String) null, (int[]) null, 127 - KeyEvent.keyCodeFromString(""), "\u0082\u0089\u0088\u0081\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), jSONObject, view, null, activity);
                int i3 = f290 + 85;
                f289 = i3 % 128;
                if ((i3 % 2 == 0 ? (char) 29 : '6') == '6') {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m737(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f289 + 91;
                f290 = i % 128;
                int i2 = i % 2;
                ｋ(jSONObject, (View) obj, obj2, (Activity) obj3);
                int i3 = f289 + 111;
                f290 = i3 % 128;
                if ((i3 % 2 != 0 ? (char) 31 : '#') == '#') {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m741(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f289 + 113;
                f290 = i % 128;
                char c2 = i % 2 != 0 ? '5' : (char) 27;
                ﾇ(jSONObject, (View) obj, obj2, (Activity) obj3);
                if (c2 == '5') {
                    throw null;
                }
                int i2 = f290 + 95;
                f289 = i2 % 128;
                int i3 = i2 % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m745(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f289 + 25;
                f290 = i % 128;
                boolean z2 = i % 2 != 0;
                ﾒ(jSONObject, (View) obj, obj2, (Activity) obj3);
                if (!z2) {
                    return;
                }
                int i2 = 66 / 0;
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void m735(JSONObject jSONObject, View view, Object obj, Activity activity) {
                int i = f289 + 23;
                f290 = i % 128;
                int i2 = i % 2;
                m729(m728((String) null, (int[]) null, Process.getGidForName("") + 128, "\u0082\u0089\u0090\u008f\u0084\u0087\u008e\u0082\u0081").intern(), jSONObject, view, obj, activity);
                int i3 = f289 + 29;
                f290 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void m738(JSONObject jSONObject, View view, Activity activity) {
                int i = f290 + 35;
                f289 = i % 128;
                int i2 = i % 2;
                m729(m728((String) null, (int[]) null, 126 - ImageFormat.getBitsPerPixel(0), "\u0081\u008d\u008c\u008b\u008a\u0082\u0089\u0088\u0081\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), jSONObject, view, null, activity);
                int i3 = f289 + 115;
                f290 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m743(JSONObject jSONObject, View view, Object obj, Activity activity) {
                int i = f289 + 87;
                f290 = i % 128;
                int i2 = i % 2;
                m729(m728((String) null, (int[]) null, TextUtils.indexOf("", "", 0) + 127, "\u0085\u0094\u0093\u0092\u008d\u0091\u0082\u0089\u0090\u008f\u0084\u0087\u008e\u0082\u0081").intern(), jSONObject, view, obj, activity);
                int i3 = f290 + 45;
                f289 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void m734(JSONObject jSONObject, View view, Activity activity) {
                int i = f290 + 57;
                f289 = i % 128;
                int i2 = i % 2;
                m729(m728((String) null, (int[]) null, View.MeasureSpec.getSize(0) + 127, "\u0082\u0089\u0085\u0092\u0087\u008e\u0082\u0081").intern(), jSONObject, view, null, activity);
                int i3 = f289 + 45;
                f290 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void m739(JSONObject jSONObject, View view, Object obj, Activity activity) {
                int i = f290 + 101;
                f289 = i % 128;
                int i2 = i % 2;
                m729(m728((String) null, (int[]) null, 128 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), "\u008c\u009a\u0089\u0095\u008a\u008c\u009a\u0089\u0084\u0087\u008e\u0089\u0093\u0092\u008d\u0098\u008e\u0099\u0089\u0096").intern(), jSONObject, view, obj, activity);
                int i3 = f290 + 87;
                f289 = i3 % 128;
                if (!(i3 % 2 == 0)) {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m742(JSONObject jSONObject, View view, Activity activity) {
                int i = f290 + 97;
                f289 = i % 128;
                m729(m728((String) null, (int[]) null, i % 2 == 0 ? (ViewConfiguration.getTapTimeout() >> 41) + 15 : 127 - (ViewConfiguration.getTapTimeout() >> 16), "\u008c\u009a\u0089\u0095\u008a\u0093\u0092\u008c\u0085\u009b\u008f").intern(), jSONObject, view, null, activity);
                int i2 = f289 + 121;
                f290 = i2 % 128;
                int i3 = i2 % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private void m729(String str, JSONObject jSONObject, View view, Object obj, Activity activity) {
                cp cpVar = cp.this;
                StringBuilder sb = new StringBuilder();
                sb.append(m728((String) null, (int[]) null, 127 - Gravity.getAbsoluteGravity(0, 0), "\u009e\u008d\u0089\u009a\u0089\u008c\u0085\u0084\u009d\u0082\u0097\u0096\u0089\u0084\u009c").intern());
                sb.append(str);
                cp.m610(cpVar, sb.toString(), z, false, Arrays.asList(jSONObject, view, obj, activity));
                int i = f290 + 81;
                f289 = i % 128;
                int i2 = i % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m728(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
                    char[] cArr2 = f293;
                    int i2 = f291;
                    if (f288) {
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
                    if (f292) {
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
        };
        int i = f248 + 41;
        f249 = i % 128;
        int i2 = i % 2;
        return tVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m656(String str, JSONObject jSONObject) {
        int i = f248 + 89;
        f249 = i % 128;
        int i2 = i % 2;
        if (!str.equals(m632("퐓푲쾿鞁윹ﴙ\uf25a弛ὲ㈆Ᵹꐛ䉢ܔ汰\ue90b", '0' - AndroidCharacter.getMirror('0')).intern())) {
            if (str.equals(m639("吷厩쐎쯋㪓쁚跹넋\ud9f8ॄ", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 10).intern())) {
                int i3 = f248 + 65;
                f249 = i3 % 128;
                int i4 = i3 % 2;
                this.f256.ﮌ().ﾇ(jSONObject);
            }
        } else {
            int i5 = f249 + 67;
            f248 = i5 % 128;
            if (!(i5 % 2 == 0)) {
                this.f256.ﮌ().ﻛ(jSONObject);
                throw null;
            }
            this.f256.ﮌ().ﻛ(jSONObject);
        }
        JSONObject jSONObject2 = kc.ｋ(m620(jSONObject));
        if ((str.equals(ik.ᵆ) ? (char) 22 : '%') != '%') {
            int i6 = f248 + 19;
            f249 = i6 % 128;
            int i7 = i6 % 2;
            this.f256.ﮌ().ｋ(jSONObject2);
            return;
        }
        if (!str.equals(ik.ᘥ)) {
            if (!str.equals(ik.Ṿ)) {
                if (str.equals(ik.Ὑ)) {
                    this.f256.ﮌ().ﱟ(jSONObject2);
                    return;
                }
                if (str.equals(ik.Ḹ)) {
                    this.f256.ﮌ().ﱡ(jSONObject2);
                    return;
                }
                if (!(str.equals(ik.ᗀ))) {
                    if ((str.equals(ik.Ḟ) ? (char) 16 : 'Z') != 'Z') {
                        this.f256.ﮌ().ﮐ(jSONObject2);
                        return;
                    } else {
                        this.f256.ﮌ().ﾇ(str, jSONObject);
                        return;
                    }
                }
                int i8 = f248 + 111;
                f249 = i8 % 128;
                int i9 = i8 % 2;
                this.f256.ﮌ().ﻏ(jSONObject2);
                return;
            }
            int i10 = f248 + 21;
            f249 = i10 % 128;
            if (i10 % 2 != 0) {
                this.f256.ﮌ().ﾒ(jSONObject2);
                return;
            } else {
                this.f256.ﮌ().ﾒ(jSONObject2);
                throw null;
            }
        }
        this.f256.ﮌ().ﻐ(jSONObject2);
        int i11 = f248 + 117;
        f249 = i11 % 128;
        if (!(i11 % 2 == 0)) {
            return;
        }
        int i12 = 95 / 0;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m652(String str, List<Object> list) {
        StringBuilder sb = new StringBuilder();
        sb.append(m639("䘻뢭\u177a⾼駃깿Ꝫ鉤졲窫聴ꯨ誖\ud9fb룻腖", 17 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern());
        sb.append(str);
        m627(sb.toString(), list);
        int i = f249 + 87;
        f248 = i % 128;
        int i2 = i % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
    
        if ((r8 != null ? '\b' : 1) != '\b') goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
    
        r0 = com.ironsource.adqualitysdk.sdk.i.cp.f248 + 69;
        com.ironsource.adqualitysdk.sdk.i.cp.f249 = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0065, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
    
        r8 = r8.getName();
        r0 = com.ironsource.adqualitysdk.sdk.i.cp.f248 + 17;
        com.ironsource.adqualitysdk.sdk.i.cp.f249 = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0035, code lost:
    
        if ((r8 != null ? 'B' : '\f') != 'B') goto L14;
     */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m609(java.lang.String r8) {
        /*
            r7 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.cp.f249
            int r0 = r0 + 47
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cp.f248 = r1
            int r0 = r0 % 2
            r1 = 17
            r2 = 0
            java.lang.String r3 = ""
            java.lang.String r4 = "鿻鿕磥ኇא䩄睯鷷咀蕜"
            r5 = 1
            if (r0 == 0) goto L38
            com.ironsource.adqualitysdk.sdk.i.bg r0 = r7.m651()
            int r3 = android.text.TextUtils.lastIndexOf(r3, r1, r5)
            int r2 = r2 - r3
            java.lang.String r2 = m632(r4, r2)
            java.lang.String r2 = r2.intern()
            java.lang.String r8 = com.ironsource.adqualitysdk.sdk.i.kd.ｋ(r8, r2)
            java.lang.Class r8 = r0.ﻛ(r8)
            r0 = 66
            if (r8 == 0) goto L33
            r2 = r0
            goto L35
        L33:
            r2 = 12
        L35:
            if (r2 == r0) goto L66
            goto L5a
        L38:
            com.ironsource.adqualitysdk.sdk.i.bg r0 = r7.m651()
            r6 = 48
            int r2 = android.text.TextUtils.lastIndexOf(r3, r6, r2)
            int r2 = r2 + r5
            java.lang.String r2 = m632(r4, r2)
            java.lang.String r2 = r2.intern()
            java.lang.String r8 = com.ironsource.adqualitysdk.sdk.i.kd.ｋ(r8, r2)
            java.lang.Class r8 = r0.ﻛ(r8)
            r0 = 8
            if (r8 == 0) goto L58
            r5 = r0
        L58:
            if (r5 == r0) goto L66
        L5a:
            r8 = 0
            int r0 = com.ironsource.adqualitysdk.sdk.i.cp.f248
            int r0 = r0 + 69
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cp.f249 = r1
            int r0 = r0 % 2
            return r8
        L66:
            java.lang.String r8 = r8.getName()
            int r0 = com.ironsource.adqualitysdk.sdk.i.cp.f248
            int r0 = r0 + r1
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cp.f249 = r1
            int r0 = r0 % 2
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cp.m609(java.lang.String):java.lang.String");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private u m623(final boolean z) {
        u uVar = new u() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.13

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f279 = 1;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f282;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static char[] f281 = {39316, 51678, 14639, 26993, 55482, 2062, 30787, 43965, 7156, 19287, 47751, 50622, 38388, 25861, 13659, 33936, 21540, 9321, 63383, 18398, 6013, 59053, 46847, 1555, 53672, 41471, 28959, 59994, 47632, 19174, 6842, 43886, 31699, 2954, 55415, 26663, 'a', 20523, 41181, 61569, 16725, 37352, 57777, 12876, 33308, 53889, 9060, 29450, 50137, 5193, 25633, 61976, 41554, 21156, 760, 45866, 25473, 5062, 49204, 'v', 20518, 41211, 61594, 16765, 37375, 57774, 12872, 33307, 53935, 9075, 29441, 'w', 20522, 41212, 61614, 16724, 37369, 57781, 12868, 33309, 53892, 9082, 29452, 50129, 5229, 25638, 46308, 1158, 21850, 42464, 62889, 43440, 63977, 2366, 22858, 59520, 14389, 18508, 39820, 11214, 31610, 35505, 'W', 20518, 41200, 61577, 16723, 37372, 57755, 12877, 33332, 53934, 9061, 29457, 50129, 5229, 25655, 46291, 1246};

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static long f280 = 1020903997458632783L;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final /* synthetic */ void m697(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f279 + 19;
                f282 = i % 128;
                int i2 = i % 2;
                ﾒ(jSONObject, (WebView) obj, (View) obj2);
                int i3 = f282 + 107;
                f279 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final /* synthetic */ void m700(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f279 + 25;
                f282 = i % 128;
                int i2 = i % 2;
                ﾇ(jSONObject, (WebView) obj, (View) obj2);
                int i3 = f282 + 59;
                f279 = i3 % 128;
                if ((i3 % 2 == 0 ? (char) 20 : 'B') != 20) {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* synthetic */ void m702(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f279 + 25;
                f282 = i % 128;
                int i2 = i % 2;
                ﻛ(jSONObject, (WebView) obj, (View) obj2);
                int i3 = f279 + 37;
                f282 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* synthetic */ void m706(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f282 + 91;
                f279 = i % 128;
                char c2 = i % 2 == 0 ? 'M' : 'J';
                ﻐ(jSONObject, (WebView) obj, (View) obj2);
                if (c2 == 'M') {
                    throw null;
                }
                int i2 = f279 + 57;
                f282 = i2 % 128;
                if ((i2 % 2 != 0 ? 'Y' : '\\') != 'Y') {
                    return;
                }
                int i3 = 72 / 0;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final /* synthetic */ void m710(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f279 + 23;
                f282 = i % 128;
                int i2 = i % 2;
                ｋ(jSONObject, (WebView) obj, (View) obj2);
                int i3 = f279 + 87;
                f282 = i3 % 128;
                if ((i3 % 2 != 0 ? '3' : '%') == '%') {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void m696(JSONObject jSONObject, WebView webView, View view) {
                int iAxisFromString;
                int i;
                char c2;
                int i2 = f279 + 85;
                f282 = i2 % 128;
                if (!(i2 % 2 == 0)) {
                    iAxisFromString = MotionEvent.axisFromString("") + 119;
                    i = 116 / (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                    c2 = (char) (43475 >>> (PointF.length(1.0f, 0.0f) > 2.0f ? 1 : (PointF.length(1.0f, 0.0f) == 2.0f ? 0 : -1)));
                } else {
                    iAxisFromString = 10 - MotionEvent.axisFromString("");
                    i = 92 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                    c2 = (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 43475);
                }
                m694(m695(iAxisFromString, i, c2).intern(), jSONObject, webView, null, view);
                int i3 = f282 + 119;
                f279 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m698(JSONObject jSONObject, WebView webView, View view) {
                int i = f279 + 67;
                f282 = i % 128;
                int i2 = i % 2;
                m694(m695(11 - ((Process.getThreadPriority(0) + 20) >> 6), KeyEvent.normalizeMetaState(0), (char) (((Process.getThreadPriority(0) + 20) >> 6) + 39413)).intern(), jSONObject, webView, null, view);
                int i3 = f282 + 57;
                f279 = i3 % 128;
                if (i3 % 2 != 0) {
                    return;
                }
                int i4 = 3 / 0;
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* synthetic */ void m703(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f279 + 57;
                f282 = i % 128;
                char c2 = i % 2 != 0 ? (char) 5 : 'D';
                ﻛ(jSONObject, (WebView) obj, obj2, (View) obj3);
                if (c2 != 'D') {
                    int i2 = 47 / 0;
                }
                int i3 = f282 + 55;
                f279 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m707(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f279 + 85;
                f282 = i % 128;
                boolean z2 = i % 2 == 0;
                ﾇ(jSONObject, (WebView) obj, obj2, (View) obj3);
                if (!z2) {
                    throw null;
                }
                int i2 = f282 + 67;
                f279 = i2 % 128;
                int i3 = i2 % 2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m711(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f282 + 49;
                f279 = i % 128;
                int i2 = i % 2;
                ﾒ(jSONObject, (WebView) obj, obj2, (View) obj3);
                int i3 = f279 + 81;
                f282 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private void m694(String str, JSONObject jSONObject, WebView webView, Object obj, View view) {
                cp cpVar = cp.this;
                StringBuilder sb = new StringBuilder();
                sb.append(m695(16 - TextUtils.indexOf((CharSequence) "", '0'), 102 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern());
                sb.append(str);
                cp.m610(cpVar, sb.toString(), z, false, Arrays.asList(jSONObject, webView, obj, view));
                int i = f279 + 45;
                f282 = i % 128;
                int i2 = i % 2;
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m699(JSONObject jSONObject, WebView webView, Object obj, View view) {
                int minimumFlingVelocity;
                int iKeyCodeFromString;
                char fadingEdgeLength;
                int i = f282 + 3;
                f279 = i % 128;
                if ((i % 2 == 0 ? '8' : '5') != '8') {
                    minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 9;
                    iKeyCodeFromString = 27 - KeyEvent.keyCodeFromString("");
                    fadingEdgeLength = (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 59963);
                } else {
                    minimumFlingVelocity = ViewConfiguration.getMinimumFlingVelocity() * 30 * 11;
                    iKeyCodeFromString = 90 >>> KeyEvent.keyCodeFromString("");
                    fadingEdgeLength = (char) (59963 / (ViewConfiguration.getFadingEdgeLength() - 107));
                }
                m694(m695(minimumFlingVelocity, iKeyCodeFromString, fadingEdgeLength).intern(), jSONObject, webView, obj, view);
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void m701(JSONObject jSONObject, WebView webView, View view) {
                int i = f282 + 35;
                f279 = i % 128;
                int i2 = i % 2;
                m694(m695(Color.blue(0) + 12, (Process.myTid() >> 22) + 59, (char) ExpandableListView.getPackedPositionType(0L)).intern(), jSONObject, webView, null, view);
                int i3 = f282 + 75;
                f279 = i3 % 128;
                if (!(i3 % 2 != 0)) {
                    int i4 = 82 / 0;
                }
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void m704(JSONObject jSONObject, WebView webView, View view) {
                int i = f279 + 97;
                f282 = i % 128;
                int i2 = i % 2;
                m694(m695(8 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 51 - View.MeasureSpec.getSize(0), (char) (View.resolveSizeAndState(0, 0, 0) + 62073)).intern(), jSONObject, webView, null, view);
                int i3 = f282 + 27;
                f279 = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 80 / 0;
                }
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m708(JSONObject jSONObject, WebView webView, View view) {
                int i = f279 + 125;
                f282 = i % 128;
                int i2 = i % 2;
                m694(m695(16 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 12 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (50655 - (KeyEvent.getMaxKeyCode() >> 16))).intern(), jSONObject, webView, null, view);
                int i3 = f282 + 103;
                f279 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void m705(JSONObject jSONObject, WebView webView, Object obj, View view) {
                int i = f279 + 101;
                f282 = i % 128;
                m694((!(i % 2 == 0) ? m695(51 / KeyEvent.getDeadChar(1, 1), 84 >>> TextUtils.indexOf("", "", 1), (char) TextUtils.indexOf("", "", 0, 1)) : m695(KeyEvent.getDeadChar(0, 0) + 20, 71 - TextUtils.indexOf("", "", 0), (char) TextUtils.indexOf("", "", 0, 0))).intern(), jSONObject, webView, obj, view);
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m709(JSONObject jSONObject, WebView webView, Object obj, View view) {
                int i = f282 + 17;
                f279 = i % 128;
                int i2 = i % 2;
                m694(m695(15 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (ViewConfiguration.getLongPressTimeout() >> 16) + 36, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern(), jSONObject, webView, obj, view);
                int i3 = f279 + 77;
                f282 = i3 % 128;
                if ((i3 % 2 != 0 ? 'S' : '(') != 'S') {
                    return;
                }
                int i4 = 25 / 0;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static String m695(int i, int i2, char c2) {
                String str;
                synchronized (com.ironsource.adqualitysdk.sdk.i.a.ﻛ) {
                    char[] cArr = new char[i];
                    com.ironsource.adqualitysdk.sdk.i.a.ｋ = 0;
                    while (true) {
                        int i3 = com.ironsource.adqualitysdk.sdk.i.a.ｋ;
                        if (i3 < i) {
                            cArr[i3] = (char) ((((long) f281[i2 + i3]) ^ (((long) i3) * f280)) ^ ((long) c2));
                            com.ironsource.adqualitysdk.sdk.i.a.ｋ = i3 + 1;
                        } else {
                            str = new String(cArr);
                        }
                    }
                }
                return str;
            }
        };
        int i = f248 + 81;
        f249 = i % 128;
        if ((i % 2 == 0 ? ';' : '*') == '*') {
            return uVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m627(final String str, final List<Object> list) {
        s.ﻐ(new io() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m766() {
                cp.m610(cp.this, str, false, false, list);
            }
        });
        s.ｋ(new io() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.10
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m659() {
                cp.m610(cp.this, str, true, false, list);
            }
        });
        m612(new io() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.6
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m772() {
                cp.m610(cp.this, str, false, true, list);
            }
        }, true);
        int i = f249 + 7;
        f248 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private l m607(final l lVar, final l lVar2) {
        int i = f248 + 63;
        f249 = i % 128;
        int i2 = i % 2;
        if (lVar == null) {
            lVar = new l();
            int i3 = f249 + 51;
            f248 = i3 % 128;
            int i4 = i3 % 2;
        }
        if (lVar2 == null) {
            lVar2 = new l();
        }
        return new l() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.12
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final /* synthetic */ void m679(JSONObject jSONObject, Object obj, Object obj2) {
                ﾇ(jSONObject, (WebView) obj, (Activity) obj2);
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final /* synthetic */ void m682(JSONObject jSONObject, Object obj, Object obj2) {
                ｋ(jSONObject, (WebView) obj, (Activity) obj2);
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* synthetic */ void m684(JSONObject jSONObject, Object obj, Object obj2) {
                ﻛ(jSONObject, (WebView) obj, (Activity) obj2);
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* synthetic */ void m688(JSONObject jSONObject, Object obj, Object obj2) {
                ﻐ(jSONObject, (WebView) obj, (Activity) obj2);
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m692(JSONObject jSONObject, Object obj, Object obj2) {
                ﾒ(jSONObject, (WebView) obj, (Activity) obj2);
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void m678(JSONObject jSONObject, WebView webView, Activity activity) {
                lVar2.ﻐ(jSONObject, webView, activity);
                s.ﻐ(new f.AnonymousClass1(lVar, jSONObject, webView, activity));
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m680(JSONObject jSONObject, WebView webView, Activity activity) {
                lVar2.ﻛ(jSONObject, webView, activity);
                s.ﻐ(new e.AnonymousClass5(lVar, jSONObject, webView, activity));
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* synthetic */ void m685(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                ﾇ(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* synthetic */ void m689(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                ﾒ(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final /* synthetic */ void m693(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                ﻛ(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void m683(JSONObject jSONObject, WebView webView, Activity activity) {
                lVar2.ｋ(jSONObject, webView, activity);
                s.ﻐ(new a.AnonymousClass1(lVar, jSONObject, webView, activity));
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void m686(JSONObject jSONObject, WebView webView, Activity activity) {
                lVar2.ﾇ(jSONObject, webView, activity);
                s.ﻐ(new b.AnonymousClass3(lVar, jSONObject, webView, activity));
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m690(JSONObject jSONObject, WebView webView, Activity activity) {
                lVar2.ﾒ(jSONObject, webView, activity);
                s.ﻐ(new g.AnonymousClass5(lVar, jSONObject, webView, activity));
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m681(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                lVar2.ﻛ(jSONObject, webView, obj, activity);
                s.ﻐ(new c.AnonymousClass3(lVar, jSONObject, webView, obj, activity));
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void m687(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                lVar2.ﾇ(jSONObject, webView, obj, activity);
                s.ﻐ(new d.AnonymousClass3(lVar, jSONObject, webView, obj, activity));
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m691(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                lVar2.ﾒ(jSONObject, webView, obj, activity);
                s.ﻐ(new j.AnonymousClass3(lVar, jSONObject, webView, obj, activity));
            }
        };
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m628(String str, boolean z, boolean z2, List<Object> list) {
        try {
            do doVar = this.f260.ﾇ(str);
            if (doVar != null) {
                dt dtVar = this.f260.ｋ(doVar.ﾒ());
                if ((dtVar != null ? '8' : (char) 19) != 19) {
                    if ((z == doVar.ﻐ() ? '/' : 'F') == '/' && z2 == doVar.ｋ()) {
                        int i = f249 + 29;
                        f248 = i % 128;
                        int i2 = i % 2;
                        if (r.ﻛ().ﾒ()) {
                            cq.ﾇ(m647(), str);
                        }
                        dtVar.ﾒ(this.f264, this, list);
                        return;
                    }
                    return;
                }
                String strM647 = m647();
                StringBuilder sb = new StringBuilder();
                sb.append(m639("왫\ue208캸\ud9bcঅ譑\ue817똷儁즃㥆菱\udebdꀀ䱬뿊쥉\uf581\udefc溳夫䠫", 21 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern());
                sb.append(doVar.ﾒ());
                sb.append(m639("틣\u09c5湷쒢Ჟ믽ࣆ㰕熎杊", 9 - Process.getGidForName("")).intern());
                cq.ﻐ(strM647, sb.toString(), null);
                int i3 = f248 + 103;
                f249 = i3 % 128;
                int i4 = i3 % 2;
            }
        } catch (Throwable th) {
            String strM648 = m647();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m639("䷎ᚮ\uf8a2駎夫䠫䂾裏熎杊쒶誾僭䁓ꨚ䐆栵㴘簌櫵ٶ㹗", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 20).intern());
            sb2.append(str);
            cq.ﻐ(strM648, sb2.toString(), th);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private t m608(final t tVar, final t tVar2) {
        int i = f249 + 31;
        f248 = i % 128;
        int i2 = i % 2;
        if (tVar == null) {
            tVar = new t();
        }
        if (tVar2 == null) {
            tVar2 = new t();
            int i3 = f248 + 37;
            f249 = i3 % 128;
            int i4 = i3 % 2;
        }
        return new t() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.16
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final /* synthetic */ void m747(JSONObject jSONObject, Object obj, Object obj2) {
                ﾇ(jSONObject, (View) obj, (Activity) obj2);
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final /* synthetic */ void m749(JSONObject jSONObject, Object obj, Object obj2) {
                ｋ(jSONObject, (View) obj, (Activity) obj2);
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* synthetic */ void m752(JSONObject jSONObject, Object obj, Object obj2) {
                ﻛ(jSONObject, (View) obj, (Activity) obj2);
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* synthetic */ void m756(JSONObject jSONObject, Object obj, Object obj2) {
                ﾒ(jSONObject, (View) obj, (Activity) obj2);
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final /* synthetic */ void m760(JSONObject jSONObject, Object obj, Object obj2) {
                ﻐ(jSONObject, (View) obj, (Activity) obj2);
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void m746(JSONObject jSONObject, View view, Activity activity) {
                tVar2.ﻐ(jSONObject, view, activity);
                s.ﻐ(new g.AnonymousClass5(tVar, jSONObject, view, activity));
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m748(JSONObject jSONObject, View view, Activity activity) {
                tVar2.ﻛ(jSONObject, view, activity);
                s.ﻐ(new e.AnonymousClass5(tVar, jSONObject, view, activity));
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m753(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                ｋ(jSONObject, (View) obj, obj2, (Activity) obj3);
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m757(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                ﾇ(jSONObject, (View) obj, obj2, (Activity) obj3);
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m761(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                ﾒ(jSONObject, (View) obj, obj2, (Activity) obj3);
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void m751(JSONObject jSONObject, View view, Object obj, Activity activity) {
                tVar2.ｋ(jSONObject, view, obj, activity);
                s.ﻐ(new d.AnonymousClass3(tVar, jSONObject, view, obj, activity));
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void m754(JSONObject jSONObject, View view, Activity activity) {
                tVar2.ﾇ(jSONObject, view, activity);
                s.ﻐ(new b.AnonymousClass3(tVar, jSONObject, view, activity));
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m759(JSONObject jSONObject, View view, Object obj, Activity activity) {
                tVar2.ﾒ(jSONObject, view, obj, activity);
                s.ﻐ(new c.AnonymousClass3(tVar, jSONObject, view, obj, activity));
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void m750(JSONObject jSONObject, View view, Activity activity) {
                tVar2.ｋ(jSONObject, view, activity);
                s.ﻐ(new a.AnonymousClass1(tVar, jSONObject, view, activity));
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void m755(JSONObject jSONObject, View view, Object obj, Activity activity) {
                tVar2.ﾇ(jSONObject, view, obj, activity);
                s.ﻐ(new j.AnonymousClass3(tVar, jSONObject, view, obj, activity));
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m758(JSONObject jSONObject, View view, Activity activity) {
                tVar2.ﾒ(jSONObject, view, activity);
                s.ﻐ(new f.AnonymousClass1(tVar, jSONObject, view, activity));
            }
        };
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private jo m606(final List<String> list) {
        jo joVar = new jo() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.5

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static short[] f313 = null;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static byte[] f314 = {-107, -78, -73, -112, 106, 77, -95, 71, -102, 107, 76, -103, -81, -93, 83, -85, 81, 94, 67, -113, -82, 66, -92, 121, -120, -81, -101, -34, 111, -107, 107, -109, 99, 104, 127, -69, -100, 112, -106, 75, -76, 98, 77};

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static int f315 = 1;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f316 = 0;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f317 = -194990505;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f318 = 118;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f319 = -1585527044;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m770(Activity activity) {
                int i = f316 + 109;
                f315 = i % 128;
                int i2 = i % 2;
                m768(m767((byte) (80 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (short) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), TextUtils.indexOf((CharSequence) "", '0', 0, 0) - 118, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 194990515, View.resolveSize(0, 0) + 1585527155).intern(), activity, list);
                int i3 = f316 + 47;
                f315 = i3 % 128;
                if (i3 % 2 != 0) {
                } else {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static String m767(byte b2, short s, int i, int i2, int i3) {
                String string;
                synchronized (k.ﮐ) {
                    StringBuilder sb = new StringBuilder();
                    int i4 = f318;
                    int i5 = i + i4;
                    boolean z = i5 == -1;
                    if (z) {
                        byte[] bArr = f314;
                        i5 = bArr != null ? (byte) (bArr[f317 + i2] + i4) : (short) (f313[f317 + i2] + i4);
                    }
                    if (i5 > 0) {
                        k.ｋ = ((i2 + i5) - 2) + f317 + (z ? 1 : 0);
                        k.ﻐ = b2;
                        char c2 = (char) (i3 + f319);
                        k.ﾇ = c2;
                        sb.append(c2);
                        k.ﻛ = k.ﾇ;
                        k.ﾒ = 1;
                        while (k.ﾒ < i5) {
                            byte[] bArr2 = f314;
                            if (bArr2 != null) {
                                int i6 = k.ｋ;
                                k.ｋ = i6 - 1;
                                k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                            } else {
                                short[] sArr = f313;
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

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private void m768(String str, final Activity activity, List<String> list2) {
                int i = f316 + 75;
                f315 = i % 128;
                int i2 = i % 2;
                if (cp.m614(activity, list2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(m767((byte) (ExpandableListView.getPackedPositionType(0L) + 98), (short) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), (-119) - (ViewConfiguration.getFadingEdgeLength() >> 16), (ViewConfiguration.getEdgeSlop() >> 16) + 194990531, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1585527109).intern());
                    sb.append(str);
                    final String string = sb.toString();
                    cp.m610(cp.this, string, true, false, Collections.singletonList(activity));
                    s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.5.3
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m771() {
                            cp.m610(cp.this, string, false, false, Collections.singletonList(activity));
                        }
                    });
                }
                int i3 = f316 + 11;
                f315 = i3 % 128;
                int i4 = i3 % 2;
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m769(Activity activity) {
                int i = f315 + 115;
                f316 = i % 128;
                int i2 = i % 2;
                m768(m767((byte) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 77), (short) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), (-118) - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 194990505 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), View.MeasureSpec.getMode(0) + 1585527155).intern(), activity, list);
                int i3 = f315 + 33;
                f316 = i3 % 128;
                if ((i3 % 2 != 0 ? (char) 29 : 'T') == 'T') {
                } else {
                    throw null;
                }
            }
        };
        int i = f249 + 85;
        f248 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        return joVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m612(final io ioVar, boolean z) {
        int i = f249 + 109;
        f248 = i % 128;
        try {
            if (i % 2 != 0) {
                throw null;
            }
            if (z) {
                s.ﾇ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cp.8
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m774() {
                        s.ﾒ(ioVar);
                    }
                });
                int i2 = f249 + 59;
                f248 = i2 % 128;
                int i3 = i2 % 2;
                return;
            }
            s.ﾒ(ioVar);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m632(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (com.ironsource.adqualitysdk.sdk.i.f.ﾒ) {
            char[] cArr2 = com.ironsource.adqualitysdk.sdk.i.f.ﾒ(f253, cArr, i);
            com.ironsource.adqualitysdk.sdk.i.f.ﾇ = 4;
            while (true) {
                int i2 = com.ironsource.adqualitysdk.sdk.i.f.ﾇ;
                if (i2 < cArr2.length) {
                    com.ironsource.adqualitysdk.sdk.i.f.ﻛ = i2 - 4;
                    int i3 = com.ironsource.adqualitysdk.sdk.i.f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) com.ironsource.adqualitysdk.sdk.i.f.ﻛ) * f253));
                    com.ironsource.adqualitysdk.sdk.i.f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }
}
