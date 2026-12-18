package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.leaf.library.R$styleable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class da extends cz {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f485 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f486 = -5546091287408753775L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f487;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Class m637(List<Object> list) {
        int i = f485 + R$styleable.AppCompatTheme_switchStyle;
        f487 = i % 128;
        int i2 = i % 2;
        Class<?> cls = Array.newInstance((Class<?>) cz.m633(list, 0, Class.class), 0).getClass();
        int i3 = f485 + 7;
        f487 = i3 % 128;
        if (i3 % 2 == 0) {
            return cls;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Object m635(cp cpVar, List<Object> list) {
        List list2;
        Class cls = (Class) cz.m633(list, 0, Class.class);
        List arrayList = new ArrayList();
        if (list.size() > 1) {
            int i = f485 + 75;
            f487 = i % 128;
            int i2 = i % 2;
            arrayList = (List) cz.m633(list, 1, List.class);
        }
        if (list.size() > 2) {
            int i3 = f485 + 19;
            f487 = i3 % 128;
            int i4 = i3 % 2;
            list2 = (List) cz.m633(list, 2, List.class);
        } else {
            list2 = null;
        }
        try {
            if ((list2 != null ? 'Z' : (char) 29) != 'Z') {
                Object objM1015 = jz.m1015(cls, arrayList);
                int i5 = f485 + 53;
                f487 = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
                return objM1015;
            }
            int i6 = f485 + 89;
            f487 = i6 % 128;
            if ((i6 % 2 != 0 ? '4' : '1') != '4') {
                Class[] clsArr = new Class[list2.size()];
                list2.toArray(clsArr);
                return jz.m1023(cls, arrayList, clsArr);
            }
            Class[] clsArr2 = new Class[list2.size()];
            list2.toArray(clsArr2);
            jz.m1023(cls, arrayList, clsArr2);
            throw null;
        } catch (Exception e) {
            String strM557 = cpVar.ﻐ().m557();
            StringBuilder sb = new StringBuilder();
            sb.append(m638("臤膡撒쐢ꝱㅭ迒䍲箱的홷⌴鴉䜉\ue0ac᳣ꭆ䥋\uf2bcຠ뢑宧荠", 1 - ((Process.getThreadPriority(0) + 20) >> 6)).intern());
            sb.append(cls.getName());
            String string = "";
            sb.append(m638("魾魞歬䖉ꢊ끉镒싂搜祿埅ꈋ螑䣠慈", -TextUtils.lastIndexOf("", '0')).intern());
            sb.append(arrayList);
            if (list2 != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m638("쒞쒾䅋\ue592芻ኲ쫺拞塥匍\uf7d4ó\ud865拑섑㼭\uee72", KeyEvent.normalizeMetaState(0) + 1).intern());
                sb2.append(list2);
                string = sb2.toString();
            }
            sb.append(string);
            cq.m569(strM557, sb.toString(), e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        if ((com.ironsource.adqualitysdk.sdk.i.jz.m1020(com.ironsource.adqualitysdk.sdk.i.cz.m633(r7, 0, java.lang.Object.class), (java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m633(r7, 1, java.lang.String.class), (java.util.List) com.ironsource.adqualitysdk.sdk.i.cz.m633(r7, 2, java.util.List.class)) == null) != true) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
    
        r7 = com.ironsource.adqualitysdk.sdk.i.da.f485 + 83;
        com.ironsource.adqualitysdk.sdk.i.da.f487 = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
    
        if ((r7 % 2) == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
    
        r7 = 'R';
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        r7 = '/';
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        if (r7 == 'R') goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        if ((com.ironsource.adqualitysdk.sdk.i.jz.m1020(com.ironsource.adqualitysdk.sdk.i.cz.m633(r7, 1, java.lang.Object.class), (java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m633(r7, 0, java.lang.String.class), (java.util.List) com.ironsource.adqualitysdk.sdk.i.cz.m633(r7, 5, java.util.List.class)) != null ? '>' : 31) != '>') goto L16;
     */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m636(java.util.List<java.lang.Object> r7) {
        /*
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            int r2 = com.ironsource.adqualitysdk.sdk.i.da.f485
            int r2 = r2 + 65
            int r3 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.da.f487 = r3
            r3 = 2
            int r2 = r2 % r3
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L34
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m633(r7, r5, r1)
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m633(r7, r4, r0)
            java.lang.String r0 = (java.lang.String) r0
            r2 = 5
            java.lang.Class<java.util.List> r6 = java.util.List.class
            java.lang.Object r7 = com.ironsource.adqualitysdk.sdk.i.cz.m633(r7, r2, r6)
            java.util.List r7 = (java.util.List) r7
            java.lang.reflect.Method r7 = com.ironsource.adqualitysdk.sdk.i.jz.m1020(r1, r0, r7)
            r0 = 62
            if (r7 == 0) goto L2f
            r7 = r0
            goto L31
        L2f:
            r7 = 31
        L31:
            if (r7 == r0) goto L51
            goto L52
        L34:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m633(r7, r4, r1)
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m633(r7, r5, r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Class<java.util.List> r2 = java.util.List.class
            java.lang.Object r7 = com.ironsource.adqualitysdk.sdk.i.cz.m633(r7, r3, r2)
            java.util.List r7 = (java.util.List) r7
            java.lang.reflect.Method r7 = com.ironsource.adqualitysdk.sdk.i.jz.m1020(r1, r0, r7)
            if (r7 == 0) goto L4e
            r7 = r4
            goto L4f
        L4e:
            r7 = r5
        L4f:
            if (r7 == r5) goto L52
        L51:
            return r5
        L52:
            int r7 = com.ironsource.adqualitysdk.sdk.i.da.f485
            int r7 = r7 + 83
            int r0 = r7 % 128
            com.ironsource.adqualitysdk.sdk.i.da.f487 = r0
            int r7 = r7 % r3
            r0 = 82
            if (r7 == 0) goto L61
            r7 = r0
            goto L63
        L61:
            r7 = 47
        L63:
            if (r7 == r0) goto L66
            return r4
        L66:
            r7 = 0
            throw r7     // Catch: java.lang.Throwable -> L68
        L68:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.da.m636(java.util.List):boolean");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static char m639(List<Object> list) {
        int i = f485 + 31;
        f487 = i % 128;
        if (i % 2 != 0) {
        }
        char cIntValue = (char) ((Number) cz.m633(list, 0, Number.class)).intValue();
        int i2 = f485 + 39;
        f487 = i2 % 128;
        int i3 = i2 % 2;
        return cIntValue;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m638(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f486, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f486));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }
}
