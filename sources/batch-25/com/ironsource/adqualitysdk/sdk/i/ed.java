package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ed extends eb {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f699 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f700 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f701 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f702 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f703 = -1891578488;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private ee[] f704;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private ee f705;

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    public final boolean equals(Object obj) {
        if (this == obj) {
            int i = f699 + 77;
            f700 = i % 128;
            int i2 = i % 2;
            return true;
        }
        if (obj != null) {
            if ((ed.class != obj.getClass() ? (char) 17 : ';') != 17) {
                if ((!super.equals(obj) ? '[' : '^') != '^') {
                    return false;
                }
                ed edVar = (ed) obj;
                ee eeVar = this.f705;
                if (!(eeVar == null) ? eeVar.equals(edVar.f705) : edVar.f705 == null) {
                    return false;
                }
                ee[] eeVarArr = this.f704;
                if ((eeVarArr != null ? (char) 2 : (char) 6) != 2) {
                    return edVar.f704 == null;
                }
                int i3 = f700 + 17;
                f699 = i3 % 128;
                int i4 = i3 % 2;
                ee[] eeVarArr2 = edVar.f704;
                if (i4 == 0) {
                    return eeVarArr.equals(eeVarArr2);
                }
                int i5 = 26 / 0;
                return eeVarArr.equals(eeVarArr2);
            }
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb, com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        Method methodM1020;
        List<Object> listM862 = m862(drVar, cpVar);
        ee eeVar = this.f705;
        if ((eeVar instanceof el) && ((el) eeVar).m890().equals(m869(View.resolveSize(0, 0) + 579516372, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 53322), "퐆誷䨢\ue3d0", "⻚틂慻\u17df垷", "\u0000\u0000\u0000\u0000").intern())) {
            return cpVar.ﾒ().ﻛ().ｋ(m864()).m825(drVar, cpVar, listM862).m834(false);
        }
        Object objM832 = this.f705.m873(drVar, cpVar).m832();
        if (objM832 instanceof ck) {
            return new du(((ck) objM832).mo523(m864(), listM862, cpVar.ﱡ()));
        }
        if (objM832 instanceof cl) {
            String strM864 = m864();
            cpVar.ﱡ();
            return new du(((cl) objM832).m524(cpVar, strM864, listM862, drVar));
        }
        if (objM832 instanceof cp) {
            synchronized (objM832) {
                cp cpVar2 = (cp) objM832;
                dt dtVar = cpVar2.ｋ(m864());
                if (dtVar != null) {
                    return dtVar.m825(cpVar2.ﱟ(), cpVar2, listM862).m834(false);
                }
                String str = cpVar.ﺙ();
                StringBuilder sb = new StringBuilder();
                sb.append(m869(Color.blue(0) + 270451464, (char) (ViewConfiguration.getWindowTouchSlop() >> 8), "ࢧểȐ쯐", "孱㻼參␄컕ﺴ爯ﲗ弽₅쇭㆛\ue256㧖\ue581膲譮譨༮㶠컞몛挎", "\u0000\u0000\u0000\u0000").intern());
                sb.append(m864());
                cq.m569(str, sb.toString(), new NoSuchMethodException());
            }
        }
        try {
            ee[] eeVarArr = this.f704;
            if (eeVarArr != null) {
                methodM1020 = jz.m1016(objM832, m864(), m867(eeVarArr, drVar, cpVar));
            } else {
                methodM1020 = jz.m1020(objM832, m864(), listM862);
            }
            if (methodM1020 != null) {
                return new du(methodM1020.invoke(objM832, listM862.toArray()));
            }
            listM862.add(0, objM832);
            de deVar = cpVar.ﮐ();
            String strM865 = m864();
            cpVar.ﱡ();
            return new du(deVar.ﻛ(cpVar, strM865, listM862, drVar));
        } catch (IllegalAccessException e) {
            String str2 = cpVar.ﺙ();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m869(270451464 - TextUtils.getOffsetBefore("", 0), (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "ࢧểȐ쯐", "孱㻼參␄컕ﺴ爯ﲗ弽₅쇭㆛\ue256㧖\ue581膲譮譨༮㶠컞몛挎", "\u0000\u0000\u0000\u0000").intern());
            sb2.append(this);
            cq.m569(str2, sb2.toString(), e);
            return null;
        } catch (IllegalArgumentException e2) {
            String str3 = cpVar.ﺙ();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m869(270451464 - TextUtils.getTrimmedLength(""), (char) KeyEvent.getDeadChar(0, 0), "ࢧểȐ쯐", "孱㻼參␄컕ﺴ爯ﲗ弽₅쇭㆛\ue256㧖\ue581膲譮譨༮㶠컞몛挎", "\u0000\u0000\u0000\u0000").intern());
            sb3.append(this);
            cq.m569(str3, sb3.toString(), e2);
            return null;
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String m868() {
        if (this.f704 == null) {
            int i = f700 + 49;
            f699 = i % 128;
            int i2 = i % 2;
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m869(View.MeasureSpec.getMode(0) - 112945020, (char) (22203 - AndroidCharacter.getMirror('0')), "萟䒘诹\ue056", "ⴉ", "\u0000\u0000\u0000\u0000").intern());
        sb.append(ee.m871(this.f704));
        sb.append(m869((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 682783218, (char) (20749 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), "ྏ䶎\u0cd7ꙑ", "ਞ", "\u0000\u0000\u0000\u0000").intern());
        String string = sb.toString();
        int i3 = f699 + 31;
        f700 = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m869(int i, char c, String str, String str2, String str3) {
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
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f702) ^ ((long) f703)) ^ ((long) f701));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035 */
    /* JADX WARN: Code duplicated, block: B:20:0x0041 */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 */
    /* JADX WARN: Code duplicated, block: B:25:0x0051 */
    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i;
        int i2 = f699 + 55;
        f700 = i2 % 128;
        if ((i2 % 2 == 0 ? '!' : 'V') != '!') {
            iHashCode = super.hashCode() * 31;
            if ((this.f705 != null ? '\\' : '.') != '\\') {
                iHashCode2 = 0;
            } else {
                i = f700 + R$styleable.AppCompatTheme_windowMinWidthMinor;
                f699 = i % 128;
                if (i % 2 == 0) {
                    this.f705.hashCode();
                    throw null;
                }
                iHashCode2 = this.f705.hashCode();
            }
        } else {
            iHashCode = super.hashCode() - 46;
            if (this.f705 != null) {
                i = f700 + R$styleable.AppCompatTheme_windowMinWidthMinor;
                f699 = i % 128;
                if (i % 2 == 0) {
                    this.f705.hashCode();
                    throw null;
                }
                iHashCode2 = this.f705.hashCode();
            } else {
                iHashCode2 = 0;
            }
        }
        int i3 = (iHashCode + iHashCode2) * 31;
        ee[] eeVarArr = this.f704;
        return i3 + (eeVarArr != null ? eeVarArr.hashCode() : 0);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    public final String toString() {
        int i = f699 + 31;
        f700 = i % 128;
        int i2 = i % 2;
        String strMo865 = mo865(m863());
        int i3 = f699 + 71;
        f700 = i3 % 128;
        int i4 = i3 % 2;
        return strMo865;
    }

    public ed(ee eeVar, String str, List<ee> list, List<ee> list2, dm dmVar) {
        super(str, list2, dmVar);
        this.f705 = eeVar;
        if (list != null) {
            ee[] eeVarArr = new ee[list.size()];
            this.f704 = eeVarArr;
            list.toArray(eeVarArr);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static List<Class> m867(ee[] eeVarArr, dr drVar, cp cpVar) {
        ArrayList arrayList = new ArrayList();
        int length = eeVarArr.length;
        int i = 0;
        while (true) {
            if (!(i < length)) {
                break;
            }
            int i2 = f700 + 41;
            f699 = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add((Class) eeVarArr[i].m873(drVar, cpVar).m832());
            i++;
            int i4 = f700 + R$styleable.AppCompatTheme_textColorSearchUrl;
            f699 = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = f699 + 29;
        f700 = i6 % 128;
        if ((i6 % 2 == 0 ? (char) 30 : 'W') == 'W') {
            return arrayList;
        }
        int i7 = 75 / 0;
        return arrayList;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ｋ */
    public final String mo865(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f705);
        sb.append(m869(ImageFormat.getBitsPerPixel(0) + 464346693, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 36009), "䒙굞ꤛ첌", "敳", "\u0000\u0000\u0000\u0000").intern());
        sb.append(m864());
        sb.append(m868());
        sb.append(m869(Color.blue(0) - 957114864, (char) (48544 - ExpandableListView.getPackedPositionType(0L)), "ဧ\uf396ꃆ溽", "䗴", "\u0000\u0000\u0000\u0000").intern());
        sb.append(ee.m871(objArr));
        sb.append(m869((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 360654155, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 62094), "䬶缥踕磲", "\uf1b2", "\u0000\u0000\u0000\u0000").intern());
        String string = sb.toString();
        int i = f699 + R$styleable.AppCompatTheme_textAppearanceListItem;
        f700 = i % 128;
        if ((i % 2 == 0 ? '0' : (char) 1) == 1) {
            return string;
        }
        throw null;
    }
}
