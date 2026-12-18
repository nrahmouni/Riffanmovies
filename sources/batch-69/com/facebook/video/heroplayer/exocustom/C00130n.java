package com.facebook.video.heroplayer.exocustom;

import android.text.Layout;
import com.facebook.ads.redexgen.X.J7;
import com.facebook.ads.redexgen.X.Jg;
import com.facebook.ads.redexgen.X.Jh;
import com.facebook.ads.redexgen.X.Ji;
import com.facebook.ads.redexgen.X.Jj;
import com.facebook.ads.redexgen.X.Jk;
import com.facebook.ads.redexgen.X.Jl;
import com.facebook.ads.redexgen.X.Jr;
import com.facebook.ads.redexgen.X.iY;
import com.facebook.ads.redexgen.X.k6;
import com.facebook.ads.redexgen.X.kM;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0n, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C00130n extends AbstractC01897k {
    public static byte[] A01;
    public static String[] A02 = {"p1JjjwHZ", "QiEjWLFXcVg7o", "nhuwGOrxAOZ3j55eqRpahgaz0GwfX6tj", "6yXpXZapadp8VRb316vvjAm5hV4yaSxg", "TGmXy7X22d03bAdpvyZyh6X1I", "ARR0m23eYWSlS3UtdvlKiKeM", "Lwdw5zAjTw10lXQrei1yTZcIsGO5NNLU", "PxBJlerCHj8MDVjvQLeWSQf3c"};
    public static final Pattern A03;
    public static final Pattern A04;
    public static final Jh A05;
    public static final Ji A06;
    public static final Pattern A07;
    public static final Pattern A08;
    public static final Pattern A09;
    public static final Pattern A0A;
    public static final Pattern A0B;
    public final XmlPullParserFactory A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x00d3 */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=12; index=14
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static long A01(String str, Ji ji) throws kM {
        Matcher matcher = A08.matcher(str);
        byte b = 5;
        if (matcher.matches()) {
            double d = (Long.parseLong((String) C3M.A01(matcher.group(1))) * 3600) + (Long.parseLong((String) C3M.A01(matcher.group(2))) * 60) + Long.parseLong((String) C3M.A01(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d2 = d + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            String[] strArr = A02;
            if (strArr[1].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[6] = "mLEwrm7vKLrlfB6LVj0FJa0TtKMuAs5P";
            strArr2[2] = "qTZwtworCWndH0Ay7tgKRNpRsf0PfjPC";
            double d3 = d2 + (strGroup2 != null ? Long.parseLong(strGroup2) / ji.A00 : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) (1000000.0d * (d3 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) ji.A01)) / ((double) ji.A00) : 0.0d)));
        }
        Matcher matcher2 = A0A.matcher(str);
        if (!matcher2.matches()) {
            throw new kM(A0A(708, 27, 100) + str);
        }
        double d4 = Double.parseDouble((String) C3M.A01(matcher2.group(1)));
        String str2 = (String) C3M.A01(matcher2.group(2));
        switch (str2.hashCode()) {
            case 102:
                if (!str2.equals(A0A(1361, 1, 8))) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 104:
                if (!str2.equals(A0A(1467, 1, 40))) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case 109:
                if (!str2.equals(A0A(1552, 1, 100))) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 115:
                if (!str2.equals(A0A(1640, 1, 44))) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 116:
                if (!str2.equals(A0A(1679, 1, 82))) {
                    b = -1;
                }
                break;
            case 3494:
                if (!str2.equals(A0A(1561, 2, 125))) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                d4 *= 3600.0d;
                break;
            case 1:
                d4 *= 60.0d;
                break;
            case 3:
                d4 /= 1000.0d;
                break;
            case 4:
                d4 /= (double) ji.A00;
                break;
            case 5:
                d4 /= (double) ji.A02;
                break;
        }
        return (long) (1000000.0d * d4);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=10; index=10
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static Jh A03(XmlPullParser xmlPullParser, Jh jh) throws kM {
        String attributeValue = xmlPullParser.getAttributeValue(A0A(1472, 35, 92), A0A(1285, 14, 65));
        if (attributeValue == null) {
            return jh;
        }
        Matcher matcher = A07.matcher(attributeValue);
        boolean zMatches = matcher.matches();
        String strA0A = A0A(166, 36, 70);
        String strA0A2 = A0A(892, 11, 16);
        if (!zMatches) {
            AnonymousClass44.A07(strA0A2, strA0A + attributeValue);
            return jh;
        }
        try {
            int i = Integer.parseInt((String) C3M.A01(matcher.group(1)));
            int i2 = Integer.parseInt((String) C3M.A01(matcher.group(2)));
            if (i == 0 || i2 == 0) {
                throw new kM(A0A(557, 24, 126) + i + A0A(0, 1, 42) + i2);
            }
            return new Jh(i, i2);
        } catch (NumberFormatException unused) {
            AnonymousClass44.A07(strA0A2, strA0A + attributeValue);
            return jh;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0042 */
    /* JADX WARN: Code duplicated, block: B:12:0x0050 */
    /* JADX WARN: Code duplicated, block: B:13:0x0055 */
    /* JADX WARN: Code duplicated, block: B:15:0x005d */
    /* JADX WARN: Code duplicated, block: B:16:0x0060 */
    /* JADX WARN: Code duplicated, block: B:18:0x0067 */
    /* JADX WARN: Code duplicated, block: B:19:0x006a */
    /* JADX WARN: Code duplicated, block: B:20:0x006f */
    /* JADX WARN: Code duplicated, block: B:21:0x0074 */
    /* JADX WARN: Code duplicated, block: B:6:0x0039 */
    /* JADX WARN: Code duplicated, block: B:74:0x003f */
    /* JADX WARN: Code duplicated, block: B:75:0x003f */
    /* JADX WARN: Code duplicated, block: B:77:0x003f */
    /* JADX WARN: Code duplicated, block: B:79:0x003f */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=25; index=26
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static Jk A06(XmlPullParser xmlPullParser, Jk jk, Map<String, Jl> map, Ji ji) throws kM {
        byte b;
        String[] strArrA0G;
        long jA01 = -9223372036854775807L;
        long jA02 = -9223372036854775807L;
        long jA03 = -9223372036854775807L;
        String strA0A = A0A(0, 0, 87);
        String strSubstring = null;
        String[] strArr = null;
        int attributeCount = xmlPullParser.getAttributeCount();
        Jr jrA09 = A09(xmlPullParser, null);
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals(A0A(1613, 6, 33))) {
                        b = 4;
                    } else {
                        b = -1;
                    }
                    switch (b) {
                        case 0:
                            jA02 = A01(attributeValue, ji);
                            break;
                        case 1:
                            jA03 = A01(attributeValue, ji);
                            break;
                        case 2:
                            jA01 = A01(attributeValue, ji);
                            break;
                        case 3:
                            strArrA0G = A0G(attributeValue);
                            if (strArrA0G.length > 0) {
                                strArr = strArrA0G;
                            }
                            break;
                        case 4:
                            if (map.containsKey(attributeValue)) {
                                strA0A = attributeValue;
                            }
                            break;
                        case 5:
                            if (attributeValue.startsWith(A0A(1, 1, 51))) {
                                strSubstring = attributeValue.substring(1);
                            }
                            break;
                    }
                    break;
                case 99841:
                    if (attributeName.equals(A0A(1347, 3, 53))) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    switch (b) {
                        case 0:
                            jA02 = A01(attributeValue, ji);
                            break;
                        case 1:
                            jA03 = A01(attributeValue, ji);
                            break;
                        case 2:
                            jA01 = A01(attributeValue, ji);
                            break;
                        case 3:
                            strArrA0G = A0G(attributeValue);
                            if (strArrA0G.length > 0) {
                                strArr = strArrA0G;
                            }
                            break;
                        case 4:
                            if (map.containsKey(attributeValue)) {
                                strA0A = attributeValue;
                            }
                            break;
                        case 5:
                            if (attributeValue.startsWith(A0A(1, 1, 51))) {
                                strSubstring = attributeValue.substring(1);
                            }
                            break;
                    }
                    break;
                case 100571:
                    if (attributeName.equals(A0A(1352, 3, 17))) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                    switch (b) {
                        case 0:
                            jA02 = A01(attributeValue, ji);
                            break;
                        case 1:
                            jA03 = A01(attributeValue, ji);
                            break;
                        case 2:
                            jA01 = A01(attributeValue, ji);
                            break;
                        case 3:
                            strArrA0G = A0G(attributeValue);
                            if (strArrA0G.length > 0) {
                                strArr = strArrA0G;
                            }
                            break;
                        case 4:
                            if (map.containsKey(attributeValue)) {
                                strA0A = attributeValue;
                            }
                            break;
                        case 5:
                            if (attributeValue.startsWith(A0A(1, 1, 51))) {
                                strSubstring = attributeValue.substring(1);
                            }
                            break;
                    }
                    break;
                case 93616297:
                    if (attributeName.equals(A0A(1270, 5, 60))) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    switch (b) {
                        case 0:
                            jA02 = A01(attributeValue, ji);
                            break;
                        case 1:
                            jA03 = A01(attributeValue, ji);
                            break;
                        case 2:
                            jA01 = A01(attributeValue, ji);
                            break;
                        case 3:
                            strArrA0G = A0G(attributeValue);
                            if (strArrA0G.length > 0) {
                                strArr = strArrA0G;
                            }
                            break;
                        case 4:
                            if (map.containsKey(attributeValue)) {
                                strA0A = attributeValue;
                            }
                            break;
                        case 5:
                            if (attributeValue.startsWith(A0A(1, 1, 51))) {
                                strSubstring = attributeValue.substring(1);
                            }
                            break;
                    }
                    break;
                case 109780401:
                    if (attributeName.equals(A0A(1655, 5, 93))) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                    switch (b) {
                        case 0:
                            jA02 = A01(attributeValue, ji);
                            break;
                        case 1:
                            jA03 = A01(attributeValue, ji);
                            break;
                        case 2:
                            jA01 = A01(attributeValue, ji);
                            break;
                        case 3:
                            strArrA0G = A0G(attributeValue);
                            if (strArrA0G.length > 0) {
                                strArr = strArrA0G;
                            }
                            break;
                        case 4:
                            if (map.containsKey(attributeValue)) {
                                strA0A = attributeValue;
                            }
                            break;
                        case 5:
                            if (attributeValue.startsWith(A0A(1, 1, 51))) {
                                strSubstring = attributeValue.substring(1);
                            }
                            break;
                    }
                    break;
                case 1292595405:
                    if (A02[0].length() == 7) {
                        throw new RuntimeException();
                    }
                    A02[0] = "FcYwA1owpw";
                    if (attributeName.equals(A0A(1232, 15, 51))) {
                        b = 5;
                    } else {
                        b = -1;
                    }
                    switch (b) {
                        case 0:
                            jA02 = A01(attributeValue, ji);
                            break;
                        case 1:
                            jA03 = A01(attributeValue, ji);
                            break;
                        case 2:
                            jA01 = A01(attributeValue, ji);
                            break;
                        case 3:
                            strArrA0G = A0G(attributeValue);
                            if (strArrA0G.length > 0) {
                                strArr = strArrA0G;
                            }
                            break;
                        case 4:
                            if (map.containsKey(attributeValue)) {
                                strA0A = attributeValue;
                            }
                            break;
                        case 5:
                            if (attributeValue.startsWith(A0A(1, 1, 51))) {
                                strSubstring = attributeValue.substring(1);
                            }
                            break;
                    }
                    break;
                    break;
                default:
                    b = -1;
                    switch (b) {
                        case 0:
                            jA02 = A01(attributeValue, ji);
                            break;
                        case 1:
                            jA03 = A01(attributeValue, ji);
                            break;
                        case 2:
                            jA01 = A01(attributeValue, ji);
                            break;
                        case 3:
                            strArrA0G = A0G(attributeValue);
                            if (strArrA0G.length > 0) {
                                strArr = strArrA0G;
                            }
                            break;
                        case 4:
                            if (map.containsKey(attributeValue)) {
                                strA0A = attributeValue;
                            }
                            break;
                        case 5:
                            if (attributeValue.startsWith(A0A(1, 1, 51))) {
                                strSubstring = attributeValue.substring(1);
                            }
                            break;
                    }
                    break;
            }
        }
        if (jk != null && jk.A02 != -9223372036854775807L) {
            if (jA02 != -9223372036854775807L) {
                long j = jk.A02;
                if (A02[3].charAt(8) != 'a') {
                    jA02 += j;
                } else {
                    String[] strArr2 = A02;
                    strArr2[6] = "4egwN988QRVxw0yAxczVmSNgNtgmaxGX";
                    strArr2[2] = "SadwrkDoEbwTlMV1MTCuskhR2RkUu0E1";
                    jA02 += j;
                }
            }
            if (jA03 != -9223372036854775807L) {
                long j2 = jk.A02;
                String[] strArr3 = A02;
                if (strArr3[1].length() == strArr3[5].length()) {
                    throw new RuntimeException();
                }
                A02[3] = "SZxfmWq4amNcL9TaQQOLLAMwfZNolhcd";
                jA03 += j2;
            }
        }
        if (jA03 == -9223372036854775807L) {
            if (jA01 != -9223372036854775807L) {
                jA03 = jA02 + jA01;
            } else if (jk != null && jk.A01 != -9223372036854775807L) {
                jA03 = jk.A01;
            }
        }
        return Jk.A02(xmlPullParser.getName(), jA02, jA03, jrA09, strArr, strA0A, strSubstring, jk);
    }

    public static String A0A(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = bArrCopyOfRange[i4];
            if (A02[0].length() == 7) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[1] = "MzedSJZDJL3LD";
            strArr[5] = "g6loelR4939QZaycQmxedlYL";
            bArrCopyOfRange[i4] = (byte) ((b - i3) - 113);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=12; index=12
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static Map<String, Jr> A0B(XmlPullParser xmlPullParser, Map<String, Jr> map, Jh jh, Jj jj, Map<String, Jl> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            String strA0A = A0A(1655, 5, 93);
            if (AbstractC01074g.A04(xmlPullParser, strA0A)) {
                String strA00 = AbstractC01074g.A00(xmlPullParser, strA0A);
                Jr jrA09 = A09(xmlPullParser, new Jr());
                if (strA00 != null) {
                    String[] strArrA0G = A0G(strA00);
                    if (A02[3].charAt(8) != 'a') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A02;
                    strArr[6] = "oxowjvWuzCcWkzEkDRByU8LkLZUydqr3";
                    strArr[2] = "XAdwn62c6rSvSVMr71C9Wpdxl0LeAUIU";
                    for (String str : strArrA0G) {
                        jrA09.A0O(map.get(str));
                    }
                }
                String strA0X = jrA09.A0X();
                if (strA0X != null) {
                    map.put(strA0X, jrA09);
                }
            } else if (AbstractC01074g.A04(xmlPullParser, A0A(1613, 6, 33))) {
                Jl jlA07 = A07(xmlPullParser, jh, jj);
                if (jlA07 != null) {
                    map2.put(jlA07.A09, jlA07);
                }
            } else {
                boolean zA04 = AbstractC01074g.A04(xmlPullParser, A0A(1553, 8, 69));
                String[] strArr2 = A02;
                if (strArr2[1].length() == strArr2[5].length()) {
                    throw new RuntimeException();
                }
                String[] strArr3 = A02;
                strArr3[6] = "B6Mw4qhmB6vQw7zev9YlYKUDY0kxCfVe";
                strArr3[2] = "G12wwLtLBhQxBioY68m1H9JFDs55K6Az";
                if (zA04) {
                    A0E(xmlPullParser, map3);
                }
            }
        } while (!AbstractC01074g.A03(xmlPullParser, A0A(1468, 4, 96)));
        return map;
    }

    public static void A0C() {
        byte[] bArr = {-69, -57, 6, -27, -20, -36, 11, 55, 61, 52, 44, 54, -17, 60, -24, 43, 58, 45, 41, 60, 45, -24, 32, 53, 52, 24, 61, 52, 52, 24, 41, 58, 59, 45, 58, 14, 41, 43, 60, 55, 58, 65, -24, 49, 54, 59, 60, 41, 54, 43, 45, 28, 55, 63, 66, 59, 58, -10, 70, 55, 72, 73, 63, 68, 61, -10, 56, 55, 57, 65, 61, 72, 69, 75, 68, 58, -10, 76, 55, 66, 75, 59, 16, -10, -73, -46, -38, -35, -42, -43, -111, -31, -46, -29, -28, -38, -33, -40, -111, -44, -32, -35, -32, -29, -111, -25, -46, -35, -26, -42, -85, -111, 16, 43, 51, 54, 47, 46, -22, 58, 43, 60, 61, 51, 56, 49, -22, 48, 57, 56, 62, 29, 51, 68, 47, -22, 64, 43, 54, 63, 47, 4, -22, 0, 27, 35, 38, 31, 30, -38, 46, 41, -38, 42, 27, 44, 45, 31, -38, 45, 34, 31, 27, 44, -12, -38, 0, 30, 37, 38, 41, 32, 37, 30, -41, 36, 24, 35, 29, 38, 41, 36, 28, 27, -41, 26, 28, 35, 35, -41, 41, 28, 42, 38, 35, 44, 43, 32, 38, 37, -15, -41, 29, 59, 66, 67, 70, 61, 66, 59, -12, 65, 53, 64, 58, 67, 70, 65, 57, 56, -12, 72, 72, 71, -12, 57, 76, 72, 57, 66, 72, 14, -12, 52, 82, 89, 90, 93, 84, 89, 82, 11, 89, 90, 89, 24, 91, 84, 99, 80, 87, 11, 95, 95, 94, 11, 80, 99, 95, 80, 89, 95, 37, 11, 1, 31, 38, 39, 42, 33, 38, 31, -40, 42, 29, 31, 33, 39, 38, -40, 47, 33, 44, 32, -40, 37, 25, 36, 30, 39, 42, 37, 29, 28, -40, 29, 48, 44, 29, 38, 44, -14, -40, -41, -11, -4, -3, 0, -9, -4, -11, -82, 0, -13, -11, -9, -3, -4, -82, 5, -9, 2, -10, -82, -5, -17, -6, -12, -3, 0, -5, -13, -14, -82, -3, 0, -9, -11, -9, -4, -56, -82, -15, 15, 22, 23, 26, 17, 22, 15, -56, 26, 13, 15, 17, 23, 22, -56, 31, 17, 28, 16, -56, 21, 17, 27, 27, 17, 22, 15, -56, 28, 28, 27, -30, 13, 32, 28, 13, 22, 28, -30, -56, 40, 70, 77, 78, 81, 72, 77, 70, -1, 81, 68, 70, 72, 78, 77, -1, 86, 72, 83, 71, -1, 84, 77, 82, 84, 79, 79, 78, 81, 83, 68, 67, -1, 68, 87, 83, 68, 77, 83, 25, -1, -9, 21, 28, 29, 32, 23, 28, 21, -50, 32, 19, 21, 23, 29, 28, -50, 37, 23, 34, 22, -50, 35, 28, 33, 35, 30, 30, 29, 32, 34, 19, 18, -50, 29, 32, 23, 21, 23, 28, -24, -50, -20, 10, 17, 18, 21, 12, 17, 10, -61, 21, 8, 10, 12, 18, 17, -61, 26, 12, 23, 11, 18, 24, 23, -61, 4, 17, -61, 8, 27, 23, 8, 17, 23, -57, -27, -20, -19, -16, -25, -20, -27, -98, -16, -29, -27, -25, -19, -20, -98, -11, -25, -14, -26, -19, -13, -14, -98, -33, -20, -98, -19, -16, -25, -27, -25, -20, 44, 74, 81, 82, 85, 76, 81, 74, 3, 88, 81, 86, 88, 83, 83, 82, 85, 87, 72, 71, 3, 87, 68, 74, 29, 3, 56, 93, 101, 80, 91, 88, 83, 15, 82, 84, 91, 91, 15, 97, 84, 98, 94, 91, 100, 99, 88, 94, 93, 15, -46, -9, -1, -22, -11, -14, -19, -87, -18, 1, -7, -5, -18, -4, -4, -14, -8, -9, -87, -17, -8, -5, -87, -17, -8, -9, -3, -36, -14, 3, -18, -61, -87, -80, 6, 43, 51, 30, 41, 38, 33, -35, 43, 50, 42, 31, 34, 47, -35, 44, 35, -35, 34, 43, 49, 47, 38, 34, 48, -35, 35, 44, 47, -35, 35, 44, 43, 49, 16, 38, 55, 34, -9, -35, -16, 21, 29, 8, 19, 16, 11, -57, 28, 21, 16, 27, -57, 13, 22, 25, -57, 13, 22, 21, 27, -6, 16, 33, 12, -31, -57, -50, 2, 39, 47, 26, 37, 34, 29, -39, 47, 26, 37, 46, 30, -39, 31, 40, 43, -39, 44, 33, 30, 26, 43, -13, -39, 34, 54, 65, 59, 68, 71, 66, 58, 57, -11, 73, 62, 66, 58, -11, 58, 77, 69, 71, 58, 72, 72, 62, 68, 67, 15, -11, 39, 79, 70, 78, 67, 74, 70, 63, -6, 80, 59, 70, 79, 63, 77, -6, 67, 72, -6, 64, 73, 72, 78, 45, 67, 84, 63, -6, 59, 78, 78, 76, 67, 60, 79, 78, 63, 8, -6, 42, 67, 61, 69, 67, 72, 65, -6, 78, 66, 63, -6, 77, 63, 61, 73, 72, 62, -6, 80, 59, 70, 79, 63, -6, 64, 73, 76, -6, 80, 63, 76, 78, 67, 61, 59, 70, -6, 64, 73, 72, 78, -6, 77, 67, 84, 63, -6, 59, 72, 62, -6, 67, 65, 72, 73, 76, 67, 72, 65, -6, 78, 66, 63, -6, 64, 67, 76, 77, 78, 8, -58, -25, -104, -52, -52, -59, -60, -104, -21, -19, -38, -20, -31, -20, -28, -35, -21, -104, -34, -25, -19, -26, -36, -31, 3, -2, -2, 0, -13, 1, 1, -9, -4, -11, -82, -2, -17, 0, 1, -13, 0, -82, -13, 0, 0, -3, 0, -43, -11, -18, -19, -59, -26, -28, -16, -27, -26, -13, -10, 15, 2, 3, 13, 6, -63, 21, 16, -63, 5, 6, 4, 16, 5, 6, -63, 20, 16, 22, 19, 4, 6, -25, 0, -9, 10, 2, -9, -11, 6, -9, -10, -78, -9, 4, 4, 1, 4, -78, 9, -6, -9, 0, -78, 4, -9, -13, -10, -5, 0, -7, -78, -5, 0, 2, 7, 6, -64, 9, 32, -40, -42, -96, -96, -45, -88, -91, -79, -43, -94, -90, -95, -73, -45, -88, -91, -79, -43, -93, -95, -96, -24, -16, -12, -35, -27, -12, -99, -95, -100, -16, -70, -19, -65, -67, -17, 
        -47, -18, -10, -67, -18, -64, -47, -18, -10, -68, -47, -69, -73, -74, -47, -101, -50, -93, -96, -84, -48, -98, -101, -78, -83, -49, -95, -50, -93, -96, -84, -48, -98, -100, -78, -100, -101, -37, -17, -32, -17, -26, -17, -32, -26, -17, -39, -17, -25, -100, -105, 17, -37, 14, -29, -32, -20, 16, 14, -29, -32, -20, 16, -34, -36, -19, -37, 14, -29, -32, -20, 16, 14, -29, -32, -20, 16, -36, -19, -37, 14, -29, -32, -20, 16, 14, -29, -32, -20, 16, -36, -37, -14, -19, -37, 15, -31, 14, -29, -32, -20, 16, -34, -36, 47, -19, -37, 14, -29, -32, -20, 16, 14, -29, -32, -20, 16, -36, -37, -14, -19, 15, -31, -37, 14, -29, -32, -20, 16, -34, -36, -36, -14, -36, -14, -41, 54, 0, 52, 60, 3, 1, -8, 0, 52, 60, 3, 1, -4, -49, -103, -51, -43, -100, -51, -97, -80, -51, -43, -101, -80, -102, -106, -111, -103, -51, -43, -100, -51, -97, -80, -51, -43, -101, -80, -102, -106, -107, 18, -36, 16, 24, -33, 16, -30, -13, 16, 24, -34, -13, -35, 36, 44, -44, -36, 16, 24, -33, 16, -30, -13, 16, 24, -34, -13, -35, 36, 44, -40, -9, -4, 10, -5, 8, 28, 39, 39, 58, 57, 59, 67, 63, 74, 71, 77, 70, 60, 27, 71, 68, 71, 74, 6, 5, 7, 15, 11, 22, 19, 25, 18, 8, -19, 17, 5, 11, 9, 76, 75, 93, 79, 15, 14, 32, 18, -16, 28, 27, 33, 14, 22, 27, 18, 31, 54, 57, 58, 67, 70, 57, 15, 18, 20, 22, 27, -2, 11, 0, 21, 25, 38, 35, 27, 52, 68, 21, 23, 30, 30, 4, 23, 37, 33, 30, 39, 38, 27, 33, 32, -26, -24, -15, -9, -24, -11, 45, 57, 54, 57, 60, 79, 91, 90, 96, 77, 85, 90, 81, 94, -32, -35, -16, -35, -24, -23, -16, -19, -15, -19, -8, -23, -10, 68, 73, 83, 80, 76, 65, 89, 33, 76, 73, 71, 78, 61, 66, 79, 10, 27, 24, 34, 42, -25, -16, -26, 3, 22, 18, 3, 12, 18, -33, -19, -10, -11, -5, -51, -24, -12, -16, -13, 0, -28, -19, -20, -14, -47, -25, -8, -29, 54, 63, 62, 68, 35, 68, 73, 60, 53, 4, 13, 12, 18, -11, 3, 7, 5, 6, 18, 80, 92, 75, 87, 79, 60, 75, 94, 79, -15, -3, -20, -8, -16, -35, -20, -1, -16, -40, 0, -9, -1, -12, -5, -9, -12, -16, -3, -20, -8, -25, -13, -21, -40, -25, -6, -21, -45, -5, -14, -6, -17, -10, -14, -17, -21, -8, -90, -22, -11, -21, -7, -12, -83, -6, -90, -18, -25, -4, -21, -90, -72, -90, -10, -25, -8, -6, -7, 1, 57, 54, 50, 53, 53, 65, 65, 61, 7, -4, -4, 68, 68, 68, -5, 68, 0, -5, 60, 63, 52, -4, 59, 64, -4, 65, 65, 58, 57, -16, 61, 46, 63, 46, 58, 50, 65, 50, 63, 52, 47, 3, 7, -5, 1, -1, -35, -30, -38, -29, -26, -31, -43, -24, -35, -29, -30, 0, 11, -8, 3, 0, -6, 50, 39, 63, 53, 59, 58, 87, 80, 81, 95, 4, 1, 6, -3, 12, 0, 10, 7, 13, -1, 0, 66, 35, 27, 42, 23, 26, 23, 42, 23, 91, 97, 40, 48, 39, 47, 36, 13, 42, 50, -4, 39, 36, 34, 41, 76, 77, 74, 71, 76, 67, 82, 70, 80, 77, 83, 69, 70, 60, 61, 60, 51, 25, 26, 32, 25, 15, 16, 29, 23, 20, 25, 16, 33, 36, 27, 25, 27, 32, -31, 80, 88, 4, -9, -7, -5, 1, 0, -3, -12, -14, -13, -1, 88, 91, 72, 95, 75, 78, 59, 82, 41, 72, 76, 66, 77, 66, 72, 71, 16, 37, 26, 23, 19, 36, 34, 31, 16, 29, 32, 33, 14, 31, 33, 65, 66, 71, 58, 51, 71, 72, 77, 64, 61, 66, 59, 74, 76, 57, 29, 73, 56, 68, 60, 41, 56, 75, 60, 55, 27, 9, 53, 35, 45, 51, -3, -21, -5, -11, 42, 27, 46, 42, 60, 45, 64, 60, 9, 52, 49, 47, 54, 60, 45, 64, 60, 11, 55, 53, 42, 49, 54, 45, -6, -21, -2, -6, -55, -11, -12, -6, -25, -17, -12, -21, -8, 67, 52, 71, 67, 19, 52, 50, 62, 65, 48, 67, 56, 62, 61, 22, 7, 26, 22, -25, 15, 18, 10, 3, 21, 11, 21, 80, 69, 63, 71, 46, 61, 80, 65, 29, 29, 47, 40, 30, 31, 44, 38, 35, 40, 31, -8, -13, -22, -11, -22, -17, -24, -50, -16, -27, -26};
        String[] strArr = A02;
        if (strArr[6].charAt(3) != strArr[2].charAt(3)) {
            throw new RuntimeException();
        }
        A02[3] = "YYEb81Zja86Dd7gFpf2yHyw2w0ZKb0ns";
        A01 = bArr;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=23; index=23
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01897k
    public final J7 A0g(byte[] bArr, int i, boolean z) throws kM {
        String strA0A = A0A(0, 0, 87);
        try {
            XmlPullParser xmlPullParserNewPullParser = this.A00.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put(strA0A, new Jl(strA0A));
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            k6 k6Var = null;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i2 = 0;
            Ji jiA04 = A06;
            Jh jhA03 = A05;
            Jj jjA05 = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                Jk jk = (Jk) arrayDeque.peek();
                if (i2 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    String strA0A2 = A0A(1761, 2, 56);
                    if (eventType == 2) {
                        if (strA0A2.equals(name)) {
                            jiA04 = A04(xmlPullParserNewPullParser);
                            jhA03 = A03(xmlPullParserNewPullParser, A05);
                            jjA05 = A05(xmlPullParserNewPullParser);
                        }
                        boolean zA0F = A0F(name);
                        String strA0A3 = A0A(892, 11, 16);
                        if (!zA0F) {
                            AnonymousClass44.A06(strA0A3, A0A(531, 26, 114) + xmlPullParserNewPullParser.getName());
                            i2++;
                        } else if (A0A(1468, 4, 96).equals(name)) {
                            A0B(xmlPullParserNewPullParser, map, jhA03, jjA05, map2, map3);
                        } else {
                            try {
                                Jk jkA06 = A06(xmlPullParserNewPullParser, jk, map2, jiA04);
                                arrayDeque.push(jkA06);
                                if (jk != null) {
                                    jk.A0F(jkA06);
                                }
                            } catch (kM e) {
                                AnonymousClass44.A0A(strA0A3, A0A(868, 24, 29), e);
                                i2++;
                            }
                        }
                    } else if (eventType == 4) {
                        ((Jk) C3M.A01(jk)).A0F(Jk.A01(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals(strA0A2)) {
                            k6Var = new k6((Jk) C3M.A01((Jk) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else {
                    if (A02[0].length() == 7) {
                        throw new RuntimeException();
                    }
                    A02[3] = "q6wSX38Wa3tvhMiP87hlFBAs7B3bq4ae";
                    if (eventType == 2) {
                        i2++;
                    } else if (eventType == 3) {
                        i2--;
                    }
                }
                xmlPullParserNewPullParser.next();
            }
            if (k6Var != null) {
                return k6Var;
            }
            throw new kM(A0A(845, 23, 7));
        } catch (IOException e2) {
            throw new IllegalStateException(A0A(926, 36, 33), e2);
        } catch (XmlPullParserException e3) {
            throw new kM(A0A(903, 23, 48), e3);
        }
    }

    static {
        A0C();
        A08 = Pattern.compile(A0A(1051, 85, 66));
        A0A = Pattern.compile(A0A(1014, 37, 2));
        A09 = Pattern.compile(A0A(965, 29, 7));
        A04 = Pattern.compile(A0A(994, 20, 33));
        A03 = Pattern.compile(A0A(1149, 29, 0));
        A0B = Pattern.compile(A0A(1178, 31, 67));
        A07 = Pattern.compile(A0A(1136, 13, 103));
        A06 = new Ji(30.0f, 1, 1);
        A05 = new Jh(32, 15);
    }

    public C00130n() {
        super(A0A(892, 11, 16));
        try {
            this.A00 = XmlPullParserFactory.newInstance();
            this.A00.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException(A0A(6, 45, 87), e);
        }
    }

    public static float A00(String str) {
        Matcher matcher = A04.matcher(str);
        boolean zMatches = matcher.matches();
        String strA0A = A0A(892, 11, 16);
        if (!zMatches) {
            AnonymousClass44.A07(strA0A, A0A(683, 25, 72) + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) C3M.A01(matcher.group(1)))));
        } catch (NumberFormatException e) {
            AnonymousClass44.A0A(strA0A, A0A(143, 23, 73) + str, e);
            return Float.MAX_VALUE;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000b */
    public static Layout.Alignment A02(String str) {
        byte b;
        String strA01 = iY.A01(str);
        switch (strA01.hashCode()) {
            case -1364013995:
                if (!strA01.equals(A0A(1299, 6, 18))) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 100571:
                if (!strA01.equals(A0A(1352, 3, 17))) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 3317767:
                if (!strA01.equals(A0A(1537, 4, 122))) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case 108511772:
                if (!strA01.equals(A0A(1619, 5, 26))) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 109757538:
                if (!strA01.equals(A0A(1650, 5, 60))) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 3:
                Layout.Alignment alignment = Layout.Alignment.ALIGN_OPPOSITE;
                if (A02[3].charAt(8) != 'a') {
                    throw new RuntimeException();
                }
                A02[0] = "QuoyGMZU77HTmr";
                return alignment;
            case 4:
                return Layout.Alignment.ALIGN_CENTER;
            default:
                return null;
        }
    }

    public static Ji A04(XmlPullParser xmlPullParser) throws kM {
        int tickRate = 30;
        String strA0A = A0A(1399, 9, 121);
        String strA0A2 = A0A(1472, 35, 92);
        String attributeValue = xmlPullParser.getAttributeValue(strA0A2, strA0A);
        if (attributeValue != null) {
            tickRate = Integer.parseInt(attributeValue);
        }
        float numerator = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue(strA0A2, A0A(1408, 19, 26));
        if (attributeValue2 != null) {
            String[] strArrA1O = AbstractC01014a.A1O(attributeValue2, A0A(0, 1, 42));
            if (strArrA1O.length == 2) {
                int frameRate = Integer.parseInt(strArrA1O[0]);
                float numerator2 = frameRate;
                int frameRate2 = Integer.parseInt(strArrA1O[1]);
                numerator = numerator2 / frameRate2;
            } else {
                String frameRateString = A0A(1427, 40, 21);
                throw new kM(frameRateString);
            }
        }
        int subFrameRate = A06.A01;
        String attributeValue3 = xmlPullParser.getAttributeValue(strA0A2, A0A(1667, 12, 102));
        if (attributeValue3 != null) {
            subFrameRate = Integer.parseInt(attributeValue3);
        }
        int i = A06.A02;
        String strA0A3 = A0A(1753, 8, 107);
        String[] strArr = A02;
        String frameRateString2 = strArr[1];
        String str = strArr[5];
        int length = frameRateString2.length();
        int frameRate3 = str.length();
        if (length == frameRate3) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[6] = "ZUswaBax6tLaE1IC4JCUj1Icv8MP2XMH";
        strArr2[2] = "PhpwRqbX9uhXuGLmIXMh7Q7Ymyg4xhXC";
        String attributeValue4 = xmlPullParser.getAttributeValue(strA0A2, strA0A3);
        if (attributeValue4 != null) {
            i = Integer.parseInt(attributeValue4);
        }
        return new Ji(tickRate * numerator, subFrameRate, i);
    }

    public static Jj A05(XmlPullParser xmlPullParser) {
        String strA00 = AbstractC01074g.A00(xmlPullParser, A0A(1355, 6, 45));
        if (strA00 == null) {
            return null;
        }
        Matcher matcher = A0B.matcher(strA00);
        boolean zMatches = matcher.matches();
        String strA0A = A0A(892, 11, 16);
        if (!zMatches) {
            StringBuilder sb = new StringBuilder();
            String ttsExtent = A0A(233, 31, 122);
            AnonymousClass44.A07(strA0A, sb.append(ttsExtent).append(strA00).toString());
            return null;
        }
        try {
            String ttsExtent2 = matcher.group(1);
            int i = Integer.parseInt((String) C3M.A01(ttsExtent2));
            String ttsExtent3 = matcher.group(2);
            return new Jj(i, Integer.parseInt((String) C3M.A01(ttsExtent3)));
        } catch (NumberFormatException unused) {
            StringBuilder sb2 = new StringBuilder();
            String ttsExtent4 = A0A(202, 31, 99);
            AnonymousClass44.A07(strA0A, sb2.append(ttsExtent4).append(strA00).toString());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x01b7 */
    /* JADX WARN: Code duplicated, block: B:47:0x01e1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public static Jl A07(XmlPullParser xmlPullParser, Jh jh, Jj jj) {
        float f;
        float line;
        float f2;
        float f3;
        byte b;
        String strA00 = AbstractC01074g.A00(xmlPullParser, A0A(1507, 2, 90));
        if (strA00 == null) {
            return null;
        }
        String strA01 = AbstractC01074g.A00(xmlPullParser, A0A(1604, 6, 65));
        String strA0A = A0A(892, 11, 16);
        if (strA01 != 0) {
            Matcher matcher = A03.matcher(strA01);
            Matcher matcher2 = A0B.matcher(strA01);
            boolean zMatches = matcher.matches();
            String strA0A2 = A0A(303, 39, 29);
            String strA0A3 = A0A(342, 41, 55);
            byte b2 = 2;
            try {
                if (zMatches) {
                    try {
                        f = Float.parseFloat((String) C3M.A01(matcher.group(1))) / 100.0f;
                        line = Float.parseFloat((String) C3M.A01(matcher.group(2))) / 100.0f;
                    } catch (NumberFormatException unused) {
                        AnonymousClass44.A07(strA0A, strA0A2 + ((String) strA01));
                        return null;
                    }
                } else {
                    boolean zMatches2 = matcher2.matches();
                    String[] strArr = A02;
                    if (strArr[6].charAt(3) != strArr[2].charAt(3)) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A02;
                    strArr2[4] = "JOMz8RfhZxjyjCW014gv2m0MH";
                    strArr2[7] = "qk3Phvnbbo37fKBWKDjhM47dE";
                    if (zMatches2) {
                        if (jj == null) {
                            AnonymousClass44.A07(strA0A, strA0A3 + ((String) strA01));
                            return null;
                        }
                        int i = Integer.parseInt((String) C3M.A01(matcher2.group(1)));
                        int i2 = Integer.parseInt((String) C3M.A01(matcher2.group(2)));
                        int width = jj.A01;
                        f = i / width;
                        int width2 = jj.A00;
                        line = i2 / width2;
                    } else {
                        AnonymousClass44.A07(strA0A, A0A(424, 41, 61) + ((String) strA01));
                        return null;
                    }
                }
                String strA02 = AbstractC01074g.A00(xmlPullParser, A0A(1355, 6, 45));
                if (strA02 != null) {
                    Matcher matcher3 = A03.matcher(strA02);
                    Matcher matcher4 = A0B.matcher(strA02);
                    boolean zMatches3 = matcher3.matches();
                    String strA0A4 = A0A(264, 39, 71);
                    try {
                        if (zMatches3) {
                            try {
                                f2 = Float.parseFloat((String) C3M.A01(matcher3.group(1))) / 100.0f;
                                f3 = Float.parseFloat((String) C3M.A01(matcher3.group(2))) / 100.0f;
                            } catch (NumberFormatException unused2) {
                                AnonymousClass44.A07(strA0A, strA0A4 + ((String) strA01));
                                return null;
                            }
                        } else if (matcher4.matches()) {
                            if (jj == null) {
                                AnonymousClass44.A07(strA0A, strA0A3 + ((String) strA01));
                                return null;
                            }
                            int i3 = Integer.parseInt((String) C3M.A01(matcher4.group(1)));
                            int i4 = Integer.parseInt((String) C3M.A01(matcher4.group(2)));
                            int extentWidth = jj.A01;
                            f2 = i3 / extentWidth;
                            int extentWidth2 = jj.A00;
                            f3 = i4 / extentWidth2;
                        } else {
                            AnonymousClass44.A07(strA0A, A0A(383, 41, 110) + ((String) strA01));
                            return null;
                        }
                        int i5 = 0;
                        strA01 = 1332;
                        strA0A = 12;
                        String strA03 = AbstractC01074g.A00(xmlPullParser, A0A(1332, 12, 111));
                        if (strA03 != null) {
                            String strA04 = iY.A01(strA03);
                            switch (strA04.hashCode()) {
                                case -1364013995:
                                    if (!strA04.equals(A0A(1299, 6, 18))) {
                                        b = -1;
                                    } else {
                                        b = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (!strA04.equals(A0A(1209, 5, 37))) {
                                        b = -1;
                                    } else {
                                        b = 1;
                                    }
                                    break;
                                default:
                                    b = -1;
                                    break;
                            }
                            switch (b) {
                                case 0:
                                    i5 = 1;
                                    float width3 = f3 / 2.0f;
                                    line += width3;
                                    break;
                                case 1:
                                    i5 = 2;
                                    line += f3;
                                    break;
                            }
                        }
                        float width4 = jh.A01;
                        float f4 = 1.0f / width4;
                        int i6 = Integer.MIN_VALUE;
                        String strA05 = AbstractC01074g.A00(xmlPullParser, A0A(1772, 11, 16));
                        if (strA05 != null) {
                            String strA06 = iY.A01(strA05);
                            switch (strA06.hashCode()) {
                                case 3694:
                                    if (!strA06.equals(A0A(1680, 2, 54))) {
                                        b2 = -1;
                                    } else {
                                        b2 = 0;
                                    }
                                    break;
                                case 3553396:
                                    if (!strA06.equals(A0A(1682, 4, 80))) {
                                        b2 = -1;
                                    } else {
                                        b2 = 1;
                                    }
                                    break;
                                case 3553576:
                                    if (!strA06.equals(A0A(1686, 4, 24))) {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                case 1:
                                    i6 = 2;
                                    break;
                                case 2:
                                    i6 = 1;
                                    break;
                            }
                        }
                        float regionTextHeight = f2;
                        float position = f;
                        return new Jl(strA00, position, line, 0, i5, regionTextHeight, f3, 1, f4, i6);
                    } catch (NumberFormatException unused3) {
                        AnonymousClass44.A07(strA0A, strA0A4 + strA01);
                        return null;
                    }
                }
                AnonymousClass44.A07(strA0A, A0A(465, 33, 50));
                return null;
            } catch (NumberFormatException unused4) {
                AnonymousClass44.A07(strA0A, strA0A2 + ((String) strA01));
                return null;
            }
        }
        AnonymousClass44.A07(strA0A, A0A(498, 33, 13));
        return null;
    }

    public static Jr A08(Jr jr) {
        return jr == null ? new Jr() : jr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0297 */
    /* JADX WARN: Code duplicated, block: B:102:0x02a4 */
    /* JADX WARN: Code duplicated, block: B:103:0x02b6 */
    /* JADX WARN: Code duplicated, block: B:104:0x02c0 */
    /* JADX WARN: Code duplicated, block: B:105:0x02ca */
    /* JADX WARN: Code duplicated, block: B:106:0x02d4 */
    /* JADX WARN: Code duplicated, block: B:107:0x02e2 */
    /* JADX WARN: Code duplicated, block: B:108:0x02f0 */
    /* JADX WARN: Code duplicated, block: B:10:0x0032 */
    /* JADX WARN: Code duplicated, block: B:110:0x030d */
    /* JADX WARN: Code duplicated, block: B:111:0x031f */
    /* JADX WARN: Code duplicated, block: B:112:0x032c */
    /* JADX WARN: Code duplicated, block: B:113:0x0343 */
    /* JADX WARN: Code duplicated, block: B:114:0x034d */
    /* JADX WARN: Code duplicated, block: B:117:0x0379 */
    /* JADX WARN: Code duplicated, block: B:120:0x03a6 */
    /* JADX WARN: Code duplicated, block: B:122:0x03b9 */
    /* JADX WARN: Code duplicated, block: B:13:0x003e */
    /* JADX WARN: Code duplicated, block: B:15:0x004d */
    /* JADX WARN: Code duplicated, block: B:165:0x0508 */
    /* JADX WARN: Code duplicated, block: B:16:0x004f */
    /* JADX WARN: Code duplicated, block: B:176:0x0557 */
    /* JADX WARN: Code duplicated, block: B:195:0x03c3 */
    /* JADX WARN: Code duplicated, block: B:19:0x006c */
    /* JADX WARN: Code duplicated, block: B:200:0x0440 */
    /* JADX WARN: Code duplicated, block: B:201:0x0440 */
    /* JADX WARN: Code duplicated, block: B:205:0x002f */
    /* JADX WARN: Code duplicated, block: B:21:0x007e */
    /* JADX WARN: Code duplicated, block: B:22:0x007f */
    /* JADX WARN: Code duplicated, block: B:232:0x002f */
    /* JADX WARN: Code duplicated, block: B:236:0x002f */
    /* JADX WARN: Code duplicated, block: B:237:0x002f */
    /* JADX WARN: Code duplicated, block: B:238:0x002f */
    /* JADX WARN: Code duplicated, block: B:239:0x002f */
    /* JADX WARN: Code duplicated, block: B:24:0x0083 */
    /* JADX WARN: Code duplicated, block: B:26:0x009a */
    /* JADX WARN: Code duplicated, block: B:27:0x009f */
    /* JADX WARN: Code duplicated, block: B:28:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba */
    /* JADX WARN: Code duplicated, block: B:30:0x00c8 */
    /* JADX WARN: Code duplicated, block: B:31:0x00d6 */
    /* JADX WARN: Code duplicated, block: B:33:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:38:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:39:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:41:0x0111 */
    /* JADX WARN: Code duplicated, block: B:43:0x0122 */
    /* JADX WARN: Code duplicated, block: B:44:0x0124 */
    /* JADX WARN: Code duplicated, block: B:46:0x0134 */
    /* JADX WARN: Code duplicated, block: B:47:0x0136 */
    /* JADX WARN: Code duplicated, block: B:49:0x0152 */
    /* JADX WARN: Code duplicated, block: B:52:0x0159 */
    /* JADX WARN: Code duplicated, block: B:55:0x016d */
    /* JADX WARN: Code duplicated, block: B:56:0x0177 */
    /* JADX WARN: Code duplicated, block: B:57:0x0181 */
    /* JADX WARN: Code duplicated, block: B:58:0x018b */
    /* JADX WARN: Code duplicated, block: B:59:0x0195 */
    /* JADX WARN: Code duplicated, block: B:63:0x01a5 */
    /* JADX WARN: Code duplicated, block: B:65:0x01b4 */
    /* JADX WARN: Code duplicated, block: B:66:0x01b6 */
    /* JADX WARN: Code duplicated, block: B:68:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:69:0x01c7 */
    /* JADX WARN: Code duplicated, block: B:6:0x0021 */
    /* JADX WARN: Code duplicated, block: B:70:0x01d1 */
    /* JADX WARN: Code duplicated, block: B:71:0x01db */
    /* JADX WARN: Code duplicated, block: B:73:0x01e6 */
    /* JADX WARN: Code duplicated, block: B:76:0x01ed */
    /* JADX WARN: Code duplicated, block: B:78:0x01fc */
    /* JADX WARN: Code duplicated, block: B:79:0x01ff */
    /* JADX WARN: Code duplicated, block: B:81:0x0210 */
    /* JADX WARN: Code duplicated, block: B:83:0x0226 */
    /* JADX WARN: Code duplicated, block: B:84:0x0229 */
    /* JADX WARN: Code duplicated, block: B:87:0x0234 */
    /* JADX WARN: Code duplicated, block: B:89:0x0244 */
    /* JADX WARN: Code duplicated, block: B:90:0x0247 */
    /* JADX WARN: Code duplicated, block: B:93:0x0258 */
    /* JADX WARN: Code duplicated, block: B:95:0x0268 */
    /* JADX WARN: Code duplicated, block: B:96:0x026c */
    /* JADX WARN: Code duplicated, block: B:98:0x027c */
    /* JADX WARN: Code duplicated, block: B:99:0x0280 */
    public static Jr A09(XmlPullParser xmlPullParser, Jr jr) {
        byte b;
        Jr jrA08;
        boolean zEqualsIgnoreCase;
        int i;
        String strA01;
        int attributeCount;
        int i2;
        Jr jrA09;
        int i3;
        int attributeCount2;
        String strA02;
        int attributeCount3;
        String strA03;
        int attributeCount4;
        String strA0A;
        int i4;
        int attributeCount5;
        int i5;
        int attributeCount6;
        String strA04;
        int attributeCount7;
        Jr jrA010;
        int i6;
        int attributeCount8;
        String strA0A2;
        int i7;
        int attributeCount9;
        Jr jrA011 = jr;
        int attributeCount10 = xmlPullParser.getAttributeCount();
        for (int i8 = 0; i8 < attributeCount10; i8++) {
            String attributeValue = xmlPullParser.getAttributeValue(i8);
            String attributeName = xmlPullParser.getAttributeName(i8);
            int attributeCount11 = attributeName.hashCode();
            byte b2 = 5;
            byte b3 = 3;
            byte b4 = -1;
            switch (attributeCount11) {
                case -1550943582:
                    if (attributeName.equals(A0A(1380, 9, 95))) {
                        b = 6;
                    } else {
                        b = -1;
                    }
                    String strA0A3 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount12 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount12);
                            } catch (IllegalArgumentException unused) {
                                AnonymousClass44.A07(strA0A3, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount13 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount13);
                            } catch (IllegalArgumentException unused2) {
                                AnonymousClass44.A07(strA0A3, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused3) {
                                AnonymousClass44.A07(strA0A3, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr = A02;
                                strArr[1] = "3LAgyyDE1fiF0";
                                strArr[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr2 = A02;
                                            String str = strArr2[6];
                                            String str2 = strArr2[2];
                                            i6 = str.charAt(3);
                                            attributeCount8 = str2.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr3 = A02;
                                                strArr3[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr3[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr4 = A02;
                                    String str3 = strArr4[4];
                                    String str4 = strArr4[7];
                                    i7 = str3.length();
                                    attributeCount9 = str4.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr5 = A02;
                                        strArr5[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr5[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr6 = A02;
                                                String str5 = strArr6[6];
                                                String str6 = strArr6[2];
                                                i6 = str5.charAt(3);
                                                attributeCount8 = str6.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr7 = A02;
                                                    strArr7[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr7[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr8 = A02;
                                            String str7 = strArr8[6];
                                            String str8 = strArr8[2];
                                            i6 = str7.charAt(3);
                                            attributeCount8 = str8.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr9 = A02;
                                                strArr9[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr9[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr10 = A02;
                                        strArr10[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr10[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr11 = A02;
                                    String str9 = strArr11[6];
                                    String str10 = strArr11[2];
                                    i3 = str9.charAt(3);
                                    attributeCount2 = str10.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr12 = A02;
                                        strArr12[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr12[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr13 = A02;
                                    String str11 = strArr13[4];
                                    String str12 = strArr13[7];
                                    i4 = str11.length();
                                    attributeCount5 = str12.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr14 = A02;
                                        strArr14[1] = "bik63b6qq3sx6";
                                        strArr14[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr15 = A02;
                                    String str13 = strArr15[1];
                                    String str14 = strArr15[5];
                                    i5 = str13.length();
                                    attributeCount6 = str14.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                case -1224696685:
                    if (attributeName.equals(A0A(1362, 10, 22))) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                    String strA0A4 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount14 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount14);
                            } catch (IllegalArgumentException unused4) {
                                AnonymousClass44.A07(strA0A4, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount15 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount15);
                            } catch (IllegalArgumentException unused5) {
                                AnonymousClass44.A07(strA0A4, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused6) {
                                AnonymousClass44.A07(strA0A4, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr16 = A02;
                                strArr16[1] = "3LAgyyDE1fiF0";
                                strArr16[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr17 = A02;
                                            String str15 = strArr17[6];
                                            String str16 = strArr17[2];
                                            i6 = str15.charAt(3);
                                            attributeCount8 = str16.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr18 = A02;
                                                strArr18[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr18[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr19 = A02;
                                    String str17 = strArr19[4];
                                    String str18 = strArr19[7];
                                    i7 = str17.length();
                                    attributeCount9 = str18.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr20 = A02;
                                        strArr20[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr20[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr110 = A02;
                                                String str19 = strArr110[6];
                                                String str110 = strArr110[2];
                                                i6 = str19.charAt(3);
                                                attributeCount8 = str110.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr111 = A02;
                                                    strArr111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr112 = A02;
                                            String str111 = strArr112[6];
                                            String str112 = strArr112[2];
                                            i6 = str111.charAt(3);
                                            attributeCount8 = str112.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr113 = A02;
                                                strArr113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr114 = A02;
                                        strArr114[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr114[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr115 = A02;
                                    String str20 = strArr115[6];
                                    String str113 = strArr115[2];
                                    i3 = str20.charAt(3);
                                    attributeCount2 = str113.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr116 = A02;
                                        strArr116[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr116[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr117 = A02;
                                    String str114 = strArr117[4];
                                    String str115 = strArr117[7];
                                    i4 = str114.length();
                                    attributeCount5 = str115.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr118 = A02;
                                        strArr118[1] = "bik63b6qq3sx6";
                                        strArr118[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr119 = A02;
                                    String str116 = strArr119[1];
                                    String str117 = strArr119[5];
                                    i5 = str116.length();
                                    attributeCount6 = str117.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals(A0A(1694, 9, 87))) {
                        b = 7;
                    } else {
                        b = -1;
                    }
                    String strA0A5 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount16 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount16);
                            } catch (IllegalArgumentException unused7) {
                                AnonymousClass44.A07(strA0A5, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount17 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount17);
                            } catch (IllegalArgumentException unused8) {
                                AnonymousClass44.A07(strA0A5, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused9) {
                                AnonymousClass44.A07(strA0A5, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr120 = A02;
                                strArr120[1] = "3LAgyyDE1fiF0";
                                strArr120[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr1110 = A02;
                                            String str118 = strArr1110[6];
                                            String str119 = strArr1110[2];
                                            i6 = str118.charAt(3);
                                            attributeCount8 = str119.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr1111 = A02;
                                                strArr1111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr1111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr121 = A02;
                                    String str120 = strArr121[4];
                                    String str121 = strArr121[7];
                                    i7 = str120.length();
                                    attributeCount9 = str121.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr21 = A02;
                                        strArr21[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr21[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr1112 = A02;
                                                String str1110 = strArr1112[6];
                                                String str1111 = strArr1112[2];
                                                i6 = str1110.charAt(3);
                                                attributeCount8 = str1111.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr1113 = A02;
                                                    strArr1113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr1113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr1114 = A02;
                                            String str1112 = strArr1114[6];
                                            String str1113 = strArr1114[2];
                                            i6 = str1112.charAt(3);
                                            attributeCount8 = str1113.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr1115 = A02;
                                                strArr1115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr1115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr1116 = A02;
                                        strArr1116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr1116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr1117 = A02;
                                    String str21 = strArr1117[6];
                                    String str1114 = strArr1117[2];
                                    i3 = str21.charAt(3);
                                    attributeCount2 = str1114.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr1118 = A02;
                                        strArr1118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr1118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr1119 = A02;
                                    String str1115 = strArr1119[4];
                                    String str1116 = strArr1119[7];
                                    i4 = str1115.length();
                                    attributeCount5 = str1116.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr1120 = A02;
                                        strArr1120[1] = "bik63b6qq3sx6";
                                        strArr1120[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr1121 = A02;
                                    String str1117 = strArr1121[1];
                                    String str1118 = strArr1121[5];
                                    i5 = str1117.length();
                                    attributeCount6 = str1118.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals(A0A(1727, 14, 94))) {
                        b = 12;
                    } else {
                        b = -1;
                    }
                    String strA0A6 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount18 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount18);
                            } catch (IllegalArgumentException unused10) {
                                AnonymousClass44.A07(strA0A6, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount19 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount19);
                            } catch (IllegalArgumentException unused11) {
                                AnonymousClass44.A07(strA0A6, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused12) {
                                AnonymousClass44.A07(strA0A6, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr122 = A02;
                                strArr122[1] = "3LAgyyDE1fiF0";
                                strArr122[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr11110 = A02;
                                            String str1119 = strArr11110[6];
                                            String str11110 = strArr11110[2];
                                            i6 = str1119.charAt(3);
                                            attributeCount8 = str11110.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr11111 = A02;
                                                strArr11111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr11111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr123 = A02;
                                    String str122 = strArr123[4];
                                    String str123 = strArr123[7];
                                    i7 = str122.length();
                                    attributeCount9 = str123.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr22 = A02;
                                        strArr22[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr22[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr11112 = A02;
                                                String str11111 = strArr11112[6];
                                                String str11112 = strArr11112[2];
                                                i6 = str11111.charAt(3);
                                                attributeCount8 = str11112.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr11113 = A02;
                                                    strArr11113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr11113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr11114 = A02;
                                            String str11113 = strArr11114[6];
                                            String str11114 = strArr11114[2];
                                            i6 = str11113.charAt(3);
                                            attributeCount8 = str11114.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr11115 = A02;
                                                strArr11115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr11115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr11116 = A02;
                                        strArr11116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr11116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr11117 = A02;
                                    String str22 = strArr11117[6];
                                    String str11115 = strArr11117[2];
                                    i3 = str22.charAt(3);
                                    attributeCount2 = str11115.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr11118 = A02;
                                        strArr11118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr11118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr11119 = A02;
                                    String str11116 = strArr11119[4];
                                    String str11117 = strArr11119[7];
                                    i4 = str11116.length();
                                    attributeCount5 = str11117.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr1122 = A02;
                                        strArr1122[1] = "bik63b6qq3sx6";
                                        strArr1122[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr1123 = A02;
                                    String str11118 = strArr1123[1];
                                    String str11119 = strArr1123[5];
                                    i5 = str11118.length();
                                    attributeCount6 = str11119.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                case -734428249:
                    String strA0A7 = A0A(1389, 10, 45);
                    int i9 = A02[3].charAt(8);
                    if (i9 == 97) {
                        A02[3] = "fe6MNLffa3xUvXQ94HR1CDOyy1WS5JE1";
                        if (attributeName.equals(strA0A7)) {
                            b = 5;
                        } else {
                            b = -1;
                        }
                    } else if (attributeName.equals(strA0A7)) {
                        b = 5;
                    } else {
                        b = -1;
                    }
                    String strA0A8 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount110 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount110);
                            } catch (IllegalArgumentException unused13) {
                                AnonymousClass44.A07(strA0A8, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount111 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount111);
                            } catch (IllegalArgumentException unused14) {
                                AnonymousClass44.A07(strA0A8, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused15) {
                                AnonymousClass44.A07(strA0A8, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr124 = A02;
                                strArr124[1] = "3LAgyyDE1fiF0";
                                strArr124[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr111110 = A02;
                                            String str111110 = strArr111110[6];
                                            String str111111 = strArr111110[2];
                                            i6 = str111110.charAt(3);
                                            attributeCount8 = str111111.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr111111 = A02;
                                                strArr111111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr111111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr125 = A02;
                                    String str124 = strArr125[4];
                                    String str125 = strArr125[7];
                                    i7 = str124.length();
                                    attributeCount9 = str125.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr23 = A02;
                                        strArr23[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr23[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr111112 = A02;
                                                String str111112 = strArr111112[6];
                                                String str111113 = strArr111112[2];
                                                i6 = str111112.charAt(3);
                                                attributeCount8 = str111113.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr111113 = A02;
                                                    strArr111113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr111113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr111114 = A02;
                                            String str111114 = strArr111114[6];
                                            String str111115 = strArr111114[2];
                                            i6 = str111114.charAt(3);
                                            attributeCount8 = str111115.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr111115 = A02;
                                                strArr111115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr111115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr111116 = A02;
                                        strArr111116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr111116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr111117 = A02;
                                    String str23 = strArr111117[6];
                                    String str111116 = strArr111117[2];
                                    i3 = str23.charAt(3);
                                    attributeCount2 = str111116.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr111118 = A02;
                                        strArr111118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr111118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr111119 = A02;
                                    String str111117 = strArr111119[4];
                                    String str111118 = strArr111119[7];
                                    i4 = str111117.length();
                                    attributeCount5 = str111118.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr1124 = A02;
                                        strArr1124[1] = "bik63b6qq3sx6";
                                        strArr1124[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr1125 = A02;
                                    String str111119 = strArr1125[1];
                                    String str111120 = strArr1125[5];
                                    i5 = str111119.length();
                                    attributeCount6 = str111120.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                case 3355:
                    if (attributeName.equals(A0A(1507, 2, 90))) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    String strA0A9 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount112 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount112);
                            } catch (IllegalArgumentException unused16) {
                                AnonymousClass44.A07(strA0A9, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount113 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount113);
                            } catch (IllegalArgumentException unused17) {
                                AnonymousClass44.A07(strA0A9, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused18) {
                                AnonymousClass44.A07(strA0A9, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr126 = A02;
                                strArr126[1] = "3LAgyyDE1fiF0";
                                strArr126[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr1111110 = A02;
                                            String str1111110 = strArr1111110[6];
                                            String str1111111 = strArr1111110[2];
                                            i6 = str1111110.charAt(3);
                                            attributeCount8 = str1111111.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr1111111 = A02;
                                                strArr1111111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr1111111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr127 = A02;
                                    String str126 = strArr127[4];
                                    String str127 = strArr127[7];
                                    i7 = str126.length();
                                    attributeCount9 = str127.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr24 = A02;
                                        strArr24[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr24[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr1111112 = A02;
                                                String str1111112 = strArr1111112[6];
                                                String str1111113 = strArr1111112[2];
                                                i6 = str1111112.charAt(3);
                                                attributeCount8 = str1111113.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr1111113 = A02;
                                                    strArr1111113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr1111113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr1111114 = A02;
                                            String str1111114 = strArr1111114[6];
                                            String str1111115 = strArr1111114[2];
                                            i6 = str1111114.charAt(3);
                                            attributeCount8 = str1111115.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr1111115 = A02;
                                                strArr1111115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr1111115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr1111116 = A02;
                                        strArr1111116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr1111116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr1111117 = A02;
                                    String str24 = strArr1111117[6];
                                    String str1111116 = strArr1111117[2];
                                    i3 = str24.charAt(3);
                                    attributeCount2 = str1111116.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr1111118 = A02;
                                        strArr1111118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr1111118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr1111119 = A02;
                                    String str1111117 = strArr1111119[4];
                                    String str1111118 = strArr1111119[7];
                                    i4 = str1111117.length();
                                    attributeCount5 = str1111118.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr1126 = A02;
                                        strArr1126[1] = "bik63b6qq3sx6";
                                        strArr1126[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr1127 = A02;
                                    String str1111119 = strArr1127[1];
                                    String str111121 = strArr1127[5];
                                    i5 = str1111119.length();
                                    attributeCount6 = str111121.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                case 3511770:
                    String[] strArr25 = A02;
                    String str25 = strArr25[6];
                    String str26 = strArr25[2];
                    int i10 = str25.charAt(3);
                    int attributeCount20 = str26.charAt(3);
                    if (i10 == attributeCount20) {
                        String[] strArr26 = A02;
                        strArr26[6] = "r3WwEsdAzhczhwcQVK7AHARKaZJ6b8mu";
                        strArr26[2] = "SqtwuV9PjyH6OGgQkhkCGcnknbgAyTvh";
                        if (attributeName.equals(A0A(1624, 4, 117))) {
                            b = 10;
                        } else {
                            b = -1;
                        }
                    } else if (attributeName.equals(A0A(1624, 4, 117))) {
                        b = 10;
                    } else {
                        b = -1;
                    }
                    String strA0A10 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount114 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount114);
                            } catch (IllegalArgumentException unused19) {
                                AnonymousClass44.A07(strA0A10, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount115 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount115);
                            } catch (IllegalArgumentException unused110) {
                                AnonymousClass44.A07(strA0A10, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused111) {
                                AnonymousClass44.A07(strA0A10, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr128 = A02;
                                strArr128[1] = "3LAgyyDE1fiF0";
                                strArr128[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr11111110 = A02;
                                            String str11111110 = strArr11111110[6];
                                            String str11111111 = strArr11111110[2];
                                            i6 = str11111110.charAt(3);
                                            attributeCount8 = str11111111.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr11111111 = A02;
                                                strArr11111111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr11111111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr129 = A02;
                                    String str128 = strArr129[4];
                                    String str129 = strArr129[7];
                                    i7 = str128.length();
                                    attributeCount9 = str129.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr27 = A02;
                                        strArr27[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr27[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr11111112 = A02;
                                                String str11111112 = strArr11111112[6];
                                                String str11111113 = strArr11111112[2];
                                                i6 = str11111112.charAt(3);
                                                attributeCount8 = str11111113.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr11111113 = A02;
                                                    strArr11111113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr11111113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr11111114 = A02;
                                            String str11111114 = strArr11111114[6];
                                            String str11111115 = strArr11111114[2];
                                            i6 = str11111114.charAt(3);
                                            attributeCount8 = str11111115.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr11111115 = A02;
                                                strArr11111115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr11111115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr11111116 = A02;
                                        strArr11111116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr11111116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr11111117 = A02;
                                    String str27 = strArr11111117[6];
                                    String str11111116 = strArr11111117[2];
                                    i3 = str27.charAt(3);
                                    attributeCount2 = str11111116.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr11111118 = A02;
                                        strArr11111118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr11111118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr11111119 = A02;
                                    String str11111117 = strArr11111119[4];
                                    String str11111118 = strArr11111119[7];
                                    i4 = str11111117.length();
                                    attributeCount5 = str11111118.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr1128 = A02;
                                        strArr1128[1] = "bik63b6qq3sx6";
                                        strArr1128[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr1129 = A02;
                                    String str11111119 = strArr1129[1];
                                    String str111122 = strArr1129[5];
                                    i5 = str11111119.length();
                                    attributeCount6 = str111122.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                case 94842723:
                    String strA0A11 = A0A(1305, 5, 89);
                    String[] strArr28 = A02;
                    String str28 = strArr28[4];
                    String str29 = strArr28[7];
                    int i11 = str28.length();
                    int attributeCount21 = str29.length();
                    if (i11 != attributeCount21) {
                        throw new RuntimeException();
                    }
                    A02[0] = "jWhc4LCLE9nWhLcrRob1";
                    if (attributeName.equals(strA0A11)) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    String strA0A12 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount116 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount116);
                            } catch (IllegalArgumentException unused112) {
                                AnonymousClass44.A07(strA0A12, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount117 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount117);
                            } catch (IllegalArgumentException unused113) {
                                AnonymousClass44.A07(strA0A12, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused114) {
                                AnonymousClass44.A07(strA0A12, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr1210 = A02;
                                strArr1210[1] = "3LAgyyDE1fiF0";
                                strArr1210[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr111111110 = A02;
                                            String str111111110 = strArr111111110[6];
                                            String str111111111 = strArr111111110[2];
                                            i6 = str111111110.charAt(3);
                                            attributeCount8 = str111111111.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr111111111 = A02;
                                                strArr111111111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr111111111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr1211 = A02;
                                    String str1210 = strArr1211[4];
                                    String str1211 = strArr1211[7];
                                    i7 = str1210.length();
                                    attributeCount9 = str1211.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr29 = A02;
                                        strArr29[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr29[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr111111112 = A02;
                                                String str111111112 = strArr111111112[6];
                                                String str111111113 = strArr111111112[2];
                                                i6 = str111111112.charAt(3);
                                                attributeCount8 = str111111113.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr111111113 = A02;
                                                    strArr111111113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr111111113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr111111114 = A02;
                                            String str111111114 = strArr111111114[6];
                                            String str111111115 = strArr111111114[2];
                                            i6 = str111111114.charAt(3);
                                            attributeCount8 = str111111115.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr111111115 = A02;
                                                strArr111111115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr111111115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr111111116 = A02;
                                        strArr111111116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr111111116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr111111117 = A02;
                                    String str210 = strArr111111117[6];
                                    String str111111116 = strArr111111117[2];
                                    i3 = str210.charAt(3);
                                    attributeCount2 = str111111116.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr111111118 = A02;
                                        strArr111111118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr111111118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr111111119 = A02;
                                    String str111111117 = strArr111111119[4];
                                    String str111111118 = strArr111111119[7];
                                    i4 = str111111117.length();
                                    attributeCount5 = str111111118.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr11210 = A02;
                                        strArr11210[1] = "bik63b6qq3sx6";
                                        strArr11210[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr11211 = A02;
                                    String str111111119 = strArr11211[1];
                                    String str111123 = strArr11211[5];
                                    i5 = str111111119.length();
                                    attributeCount6 = str111123.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                    break;
                case 109403361:
                    String[] strArr30 = A02;
                    String str30 = strArr30[4];
                    String str31 = strArr30[7];
                    int i12 = str30.length();
                    int attributeCount22 = str31.length();
                    if (i12 != attributeCount22) {
                        throw new RuntimeException();
                    }
                    A02[3] = "GnfcohyZaQ6EawQBfHDTHpH0pVR69ODz";
                    if (attributeName.equals(A0A(1641, 5, 65))) {
                        b = 14;
                    } else {
                        b = -1;
                    }
                    String strA0A13 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount118 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount118);
                            } catch (IllegalArgumentException unused115) {
                                AnonymousClass44.A07(strA0A13, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount119 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount119);
                            } catch (IllegalArgumentException unused116) {
                                AnonymousClass44.A07(strA0A13, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused117) {
                                AnonymousClass44.A07(strA0A13, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr1212 = A02;
                                strArr1212[1] = "3LAgyyDE1fiF0";
                                strArr1212[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr1111111110 = A02;
                                            String str1111111110 = strArr1111111110[6];
                                            String str1111111111 = strArr1111111110[2];
                                            i6 = str1111111110.charAt(3);
                                            attributeCount8 = str1111111111.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr1111111111 = A02;
                                                strArr1111111111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr1111111111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr1213 = A02;
                                    String str1212 = strArr1213[4];
                                    String str1213 = strArr1213[7];
                                    i7 = str1212.length();
                                    attributeCount9 = str1213.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr210 = A02;
                                        strArr210[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr210[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr1111111112 = A02;
                                                String str1111111112 = strArr1111111112[6];
                                                String str1111111113 = strArr1111111112[2];
                                                i6 = str1111111112.charAt(3);
                                                attributeCount8 = str1111111113.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr1111111113 = A02;
                                                    strArr1111111113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr1111111113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr1111111114 = A02;
                                            String str1111111114 = strArr1111111114[6];
                                            String str1111111115 = strArr1111111114[2];
                                            i6 = str1111111114.charAt(3);
                                            attributeCount8 = str1111111115.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr1111111115 = A02;
                                                strArr1111111115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr1111111115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr1111111116 = A02;
                                        strArr1111111116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr1111111116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr1111111117 = A02;
                                    String str211 = strArr1111111117[6];
                                    String str1111111116 = strArr1111111117[2];
                                    i3 = str211.charAt(3);
                                    attributeCount2 = str1111111116.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr1111111118 = A02;
                                        strArr1111111118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr1111111118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr1111111119 = A02;
                                    String str1111111117 = strArr1111111119[4];
                                    String str1111111118 = strArr1111111119[7];
                                    i4 = str1111111117.length();
                                    attributeCount5 = str1111111118.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr11212 = A02;
                                        strArr11212[1] = "bik63b6qq3sx6";
                                        strArr11212[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr11213 = A02;
                                    String str1111111119 = strArr11213[1];
                                    String str111124 = strArr11213[5];
                                    i5 = str1111111119.length();
                                    attributeCount6 = str111124.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                    break;
                case 110138194:
                    if (attributeName.equals(A0A(1703, 11, 87))) {
                        b = 9;
                    } else {
                        b = -1;
                    }
                    String strA0A14 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount1110 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount1110);
                            } catch (IllegalArgumentException unused118) {
                                AnonymousClass44.A07(strA0A14, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount1111 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount1111);
                            } catch (IllegalArgumentException unused119) {
                                AnonymousClass44.A07(strA0A14, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused1110) {
                                AnonymousClass44.A07(strA0A14, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr1214 = A02;
                                strArr1214[1] = "3LAgyyDE1fiF0";
                                strArr1214[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr11111111110 = A02;
                                            String str11111111110 = strArr11111111110[6];
                                            String str11111111111 = strArr11111111110[2];
                                            i6 = str11111111110.charAt(3);
                                            attributeCount8 = str11111111111.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr11111111111 = A02;
                                                strArr11111111111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr11111111111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr1215 = A02;
                                    String str1214 = strArr1215[4];
                                    String str1215 = strArr1215[7];
                                    i7 = str1214.length();
                                    attributeCount9 = str1215.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr211 = A02;
                                        strArr211[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr211[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr11111111112 = A02;
                                                String str11111111112 = strArr11111111112[6];
                                                String str11111111113 = strArr11111111112[2];
                                                i6 = str11111111112.charAt(3);
                                                attributeCount8 = str11111111113.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr11111111113 = A02;
                                                    strArr11111111113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr11111111113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr11111111114 = A02;
                                            String str11111111114 = strArr11111111114[6];
                                            String str11111111115 = strArr11111111114[2];
                                            i6 = str11111111114.charAt(3);
                                            attributeCount8 = str11111111115.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr11111111115 = A02;
                                                strArr11111111115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr11111111115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr11111111116 = A02;
                                        strArr11111111116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr11111111116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr11111111117 = A02;
                                    String str212 = strArr11111111117[6];
                                    String str11111111116 = strArr11111111117[2];
                                    i3 = str212.charAt(3);
                                    attributeCount2 = str11111111116.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr11111111118 = A02;
                                        strArr11111111118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr11111111118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr11111111119 = A02;
                                    String str11111111117 = strArr11111111119[4];
                                    String str11111111118 = strArr11111111119[7];
                                    i4 = str11111111117.length();
                                    attributeCount5 = str11111111118.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr11214 = A02;
                                        strArr11214[1] = "bik63b6qq3sx6";
                                        strArr11214[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr11215 = A02;
                                    String str11111111119 = strArr11215[1];
                                    String str111125 = strArr11215[5];
                                    i5 = str11111111119.length();
                                    attributeCount6 = str111125.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                case 365601008:
                    if (attributeName.equals(A0A(1372, 8, 13))) {
                        b = 4;
                    } else {
                        b = -1;
                    }
                    String strA0A15 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount1112 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount1112);
                            } catch (IllegalArgumentException unused1111) {
                                AnonymousClass44.A07(strA0A15, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount1113 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount1113);
                            } catch (IllegalArgumentException unused1112) {
                                AnonymousClass44.A07(strA0A15, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused1113) {
                                AnonymousClass44.A07(strA0A15, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr1216 = A02;
                                strArr1216[1] = "3LAgyyDE1fiF0";
                                strArr1216[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr111111111110 = A02;
                                            String str111111111110 = strArr111111111110[6];
                                            String str111111111111 = strArr111111111110[2];
                                            i6 = str111111111110.charAt(3);
                                            attributeCount8 = str111111111111.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr111111111111 = A02;
                                                strArr111111111111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr111111111111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr1217 = A02;
                                    String str1216 = strArr1217[4];
                                    String str1217 = strArr1217[7];
                                    i7 = str1216.length();
                                    attributeCount9 = str1217.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr212 = A02;
                                        strArr212[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr212[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr111111111112 = A02;
                                                String str111111111112 = strArr111111111112[6];
                                                String str111111111113 = strArr111111111112[2];
                                                i6 = str111111111112.charAt(3);
                                                attributeCount8 = str111111111113.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr111111111113 = A02;
                                                    strArr111111111113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr111111111113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr111111111114 = A02;
                                            String str111111111114 = strArr111111111114[6];
                                            String str111111111115 = strArr111111111114[2];
                                            i6 = str111111111114.charAt(3);
                                            attributeCount8 = str111111111115.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr111111111115 = A02;
                                                strArr111111111115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr111111111115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr111111111116 = A02;
                                        strArr111111111116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr111111111116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr111111111117 = A02;
                                    String str213 = strArr111111111117[6];
                                    String str111111111116 = strArr111111111117[2];
                                    i3 = str213.charAt(3);
                                    attributeCount2 = str111111111116.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr111111111118 = A02;
                                        strArr111111111118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr111111111118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr111111111119 = A02;
                                    String str111111111117 = strArr111111111119[4];
                                    String str111111111118 = strArr111111111119[7];
                                    i4 = str111111111117.length();
                                    attributeCount5 = str111111111118.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr11216 = A02;
                                        strArr11216[1] = "bik63b6qq3sx6";
                                        strArr11216[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr11217 = A02;
                                    String str111111111119 = strArr11217[1];
                                    String str111126 = strArr11217[5];
                                    i5 = str111111111119.length();
                                    attributeCount6 = str111126.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                case 921125321:
                    String strA0A16 = A0A(1741, 12, 49);
                    int i13 = A02[3].charAt(8);
                    if (i13 == 97) {
                        String[] strArr31 = A02;
                        strArr31[4] = "pLae2I6vaNRYXal5VxPfkycfu";
                        strArr31[7] = "8woMJWwEfTDb0STXPvcxVArhw";
                        if (attributeName.equals(strA0A16)) {
                            b = 13;
                        } else {
                            b = -1;
                        }
                        String strA0A17 = A0A(892, 11, 16);
                        switch (b) {
                            case 0:
                                if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                    jrA011 = A08(jrA011).A0Q(attributeValue);
                                }
                                break;
                            case 1:
                                jrA011 = A08(jrA011);
                                try {
                                    int attributeCount1114 = C3V.A01(attributeValue);
                                    jrA011.A0G(attributeCount1114);
                                } catch (IllegalArgumentException unused1114) {
                                    AnonymousClass44.A07(strA0A17, A0A(51, 33, 101) + attributeValue);
                                }
                                break;
                            case 2:
                                jrA011 = A08(jrA011);
                                try {
                                    int attributeCount1115 = C3V.A01(attributeValue);
                                    jrA011.A0H(attributeCount1115);
                                } catch (IllegalArgumentException unused1115) {
                                    AnonymousClass44.A07(strA0A17, A0A(84, 28, 0) + attributeValue);
                                }
                                break;
                            case 3:
                                jrA011 = A08(jrA011).A0P(attributeValue);
                                break;
                            case 4:
                                try {
                                    jrA011 = A08(jrA011);
                                    A0D(attributeValue, jrA011);
                                } catch (kM unused1116) {
                                    AnonymousClass44.A07(strA0A17, A0A(112, 31, 89) + attributeValue);
                                }
                                break;
                            case 5:
                                jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                                break;
                            case 6:
                                jrA08 = A08(jrA011);
                                zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                                i = A02[0].length();
                                if (i != 7) {
                                    String[] strArr1218 = A02;
                                    strArr1218[1] = "3LAgyyDE1fiF0";
                                    strArr1218[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                    jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                                } else {
                                    A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                    jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                                }
                                break;
                            case 7:
                                jrA011 = A08(jrA011).A0M(A02(attributeValue));
                                break;
                            case 8:
                                jrA011 = A08(jrA011).A0L(A02(attributeValue));
                                break;
                            case 9:
                                strA04 = iY.A01(attributeValue);
                                attributeCount7 = strA04.hashCode();
                                switch (attributeCount7) {
                                    case 96673:
                                        if (strA04.equals(A0A(1214, 3, 74))) {
                                            b4 = 1;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr1111111111110 = A02;
                                                String str1111111111110 = strArr1111111111110[6];
                                                String str1111111111111 = strArr1111111111110[2];
                                                i6 = str1111111111110.charAt(3);
                                                attributeCount8 = str1111111111111.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr1111111111111 = A02;
                                                    strArr1111111111111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr1111111111111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                        break;
                                    case 3387192:
                                        strA0A2 = A0A(1589, 4, 93);
                                        String[] strArr1219 = A02;
                                        String str1218 = strArr1219[4];
                                        String str1219 = strArr1219[7];
                                        i7 = str1218.length();
                                        attributeCount9 = str1219.length();
                                        if (i7 != attributeCount9) {
                                            String[] strArr213 = A02;
                                            strArr213[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                            strArr213[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                            if (strA04.equals(strA0A2)) {
                                                b4 = 0;
                                            }
                                            switch (b4) {
                                                case 0:
                                                    jrA011 = A08(jrA011).A0U(false);
                                                    break;
                                                case 1:
                                                    jrA010 = A08(jrA011);
                                                    String[] strArr1111111111112 = A02;
                                                    String str1111111111112 = strArr1111111111112[6];
                                                    String str1111111111113 = strArr1111111111112[2];
                                                    i6 = str1111111111112.charAt(3);
                                                    attributeCount8 = str1111111111113.charAt(3);
                                                    if (i6 != attributeCount8) {
                                                        jrA011 = jrA010.A0U(true);
                                                    } else {
                                                        String[] strArr1111111111113 = A02;
                                                        strArr1111111111113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                        strArr1111111111113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                        jrA011 = jrA010.A0U(true);
                                                    }
                                                    break;
                                            }
                                        } else {
                                            break;
                                        }
                                        break;
                                    default:
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr1111111111114 = A02;
                                                String str1111111111114 = strArr1111111111114[6];
                                                String str1111111111115 = strArr1111111111114[2];
                                                i6 = str1111111111114.charAt(3);
                                                attributeCount8 = str1111111111115.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr1111111111115 = A02;
                                                    strArr1111111111115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr1111111111115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                            case 10:
                                strA01 = iY.A01(attributeValue);
                                attributeCount = strA01.hashCode();
                                switch (attributeCount) {
                                    case -618561360:
                                        if (strA01.equals(A0A(1251, 13, 60))) {
                                            b2 = 2;
                                        } else {
                                            b2 = -1;
                                        }
                                        break;
                                    case -410956671:
                                        if (strA01.equals(A0A(1310, 9, 123))) {
                                            b2 = 0;
                                        } else {
                                            b2 = -1;
                                        }
                                        break;
                                    case -250518009:
                                        if (!strA01.equals(A0A(1323, 9, 19))) {
                                            b2 = -1;
                                        }
                                        break;
                                    case -136074796:
                                        if (strA01.equals(A0A(1714, 13, 21))) {
                                            b2 = 4;
                                        } else {
                                            b2 = -1;
                                        }
                                        break;
                                    case 3016401:
                                        i2 = A02[0].length();
                                        if (i2 != 7) {
                                            String[] strArr1111111111116 = A02;
                                            strArr1111111111116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                            strArr1111111111116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                            if (strA01.equals(A0A(1247, 4, 121))) {
                                                b2 = 1;
                                            } else {
                                                b2 = -1;
                                            }
                                        } else if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                        break;
                                    case 3556653:
                                        if (strA01.equals(A0A(1690, 4, 69))) {
                                            b2 = 3;
                                        } else {
                                            b2 = -1;
                                        }
                                        break;
                                    default:
                                        b2 = -1;
                                        break;
                                }
                                switch (b2) {
                                    case 0:
                                        jrA011 = A08(jrA011).A0K(1);
                                        break;
                                    case 1:
                                    case 2:
                                        jrA011 = A08(jrA011).A0K(2);
                                        break;
                                    case 3:
                                    case 4:
                                        jrA011 = A08(jrA011).A0K(3);
                                        break;
                                    case 5:
                                        jrA09 = A08(jrA011);
                                        String[] strArr1111111111117 = A02;
                                        String str214 = strArr1111111111117[6];
                                        String str1111111111116 = strArr1111111111117[2];
                                        i3 = str214.charAt(3);
                                        attributeCount2 = str1111111111116.charAt(3);
                                        if (i3 != attributeCount2) {
                                            A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                            jrA011 = jrA09.A0K(4);
                                        } else {
                                            String[] strArr1111111111118 = A02;
                                            strArr1111111111118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                            strArr1111111111118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                            jrA011 = jrA09.A0K(4);
                                        }
                                        break;
                                }
                                break;
                            case 11:
                                strA02 = iY.A01(attributeValue);
                                attributeCount3 = strA02.hashCode();
                                switch (attributeCount3) {
                                    case -1392885889:
                                        if (strA02.equals(A0A(1264, 6, 99))) {
                                            b4 = 0;
                                        }
                                        break;
                                    case 92734940:
                                        if (strA02.equals(A0A(1209, 5, 37))) {
                                            b4 = 1;
                                        }
                                        break;
                                }
                                switch (b4) {
                                    case 0:
                                        jrA011 = A08(jrA011).A0J(1);
                                        break;
                                    case 1:
                                        jrA011 = A08(jrA011).A0J(2);
                                        break;
                                }
                                break;
                            case 12:
                                strA03 = iY.A01(attributeValue);
                                attributeCount4 = strA03.hashCode();
                                switch (attributeCount4) {
                                    case -1461280213:
                                        strA0A = A0A(1593, 11, 58);
                                        String[] strArr1111111111119 = A02;
                                        String str1111111111117 = strArr1111111111119[4];
                                        String str1111111111118 = strArr1111111111119[7];
                                        i4 = str1111111111117.length();
                                        attributeCount5 = str1111111111118.length();
                                        if (i4 != attributeCount5) {
                                            String[] strArr11218 = A02;
                                            strArr11218[1] = "bik63b6qq3sx6";
                                            strArr11218[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                            if (!strA03.equals(strA0A)) {
                                                b3 = -1;
                                            }
                                        } else if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                        break;
                                    case -1026963764:
                                        if (strA03.equals(A0A(1763, 9, 73))) {
                                            b3 = 2;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                        break;
                                    case 913457136:
                                        String[] strArr11219 = A02;
                                        String str1111111111119 = strArr11219[1];
                                        String str111127 = strArr11219[5];
                                        i5 = str1111111111119.length();
                                        attributeCount6 = str111127.length();
                                        if (i5 == attributeCount6) {
                                            break;
                                        } else {
                                            A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                            if (strA03.equals(A0A(1576, 13, 109))) {
                                                b3 = 1;
                                            } else {
                                                b3 = -1;
                                            }
                                            switch (b3) {
                                                case 0:
                                                    jrA011 = A08(jrA011).A0T(true);
                                                    break;
                                                case 1:
                                                    jrA011 = A08(jrA011).A0T(false);
                                                    break;
                                                case 2:
                                                    jrA011 = A08(jrA011).A0V(true);
                                                    break;
                                                case 3:
                                                    jrA011 = A08(jrA011).A0V(false);
                                                    break;
                                            }
                                        }
                                        break;
                                    case 1679736913:
                                        if (strA03.equals(A0A(1541, 11, 39))) {
                                            b3 = 0;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                        break;
                                    default:
                                        b3 = -1;
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                        break;
                                }
                                break;
                            case 13:
                                jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                                break;
                            case 14:
                                jrA011 = A08(jrA011).A0F(A00(attributeValue));
                                break;
                        }
                        break;
                    }
                    throw new RuntimeException();
                case 1115953443:
                    if (attributeName.equals(A0A(1628, 12, 104))) {
                        b = 11;
                    } else {
                        b = -1;
                    }
                    String strA0A18 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount1116 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount1116);
                            } catch (IllegalArgumentException unused1117) {
                                AnonymousClass44.A07(strA0A18, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount1117 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount1117);
                            } catch (IllegalArgumentException unused1118) {
                                AnonymousClass44.A07(strA0A18, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused1119) {
                                AnonymousClass44.A07(strA0A18, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr12110 = A02;
                                strArr12110[1] = "3LAgyyDE1fiF0";
                                strArr12110[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr11111111111110 = A02;
                                            String str11111111111110 = strArr11111111111110[6];
                                            String str11111111111111 = strArr11111111111110[2];
                                            i6 = str11111111111110.charAt(3);
                                            attributeCount8 = str11111111111111.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr11111111111111 = A02;
                                                strArr11111111111111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr11111111111111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr12111 = A02;
                                    String str12110 = strArr12111[4];
                                    String str12111 = strArr12111[7];
                                    i7 = str12110.length();
                                    attributeCount9 = str12111.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr214 = A02;
                                        strArr214[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr214[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr11111111111112 = A02;
                                                String str11111111111112 = strArr11111111111112[6];
                                                String str11111111111113 = strArr11111111111112[2];
                                                i6 = str11111111111112.charAt(3);
                                                attributeCount8 = str11111111111113.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr11111111111113 = A02;
                                                    strArr11111111111113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr11111111111113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr11111111111114 = A02;
                                            String str11111111111114 = strArr11111111111114[6];
                                            String str11111111111115 = strArr11111111111114[2];
                                            i6 = str11111111111114.charAt(3);
                                            attributeCount8 = str11111111111115.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr11111111111115 = A02;
                                                strArr11111111111115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr11111111111115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr11111111111116 = A02;
                                        strArr11111111111116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr11111111111116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr11111111111117 = A02;
                                    String str215 = strArr11111111111117[6];
                                    String str11111111111116 = strArr11111111111117[2];
                                    i3 = str215.charAt(3);
                                    attributeCount2 = str11111111111116.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr11111111111118 = A02;
                                        strArr11111111111118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr11111111111118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr11111111111119 = A02;
                                    String str11111111111117 = strArr11111111111119[4];
                                    String str11111111111118 = strArr11111111111119[7];
                                    i4 = str11111111111117.length();
                                    attributeCount5 = str11111111111118.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr112110 = A02;
                                        strArr112110[1] = "bik63b6qq3sx6";
                                        strArr112110[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr112111 = A02;
                                    String str11111111111119 = strArr112111[1];
                                    String str111128 = strArr112111[5];
                                    i5 = str11111111111119.length();
                                    attributeCount6 = str111128.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals(A0A(1217, 15, 103))) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                    String strA0A19 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount1118 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount1118);
                            } catch (IllegalArgumentException unused11110) {
                                AnonymousClass44.A07(strA0A19, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount1119 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount1119);
                            } catch (IllegalArgumentException unused11111) {
                                AnonymousClass44.A07(strA0A19, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused11112) {
                                AnonymousClass44.A07(strA0A19, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr12112 = A02;
                                strArr12112[1] = "3LAgyyDE1fiF0";
                                strArr12112[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr111111111111110 = A02;
                                            String str111111111111110 = strArr111111111111110[6];
                                            String str111111111111111 = strArr111111111111110[2];
                                            i6 = str111111111111110.charAt(3);
                                            attributeCount8 = str111111111111111.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr111111111111111 = A02;
                                                strArr111111111111111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr111111111111111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr12113 = A02;
                                    String str12112 = strArr12113[4];
                                    String str12113 = strArr12113[7];
                                    i7 = str12112.length();
                                    attributeCount9 = str12113.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr215 = A02;
                                        strArr215[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr215[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr111111111111112 = A02;
                                                String str111111111111112 = strArr111111111111112[6];
                                                String str111111111111113 = strArr111111111111112[2];
                                                i6 = str111111111111112.charAt(3);
                                                attributeCount8 = str111111111111113.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr111111111111113 = A02;
                                                    strArr111111111111113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr111111111111113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr111111111111114 = A02;
                                            String str111111111111114 = strArr111111111111114[6];
                                            String str111111111111115 = strArr111111111111114[2];
                                            i6 = str111111111111114.charAt(3);
                                            attributeCount8 = str111111111111115.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr111111111111115 = A02;
                                                strArr111111111111115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr111111111111115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr111111111111116 = A02;
                                        strArr111111111111116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr111111111111116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr111111111111117 = A02;
                                    String str216 = strArr111111111111117[6];
                                    String str111111111111116 = strArr111111111111117[2];
                                    i3 = str216.charAt(3);
                                    attributeCount2 = str111111111111116.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr111111111111118 = A02;
                                        strArr111111111111118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr111111111111118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr111111111111119 = A02;
                                    String str111111111111117 = strArr111111111111119[4];
                                    String str111111111111118 = strArr111111111111119[7];
                                    i4 = str111111111111117.length();
                                    attributeCount5 = str111111111111118.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr112112 = A02;
                                        strArr112112[1] = "bik63b6qq3sx6";
                                        strArr112112[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr112113 = A02;
                                    String str111111111111119 = strArr112113[1];
                                    String str111129 = strArr112113[5];
                                    i5 = str111111111111119.length();
                                    attributeCount6 = str111129.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                case 1754920356:
                    if (attributeName.equals(A0A(1563, 13, 74))) {
                        b = 8;
                    } else {
                        b = -1;
                    }
                    String strA0A110 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount11110 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount11110);
                            } catch (IllegalArgumentException unused11113) {
                                AnonymousClass44.A07(strA0A110, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount11111 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount11111);
                            } catch (IllegalArgumentException unused11114) {
                                AnonymousClass44.A07(strA0A110, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused11115) {
                                AnonymousClass44.A07(strA0A110, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr12114 = A02;
                                strArr12114[1] = "3LAgyyDE1fiF0";
                                strArr12114[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr1111111111111110 = A02;
                                            String str1111111111111110 = strArr1111111111111110[6];
                                            String str1111111111111111 = strArr1111111111111110[2];
                                            i6 = str1111111111111110.charAt(3);
                                            attributeCount8 = str1111111111111111.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr1111111111111111 = A02;
                                                strArr1111111111111111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr1111111111111111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr12115 = A02;
                                    String str12114 = strArr12115[4];
                                    String str12115 = strArr12115[7];
                                    i7 = str12114.length();
                                    attributeCount9 = str12115.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr216 = A02;
                                        strArr216[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr216[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr1111111111111112 = A02;
                                                String str1111111111111112 = strArr1111111111111112[6];
                                                String str1111111111111113 = strArr1111111111111112[2];
                                                i6 = str1111111111111112.charAt(3);
                                                attributeCount8 = str1111111111111113.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr1111111111111113 = A02;
                                                    strArr1111111111111113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr1111111111111113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr1111111111111114 = A02;
                                            String str1111111111111114 = strArr1111111111111114[6];
                                            String str1111111111111115 = strArr1111111111111114[2];
                                            i6 = str1111111111111114.charAt(3);
                                            attributeCount8 = str1111111111111115.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr1111111111111115 = A02;
                                                strArr1111111111111115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr1111111111111115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr1111111111111116 = A02;
                                        strArr1111111111111116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr1111111111111116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr1111111111111117 = A02;
                                    String str217 = strArr1111111111111117[6];
                                    String str1111111111111116 = strArr1111111111111117[2];
                                    i3 = str217.charAt(3);
                                    attributeCount2 = str1111111111111116.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr1111111111111118 = A02;
                                        strArr1111111111111118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr1111111111111118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr1111111111111119 = A02;
                                    String str1111111111111117 = strArr1111111111111119[4];
                                    String str1111111111111118 = strArr1111111111111119[7];
                                    i4 = str1111111111111117.length();
                                    attributeCount5 = str1111111111111118.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr112114 = A02;
                                        strArr112114[1] = "bik63b6qq3sx6";
                                        strArr112114[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr112115 = A02;
                                    String str1111111111111119 = strArr112115[1];
                                    String str1111210 = strArr112115[5];
                                    i5 = str1111111111111119.length();
                                    attributeCount6 = str1111210.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
                default:
                    b = -1;
                    String strA0A111 = A0A(892, 11, 16);
                    switch (b) {
                        case 0:
                            if (A0A(1655, 5, 93).equals(xmlPullParser.getName())) {
                                jrA011 = A08(jrA011).A0Q(attributeValue);
                            }
                            break;
                        case 1:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount11112 = C3V.A01(attributeValue);
                                jrA011.A0G(attributeCount11112);
                            } catch (IllegalArgumentException unused11116) {
                                AnonymousClass44.A07(strA0A111, A0A(51, 33, 101) + attributeValue);
                            }
                            break;
                        case 2:
                            jrA011 = A08(jrA011);
                            try {
                                int attributeCount11113 = C3V.A01(attributeValue);
                                jrA011.A0H(attributeCount11113);
                            } catch (IllegalArgumentException unused11117) {
                                AnonymousClass44.A07(strA0A111, A0A(84, 28, 0) + attributeValue);
                            }
                            break;
                        case 3:
                            jrA011 = A08(jrA011).A0P(attributeValue);
                            break;
                        case 4:
                            try {
                                jrA011 = A08(jrA011);
                                A0D(attributeValue, jrA011);
                            } catch (kM unused11118) {
                                AnonymousClass44.A07(strA0A111, A0A(112, 31, 89) + attributeValue);
                            }
                            break;
                        case 5:
                            jrA011 = A08(jrA011).A0R(A0A(1279, 4, 70).equalsIgnoreCase(attributeValue));
                            break;
                        case 6:
                            jrA08 = A08(jrA011);
                            zEqualsIgnoreCase = A0A(1525, 6, 38).equalsIgnoreCase(attributeValue);
                            i = A02[0].length();
                            if (i != 7) {
                                String[] strArr12116 = A02;
                                strArr12116[1] = "3LAgyyDE1fiF0";
                                strArr12116[5] = "1Nn0OmHZpjO5zuXdFxViYYhi";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            } else {
                                A02[3] = "rHlCayaIaBq6HOiiZnZ7WLhH9IM1pHxI";
                                jrA011 = jrA08.A0S(zEqualsIgnoreCase);
                            }
                            break;
                        case 7:
                            jrA011 = A08(jrA011).A0M(A02(attributeValue));
                            break;
                        case 8:
                            jrA011 = A08(jrA011).A0L(A02(attributeValue));
                            break;
                        case 9:
                            strA04 = iY.A01(attributeValue);
                            attributeCount7 = strA04.hashCode();
                            switch (attributeCount7) {
                                case 96673:
                                    if (strA04.equals(A0A(1214, 3, 74))) {
                                        b4 = 1;
                                    }
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr11111111111111110 = A02;
                                            String str11111111111111110 = strArr11111111111111110[6];
                                            String str11111111111111111 = strArr11111111111111110[2];
                                            i6 = str11111111111111110.charAt(3);
                                            attributeCount8 = str11111111111111111.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr11111111111111111 = A02;
                                                strArr11111111111111111[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr11111111111111111[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                                case 3387192:
                                    strA0A2 = A0A(1589, 4, 93);
                                    String[] strArr12117 = A02;
                                    String str12116 = strArr12117[4];
                                    String str12117 = strArr12117[7];
                                    i7 = str12116.length();
                                    attributeCount9 = str12117.length();
                                    if (i7 != attributeCount9) {
                                        String[] strArr217 = A02;
                                        strArr217[6] = "KuhwJ7ghsOXYSD0w45zfNovp0dFSdmRc";
                                        strArr217[2] = "7BZwCfoQFB9cKVUBMfAbcYdCpdo30x6t";
                                        if (strA04.equals(strA0A2)) {
                                            b4 = 0;
                                        }
                                        switch (b4) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0U(false);
                                                break;
                                            case 1:
                                                jrA010 = A08(jrA011);
                                                String[] strArr11111111111111112 = A02;
                                                String str11111111111111112 = strArr11111111111111112[6];
                                                String str11111111111111113 = strArr11111111111111112[2];
                                                i6 = str11111111111111112.charAt(3);
                                                attributeCount8 = str11111111111111113.charAt(3);
                                                if (i6 != attributeCount8) {
                                                    jrA011 = jrA010.A0U(true);
                                                } else {
                                                    String[] strArr11111111111111113 = A02;
                                                    strArr11111111111111113[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                    strArr11111111111111113[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                    jrA011 = jrA010.A0U(true);
                                                }
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                default:
                                    switch (b4) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0U(false);
                                            break;
                                        case 1:
                                            jrA010 = A08(jrA011);
                                            String[] strArr11111111111111114 = A02;
                                            String str11111111111111114 = strArr11111111111111114[6];
                                            String str11111111111111115 = strArr11111111111111114[2];
                                            i6 = str11111111111111114.charAt(3);
                                            attributeCount8 = str11111111111111115.charAt(3);
                                            if (i6 != attributeCount8) {
                                                jrA011 = jrA010.A0U(true);
                                            } else {
                                                String[] strArr11111111111111115 = A02;
                                                strArr11111111111111115[4] = "vXebmLnNF52WQsSE6i6dOepDl";
                                                strArr11111111111111115[7] = "VyoJ0PyeyBelBF2UzGSxOycy2";
                                                jrA011 = jrA010.A0U(true);
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 10:
                            strA01 = iY.A01(attributeValue);
                            attributeCount = strA01.hashCode();
                            switch (attributeCount) {
                                case -618561360:
                                    if (strA01.equals(A0A(1251, 13, 60))) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -410956671:
                                    if (strA01.equals(A0A(1310, 9, 123))) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case -250518009:
                                    if (!strA01.equals(A0A(1323, 9, 19))) {
                                        b2 = -1;
                                    }
                                    break;
                                case -136074796:
                                    if (strA01.equals(A0A(1714, 13, 21))) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3016401:
                                    i2 = A02[0].length();
                                    if (i2 != 7) {
                                        String[] strArr11111111111111116 = A02;
                                        strArr11111111111111116[4] = "LIbObqkBHnKY9czcuqJXmaycY";
                                        strArr11111111111111116[7] = "8yr68kE48uI7ct7K5MzK8s3n0";
                                        if (strA01.equals(A0A(1247, 4, 121))) {
                                            b2 = 1;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strA01.equals(A0A(1247, 4, 121))) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3556653:
                                    if (strA01.equals(A0A(1690, 4, 69))) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    jrA011 = A08(jrA011).A0K(1);
                                    break;
                                case 1:
                                case 2:
                                    jrA011 = A08(jrA011).A0K(2);
                                    break;
                                case 3:
                                case 4:
                                    jrA011 = A08(jrA011).A0K(3);
                                    break;
                                case 5:
                                    jrA09 = A08(jrA011);
                                    String[] strArr11111111111111117 = A02;
                                    String str218 = strArr11111111111111117[6];
                                    String str11111111111111116 = strArr11111111111111117[2];
                                    i3 = str218.charAt(3);
                                    attributeCount2 = str11111111111111116.charAt(3);
                                    if (i3 != attributeCount2) {
                                        A02[0] = "J4PxtYpjCjcISuW5D9hp9p1SdEi";
                                        jrA011 = jrA09.A0K(4);
                                    } else {
                                        String[] strArr11111111111111118 = A02;
                                        strArr11111111111111118[4] = "5y5J9haLXfISwEnEFuDPzKTDZ";
                                        strArr11111111111111118[7] = "OL7OkctduLhf4RZoSVrAZg0CW";
                                        jrA011 = jrA09.A0K(4);
                                    }
                                    break;
                            }
                            break;
                        case 11:
                            strA02 = iY.A01(attributeValue);
                            attributeCount3 = strA02.hashCode();
                            switch (attributeCount3) {
                                case -1392885889:
                                    if (strA02.equals(A0A(1264, 6, 99))) {
                                        b4 = 0;
                                    }
                                    break;
                                case 92734940:
                                    if (strA02.equals(A0A(1209, 5, 37))) {
                                        b4 = 1;
                                    }
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    jrA011 = A08(jrA011).A0J(1);
                                    break;
                                case 1:
                                    jrA011 = A08(jrA011).A0J(2);
                                    break;
                            }
                            break;
                        case 12:
                            strA03 = iY.A01(attributeValue);
                            attributeCount4 = strA03.hashCode();
                            switch (attributeCount4) {
                                case -1461280213:
                                    strA0A = A0A(1593, 11, 58);
                                    String[] strArr11111111111111119 = A02;
                                    String str11111111111111117 = strArr11111111111111119[4];
                                    String str11111111111111118 = strArr11111111111111119[7];
                                    i4 = str11111111111111117.length();
                                    attributeCount5 = str11111111111111118.length();
                                    if (i4 != attributeCount5) {
                                        String[] strArr112116 = A02;
                                        strArr112116[1] = "bik63b6qq3sx6";
                                        strArr112116[5] = "UnBPKnpUlJfync8N3sKzurGh";
                                        if (!strA03.equals(strA0A)) {
                                            b3 = -1;
                                        }
                                    } else if (!strA03.equals(strA0A)) {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case -1026963764:
                                    if (strA03.equals(A0A(1763, 9, 73))) {
                                        b3 = 2;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                case 913457136:
                                    String[] strArr112117 = A02;
                                    String str11111111111111119 = strArr112117[1];
                                    String str1111211 = strArr112117[5];
                                    i5 = str11111111111111119.length();
                                    attributeCount6 = str1111211.length();
                                    if (i5 == attributeCount6) {
                                        A02[3] = "e93UUhN2aqZLtboheHnNzqcVXHE9GMfx";
                                        if (strA03.equals(A0A(1576, 13, 109))) {
                                            b3 = 1;
                                        } else {
                                            b3 = -1;
                                        }
                                        switch (b3) {
                                            case 0:
                                                jrA011 = A08(jrA011).A0T(true);
                                                break;
                                            case 1:
                                                jrA011 = A08(jrA011).A0T(false);
                                                break;
                                            case 2:
                                                jrA011 = A08(jrA011).A0V(true);
                                                break;
                                            case 3:
                                                jrA011 = A08(jrA011).A0V(false);
                                                break;
                                        }
                                    } else {
                                        throw new RuntimeException();
                                    }
                                    break;
                                case 1679736913:
                                    if (strA03.equals(A0A(1541, 11, 39))) {
                                        b3 = 0;
                                    } else {
                                        b3 = -1;
                                    }
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                                default:
                                    b3 = -1;
                                    switch (b3) {
                                        case 0:
                                            jrA011 = A08(jrA011).A0T(true);
                                            break;
                                        case 1:
                                            jrA011 = A08(jrA011).A0T(false);
                                            break;
                                        case 2:
                                            jrA011 = A08(jrA011).A0V(true);
                                            break;
                                        case 3:
                                            jrA011 = A08(jrA011).A0V(false);
                                            break;
                                    }
                                    break;
                            }
                            break;
                        case 13:
                            jrA011 = A08(jrA011).A0N(Jg.A01(attributeValue));
                            break;
                        case 14:
                            jrA011 = A08(jrA011).A0F(A00(attributeValue));
                            break;
                    }
                    break;
            }
        }
        return jrA011;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0038 */
    public static void A0D(String str, Jr jr) throws kM {
        Matcher matcher;
        byte b;
        String[] strArrA1O = AbstractC01014a.A1O(str, A0A(962, 3, 60));
        if (strArrA1O.length == 1) {
            matcher = A09.matcher(str);
        } else if (strArrA1O.length == 2) {
            matcher = A09.matcher(strArrA1O[1]);
            AnonymousClass44.A07(A0A(892, 11, 16), A0A(735, 110, 105));
        } else {
            throw new kM(A0A(615, 40, 76) + strArrA1O.length + A0A(5, 1, 61));
        }
        boolean zMatches = matcher.matches();
        String strA0A = A0A(3, 2, 77);
        if (zMatches) {
            String str2 = (String) C3M.A01(matcher.group(3));
            switch (str2.hashCode()) {
                case 37:
                    if (!str2.equals(A0A(2, 1, 112))) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case 3240:
                    if (!str2.equals(A0A(1350, 2, 76))) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 3592:
                    if (!str2.equals(A0A(1611, 2, 111))) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    jr.A0I(1);
                    break;
                case 1:
                    jr.A0I(2);
                    break;
                case 2:
                    jr.A0I(3);
                    break;
                default:
                    throw new kM(A0A(655, 28, 54) + str2 + strA0A);
            }
            jr.A0E(Float.parseFloat((String) C3M.A01(matcher.group(1))));
            return;
        }
        throw new kM(A0A(581, 34, 24) + str + strA0A);
    }

    public static void A0E(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String encodedBitmapData;
        do {
            xmlPullParser.next();
            if (AbstractC01074g.A04(xmlPullParser, A0A(1509, 5, 41)) && (encodedBitmapData = AbstractC01074g.A00(xmlPullParser, A0A(1507, 2, 90))) != null) {
                String id = xmlPullParser.nextText();
                map.put(encodedBitmapData, id);
            }
        } while (!AbstractC01074g.A03(xmlPullParser, A0A(1553, 8, 69)));
    }

    public static boolean A0F(String str) {
        if (!str.equals(A0A(1761, 2, 56)) && !str.equals(A0A(1468, 4, 96)) && !str.equals(A0A(1275, 4, 43)) && !str.equals(A0A(1344, 3, 104))) {
            if (A02[3].charAt(8) == 'a') {
                String[] strArr = A02;
                strArr[6] = "5SOwrViEjml2jzAC0QTdKKqpMqKJiIIU";
                strArr[2] = "utbwyOpqs8b3qaaxxsItXWquxXfcomKh";
                if (!str.equals(A0A(1610, 1, 0)) && !str.equals(A0A(1646, 4, 62)) && !str.equals(A0A(1283, 2, 97)) && !str.equals(A0A(1655, 5, 93)) && !str.equals(A0A(1660, 7, 99)) && !str.equals(A0A(1531, 6, 85)) && !str.equals(A0A(1613, 6, 33))) {
                    if (A02[0].length() != 7) {
                        String[] strArr2 = A02;
                        strArr2[4] = "XYEsrL24jboJLM6xnETRDfm0d";
                        strArr2[7] = "LekapK6bz2qvUkLFlJCVYN0VS";
                        if (!str.equals(A0A(1553, 8, 69)) && !str.equals(A0A(1509, 5, 41)) && !str.equals(A0A(1319, 4, 11)) && !str.equals(A0A(1514, 11, 3))) {
                            return false;
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return true;
    }

    public static String[] A0G(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : AbstractC01014a.A1O(strTrim, A0A(962, 3, 60));
    }
}
