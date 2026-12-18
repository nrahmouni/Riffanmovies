package com.facebook.ads.redexgen.X;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0038Jm {
    public static byte[] A00;
    public static String[] A01 = {"KgPme38LEDVaM0D12Uwlfvq6nYMDVVkT", "a5g98XiYqimDBheiX8ybcf7PetcT8W7U", "dRcctykKkiCtpnpKZqpaePhb1Qg1PkeN", "6JMbAfNKE0NkFS9oLsx1Zln6Fen7GSJu", "0ohFdoD3UqF2FgjtvUgt7lzB", "HqtC3No697vYpZ7G6OCOOOlSljo", "Ih90XUpH", "6OUjWPhHhDm3iVNi78UT7lOYQX351vXz"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=4; index=4
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static C0036Jk A00(C0036Jk c0036Jk, Map<String, C0043Jr> map) {
        while (c0036Jk != null) {
            C0043Jr c0043JrA02 = A02(c0036Jk.A04, c0036Jk.A0H(), map);
            if (c0043JrA02 != null && c0043JrA02.A09() == 1) {
                return c0036Jk;
            }
            c0036Jk = c0036Jk.A03;
        }
        return null;
    }

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[3].charAt(23) != strArr[0].charAt(23)) {
                throw new RuntimeException();
            }
            A01[6] = "lLmUOaES";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 115);
            i4++;
        }
    }

    public static void A05() {
        if (A01[2].charAt(10) == 'x') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[1] = "BbbzftLMD2m3WHwPv0bAANWrbX2mWIyE";
        strArr[7] = "7lYjBODxVBmaGubq4OQdXtxLEf46a0ab";
        A00 = new byte[]{-117, -75, -78, -103, -40, -30, -62, -40, -30, 64, 88, 86, 93, 93, 86, 91, 84, 13, 95, 98, 79, 102, 65, 82, 101, 97, 13, 91, 92, 81, 82, 13, 100, 86, 97, 85, 92, 98, 97, 13, 82, 101, 78, 80, 97, 89, 102, 13, 92, 91, 82, 13, 97, 82, 101, 97, 13, 80, 85, 86, 89, 81, 27, -10, 22, 15, 14, -12, 7, 16, 6, 7, 20, -9, 22, 11, 14, 73, 14, -9, 74, 102, 30, 48, -6, -5, 75, 25};
    }

    static {
        A05();
    }

    public static C0036Jk A01(C0036Jk c0036Jk, Map<String, C0043Jr> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c0036Jk);
        while (!arrayDeque.isEmpty()) {
            C0036Jk c0036Jk2 = (C0036Jk) arrayDeque.pop();
            C0043Jr c0043Jr = c0036Jk2.A04;
            String[] strArrA0H = c0036Jk2.A0H();
            if (A01[6].length() != 8) {
                throw new RuntimeException();
            }
            A01[6] = "prCmMBcG";
            C0043Jr c0043JrA02 = A02(c0043Jr, strArrA0H, map);
            if (c0043JrA02 != null && c0043JrA02.A09() == 3) {
                return c0036Jk2;
            }
            for (int iA0C = c0036Jk2.A0C() - 1; iA0C >= 0; iA0C--) {
                arrayDeque.push(c0036Jk2.A0D(iA0C));
            }
        }
        return null;
    }

    public static C0043Jr A02(C0043Jr c0043Jr, String[] strArr, Map<String, C0043Jr> map) {
        int i = 0;
        if (c0043Jr == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C0043Jr c0043Jr2 = new C0043Jr();
                int length = strArr.length;
                while (i < length) {
                    c0043Jr2.A0O(map.get(strArr[i]));
                    i++;
                }
                return c0043Jr2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                String str = strArr[0];
                String[] strArr2 = A01;
                if (strArr2[1].charAt(10) != strArr2[7].charAt(10)) {
                    throw new RuntimeException();
                }
                A01[5] = "FXnyxRIFGSjHG1Q4pZ8iBycDDGv";
                return c0043Jr.A0O(map.get(str));
            }
            if (strArr != null) {
                int length2 = strArr.length;
                if (A01[2].charAt(10) == 'x') {
                    throw new RuntimeException();
                }
                A01[5] = "6UN5UNrVzg6BSs5KXnnHYvLLh5S";
                if (length2 > 1) {
                    int length3 = strArr.length;
                    while (i < length3) {
                        C0043Jr c0043Jr3 = map.get(strArr[i]);
                        if (A01[5].length() != 27) {
                            throw new RuntimeException();
                        }
                        A01[2] = "LBM9N0gh5w8sQTAl6eCIViVepwnbqV6U";
                        c0043Jr.A0O(c0043Jr3);
                        i++;
                    }
                    return c0043Jr;
                }
            }
        }
        return c0043Jr;
    }

    public static String A04(String str) {
        String strA03 = A03(1, 2, 53);
        String strA04 = A03(0, 1, 14);
        String strReplaceAll = str.replaceAll(strA03, strA04);
        String out = A03(4, 5, 69);
        String strReplaceAll2 = strReplaceAll.replaceAll(out, strA04);
        String strA05 = A03(3, 1, 6);
        String strReplaceAll3 = strReplaceAll2.replaceAll(strA04, strA05);
        String out2 = A03(77, 11, 123);
        return strReplaceAll3.replaceAll(out2, strA05);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0174 */
    public static void A06(Spannable spannable, int i, int i2, C0043Jr c0043Jr, C0036Jk c0036Jk, Map<String, C0043Jr> map, int i3) {
        C0036Jk c0036JkA01;
        C0043Jr c0043JrA02;
        int i4;
        int i5;
        int i6;
        if (c0043Jr.A0A() != -1) {
            spannable.setSpan(new StyleSpan(c0043Jr.A0A()), i, i2, 33);
        }
        if (c0043Jr.A0b()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (c0043Jr.A0c()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (c0043Jr.A0a()) {
            3H.A00(spannable, new ForegroundColorSpan(c0043Jr.A06()), i, i2, 33);
        }
        boolean zA0Z = c0043Jr.A0Z();
        if (A01[5].length() == 27) {
            A01[2] = "DOLHbyxdL1TIGmJ49PhqpcsDL7xIVQFO";
            if (zA0Z) {
                3H.A00(spannable, new BackgroundColorSpan(c0043Jr.A05()), i, i2, 33);
            }
            if (c0043Jr.A0W() != null) {
                3H.A00(spannable, new TypefaceSpan(c0043Jr.A0W()), i, i2, 33);
            }
            if (c0043Jr.A0D() != null) {
                C0032Jg c0032Jg = (C0032Jg) 3M.A01(c0043Jr.A0D());
                if (c0032Jg.A01 == -1) {
                    String[] strArr = A01;
                    if (strArr[1].charAt(10) == strArr[7].charAt(10)) {
                        A01[5] = "2MSbzH5cEcM3iPzp1Bk7CXgbIPr";
                        if (i3 == 2 || i3 == 1) {
                            i4 = 3;
                        } else {
                            i4 = 1;
                        }
                        i5 = 1;
                    }
                } else {
                    i4 = c0032Jg.A01;
                    i5 = c0032Jg.A00;
                }
                if (c0032Jg.A02 == -2) {
                    i6 = 1;
                } else {
                    i6 = c0032Jg.A02;
                }
                3H.A00(spannable, new nu(i4, i5, i6), i, i2, 33);
            }
            switch (c0043Jr.A09()) {
                case 2:
                    C0036Jk c0036JkA00 = A00(c0036Jk, map);
                    if (c0036JkA00 != null && (c0036JkA01 = A01(c0036JkA00, map)) != null) {
                        if (c0036JkA01.A0C() != 1) {
                            44.A06(A03(63, 14, 47), A03(9, 54, 122));
                        } else {
                            C0036Jk containerNode = c0036JkA01.A0D(0);
                            if (containerNode.A08 != null) {
                                C0036Jk containerNode2 = c0036JkA01.A0D(0);
                                String str = (String) 4a.A0f(containerNode2.A08);
                                C0043Jr c0043JrA03 = A02(c0036JkA01.A04, c0036JkA01.A0H(), map);
                                int iA08 = c0043JrA03 != null ? c0043JrA03.A08() : -1;
                                if (iA08 == -1 && (c0043JrA02 = A02(c0036JkA00.A04, c0036JkA00.A0H(), map)) != null) {
                                    iA08 = c0043JrA02.A08();
                                }
                                spannable.setSpan(new nv(str, iA08), i, i2, 33);
                            } else {
                                44.A06(A03(63, 14, 47), A03(9, 54, 122));
                            }
                        }
                    }
                    break;
                case 3:
                case 4:
                    spannable.setSpan(new C0029Jd(), i, i2, 33);
                    break;
            }
            if (c0043Jr.A0Y()) {
                3H.A00(spannable, new nw(), i, i2, 33);
            }
            switch (c0043Jr.A07()) {
                case 1:
                    3H.A00(spannable, new AbsoluteSizeSpan((int) c0043Jr.A03(), true), i, i2, 33);
                    return;
                case 2:
                    3H.A00(spannable, new RelativeSizeSpan(c0043Jr.A03()), i, i2, 33);
                    return;
                case 3:
                    3H.A00(spannable, new RelativeSizeSpan(c0043Jr.A03() / 100.0f), i, i2, 33);
                    return;
                default:
                    return;
            }
        }
        throw new RuntimeException();
    }

    public static void A07(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length >= 0 && spannableStringBuilder.charAt(length) != '\n') {
            spannableStringBuilder.append('\n');
        }
    }
}
