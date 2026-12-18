package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class dj {

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private static char f375 = 35261;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private static int f376 = 0;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static int f377 = 1;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static long f378 = 4868865621034081255L;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static char f379 = 29488;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static char f380 = 61763;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static char f381 = 17599;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private Map<String, dp> f382;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private String f383;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private String f384;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private String f385;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private dr f386;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private dl f387;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f388;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private dr f389;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f390;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f391;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private JSONObject f392;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m794(JSONObject jSONObject) {
        int i = f376 + 47;
        f377 = i % 128;
        int i2 = i % 2;
        Iterator<String> itKeys = jSONObject.keys();
        while (true) {
            if (!(itKeys.hasNext())) {
                return;
            }
            String next = itKeys.next();
            this.f389.ﻐ(next, jSONObject.opt(next));
            int i3 = f376 + 53;
            f377 = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m796(dj djVar) {
        int i = f377;
        int i2 = i + 1;
        f376 = i2 % 128;
        char c = i2 % 2 != 0 ? ' ' : 'G';
        String str = djVar.f388;
        if (c == ' ') {
            throw null;
        }
        int i3 = i + 51;
        f376 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m800() {
        int i = f377 + 95;
        f376 = i % 128;
        if (i % 2 == 0) {
            return this.f385;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m802() {
        int i = f376 + 71;
        f377 = i % 128;
        if (i % 2 != 0) {
            return this.f390;
        }
        int i2 = 20 / 0;
        return this.f390;
    }

    public dj(String str, dr drVar) {
        try {
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
            this.f392 = jSONObjectJsonObjectInit;
            this.f389 = drVar;
            this.f388 = jSONObjectJsonObjectInit.optString(m793("ᮉ\udf1b銰噕", 50332 - TextUtils.lastIndexOf("", '0', 0, 0)).intern());
            this.f391 = this.f392.optString(m795("䠺➠㎌觖\uf76eင嚽氺\uf60e鯫\uec7f㽬", Drawable.resolveOpacity(0, 0) + 11).intern());
            this.f390 = this.f392.optString(m793("ᮑ舗⢿휫線\ue461苷", 39318 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern());
            this.f383 = this.f392.optString(m793("ᮊ읉ꈇ跡梟呯", TextUtils.indexOf((CharSequence) "", '0', 0) + 56520).intern());
            this.f385 = this.f392.optString(m795("◥缮ᯣᡔ䣫\ud91e", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 6).intern());
            if (this.f392.has(m795("鈉詷啊ໃ삯벍컰삾빉졗踿禸", 12 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern())) {
                m794(this.f392.optJSONObject(m795("鈉詷啊ໃ삯벍컰삾빉졗踿禸", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 12).intern()));
            }
        } catch (Throwable th) {
            cq.ﻐ(this.f388, m795("㛽톻\ued5a畨⧲缠ᄌ뎂六\ue78f䠮껝\ueb57指ዘ㿒꾁꜅曲땴醺捨Ԕ넣ዘ㿒꾁꜅紙ట\udac3̜", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 31).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m793(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f378);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final Map<String, dp> m797() {
        int i = f377 + 67;
        f376 = i % 128;
        int i2 = i % 2;
        if (this.f382 == null) {
            this.f382 = kc.ｋ(this.f392.optJSONObject(m795("´푔㤩䒿삲슏厐\ud8e9\uf612藇", 9 - View.getDefaultSize(0, 0)).intern()), new kc.c<dp>() { // from class: com.ironsource.adqualitysdk.sdk.i.dj.5
                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final /* synthetic */ Object m809(JSONObject jSONObject, String str) {
                    return new dp(dj.m796(dj.this), str, jSONObject.optJSONObject(str));
                }
            });
            int i3 = f376 + 69;
            f377 = i3 % 128;
            int i4 = i3 % 2;
        }
        Map<String, dp> map = this.f382;
        int i5 = f377 + 57;
        f376 = i5 % 128;
        if ((i5 % 2 != 0 ? '(' : '!') == '!') {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final dl m798() {
        int i = f376 + 39;
        f377 = i % 128;
        if (!(i % 2 != 0)) {
            throw null;
        }
        if (this.f387 == null) {
            this.f387 = new dl(this.f392.optJSONObject(m793("ᮐ较㎇Ʝ䮊ﾇ掖ឪ뮜", 37889 - (ViewConfiguration.getTapTimeout() >> 16)).intern()));
            int i2 = f376 + 41;
            f377 = i2 % 128;
            int i3 = i2 % 2;
        }
        return this.f387;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final dr m799() {
        int i = f376 + 79;
        f377 = i % 128;
        int i2 = i % 2;
        if (this.f386 == null) {
            dr drVar = new dr(kc.ｋ(this.f392.optJSONObject(m793("ᮄ䚹ꇫఇ潗쩡", (Process.myTid() >> 22) + 23857).intern()), new kc.c<Object>() { // from class: com.ironsource.adqualitysdk.sdk.i.dj.1

                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                private static int f393 = 1;

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static int f394 = 0;

                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                private static int f395 = 125;

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final Object m807(JSONObject jSONObject, String str) {
                    int i3 = f393 + 39;
                    f394 = i3 % 128;
                    int i4 = i3 % 2;
                    try {
                        String strOptString = jSONObject.optString(str);
                        if (jSONObject.opt(str) instanceof String) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(m806(Color.argb(0, 0, 0, 0) + 1, 1 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 159 - View.resolveSize(0, 0), "\u0000", true).intern());
                            sb.append(strOptString);
                            sb.append(m806((Process.myTid() >> 22) + 1, 1 - (ViewConfiguration.getTapTimeout() >> 16), (ViewConfiguration.getWindowTouchSlop() >> 8) + 159, "\u0000", true).intern());
                            strOptString = sb.toString();
                            int i5 = f393 + 59;
                            f394 = i5 % 128;
                            int i6 = i5 % 2;
                        }
                        String strM796 = dj.m796(dj.this);
                        return new ds(strM796, strOptString).ﻐ(dq.ﻛ(strM796, strOptString, strOptString));
                    } catch (Throwable th) {
                        String strM797 = dj.m796(dj.this);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m806((ViewConfiguration.getPressedStateDuration() >> 16) + 3, 13 - ExpandableListView.getPackedPositionChild(0L), 219 - TextUtils.lastIndexOf("", '0', 0), "\u0013\u0013￦\uffc1\b\u000f\n\u0014\u0013\u0002\u0011\uffc1\u0013\u0010", true).intern());
                        sb2.append(str);
                        sb2.append(m806(7 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 9 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 208 - TextUtils.lastIndexOf("", '0', 0, 0), " \u001f\u001a\u001b\u000fￌￌ￦", true).intern());
                        sb2.append(jSONObject.optString(str));
                        cq.ﻐ(strM797, sb2.toString(), th);
                        return null;
                    }
                }

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static String m806(int i3, int i4, int i5, String str, boolean z) {
                    String str2;
                    Object charArray = str;
                    if (str != null) {
                        charArray = str.toCharArray();
                    }
                    char[] cArr = (char[]) charArray;
                    synchronized (b.ﻛ) {
                        char[] cArr2 = new char[i4];
                        b.ｋ = 0;
                        while (true) {
                            int i6 = b.ｋ;
                            if (i6 >= i4) {
                                break;
                            }
                            b.ﻐ = cArr[i6];
                            cArr2[b.ｋ] = (char) (b.ﻐ + i5);
                            int i7 = b.ｋ;
                            cArr2[i7] = (char) (cArr2[i7] - f395);
                            b.ｋ = i7 + 1;
                        }
                        if (i3 > 0) {
                            b.ﾇ = i3;
                            char[] cArr3 = new char[i4];
                            System.arraycopy(cArr2, 0, cArr3, 0, i4);
                            int i8 = b.ﾇ;
                            System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                            int i9 = b.ﾇ;
                            System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                        }
                        if (z) {
                            char[] cArr4 = new char[i4];
                            b.ｋ = 0;
                            while (true) {
                                int i10 = b.ｋ;
                                if (i10 >= i4) {
                                    break;
                                }
                                cArr4[i10] = cArr2[(i4 - i10) - 1];
                                b.ｋ = i10 + 1;
                            }
                            cArr2 = cArr4;
                        }
                        str2 = new String(cArr2);
                    }
                    return str2;
                }
            }), this.f389, true);
            this.f386 = drVar;
            drVar.ﻛ(kc.ｋ(this.f392.optJSONArray(m795("袢뿜斊᧰厐\ud8e9\uf612藇", 7 - (KeyEvent.getMaxKeyCode() >> 16)).intern()), new kc.b<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.dj.3
                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                public final /* synthetic */ Object m808(JSONArray jSONArray, int i3) {
                    return dw.ﾒ(jSONArray.optString(i3));
                }
            }));
        }
        dr drVar2 = this.f386;
        int i3 = f377 + 33;
        f376 = i3 % 128;
        int i4 = i3 % 2;
        return drVar2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m803(String str) {
        int i = f376;
        int i2 = i + 75;
        f377 = i2 % 128;
        int i3 = i2 % 2;
        if ((this.f384 == null ? ')' : 'D') != 'D') {
            int i4 = i + 1;
            f377 = i4 % 128;
            int i5 = i4 % 2;
            Map map = kc.ﾒ(this.f392.optJSONObject(m793("ᮔ᱀ᐊ\u0cfa҄㵩㔒\u2dd7░幈嘯代䚱罳眤濥枹顧", (ViewConfiguration.getScrollBarSize() >> 8) + 1987).intern()));
            if (map != null) {
                ArrayList arrayList = new ArrayList(map.keySet());
                Collections.sort(arrayList, new Comparator<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.dj.2
                    @Override // java.util.Comparator
                    public final /* synthetic */ int compare(String str2, String str3) {
                        return kd.ﾇ(str2, str3);
                    }
                });
                String str2 = null;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int i6 = f377 + 85;
                    f376 = i6 % 128;
                    int i7 = i6 % 2;
                    String str3 = (String) it.next();
                    if (kd.ﾇ(str, str3) >= 0) {
                        str2 = (String) map.get(str3);
                    }
                }
                this.f384 = str2;
            }
        }
        return this.f384;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m804() {
        int i = f377;
        int i2 = i + 123;
        f376 = i2 % 128;
        if (!(i2 % 2 == 0)) {
            throw null;
        }
        String str = this.f383;
        int i3 = i + 73;
        f376 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m805() {
        int i = f376;
        int i2 = i + 109;
        f377 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.f388;
        int i4 = i + 115;
        f377 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m801() {
        int i = f376;
        int i2 = i + 103;
        f377 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.f391;
        int i4 = i + 13;
        f377 = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m795(String str, int i) {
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
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f381)) ^ ((c2 >>> 5) + f375)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f380) ^ ((c3 + i3) ^ ((c3 << 4) + f379))));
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
}
