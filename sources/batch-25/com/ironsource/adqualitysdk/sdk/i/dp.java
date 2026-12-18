package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dp {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f592 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static long f593 = 5895669425122557311L;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f594 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private Map<String, dt> f595;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private Map<String, Cdo> f596;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private List<dn> f597;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f598;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f599;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private List<String> f600;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f601;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static <T> List<T> m797(List<T> list) {
        if ((list != null ? 'G' : '>') == 'G') {
            int i = f592 + 33;
            f594 = i % 128;
            int i2 = i % 2;
            return list;
        }
        ArrayList arrayList = new ArrayList();
        int i3 = f594 + 7;
        f592 = i3 % 128;
        if ((i3 % 2 != 0 ? '/' : '4') != '/') {
            return arrayList;
        }
        int i4 = 34 / 0;
        return arrayList;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static <K, V> Map<K, V> m798(Map<K, V> map) {
        int i = f592 + 31;
        f594 = i % 128;
        if (!(i % 2 != 0)) {
            int i2 = 22 / 0;
            if (!(map == null)) {
                return map;
            }
        } else if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap();
        int i3 = f594 + 25;
        f592 = i3 % 128;
        int i4 = i3 % 2;
        return map2;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final List<dn> m799() {
        int i = f592 + R$styleable.AppCompatTheme_switchStyle;
        int i2 = i % 128;
        f594 = i2;
        int i3 = i % 2;
        List<dn> list = this.f597;
        int i4 = i2 + 95;
        f592 = i4 % 128;
        if ((i4 % 2 != 0 ? '6' : ' ') == ' ') {
            return list;
        }
        int i5 = 94 / 0;
        return list;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final Map<String, Cdo> m800() {
        int i = f594 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        int i2 = i % 128;
        f592 = i2;
        int i3 = i % 2;
        Map<String, Cdo> map = this.f596;
        int i4 = i2 + 77;
        f594 = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final List<String> m801() {
        int i = f594 + R$styleable.AppCompatTheme_textColorSearchUrl;
        f592 = i % 128;
        if (i % 2 == 0) {
            return this.f600;
        }
        int i2 = 58 / 0;
        return this.f600;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m802() {
        int i = f592 + R$styleable.AppCompatTheme_switchStyle;
        int i2 = i % 128;
        f594 = i2;
        if (i % 2 == 0) {
            throw null;
        }
        String str = this.f599;
        int i3 = i2 + 49;
        f592 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Map<String, dt> m804() {
        Map<String, dt> map;
        int i = f594;
        int i2 = i + R$styleable.AppCompatTheme_windowActionBar;
        f592 = i2 % 128;
        if (!(i2 % 2 != 0)) {
            map = this.f595;
        } else {
            map = this.f595;
            int i3 = 4 / 0;
        }
        int i4 = i + 33;
        f592 = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m805() {
        int i = f592 + 19;
        int i2 = i % 128;
        f594 = i2;
        int i3 = i % 2;
        boolean z = this.f598;
        int i4 = i2 + R$styleable.AppCompatTheme_textColorSearchUrl;
        f592 = i4 % 128;
        if ((i4 % 2 != 0 ? '\b' : (char) 30) == 30) {
            return z;
        }
        int i5 = 9 / 0;
        return z;
    }

    public dp(final String str, String str2, JSONObject jSONObject) {
        this.f601 = dw.m840(str2);
        this.f599 = dw.m840(jSONObject.optString(m796("봌菫샍ƹ䚉", 16097 - ExpandableListView.getPackedPositionGroup(0L)).intern()));
        this.f598 = jSONObject.optBoolean(m796("봞䙐䮖䳬倹喟廒成", 64333 - ExpandableListView.getPackedPositionType(0L)).intern());
        this.f600 = m797(kc.ｋ(jSONObject.optJSONArray(m796("봒妵瑌ጐ⾦쩦\ue116", 58543 - TextUtils.indexOf("", "")).intern()), new kc.b<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.dp.5
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* synthetic */ Object m809(JSONArray jSONArray, int i) {
                return dw.m840(jSONArray.optString(i));
            }
        }));
        this.f597 = m797(kc.ｋ(jSONObject.optJSONArray(m796("봌ս췅鐿岓", TextUtils.lastIndexOf("", '0') + 47208).intern()), new kc.b<dn>() { // from class: com.ironsource.adqualitysdk.sdk.i.dp.3
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* synthetic */ Object m808(JSONArray jSONArray, int i) {
                return new dn(jSONArray.optJSONObject(i));
            }
        }));
        this.f596 = m798(kc.ｋ(jSONObject.optJSONObject(m796("봚\ue166ׄꡜ첷猧", View.MeasureSpec.makeMeasureSpec(0, 0) + 23663).intern()), new kc.c<Cdo>() { // from class: com.ironsource.adqualitysdk.sdk.i.dp.1
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final /* synthetic */ Object m806(JSONObject jSONObject2, String str3) {
                return new Cdo(jSONObject2.optJSONObject(str3));
            }
        }));
        this.f595 = m798(kc.ｋ(jSONObject.optJSONObject(m796("봒樻ፉ㡴\ue194躾럊", TextUtils.lastIndexOf("", '0', 0) + 55074).intern()), new kc.c<dt>() { // from class: com.ironsource.adqualitysdk.sdk.i.dp.2
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final /* synthetic */ Object m807(JSONObject jSONObject2, String str3) {
                return new dt(str, str3, jSONObject2.optJSONObject(str3));
            }
        }));
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m796(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f593);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m803() {
        String str;
        int i = f594;
        int i2 = i + 93;
        f592 = i2 % 128;
        if (i2 % 2 == 0) {
            str = this.f601;
        } else {
            str = this.f601;
            int i3 = 78 / 0;
        }
        int i4 = i + 33;
        f592 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
