package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f68 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f69 = -1199201337393076760L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f70;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Map<String, v> f73 = new HashMap();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Map<String, aa> f71 = new HashMap();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Map<String, z> f72 = new HashMap();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ Map m104(y yVar) {
        int i = f70;
        int i2 = i + 55;
        f68 = i2 % 128;
        int i3 = i2 % 2;
        Map<String, aa> map = yVar.f71;
        int i4 = i + 93;
        f68 = i4 % 128;
        if (i4 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ Map m108(y yVar) {
        int i = f70 + 43;
        f68 = i % 128;
        boolean z = i % 2 != 0;
        Map<String, z> map = yVar.f72;
        if (z) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ String m109(JSONObject jSONObject) {
        int i = f68 + 95;
        f70 = i % 128;
        if ((i % 2 != 0 ? 'Y' : 'X') != 'Y') {
            return m107(jSONObject);
        }
        m107(jSONObject);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m112(final JSONObject jSONObject, final u uVar) {
        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.y.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m117() {
                String strM109 = y.m109(jSONObject);
                aa aaVar = (aa) y.m104(y.this).get(strM109);
                if (aaVar == null) {
                    aaVar = new aa(jSONObject);
                    y.m104(y.this).put(strM109, aaVar);
                } else {
                    aaVar.ﾇ(jSONObject);
                }
                aaVar.ﾇ(uVar);
            }
        });
        int i = f70 + 111;
        f68 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ Map m105(y yVar) {
        int i = f70;
        int i2 = i + 119;
        f68 = i2 % 128;
        boolean z = i2 % 2 != 0;
        Map<String, v> map = yVar.f73;
        if (!z) {
            throw null;
        }
        int i3 = i + 5;
        f68 = i3 % 128;
        int i4 = i3 % 2;
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m110() {
        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.y.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m121() {
                ArrayList arrayList = new ArrayList(y.m105(y.this).values());
                y.m105(y.this).clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((v) it.next()).ﻐ();
                }
            }
        });
        int i = f68 + 107;
        f70 = i % 128;
        if (i % 2 == 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m111() {
        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.y.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m119() {
                ArrayList arrayList = new ArrayList(y.m104(y.this).values());
                y.m104(y.this).clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((aa) it.next()).ﻐ();
                }
            }
        });
        int i = f70 + 121;
        f68 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m114(final JSONObject jSONObject, final t tVar, final is isVar) {
        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.y.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m118() {
                String strM109 = y.m109(jSONObject);
                z zVar = (z) y.m108(y.this).get(strM109);
                if (zVar == null) {
                    zVar = new z(jSONObject, isVar);
                    y.m108(y.this).put(strM109, zVar);
                } else {
                    zVar.ﻐ(jSONObject, isVar);
                }
                zVar.ﾇ(tVar);
            }
        });
        int i = f68 + 19;
        f70 = i % 128;
        if ((i % 2 != 0 ? ':' : 'Q') == 'Q') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m115(final JSONObject jSONObject, final l lVar, final jf jfVar, final iq iqVar) {
        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.y.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m120() {
                String strM109 = y.m109(jSONObject);
                v vVar = (v) y.m105(y.this).get(strM109);
                if (vVar == null) {
                    vVar = new v(jSONObject, iqVar);
                    y.m105(y.this).put(strM109, vVar);
                } else {
                    vVar.ﾒ(iqVar);
                    vVar.ﾒ(jSONObject);
                }
                vVar.ﾇ(lVar);
                vVar.ﻛ(jfVar);
            }
        });
        int i = f70 + 81;
        f68 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m106(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f69);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m113() {
        s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.y.9
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m122() {
                ArrayList arrayList = new ArrayList(y.m108(y.this).values());
                y.m108(y.this).clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((z) it.next()).ｋ();
                }
            }
        });
        int i = f70 + 93;
        f68 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m116(JSONObject jSONObject, t tVar) {
        int i = f70 + 57;
        f68 = i % 128;
        char c = i % 2 == 0 ? (char) 17 : '\\';
        m114(jSONObject, tVar, null);
        if (c != 17) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m107(JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder();
        sb.append(jSONObject.optString(m106("▁좁ﾒ\ue298醓蒹ꮣ庭䶹炸柀૮㧙Ⳋ", 60679 - TextUtils.getTrimmedLength("")).intern()));
        sb.append(m106("◆", 32490 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
        sb.append(jSONObject.optString(m106("▉﮷駟뼺嵰犦ჼ㘜푄\uf582诨꤀佁浲", 56891 - View.resolveSize(0, 0)).intern()));
        sb.append(jSONObject.optString(m106("▞\udc1c횷쥈쏟얕ﰧ\uf6d0\ue973\ue323\ue5ab鰺雑", (ViewConfiguration.getJumpTapTimeout() >> 16) + 63901).intern()));
        sb.append(jSONObject.optString(m106("▉캽\uf3dc\ue412襉뉪ꚍ䯓簁愢ੱ㺽⏅퓸藍", 60209 - View.resolveSizeAndState(0, 0, 0)).intern()));
        String string = sb.toString();
        int i = f70 + 47;
        f68 = i % 128;
        if (!(i % 2 == 0)) {
            return string;
        }
        throw null;
    }
}
