package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ct extends cz {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f476 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f477 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f478 = 7942923157040349202L;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m611(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f478);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final Object m612(cp cpVar, List<Object> list) {
        int i = f476 + 29;
        f477 = i % 128;
        int i2 = i % 2;
        m614(cpVar, list);
        int i3 = f476 + 33;
        f477 = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Object m613(cp cpVar, List<Object> list) {
        cp cpVar2;
        List list2 = (List) cz.m633(list, 0, List.class);
        try {
            dt dtVar = (dt) cz.m633(list, 1, dt.class);
            List<Object> arrayList = new ArrayList<>();
            if (list.size() <= 2) {
                cpVar2 = cpVar;
            } else {
                if (cz.m632(list, 2, cp.class)) {
                    int i = f477 + R$styleable.AppCompatTheme_windowMinWidthMinor;
                    f476 = i % 128;
                    if ((i % 2 != 0 ? 'W' : '0') != 'W') {
                        cpVar2 = (cp) cz.m633(list, 2, cp.class);
                        if (list.size() > 3) {
                            int i2 = f477 + 37;
                            f476 = i2 % 128;
                            int i3 = i2 % 2;
                            arrayList = cz.m634(list, 3);
                        }
                    } else {
                        cpVar2 = (cp) cz.m633(list, 5, cp.class);
                        if (list.size() > 2) {
                            int i4 = f477 + 37;
                            f476 = i4 % 128;
                            int i5 = i4 % 2;
                            arrayList = cz.m634(list, 3);
                        }
                    }
                } else {
                    arrayList = cz.m634(list, 2);
                    cpVar2 = cpVar;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int i6 = 0;
            while (true) {
                if ((i6 < list2.size() ? ':' : 'J') == 'J') {
                    return arrayList2;
                }
                int i7 = f476 + 93;
                f477 = i7 % 128;
                int i8 = i7 % 2;
                arrayList.add(0, list2.get(i6));
                if (!(!dtVar.m825(cpVar2.ﱟ(), cpVar2, arrayList).m836())) {
                    arrayList2.add(list2.get(i6));
                }
                arrayList.remove(0);
                i6++;
            }
        } catch (Exception e) {
            cq.m569(cpVar.ﺙ(), m611("䁗㓻\ua956ᶬ鈌ܵ﯂灚\ue4a4夏칵䋕㜱꯭\u200e镮ৎ︭犑\ue7e1尮탊䔮㧟껶⍘韟ి", 29851 - (Process.myPid() >> 22)).intern(), e);
            return list2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044 */
    /* JADX WARN: Code duplicated, block: B:21:0x0055 */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Object m614(cp cpVar, List<Object> list) {
        cp cpVar2;
        List list2 = (List) cz.m633(list, 0, List.class);
        try {
            dt dtVar = (dt) cz.m633(list, 1, dt.class);
            List<Object> arrayList = new ArrayList<>();
            if ((list.size() > 2 ? (char) 14 : '^') != '^') {
                int i = f476 + 23;
                f477 = i % 128;
                if (i % 2 != 0) {
                    if (cz.m632(list, 2, cp.class) ? false : true) {
                        arrayList = cz.m634(list, 2);
                        cpVar2 = cpVar;
                    } else {
                        cpVar2 = (cp) cz.m633(list, 2, cp.class);
                        if (list.size() > 3) {
                            arrayList = cz.m634(list, 3);
                        }
                    }
                } else if (cz.m632(list, 3, cp.class)) {
                    cpVar2 = (cp) cz.m633(list, 2, cp.class);
                    if (list.size() > 3) {
                        arrayList = cz.m634(list, 3);
                    }
                } else {
                    arrayList = cz.m634(list, 2);
                    cpVar2 = cpVar;
                }
            } else {
                cpVar2 = cpVar;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < list2.size(); i2++) {
                int i3 = f477 + 11;
                f476 = i3 % 128;
                int i4 = i3 % 2;
                arrayList.add(0, list2.get(i2));
                arrayList2.add(dtVar.m825(cpVar2.ﱟ(), cpVar2, arrayList).m832());
                arrayList.remove(0);
            }
            return arrayList2;
        } catch (Exception e) {
            cq.m569(cpVar.ﺙ(), m611("䁗븛벖묌릌롕뚂딺뎤눯낵꼵궱갍\uaac5ꥆ꟒ꘖꓒꍜꇼꁀ黡鵼鯲騱頃隅镆鎑鈑還輆", 65146 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern(), e);
            return list2;
        }
    }
}
