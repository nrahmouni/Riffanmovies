package com.inmobi.media;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.text.Regex;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ed {
    public static final HashMap f = kotlin.collections.a.j(new Pair[]{ih.i.a("Error", "error"), ih.i.a("Impression", "Impression"), ih.i.a("ClickTracking", "click"), ih.i.a("creativeView", "creativeView"), ih.i.a("start", "start"), ih.i.a("firstQuartile", "firstQuartile"), ih.i.a("midpoint", "midpoint"), ih.i.a("thirdQuartile", "thirdQuartile"), ih.i.a("complete", "complete"), ih.i.a("mute", "mute"), ih.i.a("unmute", "unmute"), ih.i.a("pause", "pause"), ih.i.a("resume", "resume"), ih.i.a("fullscreen", "fullscreen"), ih.i.a("exitFullscreen", "exitFullscreen"), ih.i.a("closeEndCard", "closeEndCard")});
    public final AdConfig.VastVideoConfig a;
    public final f5 b;
    public final jd c;
    public boolean d;
    public int e;

    public static boolean b(int i) {
        return i == 3;
    }

    public final jd a(String str) {
        f5 f5Var = this.b;
        if (f5Var != null) {
            ((g5) f5Var).c("ed", k6.a("ed", "TAG", "vastXML = ", str));
        }
        try {
            if (TextUtils.isEmpty(str)) {
                c(303);
                return this.c;
            }
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            String[] strArr = {"Wrapper", "InLine"};
            wh.p.d(xmlPullParserNewPullParser);
            a(xmlPullParserNewPullParser, "VAST");
            if (wh.p.b("VAST", xmlPullParserNewPullParser.getName())) {
                a(xmlPullParserNewPullParser, "Ad");
                if (wh.p.b("Ad", xmlPullParserNewPullParser.getName())) {
                    a(xmlPullParserNewPullParser, strArr);
                    if (wh.p.b("InLine", xmlPullParserNewPullParser.getName())) {
                        c(xmlPullParserNewPullParser);
                    } else if (wh.p.b("Wrapper", xmlPullParserNewPullParser.getName())) {
                        f(xmlPullParserNewPullParser);
                    } else {
                        f5 f5Var2 = this.b;
                        if (f5Var2 != null) {
                            wh.p.f("ed", "TAG");
                            ((g5) f5Var2).b("ed", "VAST Schema validation error: InLine node or Wrapper node at appropriate hierarchy not found");
                        }
                        c(101);
                    }
                } else {
                    f5 f5Var3 = this.b;
                    if (f5Var3 != null) {
                        wh.p.f("ed", "TAG");
                        ((g5) f5Var3).b("ed", "VAST Schema validation error: Ad node at appropriate hierarchy not found");
                    }
                    c(303);
                }
            } else {
                f5 f5Var4 = this.b;
                if (f5Var4 != null) {
                    wh.p.f("ed", "TAG");
                    ((g5) f5Var4).b("ed", "VAST Schema validation error: VAST node at appropriate hierarchy not found");
                }
                c(101);
            }
            return this.c;
        } catch (XmlPullParserException e) {
            c(100);
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        } catch (Exception e2) {
            c(900);
            w5 w5Var2 = w5.a;
            w5.d.a(c5.a(e2, "event"));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:245:0x0404 */
    /* JADX WARN: Code duplicated, block: B:247:0x040d */
    /* JADX WARN: Code duplicated, block: B:250:0x042a */
    /* JADX WARN: Code duplicated, block: B:511:0x0874 */
    /* JADX WARN: Code duplicated, block: B:513:0x087c */
    /* JADX WARN: Code duplicated, block: B:515:0x0883 */
    /* JADX WARN: Code duplicated, block: B:517:0x088f */
    /* JADX WARN: Code duplicated, block: B:556:0x09aa */
    /* JADX WARN: Code duplicated, block: B:621:0x042d */
    /* JADX WARN: Code duplicated, block: B:622:0x041c */
    /* JADX WARN: Code duplicated, block: B:686:0x08a6 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c(XmlPullParser xmlPullParser) {
        XmlPullParser xmlPullParser2;
        String str;
        boolean z;
        String name;
        String str2;
        boolean z2;
        boolean z3;
        String str3;
        char c;
        boolean z4;
        int i;
        int i2;
        String name2;
        String str4;
        boolean z5;
        String name3;
        String str5;
        boolean z6;
        int i3;
        String strA;
        boolean z7;
        List allowedContentType;
        int size;
        int i4;
        boolean z8;
        int i5;
        String str6;
        boolean z9;
        boolean z10;
        String str7;
        int i6;
        int i7;
        int i8;
        int i9;
        String str8;
        String str9;
        int i10;
        String name4;
        String strA2;
        int i11;
        String strA3;
        int i12;
        int size2;
        int i13;
        String strA4;
        xmlPullParser = xmlPullParser;
        String str10 = "getAttributeValue(...)";
        int iD = d(xmlPullParser);
        boolean z11 = false;
        boolean z12 = false;
        while (true) {
            int i14 = 101;
            if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), "InLine") && b(iD)) {
                if (z11 && z12) {
                    return;
                }
                f5 f5Var = this.b;
                if (f5Var != null) {
                    wh.p.f("ed", "TAG");
                    ((g5) f5Var).b("ed", "VAST Schema validation error: Creatives at appropriate hierarchy  not found");
                }
                c(101);
                return;
            }
            if (xmlPullParser.getName() != null && !b(iD) && (name = xmlPullParser.getName()) != null) {
                char c2 = 4;
                switch (name.hashCode()) {
                    case -2077435339:
                        xmlPullParser2 = xmlPullParser;
                        str = str10;
                        z = z12;
                        if (name.equals("AdVerifications")) {
                            a(xmlPullParser);
                        }
                        z12 = z;
                        break;
                    case -1692490108:
                        String str11 = "Creatives";
                        if (!name.equals("Creatives")) {
                            xmlPullParser2 = xmlPullParser;
                            str = str10;
                            z = z12;
                            z12 = z;
                            break;
                        } else {
                            int iD2 = d(xmlPullParser);
                            boolean z13 = false;
                            boolean z14 = false;
                            int i15 = 0;
                            while (true) {
                                if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), str11) && b(iD2)) {
                                    if (!z13) {
                                        f5 f5Var2 = this.b;
                                        if (f5Var2 != null) {
                                            wh.p.f("ed", "TAG");
                                            ((g5) f5Var2).b("ed", "VAST Schema validation error: Creative at appropriate hierarchy not found");
                                        }
                                        c(i14);
                                    }
                                    if (!z14) {
                                        f5 f5Var3 = this.b;
                                        if (f5Var3 != null) {
                                            wh.p.f("ed", "TAG");
                                            ((g5) f5Var3).b("ed", "VAST Schema validation error: Linear Node at appropriate hierarchy not found");
                                        }
                                        c(201);
                                    }
                                    if (z13 && z14 && i15 != 0) {
                                        xmlPullParser2 = xmlPullParser;
                                        str = str10;
                                        z11 = true;
                                        break;
                                    }
                                } else {
                                    if (xmlPullParser.getName() == null || b(iD2) || (name2 = xmlPullParser.getName()) == null) {
                                        str2 = str10;
                                        z2 = z13;
                                        z3 = z12;
                                        str3 = str11;
                                        c = c2;
                                        z4 = z14;
                                        i = i15;
                                        xmlPullParser = xmlPullParser;
                                        i2 = i14;
                                    } else {
                                        int iHashCode = name2.hashCode();
                                        if (iHashCode != -2018804923) {
                                            if (iHashCode == 1150879268) {
                                                String str12 = "CompanionAds";
                                                if (name2.equals("CompanionAds")) {
                                                    int iD3 = d(xmlPullParser);
                                                    int i16 = 0;
                                                    while (true) {
                                                        if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), str12) && b(iD3)) {
                                                            int size3 = this.c.i.size();
                                                            if (size3 == 0 && this.d) {
                                                                a(604);
                                                            } else if (i16 > 0 && size3 == 0) {
                                                                a(600);
                                                            }
                                                        } else {
                                                            if (xmlPullParser.getName() != null) {
                                                                str6 = str12;
                                                                String str13 = "Companion";
                                                                if (wh.p.b("Companion", xmlPullParser.getName()) && !b(iD3)) {
                                                                    int i17 = i16 + 1;
                                                                    int i18 = iD3;
                                                                    try {
                                                                        String attributeValue = xmlPullParser.getAttributeValue(null, "width");
                                                                        wh.p.f(attributeValue, str10);
                                                                        i7 = Integer.parseInt(attributeValue);
                                                                        try {
                                                                            String attributeValue2 = xmlPullParser.getAttributeValue(null, "height");
                                                                            wh.p.f(attributeValue2, str10);
                                                                            i9 = Integer.parseInt(attributeValue2);
                                                                            i8 = i7;
                                                                        } catch (Exception unused) {
                                                                            f5 f5Var4 = this.b;
                                                                            if (f5Var4 != null) {
                                                                                wh.p.f("ed", "TAG");
                                                                                ((g5) f5Var4).b("ed", "Invalid width or height encountered for a companion and ignoring that.");
                                                                            }
                                                                            i8 = i7;
                                                                            i9 = 0;
                                                                        }
                                                                    } catch (Exception unused2) {
                                                                        i7 = 0;
                                                                    }
                                                                    if (i8 <= 0 || i9 <= 0) {
                                                                        z14 = z14;
                                                                        i6 = i15;
                                                                        iD3 = d(xmlPullParser);
                                                                        str12 = str6;
                                                                        str10 = str10;
                                                                        z13 = z13;
                                                                        z12 = z12;
                                                                        str11 = str11;
                                                                        i16 = i17;
                                                                        z14 = z14;
                                                                        i15 = i6;
                                                                    } else {
                                                                        str10 = str10;
                                                                        z9 = z13;
                                                                        ad adVar = new ad(i8, i9, xmlPullParser.getAttributeValue(null, "ID"));
                                                                        int iD4 = d(xmlPullParser);
                                                                        String strA5 = null;
                                                                        while (true) {
                                                                            if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), str13) && b(iD4)) {
                                                                                z10 = z12;
                                                                                str7 = str11;
                                                                                i10 = i17;
                                                                                z14 = z14;
                                                                            } else {
                                                                                if (xmlPullParser.getName() != null && !b(iD4) && (name4 = xmlPullParser.getName()) != null) {
                                                                                    str8 = strA5;
                                                                                    str9 = str13;
                                                                                    z10 = z12;
                                                                                    str7 = str11;
                                                                                    switch (name4.hashCode()) {
                                                                                        case -375340334:
                                                                                            i10 = i17;
                                                                                            z14 = z14;
                                                                                            i15 = i15;
                                                                                            if (name4.equals("IFrameResource") && d(xmlPullParser) == 4) {
                                                                                                String text = xmlPullParser.getText();
                                                                                                if (!TextUtils.isEmpty(text)) {
                                                                                                    Zc zc = new Zc((byte) 3, text);
                                                                                                    wh.p.g(zc, "resource");
                                                                                                    adVar.e.add(zc);
                                                                                                }
                                                                                            }
                                                                                            strA5 = str8;
                                                                                            iD4 = d(xmlPullParser);
                                                                                            xmlPullParser = xmlPullParser;
                                                                                            str13 = str9;
                                                                                            z12 = z10;
                                                                                            str11 = str7;
                                                                                            i17 = i10;
                                                                                            z14 = z14;
                                                                                            i15 = i15;
                                                                                            break;
                                                                                        case -348198615:
                                                                                            i10 = i17;
                                                                                            z14 = z14;
                                                                                            i15 = i15;
                                                                                            if (name4.equals("CompanionClickThrough") && d(xmlPullParser) == 4) {
                                                                                                String text2 = xmlPullParser.getText();
                                                                                                if (text2 == null || text2.length() == 0) {
                                                                                                    strA2 = null;
                                                                                                } else {
                                                                                                    int length = text2.length() - 1;
                                                                                                    boolean z15 = false;
                                                                                                    int i19 = 0;
                                                                                                    while (i19 <= length) {
                                                                                                        boolean z16 = wh.p.i(text2.charAt(!z15 ? i19 : length), 32) <= 0;
                                                                                                        if (z15) {
                                                                                                            if (z16) {
                                                                                                                length--;
                                                                                                            } else {
                                                                                                                strA2 = i7.a(length, 1, text2, i19);
                                                                                                            }
                                                                                                        } else if (z16) {
                                                                                                            i19++;
                                                                                                        } else {
                                                                                                            z15 = true;
                                                                                                        }
                                                                                                    }
                                                                                                    strA2 = i7.a(length, 1, text2, i19);
                                                                                                }
                                                                                                if (URLUtil.isValidUrl(strA2)) {
                                                                                                    adVar.c = strA2;
                                                                                                }
                                                                                            }
                                                                                            strA5 = str8;
                                                                                            iD4 = d(xmlPullParser);
                                                                                            xmlPullParser = xmlPullParser;
                                                                                            str13 = str9;
                                                                                            z12 = z10;
                                                                                            str11 = str7;
                                                                                            i17 = i10;
                                                                                            z14 = z14;
                                                                                            i15 = i15;
                                                                                            break;
                                                                                        case 611554000:
                                                                                            i10 = i17;
                                                                                            z14 = z14;
                                                                                            if (name4.equals("TrackingEvents")) {
                                                                                                int iD5 = d(xmlPullParser);
                                                                                                while (true) {
                                                                                                    if (xmlPullParser.getName() == null || !wh.p.b(xmlPullParser.getName(), "TrackingEvents") || !b(iD5)) {
                                                                                                        if (!wh.p.b("Tracking", xmlPullParser.getName()) || b(iD5)) {
                                                                                                            i11 = i15;
                                                                                                        } else {
                                                                                                            int attributeCount = xmlPullParser.getAttributeCount();
                                                                                                            int i20 = 0;
                                                                                                            while (true) {
                                                                                                                if (i20 < attributeCount) {
                                                                                                                    if (wh.p.b(xmlPullParser.getAttributeName(i20), "event")) {
                                                                                                                        String attributeValue3 = xmlPullParser.getAttributeValue(i20);
                                                                                                                        if (d(xmlPullParser) == 4) {
                                                                                                                            String text3 = xmlPullParser.getText();
                                                                                                                            if (text3 != null) {
                                                                                                                                int length2 = text3.length() - 1;
                                                                                                                                int i21 = 0;
                                                                                                                                boolean z17 = false;
                                                                                                                                while (true) {
                                                                                                                                    i11 = i15;
                                                                                                                                    if (i21 <= length2) {
                                                                                                                                        boolean z18 = wh.p.i(text3.charAt(!z17 ? i21 : length2), 32) <= 0;
                                                                                                                                        if (z17) {
                                                                                                                                            if (z18) {
                                                                                                                                                length2--;
                                                                                                                                            }
                                                                                                                                        } else if (z18) {
                                                                                                                                            i21++;
                                                                                                                                        } else {
                                                                                                                                            z17 = true;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                strA3 = i7.a(length2, 1, text3, i21);
                                                                                                                            } else {
                                                                                                                                i11 = i15;
                                                                                                                                strA3 = null;
                                                                                                                            }
                                                                                                                            if (URLUtil.isValidUrl(strA3)) {
                                                                                                                                String str14 = (String) f.get(attributeValue3);
                                                                                                                                if (str14 == null) {
                                                                                                                                    str14 = "unknown";
                                                                                                                                }
                                                                                                                                String text4 = xmlPullParser.getText();
                                                                                                                                wh.p.f(text4, "getText(...)");
                                                                                                                                u8 u8Var = new u8(text4, 0, str14, null);
                                                                                                                                wh.p.g(u8Var, "tracker");
                                                                                                                                adVar.f.add(u8Var);
                                                                                                                            } else {
                                                                                                                                f5 f5Var5 = this.b;
                                                                                                                                if (f5Var5 != null) {
                                                                                                                                    wh.p.f("ed", "TAG");
                                                                                                                                    ((g5) f5Var5).b("ed", "Malformed URL: " + text3 + "; Discarding this tracker");
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        i20++;
                                                                                                                        xmlPullParser = xmlPullParser;
                                                                                                                    }
                                                                                                                }
                                                                                                                i11 = i15;
                                                                                                            }
                                                                                                        }
                                                                                                        iD5 = d(xmlPullParser);
                                                                                                        xmlPullParser = xmlPullParser;
                                                                                                        i15 = i11;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            i15 = i15;
                                                                                            strA5 = str8;
                                                                                            iD4 = d(xmlPullParser);
                                                                                            xmlPullParser = xmlPullParser;
                                                                                            str13 = str9;
                                                                                            z12 = z10;
                                                                                            str11 = str7;
                                                                                            i17 = i10;
                                                                                            z14 = z14;
                                                                                            i15 = i15;
                                                                                            break;
                                                                                        case 676623548:
                                                                                            i10 = i17;
                                                                                            z14 = z14;
                                                                                            if (!name4.equals("StaticResource")) {
                                                                                                i15 = i15;
                                                                                                strA5 = str8;
                                                                                                iD4 = d(xmlPullParser);
                                                                                                xmlPullParser = xmlPullParser;
                                                                                                str13 = str9;
                                                                                                z12 = z10;
                                                                                                str11 = str7;
                                                                                                i17 = i10;
                                                                                                z14 = z14;
                                                                                                i15 = i15;
                                                                                            } else {
                                                                                                String attributeValue4 = xmlPullParser.getAttributeValue(null, "creativeType");
                                                                                                if (d(xmlPullParser) == 4) {
                                                                                                    String text5 = xmlPullParser.getText();
                                                                                                    if (text5 == null || text5.length() == 0) {
                                                                                                        i12 = 1;
                                                                                                        strA5 = null;
                                                                                                    } else {
                                                                                                        int length3 = text5.length() - 1;
                                                                                                        int i22 = 0;
                                                                                                        boolean z19 = false;
                                                                                                        while (i22 <= length3) {
                                                                                                            boolean z20 = wh.p.i(text5.charAt(!z19 ? i22 : length3), 32) <= 0;
                                                                                                            if (z19) {
                                                                                                                if (z20) {
                                                                                                                    length3--;
                                                                                                                } else {
                                                                                                                    i12 = 1;
                                                                                                                    strA5 = i7.a(length3, 1, text5, i22);
                                                                                                                }
                                                                                                            } else if (z20) {
                                                                                                                i22++;
                                                                                                            } else {
                                                                                                                z19 = true;
                                                                                                            }
                                                                                                        }
                                                                                                        i12 = 1;
                                                                                                        strA5 = i7.a(length3, 1, text5, i22);
                                                                                                    }
                                                                                                } else {
                                                                                                    i12 = 1;
                                                                                                    strA5 = str8;
                                                                                                }
                                                                                                if (attributeValue4 != null) {
                                                                                                    int length4 = attributeValue4.length() - i12;
                                                                                                    int i23 = 0;
                                                                                                    boolean z21 = false;
                                                                                                    while (i23 <= length4) {
                                                                                                        boolean z22 = wh.p.i(attributeValue4.charAt(!z21 ? i23 : length4), 32) <= 0;
                                                                                                        if (z21) {
                                                                                                            if (z22) {
                                                                                                                length4--;
                                                                                                            } else if (attributeValue4.subSequence(i23, length4 + 1).toString().length() > 0) {
                                                                                                                size2 = ad.h.size();
                                                                                                                i13 = 0;
                                                                                                                while (true) {
                                                                                                                    if (i13 < size2) {
                                                                                                                        this.d = true;
                                                                                                                    } else if (fi.y.B(attributeValue4, (String) ad.h.get(i13), true)) {
                                                                                                                        Zc zc2 = new Zc((byte) 1, strA5);
                                                                                                                        wh.p.g(zc2, "resource");
                                                                                                                        adVar.e.add(zc2);
                                                                                                                    } else {
                                                                                                                        i13++;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        } else if (z22) {
                                                                                                            i23++;
                                                                                                        } else {
                                                                                                            z21 = true;
                                                                                                        }
                                                                                                    }
                                                                                                    if (attributeValue4.subSequence(i23, length4 + 1).toString().length() > 0) {
                                                                                                        size2 = ad.h.size();
                                                                                                        i13 = 0;
                                                                                                        while (true) {
                                                                                                            if (i13 < size2) {
                                                                                                                this.d = true;
                                                                                                            } else if (fi.y.B(attributeValue4, (String) ad.h.get(i13), true)) {
                                                                                                                Zc zc3 = new Zc((byte) 1, strA5);
                                                                                                                wh.p.g(zc3, "resource");
                                                                                                                adVar.e.add(zc3);
                                                                                                            } else {
                                                                                                                i13++;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                iD4 = d(xmlPullParser);
                                                                                                xmlPullParser = xmlPullParser;
                                                                                                str13 = str9;
                                                                                                z12 = z10;
                                                                                                str11 = str7;
                                                                                                i17 = i10;
                                                                                                z14 = z14;
                                                                                                i15 = i15;
                                                                                            }
                                                                                            break;
                                                                                        case 1877773523:
                                                                                            if (name4.equals("CompanionClickTracking") && d(xmlPullParser) == 4) {
                                                                                                String text6 = xmlPullParser.getText();
                                                                                                if (text6 == null || text6.length() == 0) {
                                                                                                    i10 = i17;
                                                                                                    z14 = z14;
                                                                                                    strA4 = null;
                                                                                                } else {
                                                                                                    int length5 = text6.length() - 1;
                                                                                                    int i24 = 0;
                                                                                                    boolean z23 = false;
                                                                                                    while (true) {
                                                                                                        i10 = i17;
                                                                                                        if (i24 <= length5) {
                                                                                                            boolean z24 = wh.p.i(text6.charAt(!z23 ? i24 : length5), 32) <= 0;
                                                                                                            if (z23) {
                                                                                                                if (z24) {
                                                                                                                    length5--;
                                                                                                                }
                                                                                                            } else if (z24) {
                                                                                                                i24++;
                                                                                                            } else {
                                                                                                                z23 = true;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    strA4 = i7.a(length5, 1, text6, i24);
                                                                                                }
                                                                                                if (!URLUtil.isValidUrl(strA4)) {
                                                                                                    f5 f5Var6 = this.b;
                                                                                                    if (f5Var6 != null) {
                                                                                                        wh.p.f("ed", "TAG");
                                                                                                        ((g5) f5Var6).b("ed", "Malformed URL: " + strA4 + "; Discarding this tracker");
                                                                                                    }
                                                                                                } else {
                                                                                                    wh.p.d(strA4);
                                                                                                    u8 u8Var2 = new u8(strA4, 0, "click", null);
                                                                                                    wh.p.g(u8Var2, "tracker");
                                                                                                    adVar.f.add(u8Var2);
                                                                                                    strA5 = strA4;
                                                                                                    iD4 = d(xmlPullParser);
                                                                                                    xmlPullParser = xmlPullParser;
                                                                                                    str13 = str9;
                                                                                                    z12 = z10;
                                                                                                    str11 = str7;
                                                                                                    i17 = i10;
                                                                                                    z14 = z14;
                                                                                                    i15 = i15;
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 1928285401:
                                                                                            if (name4.equals("HTMLResource") && d(xmlPullParser) == 4) {
                                                                                                String text7 = xmlPullParser.getText();
                                                                                                if (!TextUtils.isEmpty(text7)) {
                                                                                                    Zc zc4 = new Zc((byte) 2, text7);
                                                                                                    wh.p.g(zc4, "resource");
                                                                                                    adVar.e.add(zc4);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    str8 = strA5;
                                                                                    str9 = str13;
                                                                                    z10 = z12;
                                                                                    str7 = str11;
                                                                                }
                                                                                i10 = i17;
                                                                                z14 = z14;
                                                                                i15 = i15;
                                                                                strA5 = str8;
                                                                                iD4 = d(xmlPullParser);
                                                                                xmlPullParser = xmlPullParser;
                                                                                str13 = str9;
                                                                                z12 = z10;
                                                                                str11 = str7;
                                                                                i17 = i10;
                                                                                z14 = z14;
                                                                                i15 = i15;
                                                                            }
                                                                        }
                                                                        if (adVar.e.isEmpty()) {
                                                                            str12 = str6;
                                                                            iD3 = i18;
                                                                            str10 = str10;
                                                                            z13 = z9;
                                                                            z12 = z10;
                                                                            str11 = str7;
                                                                            i16 = i10;
                                                                            z14 = z14;
                                                                        } else {
                                                                            jd jdVar = this.c;
                                                                            jdVar.getClass();
                                                                            wh.p.g(adVar, "companion");
                                                                            jdVar.i.add(adVar);
                                                                            i6 = i15;
                                                                            i16 = i10;
                                                                            iD3 = d(xmlPullParser);
                                                                            str12 = str6;
                                                                            str10 = str10;
                                                                            z13 = z9;
                                                                            z12 = z10;
                                                                            str11 = str7;
                                                                            z14 = z14;
                                                                            i15 = i6;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                str6 = str12;
                                                            }
                                                            z9 = z13;
                                                            z10 = z12;
                                                            str7 = str11;
                                                            z14 = z14;
                                                            i6 = i15;
                                                            iD3 = d(xmlPullParser);
                                                            str12 = str6;
                                                            str10 = str10;
                                                            z13 = z9;
                                                            z12 = z10;
                                                            str11 = str7;
                                                            z14 = z14;
                                                            i15 = i6;
                                                        }
                                                    }
                                                }
                                            } else if (iHashCode == 1885066191 && name2.equals("Creative")) {
                                                xmlPullParser = xmlPullParser;
                                                str2 = str10;
                                                z3 = z12;
                                                str3 = str11;
                                                i2 = 101;
                                                z13 = true;
                                                c = 4;
                                            }
                                            xmlPullParser = xmlPullParser;
                                            str2 = str10;
                                            z2 = z13;
                                            z3 = z12;
                                            str3 = str11;
                                            z4 = z14;
                                            i = i15;
                                            i2 = 101;
                                            c = 4;
                                        } else {
                                            str2 = str10;
                                            z2 = z13;
                                            z3 = z12;
                                            str3 = str11;
                                            z4 = z14;
                                            i = i15;
                                            String str15 = null;
                                            int i25 = 0;
                                            String str16 = "Linear";
                                            if (name2.equals("Linear")) {
                                                int iD6 = d(xmlPullParser);
                                                boolean z25 = false;
                                                boolean z26 = false;
                                                int i26 = 0;
                                                while (true) {
                                                    if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), str16) && b(iD6)) {
                                                        if (!z25 || !z26) {
                                                            f5 f5Var7 = this.b;
                                                            if (f5Var7 != null) {
                                                                wh.p.f("ed", "TAG");
                                                                ((g5) f5Var7).b("ed", "VAST Schema Validation Error.Duration tag not found");
                                                            }
                                                            c(101);
                                                        }
                                                        if (z25 && z26 && i26 != 0) {
                                                            i2 = 101;
                                                            c = 4;
                                                            i15 = 1;
                                                        } else {
                                                            i15 = i25;
                                                            i2 = 101;
                                                            c = 4;
                                                        }
                                                    } else {
                                                        if (xmlPullParser.getName() == null || b(iD6) || (name3 = xmlPullParser.getName()) == null) {
                                                            str4 = str16;
                                                            z5 = z25;
                                                            z25 = z5;
                                                        } else {
                                                            int iHashCode2 = name3.hashCode();
                                                            if (iHashCode2 == -2049897434) {
                                                                str4 = str16;
                                                                z5 = z25;
                                                                if (name3.equals("VideoClicks")) {
                                                                    a(xmlPullParser, true);
                                                                }
                                                                z25 = z5;
                                                            } else if (iHashCode2 != -1927368268) {
                                                                if (iHashCode2 == -385055469) {
                                                                    String str17 = "MediaFiles";
                                                                    if (name3.equals("MediaFiles")) {
                                                                        int iD7 = d(xmlPullParser);
                                                                        int i27 = i25;
                                                                        while (true) {
                                                                            if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), str17) && b(iD7)) {
                                                                                if (i27 == 0) {
                                                                                    c(401);
                                                                                    i5 = i25;
                                                                                } else if (this.c.e.isEmpty()) {
                                                                                    c(403);
                                                                                    i5 = i25;
                                                                                } else {
                                                                                    i5 = 1;
                                                                                }
                                                                                str4 = str16;
                                                                                i26 = i5;
                                                                                z26 = true;
                                                                            } else {
                                                                                if (xmlPullParser.getName() == null || !wh.p.b("MediaFile", xmlPullParser.getName()) || b(iD7)) {
                                                                                    str5 = str16;
                                                                                    z6 = z25;
                                                                                    str17 = str17;
                                                                                } else {
                                                                                    AdConfig.BitRateConfig bitRate = this.a.getBitRate();
                                                                                    int attributeCount2 = xmlPullParser.getAttributeCount();
                                                                                    String attributeValue5 = str15;
                                                                                    String attributeValue6 = attributeValue5;
                                                                                    int i28 = i25;
                                                                                    int iIntValue = i28;
                                                                                    while (i28 < attributeCount2) {
                                                                                        String attributeName = xmlPullParser.getAttributeName(i28);
                                                                                        String str18 = str16;
                                                                                        if (attributeName != null) {
                                                                                            int iHashCode3 = attributeName.hashCode();
                                                                                            z8 = z25;
                                                                                            if (iHashCode3 != -102270099) {
                                                                                                if (iHashCode3 != 3575610) {
                                                                                                    if (iHashCode3 == 823466996 && attributeName.equals("delivery")) {
                                                                                                        attributeValue5 = xmlPullParser.getAttributeValue(i28);
                                                                                                    }
                                                                                                } else if (attributeName.equals("type")) {
                                                                                                    attributeValue6 = xmlPullParser.getAttributeValue(i28);
                                                                                                }
                                                                                            } else if (attributeName.equals("bitrate")) {
                                                                                                try {
                                                                                                    Integer numValueOf = Integer.valueOf(xmlPullParser.getAttributeValue(i28));
                                                                                                    wh.p.f(numValueOf, "valueOf(...)");
                                                                                                    iIntValue = numValueOf.intValue();
                                                                                                } catch (Exception unused3) {
                                                                                                    f5 f5Var8 = this.b;
                                                                                                    if (f5Var8 != null) {
                                                                                                        wh.p.f("ed", "TAG");
                                                                                                        ((g5) f5Var8).b("ed", "Invalid value found for BitRate.");
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            z8 = z25;
                                                                                        }
                                                                                        i28++;
                                                                                        str16 = str18;
                                                                                        z25 = z8;
                                                                                    }
                                                                                    str5 = str16;
                                                                                    z6 = z25;
                                                                                    int iD8 = d(xmlPullParser);
                                                                                    if (iD8 == 4) {
                                                                                        String text8 = xmlPullParser.getText();
                                                                                        if (text8 == null || text8.length() == 0) {
                                                                                            i3 = iD8;
                                                                                            str17 = str17;
                                                                                            strA = null;
                                                                                        } else {
                                                                                            int length6 = text8.length() - 1;
                                                                                            int i29 = 0;
                                                                                            boolean z27 = false;
                                                                                            while (true) {
                                                                                                i3 = iD8;
                                                                                                if (i29 <= length6) {
                                                                                                    boolean z28 = wh.p.i(text8.charAt(!z27 ? i29 : length6), 32) <= 0;
                                                                                                    if (z27) {
                                                                                                        if (z28) {
                                                                                                            length6--;
                                                                                                        }
                                                                                                    } else if (z28) {
                                                                                                        i29++;
                                                                                                    } else {
                                                                                                        z27 = true;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            strA = i7.a(length6, 1, text8, i29);
                                                                                        }
                                                                                        if (URLUtil.isValidUrl(strA) && ((!bitRate.isBitRateMandatory() || iIntValue > 0) && attributeValue5 != null)) {
                                                                                            int length7 = attributeValue5.length() - 1;
                                                                                            int i30 = 0;
                                                                                            boolean z29 = false;
                                                                                            while (i30 <= length7) {
                                                                                                boolean z30 = wh.p.i(attributeValue5.charAt(!z29 ? i30 : length7), 32) <= 0;
                                                                                                if (z29) {
                                                                                                    if (z30) {
                                                                                                        length7--;
                                                                                                    } else {
                                                                                                        z7 = true;
                                                                                                        if (!fi.y.B(i7.a(length7, 1, attributeValue5, i30), "Progressive", true)) {
                                                                                                            allowedContentType = this.a.getAllowedContentType();
                                                                                                            if (attributeValue6 != null) {
                                                                                                                size = allowedContentType.size();
                                                                                                                i4 = 0;
                                                                                                                while (i4 < size) {
                                                                                                                    if (fi.y.B(attributeValue6, (String) allowedContentType.get(i4), z7)) {
                                                                                                                        jd jdVar2 = this.c;
                                                                                                                        wh.p.d(strA);
                                                                                                                        bd bdVar = new bd(strA, iIntValue);
                                                                                                                        jdVar2.getClass();
                                                                                                                        wh.p.g(bdVar, "vastMediaFile");
                                                                                                                        jdVar2.e.add(bdVar);
                                                                                                                    }
                                                                                                                    i4++;
                                                                                                                    z7 = true;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        str15 = null;
                                                                                                        i25 = 0;
                                                                                                    }
                                                                                                } else if (z30) {
                                                                                                    i30++;
                                                                                                } else {
                                                                                                    z29 = true;
                                                                                                }
                                                                                            }
                                                                                            z7 = true;
                                                                                            if (!fi.y.B(i7.a(length7, 1, attributeValue5, i30), "Progressive", true)) {
                                                                                                allowedContentType = this.a.getAllowedContentType();
                                                                                                if (attributeValue6 != null) {
                                                                                                    size = allowedContentType.size();
                                                                                                    i4 = 0;
                                                                                                    while (i4 < size) {
                                                                                                        if (fi.y.B(attributeValue6, (String) allowedContentType.get(i4), z7)) {
                                                                                                            jd jdVar3 = this.c;
                                                                                                            wh.p.d(strA);
                                                                                                            bd bdVar2 = new bd(strA, iIntValue);
                                                                                                            jdVar3.getClass();
                                                                                                            wh.p.g(bdVar2, "vastMediaFile");
                                                                                                            jdVar3.e.add(bdVar2);
                                                                                                        }
                                                                                                        i4++;
                                                                                                        z7 = true;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            str15 = null;
                                                                                            i25 = 0;
                                                                                        }
                                                                                        str16 = str5;
                                                                                        z25 = z6;
                                                                                        iD7 = i3;
                                                                                        str17 = str17;
                                                                                        i27 = 1;
                                                                                        str15 = null;
                                                                                        i25 = 0;
                                                                                    } else {
                                                                                        str17 = str17;
                                                                                    }
                                                                                    i27 = 1;
                                                                                }
                                                                                iD7 = d(xmlPullParser);
                                                                                str16 = str5;
                                                                                z25 = z6;
                                                                                str17 = str17;
                                                                                str15 = null;
                                                                                i25 = 0;
                                                                            }
                                                                        }
                                                                    }
                                                                } else if (iHashCode2 == 611554000 && name3.equals("TrackingEvents")) {
                                                                    e(xmlPullParser);
                                                                }
                                                                str4 = str16;
                                                                z5 = z25;
                                                                z25 = z5;
                                                            } else {
                                                                str4 = str16;
                                                                z5 = z25;
                                                                if (name3.equals("Duration")) {
                                                                    c = 4;
                                                                    if (d(xmlPullParser) == 4) {
                                                                        String text9 = xmlPullParser.getText();
                                                                        if (!TextUtils.isEmpty(text9)) {
                                                                            wh.p.d(text9);
                                                                            if (new Regex("^(?:[01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d(?:\\.\\d{1,3})?$").matches(text9)) {
                                                                                this.c.g = text9;
                                                                                z25 = true;
                                                                            }
                                                                        }
                                                                        f5 f5Var9 = this.b;
                                                                        if (f5Var9 != null) {
                                                                            wh.p.f("ed", "TAG");
                                                                            ((g5) f5Var9).b("ed", "VAST Schema Validation Error. " + text9 + " Media Duration invalid.");
                                                                        }
                                                                        i2 = 101;
                                                                        c(101);
                                                                        i15 = 0;
                                                                    } else {
                                                                        z25 = z5;
                                                                    }
                                                                } else {
                                                                    z25 = z5;
                                                                }
                                                            }
                                                        }
                                                        iD6 = d(xmlPullParser);
                                                        str16 = str4;
                                                        str15 = null;
                                                        i25 = 0;
                                                    }
                                                    z13 = z2;
                                                    z14 = true;
                                                }
                                            } else {
                                                xmlPullParser = xmlPullParser;
                                                i2 = 101;
                                                c = 4;
                                            }
                                        }
                                        iD2 = d(xmlPullParser);
                                        i14 = i2;
                                        xmlPullParser = xmlPullParser;
                                        str10 = str2;
                                        str11 = str3;
                                        c2 = c;
                                        z12 = z3;
                                    }
                                    z13 = z2;
                                    z14 = z4;
                                    i15 = i;
                                    iD2 = d(xmlPullParser);
                                    i14 = i2;
                                    xmlPullParser = xmlPullParser;
                                    str10 = str2;
                                    str11 = str3;
                                    c2 = c;
                                    z12 = z3;
                                }
                            }
                        }
                        break;
                    case 67232232:
                        if (name.equals("Error")) {
                            d(xmlPullParser);
                            String text10 = xmlPullParser.getText();
                            wh.p.f(text10, "getText(...)");
                            a("error", text10);
                        }
                        xmlPullParser2 = xmlPullParser;
                        str = str10;
                        z = z12;
                        z12 = z;
                        break;
                    case 184043572:
                        if (name.equals("Extensions")) {
                            b(xmlPullParser);
                        }
                        xmlPullParser2 = xmlPullParser;
                        str = str10;
                        z = z12;
                        z12 = z;
                        break;
                    case 2114088489:
                        if (!name.equals("Impression")) {
                            xmlPullParser2 = xmlPullParser;
                            str = str10;
                            z = z12;
                            z12 = z;
                        } else {
                            int iD9 = d(xmlPullParser);
                            if (iD9 != 4) {
                                f5 f5Var10 = this.b;
                                if (f5Var10 != null) {
                                    ((g5) f5Var10).b("ed", x8.a("ed", "TAG", "VAST Schema Error: VastAdTagUri at appropriate hierarchy not found or invalid - ", iD9));
                                }
                                xmlPullParser2 = xmlPullParser;
                                str = str10;
                                z = z12;
                                z12 = z;
                            } else {
                                String text11 = xmlPullParser.getText();
                                wh.p.f(text11, "getText(...)");
                                a("Impression", text11);
                                xmlPullParser2 = xmlPullParser;
                                str = str10;
                                z12 = true;
                            }
                        }
                        break;
                    default:
                        xmlPullParser2 = xmlPullParser;
                        str = str10;
                        z = z12;
                        z12 = z;
                        break;
                }
                return;
            }
            xmlPullParser2 = xmlPullParser;
            str = str10;
            z = z12;
            z12 = z;
            iD = d(xmlPullParser);
            xmlPullParser = xmlPullParser2;
            str10 = str;
        }
    }

    public ed(AdConfig.VastVideoConfig vastVideoConfig, f5 f5Var) {
        wh.p.g(vastVideoConfig, "mVastVideoConfig");
        this.a = vastVideoConfig;
        this.b = f5Var;
        this.c = new jd(jh.s.h(), vastVideoConfig);
    }

    public final int d(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.next();
        } catch (IOException unused) {
            f5 f5Var = this.b;
            if (f5Var == null) {
                return -1;
            }
            wh.p.f("ed", "TAG");
            ((g5) f5Var).b("ed", "Parsing failed.");
            return -1;
        } catch (XmlPullParserException unused2) {
            f5 f5Var2 = this.b;
            if (f5Var2 == null) {
                return -1;
            }
            wh.p.f("ed", "TAG");
            ((g5) f5Var2).b("ed", "VAST Schema validation error: VAST node at appropriate hierarchy not found.");
            return -1;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void f(XmlPullParser xmlPullParser) {
        String name;
        String strA;
        int i = this.e + 1;
        this.e = i;
        if (i > this.a.getMaxWrapperLimit()) {
            f5 f5Var = this.b;
            if (f5Var != null) {
                wh.p.f("ed", "TAG");
                ((g5) f5Var).b("ed", "Schema Validation Error:Max VAST wrapper limit exceeded");
            }
            c(302);
            return;
        }
        int iD = d(xmlPullParser);
        boolean z = false;
        boolean z2 = false;
        while (true) {
            if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), "Wrapper") && b(iD)) {
                if (z && z2) {
                    return;
                }
                f5 f5Var2 = this.b;
                if (f5Var2 != null) {
                    wh.p.f("ed", "TAG");
                    ((g5) f5Var2).b("ed", "VAST Wrapper Error: VastAdTagUri at appropriate hierarchy not found or invalid");
                }
                c(101);
                return;
            }
            if (xmlPullParser.getName() != null && !b(iD) && (name = xmlPullParser.getName()) != null) {
                switch (name.hashCode()) {
                    case -2077435339:
                        if (name.equals("AdVerifications")) {
                            a(xmlPullParser);
                        }
                        break;
                    case -2049897434:
                        if (name.equals("VideoClicks")) {
                            a(xmlPullParser, false);
                        }
                        break;
                    case -587420703:
                        if (!name.equals("VASTAdTagURI")) {
                            continue;
                        } else {
                            if (d(xmlPullParser) != 4) {
                                f5 f5Var3 = this.b;
                                if (f5Var3 != null) {
                                    wh.p.f("ed", "TAG");
                                    ((g5) f5Var3).b("ed", "VAST Wrapper Error: VastAdTagUri at appropriate hierarchy not found or invalid");
                                }
                                c(101);
                                return;
                            }
                            String text = xmlPullParser.getText();
                            if (text == null || text.length() == 0) {
                                strA = null;
                            } else {
                                wh.p.d(text);
                                int length = text.length() - 1;
                                int i2 = 0;
                                boolean z3 = false;
                                while (i2 <= length) {
                                    boolean z4 = wh.p.i(text.charAt(!z3 ? i2 : length), 32) <= 0;
                                    if (z3) {
                                        if (z4) {
                                            length--;
                                        } else {
                                            strA = i7.a(length, 1, text, i2);
                                        }
                                    } else if (z4) {
                                        i2++;
                                    } else {
                                        z3 = true;
                                    }
                                }
                                strA = i7.a(length, 1, text, i2);
                            }
                            if (strA == null) {
                                f5 f5Var4 = this.b;
                                if (f5Var4 != null) {
                                    wh.p.f("ed", "TAG");
                                    ((g5) f5Var4).b("ed", "VAST Wrapper Error: VastAdTagUri at appropriate hierarchy not found or invalid");
                                }
                                c(300);
                                return;
                            }
                            if (URLUtil.isValidUrl(strA)) {
                                l9 l9Var = new l9(strA, this.b);
                                l9Var.t = false;
                                l9Var.u = false;
                                l9Var.x = false;
                                l9Var.r = true;
                                wh.p.g(l9Var, "mRequest");
                                m9 m9VarB = l9Var.b();
                                if (m9VarB.b()) {
                                    c(301);
                                } else {
                                    a(m9VarB.a());
                                }
                            } else {
                                c(300);
                            }
                            if (this.c.l != 0) {
                                return;
                            } else {
                                z = true;
                            }
                        }
                        break;
                    case 67232232:
                        if (name.equals("Error") && d(xmlPullParser) == 4) {
                            String text2 = xmlPullParser.getText();
                            wh.p.f(text2, "getText(...)");
                            a("error", text2);
                        }
                        break;
                    case 184043572:
                        if (name.equals("Extensions")) {
                            b(xmlPullParser);
                        }
                        break;
                    case 611554000:
                        if (name.equals("TrackingEvents")) {
                            e(xmlPullParser);
                        }
                        break;
                    case 2114088489:
                        if (name.equals("Impression")) {
                            int iD2 = d(xmlPullParser);
                            if (iD2 != 4) {
                                f5 f5Var5 = this.b;
                                if (f5Var5 != null) {
                                    ((g5) f5Var5).b("ed", x8.a("ed", "TAG", "VAST Wrapper Error: VastAdTagUri at appropriate hierarchy not found or invalid - ", iD2));
                                }
                            } else {
                                String text3 = xmlPullParser.getText();
                                wh.p.f(text3, "getText(...)");
                                a("Impression", text3);
                                z2 = true;
                            }
                        }
                        break;
                }
            }
            iD = d(xmlPullParser);
        }
    }

    public final void b(XmlPullParser xmlPullParser) {
        int iD = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), "Extensions") && b(iD)) {
                return;
            }
            if (xmlPullParser.getName() != null && !b(iD)) {
                String name = xmlPullParser.getName();
                if (wh.p.b(name, "CompanionAdTracking")) {
                    int iD2 = d(xmlPullParser);
                    while (true) {
                        if (xmlPullParser.getName() == null || !wh.p.b(xmlPullParser.getName(), "CompanionAdTracking") || !b(iD2)) {
                            if (xmlPullParser.getName() != null && !b(iD2) && wh.p.b("TrackingEvents", xmlPullParser.getName())) {
                                e(xmlPullParser);
                            }
                            iD2 = d(xmlPullParser);
                        }
                    }
                } else if (wh.p.b(name, "Extension") && wh.p.b(xmlPullParser.getAttributeValue(null, "type"), "AdVerifications")) {
                    a(xmlPullParser);
                }
            }
            iD = d(xmlPullParser);
        }
    }

    public final void e(XmlPullParser xmlPullParser) {
        int iD = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), "TrackingEvents") && b(iD)) {
                return;
            }
            if (xmlPullParser.getName() != null && wh.p.b("Tracking", xmlPullParser.getName()) && !b(iD)) {
                int attributeCount = xmlPullParser.getAttributeCount();
                for (int i = 0; i < attributeCount; i++) {
                    if (wh.p.b(xmlPullParser.getAttributeName(i), "event")) {
                        String attributeValue = xmlPullParser.getAttributeValue(i);
                        if (d(xmlPullParser) != 4) {
                            break;
                        }
                        HashMap map = f;
                        if (!map.containsKey(attributeValue)) {
                            break;
                        }
                        Object obj = map.get(attributeValue);
                        wh.p.d(obj);
                        String text = xmlPullParser.getText();
                        wh.p.f(text, "getText(...)");
                        a((String) obj, text);
                        break;
                    }
                }
            }
            iD = d(xmlPullParser);
        }
    }

    public final void a(XmlPullParser xmlPullParser, String str) {
        f5 f5Var = this.b;
        if (f5Var != null) {
            wh.p.f("ed", "TAG");
            ((g5) f5Var).c("ed", "name=".concat(str));
        }
        int next = 0;
        while (true) {
            try {
                next = xmlPullParser.next();
            } catch (IOException e) {
                f5 f5Var2 = this.b;
                if (f5Var2 != null) {
                    StringBuilder sbA = j6.a("ed", "TAG", "Parsing failed. ");
                    sbA.append(Arrays.toString(e.getStackTrace()));
                    ((g5) f5Var2).b("ed", sbA.toString());
                }
            } catch (XmlPullParserException e2) {
                f5 f5Var3 = this.b;
                if (f5Var3 != null) {
                    StringBuilder sbA2 = j6.a("ed", "TAG", "VAST Schema validation error: VAST node at appropriate hierarchy not found. ");
                    sbA2.append(Arrays.toString(e2.getStackTrace()));
                    ((g5) f5Var3).b("ed", sbA2.toString());
                }
            }
            if (next == 1) {
                return;
            }
            if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), str)) {
                return;
            }
        }
    }

    public final void a(XmlPullParser xmlPullParser, String[] strArr) {
        int next = 0;
        boolean z = false;
        do {
            try {
                next = xmlPullParser.next();
            } catch (IOException unused) {
                f5 f5Var = this.b;
                if (f5Var != null) {
                    wh.p.f("ed", "TAG");
                    ((g5) f5Var).b("ed", "Parsing failed.");
                }
            } catch (XmlPullParserException unused2) {
                f5 f5Var2 = this.b;
                if (f5Var2 != null) {
                    wh.p.f("ed", "TAG");
                    ((g5) f5Var2).b("ed", "VAST Schema validation error: VAST node at appropriate hierarchy not found.");
                }
            }
            if (next == 1) {
                return;
            }
            if (xmlPullParser.getName() != null) {
                for (String str : strArr) {
                    if (wh.p.b(xmlPullParser.getName(), str)) {
                        z = true;
                        break;
                    }
                }
            }
        } while (!z);
    }

    public final void a(XmlPullParser xmlPullParser, boolean z) {
        String strA;
        int iD = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), "VideoClicks") && b(iD)) {
                return;
            }
            if (xmlPullParser.getName() != null && !b(iD)) {
                String name = xmlPullParser.getName();
                if (wh.p.b(name, "ClickThrough")) {
                    if (!z) {
                        return;
                    }
                    if (d(xmlPullParser) == 4) {
                        String text = xmlPullParser.getText();
                        if (text == null || text.length() == 0) {
                            strA = null;
                        } else {
                            wh.p.d(text);
                            int length = text.length() - 1;
                            int i = 0;
                            boolean z2 = false;
                            while (i <= length) {
                                boolean z3 = wh.p.i(text.charAt(!z2 ? i : length), 32) <= 0;
                                if (z2) {
                                    if (!z3) {
                                        break;
                                    } else {
                                        length--;
                                    }
                                } else if (z3) {
                                    i++;
                                } else {
                                    z2 = true;
                                }
                            }
                            strA = i7.a(length, 1, text, i);
                        }
                        this.c.k = strA;
                    }
                } else if (wh.p.b(name, "ClickTracking") && d(xmlPullParser) == 4) {
                    String text2 = xmlPullParser.getText();
                    wh.p.f(text2, "getText(...)");
                    a("click", text2);
                }
            }
            iD = d(xmlPullParser);
        }
    }

    public final void a(XmlPullParser xmlPullParser) {
        String attributeValue;
        int iD;
        int iD2 = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), "AdVerifications") && b(iD2)) {
                return;
            }
            if (xmlPullParser.getName() != null && !b(iD2) && wh.p.b(xmlPullParser.getName(), "Verification") && (attributeValue = xmlPullParser.getAttributeValue(null, "vendor")) != null) {
                wh.p.g(xmlPullParser, "vastParser");
                wh.p.g(attributeValue, "vendor");
                int iD3 = d(xmlPullParser);
                String strA = null;
                String string = null;
                while (true) {
                    if (xmlPullParser.getName() != null && wh.p.b(xmlPullParser.getName(), "Verification") && b(iD3)) {
                        break;
                    }
                    if (xmlPullParser.getName() != null && !b(iD3)) {
                        String name = xmlPullParser.getName();
                        if (wh.p.b(name, "JavaScriptResource")) {
                            String attributeValue2 = xmlPullParser.getAttributeValue(null, "apiFramework");
                            if (attributeValue2 != null && fi.y.O(attributeValue2, "omid", false, 2, null) && d(xmlPullParser) == 4) {
                                String text = xmlPullParser.getText();
                                if (text == null || text.length() == 0) {
                                    strA = null;
                                } else {
                                    int length = text.length() - 1;
                                    int i = 0;
                                    boolean z = false;
                                    while (i <= length) {
                                        boolean z2 = wh.p.i(text.charAt(!z ? i : length), 32) <= 0;
                                        if (z) {
                                            if (!z2) {
                                                break;
                                            } else {
                                                length--;
                                            }
                                        } else if (z2) {
                                            i++;
                                        } else {
                                            z = true;
                                        }
                                    }
                                    strA = i7.a(length, 1, text, i);
                                }
                            }
                        } else if (wh.p.b(name, "VerificationParameters") && ((iD = d(xmlPullParser)) == 4 || iD == 5)) {
                            String text2 = xmlPullParser.getText();
                            if (text2 == null || text2.length() == 0) {
                                string = null;
                            } else {
                                String text3 = xmlPullParser.getText();
                                wh.p.f(text3, "getText(...)");
                                string = fi.b0.e1(text3).toString();
                            }
                        }
                    }
                    iD3 = d(xmlPullParser);
                }
                if (URLUtil.isValidUrl(strA)) {
                    wh.p.d(strA);
                    A9 a9 = new A9(attributeValue, string, strA, null);
                    jd jdVar = this.c;
                    jdVar.getClass();
                    wh.p.g(a9, "tracker");
                    jdVar.h.add(a9);
                    f5 f5Var = this.b;
                    if (f5Var != null) {
                        wh.p.f("ed", "TAG");
                        ((g5) f5Var).b("ed", "Omid JavaScript URL found inside VAST : ".concat(strA));
                    }
                }
            }
            iD2 = d(xmlPullParser);
        }
    }

    public final void a(int i) {
        HashMap map = new HashMap();
        map.put("[ERRORCODE]", String.valueOf(i));
        for (u8 u8Var : this.c.h) {
            if (wh.p.b("error", u8Var.b)) {
                u2.a.a(p9.a(u8Var.d, map), u8Var.c, true, null, V9.c, this.b);
            }
        }
    }

    public final void a(String str, String str2) {
        String strA;
        if (str2.length() == 0) {
            strA = null;
        } else {
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = wh.p.i(str2.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            strA = i7.a(length, 1, str2, i);
        }
        if (!URLUtil.isValidUrl(strA)) {
            f5 f5Var = this.b;
            if (f5Var != null) {
                wh.p.f("ed", "TAG");
                ((g5) f5Var).b("ed", "Malformed URL " + strA + " Discarding this tracker");
            }
            wh.p.b(str, "Impression");
            return;
        }
        wh.p.d(strA);
        u8 u8Var = new u8(strA, 0, str, null);
        jd jdVar = this.c;
        jdVar.getClass();
        wh.p.g(u8Var, "tracker");
        jdVar.h.add(u8Var);
    }

    public final void c(int i) {
        this.c.l = i;
        a(i);
    }
}
