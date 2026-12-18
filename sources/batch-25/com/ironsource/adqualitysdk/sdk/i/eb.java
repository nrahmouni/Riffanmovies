package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class eb extends ee {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f687 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f688 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static boolean f689 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f690 = true;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f691 = {400, 403, 395, 375, 374, 368, 339, 332, 333};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f692 = 292;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f693;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ee[] f694;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final ee[] m863() {
        int i = f688 + 35;
        int i2 = i % 128;
        f687 = i2;
        int i3 = i % 2;
        ee[] eeVarArr = this.f694;
        int i4 = i2 + R$styleable.AppCompatTheme_textAppearanceListItem;
        f688 = i4 % 128;
        int i5 = i4 % 2;
        return eeVarArr;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public du mo839(dr drVar, cp cpVar) {
        int i = f687 + 61;
        f688 = i % 128;
        int i2 = i % 2;
        List<Object> listM862 = m862(drVar, cpVar);
        if (!m864().equals(m861(null, null, ExpandableListView.getPackedPositionGroup(0L) + 127, "\u0083\u0082\u0081").intern())) {
            try {
                return new du(((dt) drVar.m821(m864())).m825(drVar, cpVar, listM862));
            } catch (Exception unused) {
                if (cpVar.ﾒ().ｋ(m864()) != null) {
                    return cpVar.ﾒ().ｋ(m864()).m825(drVar, cpVar, listM862).m834(false);
                }
                de deVar = cpVar.ﮐ();
                String strM864 = m864();
                cpVar.ﱡ();
                du duVar = new du(deVar.ﻛ(cpVar, strM864, listM862, drVar));
                int i3 = f688 + 5;
                f687 = i3 % 128;
                if ((i3 % 2 == 0 ? 'C' : 'A') != 'C') {
                    return duVar;
                }
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m861(null, null, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 127, "\u0087\u0086\u0085\u0084").intern());
        sb.append(cpVar.ﺙ());
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(listM862.get(0));
        n.ｋ(string, sb2.toString());
        du duVar2 = new du(null);
        int i4 = f688 + 5;
        f687 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        return duVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0029, code lost:
    
        if (getClass() != r5.getClass()) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0036, code lost:
    
        if (getClass() != r5.getClass()) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        r5 = (com.ironsource.adqualitysdk.sdk.i.eb) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0045, code lost:
    
        if (r4.f693.equals(r5.f693) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
    
        r1 = 'T';
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004a, code lost:
    
        r1 = '7';
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        if (r1 == '7') goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004e, code lost:
    
        r5 = java.util.Arrays.equals(r4.f694, r5.f694);
        r0 = com.ironsource.adqualitysdk.sdk.i.eb.f688 + 87;
        com.ironsource.adqualitysdk.sdk.i.eb.f687 = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
    
        if ((r0 % 2) == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0062, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0064, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 85
            if (r4 != r5) goto L6
            r1 = r0
            goto L8
        L6:
            r1 = 86
        L8:
            r2 = 1
            if (r1 == r0) goto L68
            r0 = 0
            if (r5 == 0) goto L10
            r1 = r0
            goto L11
        L10:
            r1 = r2
        L11:
            if (r1 == r2) goto L67
            int r1 = com.ironsource.adqualitysdk.sdk.i.eb.f688
            int r1 = r1 + 115
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.eb.f687 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L2e
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r2 = r5.getClass()
            r3 = 6
            int r3 = r3 / r0
            if (r1 == r2) goto L39
            goto L67
        L2c:
            r5 = move-exception
            throw r5
        L2e:
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r2 = r5.getClass()
            if (r1 == r2) goto L39
            goto L67
        L39:
            com.ironsource.adqualitysdk.sdk.i.eb r5 = (com.ironsource.adqualitysdk.sdk.i.eb) r5
            java.lang.String r1 = r4.f693
            java.lang.String r2 = r5.f693
            boolean r1 = r1.equals(r2)
            r2 = 55
            if (r1 != 0) goto L4a
            r1 = 84
            goto L4b
        L4a:
            r1 = r2
        L4b:
            if (r1 == r2) goto L4e
            return r0
        L4e:
            com.ironsource.adqualitysdk.sdk.i.ee[] r0 = r4.f694
            com.ironsource.adqualitysdk.sdk.i.ee[] r5 = r5.f694
            boolean r5 = java.util.Arrays.equals(r0, r5)
            int r0 = com.ironsource.adqualitysdk.sdk.i.eb.f688
            int r0 = r0 + 87
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.eb.f687 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L63
            return r5
        L63:
            r5 = 0
            throw r5     // Catch: java.lang.Throwable -> L65
        L65:
            r5 = move-exception
            throw r5
        L67:
            return r0
        L68:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.eb.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int i = f687;
        int i2 = i + 85;
        f688 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.f693;
        int iHashCode = 0;
        if (!(str == null)) {
            int i4 = i + 27;
            f688 = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = str.hashCode();
        }
        int iHashCode2 = (iHashCode * 31) + Arrays.hashCode(this.f694);
        int i6 = f688 + R$styleable.AppCompatTheme_textColorSearchUrl;
        f687 = i6 % 128;
        if ((i6 % 2 == 0 ? '4' : (char) 11) == 11) {
            return iHashCode2;
        }
        throw null;
    }

    public String toString() {
        int i = f688 + R$styleable.AppCompatTheme_switchStyle;
        f687 = i % 128;
        if ((i % 2 == 0 ? 'P' : 'D') != 'D') {
            mo865(this.f694);
            throw null;
        }
        String strMo865 = mo865(this.f694);
        int i2 = f688 + 19;
        f687 = i2 % 128;
        if ((i2 % 2 == 0 ? 'K' : 'B') == 'B') {
            return strMo865;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final List<Object> m862(dr drVar, cp cpVar) {
        ArrayList arrayList = new ArrayList();
        ee[] eeVarArr = this.f694;
        int length = eeVarArr.length;
        int i = 0;
        while (true) {
            if (!(i < length)) {
                break;
            }
            int i2 = f687 + 79;
            f688 = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(eeVarArr[i].m873(drVar, cpVar).m832());
            i++;
        }
        int i4 = f688 + 1;
        f687 = i4 % 128;
        if ((i4 % 2 == 0 ? (char) 3 : 'J') != 3) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m864() {
        int i = f688;
        int i2 = i + 15;
        f687 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.f693;
        int i3 = i + 65;
        f687 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    public eb(String str, List<ee> list, dm dmVar) {
        super(dmVar);
        this.f693 = dw.m840(str);
        ee[] eeVarArr = new ee[list.size()];
        this.f694 = eeVarArr;
        list.toArray(eeVarArr);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m861(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
            char[] cArr2 = f691;
            int i2 = f692;
            if (f689) {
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
            if (f690) {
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public String mo865(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f693);
        sb.append(m861(null, null, TextUtils.getOffsetBefore("", 0) + 127, "\u0088").intern());
        sb.append(ee.m871(objArr));
        sb.append(m861(null, null, View.MeasureSpec.getSize(0) + 127, "\u0089").intern());
        String string = sb.toString();
        int i = f688 + 39;
        f687 = i % 128;
        if (i % 2 != 0) {
            return string;
        }
        throw null;
    }
}
