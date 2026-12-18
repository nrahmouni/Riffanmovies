package com.facebook.video.heroplayer.exocustom;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.facebook.ads.redexgen.X.J7;
import com.facebook.ads.redexgen.X.ia;
import com.facebook.ads.redexgen.X.k7;
import com.facebook.ads.redexgen.X.o2;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0o, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0o extends AbstractC01897k {
    public static byte[] A02;
    public static String[] A03 = {"V1ZZWdHDdvp1vpeLHdy", "beDgvqL", "qPeUfXz8O47jIG0mRxxGLFbgYUjiO6tn", "0K37", "zACOzYjEJA3uY03LtXi99GuZvxjyA3vu", "", "yqoUvvveMQQADX2xw", "YF66NynmqVwoWtjOGJ4L1x6BuFt5Rq6F"};
    public static final Pattern A04;
    public static final Pattern A05;
    public final StringBuilder A00;
    public final ArrayList<String> A01;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 94);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A02 = new byte[]{76, 18, 2, 78, 108, 84, 86, 79, 79, 86, 81, 88, 31, 86, 81, 73, 94, 83, 86, 91, 31, 86, 81, 91, 90, 71, 5, 31, 75, 115, 113, 104, 104, 113, 118, 127, 56, 113, 118, 110, 121, 116, 113, 124, 56, 108, 113, 117, 113, 118, 127, 34, 56, 123, 93, 74, 90, 65, 88, 108, 77, 75, 71, 76, 77, 90, 80, 107, 96, 125, 117, 96, 102, 113, 96, 97, 37, 96, 107, 97, 60, 19, 74, 72, 72, 95, 90, 72, 60, 4, 75, 73, 90, 73, 95, 72, 60, 4, 75, 73, 90, 72, 60, 4, 75, 73, 72, 95, 90, 76, 72, 60, 4, 75, 73, 73, 95, 73, 60, 19, 74, 77, 77, 94, 60, 19, 74, 72, 72, 95, 90, 72, 60, 4, 75, 73, 90, 73, 95, 72, 60, 4, 75, 73, 90, 72, 60, 4, 75, 73, 72, 95, 90, 76, 72, 60, 4, 75, 73, 73, 95, 73, 60, 19, 74, 9, 46, 9, 9, 123, 127, 106, 9, 40, 26, 61, 26, 26, 39, 40, 29, 119, 107, 127, 27, 26, 59, 11, 44, 17, 30, 65, 13, 19, 52, 9, 6, 90, 21, 31, 56, 5, 10, 87, 25, 74, 109, 80, 95, 5, 76, 125, 90, 103, 104, 51, 123, 117, 82, 111, 96, 56, 115, 38, 1, 60, 51, 106, 32, 127, 88, 101, 106, 60, 121, 59, 28, 33, 46, 121, 61};
    }

    static {
        A06();
        A05 = Pattern.compile(A03(80, 85, 62));
        A04 = Pattern.compile(A03(165, 9, 11));
    }

    public C0o() {
        super(A03(53, 13, 118));
        this.A00 = new StringBuilder();
        this.A01 = new ArrayList<>();
    }

    public static float A00(int i) {
        switch (i) {
            case 0:
                return 0.08f;
            case 1:
                return 0.5f;
            case 2:
                return 0.92f;
            default:
                throw new IllegalArgumentException();
        }
    }

    public static long A01(Matcher matcher, int i) {
        long timestampMs;
        String hours = matcher.group(i + 1);
        if (hours != null) {
            timestampMs = Long.parseLong(hours) * 60 * 60 * 1000;
        } else {
            timestampMs = 0;
        }
        long timestampMs2 = timestampMs + (Long.parseLong((String) C3M.A01(matcher.group(i + 2))) * 60 * 1000) + (Long.parseLong((String) C3M.A01(matcher.group(i + 3))) * 1000);
        String hours2 = matcher.group(i + 4);
        if (hours2 != null) {
            long j = Long.parseLong(hours2);
            if (A03[6].length() == 8) {
                throw new RuntimeException();
            }
            A03[0] = "CtNVef4YfaKqE1U7uEo";
            timestampMs2 += j;
        }
        return 1000 * timestampMs2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x007c */
    /* JADX WARN: Code duplicated, block: B:15:0x0080 */
    /* JADX WARN: Code duplicated, block: B:18:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:19:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:37:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:8:0x006e */
    private o2 A02(Spanned spanned, String str) {
        byte b;
        byte b2;
        C3C c3cA0G = new C3C().A0G(spanned);
        if (str == null) {
            return c3cA0G.A0H();
        }
        int iHashCode = str.hashCode();
        String strA03 = A03(235, 6, 30);
        String strA04 = A03(229, 6, 90);
        String strA05 = A03(223, 6, 3);
        String strA06 = A03(217, 6, 80);
        String strA07 = A03(211, 6, 88);
        String strA08 = A03(205, 6, 111);
        String strA09 = A03(199, 6, 58);
        String strA010 = A03(193, 6, 54);
        String strA011 = A03(187, 6, 46);
        switch (iHashCode) {
            case -685620710:
                if (!str.equals(strA011)) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -685620679:
                if (!str.equals(strA010)) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case -685620648:
                if (!str.equals(strA09)) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case -685620617:
                if (!str.equals(strA08)) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -685620586:
                if (!str.equals(strA07)) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case -685620555:
                if (!str.equals(strA06)) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case -685620524:
                if (!str.equals(strA05)) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -685620493:
                if (!str.equals(strA04)) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case -685620462:
                if (!str.equals(strA03)) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
                c3cA0G.A0A(0);
                break;
            case 3:
            case 4:
            case 5:
                c3cA0G.A0A(2);
                break;
            default:
                c3cA0G.A0A(1);
                break;
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals(strA011)) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
                switch (b2) {
                    case 0:
                    case 1:
                    case 2:
                        c3cA0G.A09(2);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c3cA0G.A09(0);
                        break;
                    default:
                        c3cA0G.A09(1);
                        break;
                }
                C3C cue = c3cA0G.A04(A00(c3cA0G.A01()));
                return cue.A07(A00(c3cA0G.A00()), 0).A0H();
            case -685620679:
                if (str.equals(strA010)) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
                switch (b2) {
                    case 0:
                    case 1:
                    case 2:
                        c3cA0G.A09(2);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c3cA0G.A09(0);
                        break;
                    default:
                        c3cA0G.A09(1);
                        break;
                }
                C3C cue2 = c3cA0G.A04(A00(c3cA0G.A01()));
                return cue2.A07(A00(c3cA0G.A00()), 0).A0H();
            case -685620648:
                if (str.equals(strA09)) {
                    b2 = 2;
                } else {
                    b2 = -1;
                }
                switch (b2) {
                    case 0:
                    case 1:
                    case 2:
                        c3cA0G.A09(2);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c3cA0G.A09(0);
                        break;
                    default:
                        c3cA0G.A09(1);
                        break;
                }
                C3C cue3 = c3cA0G.A04(A00(c3cA0G.A01()));
                return cue3.A07(A00(c3cA0G.A00()), 0).A0H();
            case -685620617:
                if (str.equals(strA08)) {
                    b2 = 6;
                } else {
                    b2 = -1;
                }
                switch (b2) {
                    case 0:
                    case 1:
                    case 2:
                        c3cA0G.A09(2);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c3cA0G.A09(0);
                        break;
                    default:
                        c3cA0G.A09(1);
                        break;
                }
                C3C cue4 = c3cA0G.A04(A00(c3cA0G.A01()));
                return cue4.A07(A00(c3cA0G.A00()), 0).A0H();
            case -685620586:
                if (str.equals(strA07)) {
                    b2 = 7;
                } else {
                    b2 = -1;
                }
                switch (b2) {
                    case 0:
                    case 1:
                    case 2:
                        c3cA0G.A09(2);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c3cA0G.A09(0);
                        break;
                    default:
                        c3cA0G.A09(1);
                        break;
                }
                C3C cue5 = c3cA0G.A04(A00(c3cA0G.A01()));
                return cue5.A07(A00(c3cA0G.A00()), 0).A0H();
            case -685620555:
                boolean zEquals = str.equals(strA06);
                if (A03[2].charAt(27) != 'i') {
                    A03[6] = "bPzv";
                    if (zEquals) {
                        b2 = 8;
                    } else {
                        b2 = -1;
                    }
                } else {
                    A03[6] = "UHPaLodBHWPdzWPsqAutdz";
                    if (zEquals) {
                        b2 = 8;
                    } else {
                        b2 = -1;
                    }
                }
                switch (b2) {
                    case 0:
                    case 1:
                    case 2:
                        c3cA0G.A09(2);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c3cA0G.A09(0);
                        break;
                    default:
                        c3cA0G.A09(1);
                        break;
                }
                C3C cue6 = c3cA0G.A04(A00(c3cA0G.A01()));
                return cue6.A07(A00(c3cA0G.A00()), 0).A0H();
            case -685620524:
                if (str.equals(strA05)) {
                    b2 = 3;
                } else {
                    b2 = -1;
                }
                switch (b2) {
                    case 0:
                    case 1:
                    case 2:
                        c3cA0G.A09(2);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c3cA0G.A09(0);
                        break;
                    default:
                        c3cA0G.A09(1);
                        break;
                }
                C3C cue7 = c3cA0G.A04(A00(c3cA0G.A01()));
                return cue7.A07(A00(c3cA0G.A00()), 0).A0H();
            case -685620493:
                boolean zEquals2 = str.equals(strA04);
                if (A03[5].length() != 0) {
                    throw new RuntimeException();
                }
                A03[7] = "M45Jq4jKyA2H1maO39BtbvDEugCoSizz";
                if (zEquals2) {
                    b2 = 4;
                } else {
                    b2 = -1;
                }
                switch (b2) {
                    case 0:
                    case 1:
                    case 2:
                        c3cA0G.A09(2);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c3cA0G.A09(0);
                        break;
                    default:
                        c3cA0G.A09(1);
                        break;
                }
                C3C cue8 = c3cA0G.A04(A00(c3cA0G.A01()));
                return cue8.A07(A00(c3cA0G.A00()), 0).A0H();
            case -685620462:
                if (str.equals(strA03)) {
                    b2 = 5;
                } else {
                    b2 = -1;
                }
                switch (b2) {
                    case 0:
                    case 1:
                    case 2:
                        c3cA0G.A09(2);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c3cA0G.A09(0);
                        break;
                    default:
                        c3cA0G.A09(1);
                        break;
                }
                C3C cue9 = c3cA0G.A04(A00(c3cA0G.A01()));
                return cue9.A07(A00(c3cA0G.A00()), 0).A0H();
            default:
                b2 = -1;
                switch (b2) {
                    case 0:
                    case 1:
                    case 2:
                        c3cA0G.A09(2);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c3cA0G.A09(0);
                        break;
                    default:
                        c3cA0G.A09(1);
                        break;
                }
                C3C cue10 = c3cA0G.A04(A00(c3cA0G.A01()));
                return cue10.A07(A00(c3cA0G.A00()), 0).A0H();
        }
    }

    private String A04(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        int i = 0;
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = A04.matcher(strTrim);
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int tagLength = matcher.start() - i;
            int start = strGroup.length();
            sb.replace(tagLength, tagLength + start, A03(0, 0, 37));
            i += start;
        }
        return sb.toString();
    }

    private Charset A05(C4J c4j) {
        Charset charset = c4j.A0Z();
        return charset != null ? charset : ia.A06;
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01897k
    public final J7 A0g(byte[] bArr, int i, boolean z) {
        String strA03 = A03(53, 13, 118);
        ArrayList arrayList = new ArrayList();
        AnonymousClass45 anonymousClass45 = new AnonymousClass45();
        C4J c4j = new C4J(bArr, i);
        Charset charsetA05 = A05(c4j);
        while (true) {
            String strA0Y = c4j.A0Y(charsetA05);
            if (strA0Y == null) {
                break;
            }
            if (strA0Y.length() != 0) {
                try {
                    Integer.parseInt(strA0Y);
                    String strA0Y2 = c4j.A0Y(charsetA05);
                    if (strA0Y2 == null) {
                        if (A03[0].length() == 19) {
                            A03[6] = "HJ3yDRHWzcPXInAXvwJ005QsJz";
                            AnonymousClass44.A07(strA03, A03(66, 14, 91));
                            break;
                        }
                    } else {
                        Matcher matcher = A05.matcher(strA0Y2);
                        if (matcher.matches()) {
                            anonymousClass45.A04(A01(matcher, 1));
                            if (A03[6].length() != 8) {
                                A03[5] = "";
                                anonymousClass45.A04(A01(matcher, 6));
                                this.A00.setLength(0);
                                this.A01.clear();
                                for (String strA0Y3 = c4j.A0Y(charsetA05); !TextUtils.isEmpty(strA0Y3); strA0Y3 = c4j.A0Y(charsetA05)) {
                                    if (this.A00.length() > 0) {
                                        this.A00.append(A03(0, 4, 46));
                                    }
                                    this.A00.append(A04(strA0Y3, this.A01));
                                }
                                Spanned spannedFromHtml = Html.fromHtml(this.A00.toString());
                                String alignmentTag = null;
                                for (int i2 = 0; i2 < this.A01.size(); i2++) {
                                    String str = this.A01.get(i2);
                                    if (A03[5].length() != 0) {
                                        if (str.matches(A03(174, 13, 24))) {
                                            alignmentTag = str;
                                            break;
                                        }
                                    } else {
                                        A03[5] = "";
                                        if (str.matches(A03(174, 13, 24))) {
                                            alignmentTag = str;
                                            break;
                                        }
                                    }
                                }
                                arrayList.add(A02(spannedFromHtml, alignmentTag));
                                arrayList.add(o2.A0J);
                            }
                        } else {
                            AnonymousClass44.A07(strA03, A03(28, 25, 70) + strA0Y2);
                        }
                    }
                    throw new RuntimeException();
                } catch (NumberFormatException unused) {
                    AnonymousClass44.A07(strA03, A03(4, 24, 97) + strA0Y);
                }
            }
        }
        return new k7((o2[]) arrayList.toArray(new o2[0]), anonymousClass45.A05());
    }
}
