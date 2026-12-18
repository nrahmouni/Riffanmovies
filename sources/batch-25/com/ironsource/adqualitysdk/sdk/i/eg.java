package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.leaf.library.R$styleable;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class eg extends ej {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f718 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f719 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int[] f720 = {-405170401, 90346153, -500461674, -1283309533, -2011764121, -1886511268, 536288967, -1998981079, -1265893219, -1573804769, -1515868198, -168166575, 117959913, -968067837, 393849155, 669992311, -1830006624, 45022515};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ee f721;

    @Override // com.ironsource.adqualitysdk.sdk.i.ej
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj == null) || eg.class != obj.getClass()) {
            return false;
        }
        if (!super.equals(obj)) {
            int i = f719 + 19;
            f718 = i % 128;
            int i2 = i % 2;
            return false;
        }
        eg egVar = (eg) obj;
        ee eeVar = this.f721;
        if (eeVar == null) {
            return egVar.f721 == null;
        }
        int i3 = f719 + 27;
        f718 = i3 % 128;
        boolean z = i3 % 2 != 0;
        ee eeVar2 = egVar.f721;
        if (!z) {
            return eeVar.equals(eeVar2);
        }
        eeVar.equals(eeVar2);
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        int i = f718 + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f719 = i % 128;
        int i2 = i % 2;
        du duVarM873 = m884().m873(drVar, cpVar);
        du duVarM874 = m880().m873(drVar, cpVar);
        try {
            Object objM832 = m885().m873(drVar, cpVar).m832();
            if ((objM832 instanceof JSONObject ? 'E' : '_') != '_') {
                ((JSONObject) objM832).put((String) duVarM873.m832(), duVarM874.m832());
            } else {
                if (objM832 instanceof JSONArray) {
                    ((JSONArray) objM832).put(duVarM873.m837().intValue(), duVarM874.m832());
                } else if (objM832 instanceof Map) {
                    int i3 = f719 + 53;
                    f718 = i3 % 128;
                    if (i3 % 2 != 0) {
                        ((Map) objM832).put(duVarM873.m832(), duVarM874.m832());
                        throw null;
                    }
                    ((Map) objM832).put(duVarM873.m832(), duVarM874.m832());
                } else {
                    if (objM832 instanceof List) {
                        ((List) objM832).set(duVarM873.m837().intValue(), duVarM874.m832());
                    } else if (objM832.getClass().isArray()) {
                        ((Object[]) objM832)[duVarM873.m837().intValue()] = duVarM874.m832();
                        int i4 = f719 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
                        f718 = i4 % 128;
                        int i5 = i4 % 2;
                    } else {
                        String str = cpVar.ﺙ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m879(new int[]{-1663869227, -10748094, -484951422, -2076391795, 399102204, -7247341, 2146948538, -622712800, -418522293, -1931587187, -1694235183, -806785779, 1778035557, -729110223, 835476238, -1688099229, -136523524, -241334155, 1564979787, 1844983954, -733406461, 1853471376}, 41 - TextUtils.lastIndexOf("", '0', 0, 0)).intern());
                        sb.append(this);
                        sb.append(m872());
                        sb.append(m879(new int[]{386129766, 245734933, 1167976963, 2015217694, 1530180641, -520103584, 1063949491, -936832285, 1453749157, 1084501516, 1072069617, -305005421, 269882778, 2065630678, -1817936495, -1752843798, 1637611197, 313505183, -613815350, -1358209972, -1412307754, 700152628}, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 41).intern());
                        sb.append(objM832);
                        cq.m569(str, sb.toString(), null);
                    }
                }
            }
        } catch (Exception e) {
            String str2 = cpVar.ﺙ();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m879(new int[]{-1663869227, -10748094, -484951422, -2076391795, 399102204, -7247341, 2146948538, -622712800, -418522293, -1931587187, -1694235183, -806785779, 1778035557, -729110223, 835476238, -1688099229, -136523524, -241334155, 1564979787, 1844983954, -733406461, 1853471376}, TextUtils.getOffsetBefore("", 0) + 42).intern());
            sb2.append(this);
            sb2.append(m872());
            cq.m569(str2, sb2.toString(), e);
        }
        int i6 = f719 + 73;
        f718 = i6 % 128;
        if (i6 % 2 == 0) {
            return duVarM874;
        }
        int i7 = 84 / 0;
        return duVarM874;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m879(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f720.clone();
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ee m880() {
        int i = f718;
        int i2 = i + 67;
        f719 = i2 % 128;
        int i3 = i2 % 2;
        ee eeVar = this.f721;
        int i4 = i + 83;
        f719 = i4 % 128;
        int i5 = i4 % 2;
        return eeVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ej
    public final int hashCode() {
        int i = f718 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f719 = i % 128;
        int i2 = i % 2;
        int iHashCode = super.hashCode() * 31;
        ee eeVar = this.f721;
        int iHashCode2 = iHashCode + (eeVar == null ? 0 : eeVar.hashCode());
        int i3 = f719 + 17;
        f718 = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode2;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ej
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(m879(new int[]{-2133606961, 677274057}, 3 - KeyEvent.getDeadChar(0, 0)).intern());
        sb.append(m880().toString());
        String string = sb.toString();
        int i = f718 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f719 = i % 128;
        int i2 = i % 2;
        return string;
    }

    public eg(ee eeVar, ee eeVar2, ee eeVar3, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
        this.f721 = eeVar3;
    }
}
