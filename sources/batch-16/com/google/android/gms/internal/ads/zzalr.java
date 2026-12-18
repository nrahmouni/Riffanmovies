package com.google.android.gms.internal.ads;

import android.text.Layout;
import androidx.annotation.Nullable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzalr implements zzakr {
    private final XmlPullParserFactory zzi;
    private static final Pattern zzc = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern zzd = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern zze = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern zza = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern zzb = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    private static final Pattern zzf = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    private static final Pattern zzg = Pattern.compile("^(\\d+) (\\d+)$");
    private static final zzalp zzh = new zzalp(30.0f, 1, 1);

    private static zzalu zze(@Nullable zzalu zzaluVar) {
        return zzaluVar == null ? new zzalu() : zzaluVar;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f2 */
    private static long zzc(String str, zzalp zzalpVar) throws zzakn {
        double d;
        double d2;
        Matcher matcher = zzc.matcher(str);
        byte b = 2;
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            long j = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            long j2 = Long.parseLong(strGroup2) * 60;
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d3 = j + j2;
            double d4 = Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d5 = 0.0d;
            double d6 = strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d;
            double d7 = d3 + d4;
            String strGroup5 = matcher.group(5);
            double d8 = strGroup5 != null ? Long.parseLong(strGroup5) / zzalpVar.zza : 0.0d;
            double d9 = d7 + d6;
            String strGroup6 = matcher.group(6);
            if (strGroup6 != null) {
                d5 = (Long.parseLong(strGroup6) / ((double) zzalpVar.zzb)) / ((double) zzalpVar.zza);
            }
            return (long) ((d9 + d8 + d5) * 1000000.0d);
        }
        Matcher matcher2 = zzd.matcher(str);
        if (!matcher2.matches()) {
            throw new zzakn("Malformed time expression: ".concat(String.valueOf(str)));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d10 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        int iHashCode = strGroup8.hashCode();
        if (iHashCode != 102) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 3494) {
                        if (iHashCode != 115) {
                            if (iHashCode == 116 && strGroup8.equals("t")) {
                                b = 5;
                            } else {
                                b = -1;
                            }
                        } else if (!strGroup8.equals("s")) {
                            b = -1;
                        }
                    } else if (strGroup8.equals("ms")) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                } else if (strGroup8.equals("m")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (strGroup8.equals("h")) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (strGroup8.equals("f")) {
            b = 4;
        } else {
            b = -1;
        }
        if (b != 0) {
            if (b != 1) {
                if (b == 3) {
                    d2 = 1000.0d;
                } else if (b == 4) {
                    d2 = zzalpVar.zza;
                } else if (b == 5) {
                    d2 = zzalpVar.zzc;
                }
                d10 /= d2;
            } else {
                d = 60.0d;
            }
            return (long) (d10 * 1000000.0d);
        }
        d = 3600.0d;
        d10 *= d;
        return (long) (d10 * 1000000.0d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x026c */
    /* JADX WARN: Code duplicated, block: B:111:0x0272 */
    /* JADX WARN: Code duplicated, block: B:113:0x027b */
    /* JADX WARN: Code duplicated, block: B:115:0x028a */
    /* JADX WARN: Code duplicated, block: B:117:0x0294 */
    /* JADX WARN: Code duplicated, block: B:118:0x02a6 */
    /* JADX WARN: Code duplicated, block: B:121:0x02ae */
    /* JADX WARN: Code duplicated, block: B:122:0x02b2 */
    /* JADX WARN: Code duplicated, block: B:125:0x02bc */
    /* JADX WARN: Code duplicated, block: B:127:0x02c2 */
    /* JADX WARN: Code duplicated, block: B:129:0x02cd */
    /* JADX WARN: Code duplicated, block: B:135:0x02e4 */
    /* JADX WARN: Code duplicated, block: B:137:0x02ea */
    /* JADX WARN: Code duplicated, block: B:139:0x02ef */
    /* JADX WARN: Code duplicated, block: B:141:0x02f7 */
    /* JADX WARN: Code duplicated, block: B:147:0x030b */
    /* JADX WARN: Code duplicated, block: B:149:0x031d */
    /* JADX WARN: Code duplicated, block: B:158:0x0346 */
    /* JADX WARN: Code duplicated, block: B:160:0x034c */
    /* JADX WARN: Code duplicated, block: B:161:0x034e */
    /* JADX WARN: Code duplicated, block: B:163:0x0358 */
    /* JADX WARN: Code duplicated, block: B:171:0x0385 */
    /* JADX WARN: Code duplicated, block: B:172:0x0390 */
    /* JADX WARN: Code duplicated, block: B:175:0x039c */
    /* JADX WARN: Code duplicated, block: B:181:0x03b0 */
    /* JADX WARN: Code duplicated, block: B:183:0x03c4 */
    /* JADX WARN: Code duplicated, block: B:191:0x03f7 */
    /* JADX WARN: Code duplicated, block: B:193:0x03fd */
    /* JADX WARN: Code duplicated, block: B:194:0x03ff */
    /* JADX WARN: Code duplicated, block: B:196:0x040e */
    /* JADX WARN: Code duplicated, block: B:204:0x0444 */
    /* JADX WARN: Code duplicated, block: B:205:0x0453 */
    /* JADX WARN: Code duplicated, block: B:208:0x0461 */
    /* JADX WARN: Code duplicated, block: B:211:0x046e */
    /* JADX WARN: Code duplicated, block: B:214:0x0474 */
    /* JADX WARN: Code duplicated, block: B:217:0x047e */
    /* JADX WARN: Code duplicated, block: B:219:0x0486 */
    /* JADX WARN: Code duplicated, block: B:220:0x0488 */
    /* JADX WARN: Code duplicated, block: B:222:0x048b */
    /* JADX WARN: Code duplicated, block: B:225:0x048f */
    /* JADX WARN: Code duplicated, block: B:226:0x0496 */
    /* JADX WARN: Code duplicated, block: B:227:0x04a0 */
    /* JADX WARN: Code duplicated, block: B:231:0x04af */
    /* JADX WARN: Code duplicated, block: B:234:0x04bb */
    /* JADX WARN: Code duplicated, block: B:236:0x04c0 */
    /* JADX WARN: Code duplicated, block: B:239:0x04c6 */
    /* JADX WARN: Code duplicated, block: B:242:0x04d0 */
    /* JADX WARN: Code duplicated, block: B:244:0x04d8 */
    /* JADX WARN: Code duplicated, block: B:245:0x04da */
    /* JADX WARN: Code duplicated, block: B:247:0x04e2 */
    /* JADX WARN: Code duplicated, block: B:248:0x04e4 */
    /* JADX WARN: Code duplicated, block: B:250:0x04e7 */
    /* JADX WARN: Code duplicated, block: B:256:0x04f1 */
    /* JADX WARN: Code duplicated, block: B:257:0x04f4 */
    /* JADX WARN: Code duplicated, block: B:260:0x0505 */
    /* JADX WARN: Code duplicated, block: B:264:0x0516 */
    /* JADX WARN: Code duplicated, block: B:265:0x051c */
    /* JADX WARN: Code duplicated, block: B:273:0x0552 */
    /* JADX WARN: Code duplicated, block: B:275:0x055a */
    /* JADX WARN: Code duplicated, block: B:276:0x055c */
    /* JADX WARN: Code duplicated, block: B:278:0x0562 */
    /* JADX WARN: Code duplicated, block: B:279:0x0564 */
    /* JADX WARN: Code duplicated, block: B:281:0x056c */
    /* JADX WARN: Code duplicated, block: B:282:0x056e */
    /* JADX WARN: Code duplicated, block: B:284:0x0576 */
    /* JADX WARN: Code duplicated, block: B:285:0x0578 */
    /* JADX WARN: Code duplicated, block: B:287:0x0580 */
    /* JADX WARN: Code duplicated, block: B:288:0x0582 */
    /* JADX WARN: Code duplicated, block: B:290:0x0588 */
    /* JADX WARN: Code duplicated, block: B:291:0x058a */
    /* JADX WARN: Code duplicated, block: B:293:0x058d */
    /* JADX WARN: Code duplicated, block: B:295:0x0590 */
    /* JADX WARN: Code duplicated, block: B:297:0x0593 */
    /* JADX WARN: Code duplicated, block: B:299:0x0596 */
    /* JADX WARN: Code duplicated, block: B:301:0x0599 */
    /* JADX WARN: Code duplicated, block: B:302:0x059b */
    /* JADX WARN: Code duplicated, block: B:303:0x059d */
    /* JADX WARN: Code duplicated, block: B:306:0x05ab */
    /* JADX WARN: Code duplicated, block: B:308:0x05b2 */
    /* JADX WARN: Code duplicated, block: B:309:0x05b5 */
    /* JADX WARN: Code duplicated, block: B:311:0x05bd */
    /* JADX WARN: Code duplicated, block: B:313:0x05c2 */
    /* JADX WARN: Code duplicated, block: B:315:0x05ca */
    /* JADX WARN: Code duplicated, block: B:316:0x05d2 */
    /* JADX WARN: Code duplicated, block: B:323:0x05ef */
    /* JADX WARN: Code duplicated, block: B:326:0x05fa */
    /* JADX WARN: Code duplicated, block: B:328:0x05fe */
    /* JADX WARN: Code duplicated, block: B:329:0x0601 */
    /* JADX WARN: Code duplicated, block: B:332:0x0607 */
    /* JADX WARN: Code duplicated, block: B:333:0x060b */
    /* JADX WARN: Code duplicated, block: B:334:0x0617 */
    /* JADX WARN: Code duplicated, block: B:337:0x061f */
    /* JADX WARN: Code duplicated, block: B:341:0x062b */
    /* JADX WARN: Code duplicated, block: B:343:0x062f */
    /* JADX WARN: Code duplicated, block: B:344:0x0635 */
    /* JADX WARN: Code duplicated, block: B:345:0x0637 */
    /* JADX WARN: Code duplicated, block: B:349:0x063e */
    /* JADX WARN: Code duplicated, block: B:352:0x0644 */
    /* JADX WARN: Code duplicated, block: B:353:0x0645 */
    /* JADX WARN: Code duplicated, block: B:354:0x0648 */
    /* JADX WARN: Code duplicated, block: B:359:0x065e */
    /* JADX WARN: Code duplicated, block: B:424:0x053f */
    /* JADX WARN: Code duplicated, block: B:437:0x0510 */
    /* JADX WARN: Code duplicated, block: B:62:0x017e */
    /* JADX WARN: Code duplicated, block: B:63:0x0181 */
    /* JADX WARN: Code duplicated, block: B:65:0x018d */
    /* JADX WARN: Code duplicated, block: B:67:0x0197 */
    public final zzakm zzb(byte[] bArr, int i, int i2) {
        String str;
        ArrayDeque arrayDeque;
        zzalp zzalpVar;
        int i3;
        zzalq zzalqVar;
        String str2;
        zzalp zzalpVar2;
        zzakn e;
        zzalp zzalpVar3;
        zzakn zzaknVar;
        int attributeCount;
        zzalp zzalpVar4;
        zzalu zzaluVarZzf;
        String[] strArr;
        String strSubstring;
        String str3;
        int i4;
        long jZzc;
        long jZzc2;
        long jZzc3;
        zzalp zzalpVar5;
        long j;
        zzalo zzaloVar;
        long j2;
        long j3;
        zzalo zzaloVarZzb;
        long j4;
        long j5;
        String attributeName;
        String attributeValue;
        byte b;
        zzalp zzalpVar6;
        String[] strArrZzg;
        String strZza;
        String strZza2;
        float f;
        float f2;
        float f3;
        String strZza3;
        String str4;
        float f4;
        float f5;
        String strZza4;
        float f6;
        int i5;
        String strZza5;
        int i6;
        zzals zzalsVar;
        String strZza6;
        int iHashCode;
        byte b2;
        String strZza7;
        int iHashCode2;
        byte b3;
        Matcher matcher;
        Matcher matcher2;
        String strZza8;
        zzalu zzaluVar;
        Matcher matcher3;
        Matcher matcher4;
        float f7;
        float f8;
        String strZza9;
        zzalu zzaluVar2;
        String strZza10;
        String strZza11;
        zzalu zzaluVarZzf2;
        String strZzH;
        String[] strArrZzg2;
        int length;
        int i7;
        float f9;
        int i8;
        boolean z;
        String strZza12;
        Matcher matcher5;
        String str5 = "";
        String str6 = "http://www.w3.org/ns/ttml#parameter";
        try {
            XmlPullParser xmlPullParserNewPullParser = this.zzi.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new zzals("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque2 = new ArrayDeque();
            int eventType = xmlPullParserNewPullParser.getEventType();
            zzalp zzalpVar7 = zzh;
            zzalv zzalvVar = null;
            zzalq zzalqVar2 = null;
            zzalp zzalpVar8 = zzalpVar7;
            int i9 = 0;
            int i10 = 15;
            while (eventType != 1) {
                zzalo zzaloVar2 = (zzalo) arrayDeque2.peek();
                if (i9 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    str = str5;
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(str6, "frameRate");
                            int i11 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 30;
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(str6, "frameRateMultiplier");
                            zzalvVar = zzalvVar;
                            if (attributeValue3 != null) {
                                String str7 = zzex.zza;
                                String[] strArrSplit = attributeValue3.split(" ", -1);
                                zzdd.zze(strArrSplit.length == 2, "frameRateMultiplier doesn't have 2 parts");
                                f9 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
                            } else {
                                f9 = 1.0f;
                            }
                            int i12 = zzalpVar7.zzb;
                            String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(str6, "subFrameRate");
                            if (attributeValue4 != null) {
                                i12 = Integer.parseInt(attributeValue4);
                            }
                            int i13 = zzalpVar7.zzc;
                            String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue(str6, "tickRate");
                            zzalp zzalpVar9 = new zzalp(i11 * f9, i12, attributeValue5 != null ? Integer.parseInt(attributeValue5) : i13);
                            String attributeValue6 = xmlPullParserNewPullParser.getAttributeValue(str6, "cellResolution");
                            if (attributeValue6 == null) {
                                str6 = str6;
                                zzalpVar8 = zzalpVar9;
                                i10 = 15;
                            } else {
                                Matcher matcher6 = zzg.matcher(attributeValue6);
                                if (matcher6.matches()) {
                                    try {
                                        String strGroup = matcher6.group(1);
                                        strGroup.getClass();
                                        int i14 = Integer.parseInt(strGroup);
                                        String strGroup2 = matcher6.group(2);
                                        strGroup2.getClass();
                                        int i15 = Integer.parseInt(strGroup2);
                                        if (i14 == 0) {
                                            i8 = i15;
                                            z = false;
                                        } else if (i15 != 0) {
                                            i8 = i15;
                                            z = true;
                                        } else {
                                            z = false;
                                            i8 = 0;
                                        }
                                        try {
                                            StringBuilder sb = new StringBuilder();
                                            zzalpVar8 = zzalpVar9;
                                            try {
                                                sb.append("Invalid cell resolution ");
                                                sb.append(i14);
                                                sb.append(" ");
                                                sb.append(i8);
                                                zzdd.zze(z, sb.toString());
                                                i10 = i8;
                                            } catch (NumberFormatException unused) {
                                                zzea.zzf("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue6));
                                                i10 = 15;
                                            }
                                        } catch (NumberFormatException unused2) {
                                            zzalpVar8 = zzalpVar9;
                                            zzea.zzf("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue6));
                                            i10 = 15;
                                            strZza12 = zzey.zza(xmlPullParserNewPullParser, "extent");
                                            if (strZza12 == null) {
                                                zzalqVar2 = null;
                                            } else {
                                                matcher5 = zzf.matcher(strZza12);
                                                if (matcher5.matches()) {
                                                    try {
                                                        String strGroup3 = matcher5.group(1);
                                                        strGroup3.getClass();
                                                        int i16 = Integer.parseInt(strGroup3);
                                                        String strGroup4 = matcher5.group(2);
                                                        strGroup4.getClass();
                                                        zzalqVar2 = new zzalq(i16, Integer.parseInt(strGroup4));
                                                    } catch (NumberFormatException unused3) {
                                                        zzea.zzf("TtmlParser", "Ignoring malformed tts extent: ".concat(strZza12));
                                                        zzalqVar2 = null;
                                                    }
                                                } else {
                                                    zzea.zzf("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strZza12));
                                                    zzalqVar2 = null;
                                                }
                                            }
                                            zzalpVar = zzalpVar8;
                                            i3 = i10;
                                            zzalqVar = zzalqVar2;
                                            str2 = "metadata";
                                            if (name.equals("tt")) {
                                                if ("head".equals(name)) {
                                                    while (true) {
                                                        xmlPullParserNewPullParser.next();
                                                        if (zzey.zzc(xmlPullParserNewPullParser, "style")) {
                                                            strZza11 = zzey.zza(xmlPullParserNewPullParser, "style");
                                                            zzaluVarZzf2 = zzf(xmlPullParserNewPullParser, new zzalu());
                                                            if (strZza11 != null) {
                                                                strArrZzg2 = zzg(strZza11);
                                                                i7 = 0;
                                                                for (length = strArrZzg2.length; i7 < length; length = length) {
                                                                    zzaluVarZzf2.zzl((zzalu) map.get(strArrZzg2[i7]));
                                                                    i7++;
                                                                }
                                                            }
                                                            strZzH = zzaluVarZzf2.zzH();
                                                            if (strZzH != null) {
                                                                map.put(strZzH, zzaluVarZzf2);
                                                            }
                                                        } else {
                                                            zzalpVar = zzalpVar;
                                                            if (zzey.zzc(xmlPullParserNewPullParser, "region")) {
                                                                strZza = zzey.zza(xmlPullParserNewPullParser, "id");
                                                                if (strZza != null) {
                                                                    strZza2 = zzey.zza(xmlPullParserNewPullParser, AppMeasurementSdk.ConditionalUserProperty.ORIGIN);
                                                                    if (strZza2 == null) {
                                                                        strZza2 = zzaluVar2.zzI();
                                                                    }
                                                                    if (strZza2 != null) {
                                                                        matcher3 = zzb.matcher(strZza2);
                                                                        matcher4 = zzf.matcher(strZza2);
                                                                        if (matcher3.matches()) {
                                                                            try {
                                                                                String strGroup5 = matcher3.group(1);
                                                                                strGroup5.getClass();
                                                                                f2 = Float.parseFloat(strGroup5) / 100.0f;
                                                                                String strGroup6 = matcher3.group(2);
                                                                                strGroup6.getClass();
                                                                                f7 = Float.parseFloat(strGroup6);
                                                                                f8 = 100.0f;
                                                                                f = f7 / f8;
                                                                                f3 = f2;
                                                                                strZza3 = zzey.zza(xmlPullParserNewPullParser, "extent");
                                                                                if (strZza3 == null) {
                                                                                    strZza3 = zzaluVar.zzF();
                                                                                }
                                                                                if (strZza3 != null) {
                                                                                    matcher = zzb.matcher(strZza3);
                                                                                    str4 = str2;
                                                                                    matcher2 = zzf.matcher(strZza3);
                                                                                    if (matcher.matches()) {
                                                                                        try {
                                                                                            String strGroup7 = matcher.group(1);
                                                                                            strGroup7.getClass();
                                                                                            float f10 = Float.parseFloat(strGroup7) / 100.0f;
                                                                                            String strGroup8 = matcher.group(2);
                                                                                            strGroup8.getClass();
                                                                                            f5 = Float.parseFloat(strGroup8) / 100.0f;
                                                                                            f4 = f10;
                                                                                            strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                            if (strZza4 != null) {
                                                                                                strZza7 = zzfuk.zza(strZza4);
                                                                                                iHashCode2 = strZza7.hashCode();
                                                                                                if (iHashCode2 != -1364013995) {
                                                                                                    if (iHashCode2 != 92734940) {
                                                                                                        b3 = -1;
                                                                                                    } else {
                                                                                                        b3 = 1;
                                                                                                    }
                                                                                                } else if (strZza7.equals("center")) {
                                                                                                    b3 = 0;
                                                                                                } else {
                                                                                                    b3 = -1;
                                                                                                }
                                                                                                if (b3 == 0) {
                                                                                                    f6 = f + (f5 / 2.0f);
                                                                                                    i5 = 1;
                                                                                                } else if (b3 != 1) {
                                                                                                    f6 = f;
                                                                                                    i5 = 0;
                                                                                                } else {
                                                                                                    f6 = f + f5;
                                                                                                    i5 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                f6 = f;
                                                                                                i5 = 0;
                                                                                            }
                                                                                            float f11 = 1.0f / i3;
                                                                                            strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                            if (strZza5 != null) {
                                                                                                strZza6 = zzfuk.zza(strZza5);
                                                                                                iHashCode = strZza6.hashCode();
                                                                                                if (iHashCode != 3694) {
                                                                                                    if (iHashCode != 3553396) {
                                                                                                        if (iHashCode != 3553576) {
                                                                                                            b2 = -1;
                                                                                                        } else {
                                                                                                            b2 = 2;
                                                                                                        }
                                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                                        b2 = 1;
                                                                                                    } else {
                                                                                                        b2 = -1;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tb")) {
                                                                                                    b2 = 0;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                                if (b2 != 0) {
                                                                                                    i6 = 2;
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = Integer.MIN_VALUE;
                                                                                            }
                                                                                            zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f11, i6);
                                                                                        } catch (NumberFormatException unused4) {
                                                                                            zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                                            zzalsVar = null;
                                                                                        }
                                                                                    } else if (!matcher2.matches()) {
                                                                                        zzea.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strZza2)));
                                                                                        zzalsVar = null;
                                                                                    } else if (zzalqVar == null) {
                                                                                        zzea.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strZza2)));
                                                                                        zzalsVar = null;
                                                                                    } else {
                                                                                        try {
                                                                                            String strGroup9 = matcher2.group(1);
                                                                                            strGroup9.getClass();
                                                                                            int i17 = Integer.parseInt(strGroup9);
                                                                                            String strGroup10 = matcher2.group(2);
                                                                                            strGroup10.getClass();
                                                                                            int i18 = Integer.parseInt(strGroup10);
                                                                                            float f12 = i17 / zzalqVar.zza;
                                                                                            f5 = i18 / zzalqVar.zzb;
                                                                                            f4 = f12;
                                                                                            strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                            if (strZza4 != null) {
                                                                                                strZza7 = zzfuk.zza(strZza4);
                                                                                                iHashCode2 = strZza7.hashCode();
                                                                                                if (iHashCode2 != -1364013995) {
                                                                                                    if (iHashCode2 != 92734940) {
                                                                                                        b3 = -1;
                                                                                                    } else {
                                                                                                        b3 = 1;
                                                                                                    }
                                                                                                } else if (strZza7.equals("center")) {
                                                                                                    b3 = 0;
                                                                                                } else {
                                                                                                    b3 = -1;
                                                                                                }
                                                                                                if (b3 == 0) {
                                                                                                    f6 = f + (f5 / 2.0f);
                                                                                                    i5 = 1;
                                                                                                } else if (b3 != 1) {
                                                                                                    f6 = f;
                                                                                                    i5 = 0;
                                                                                                } else {
                                                                                                    f6 = f + f5;
                                                                                                    i5 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                f6 = f;
                                                                                                i5 = 0;
                                                                                            }
                                                                                            float f13 = 1.0f / i3;
                                                                                            strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                            if (strZza5 != null) {
                                                                                                strZza6 = zzfuk.zza(strZza5);
                                                                                                iHashCode = strZza6.hashCode();
                                                                                                if (iHashCode != 3694) {
                                                                                                    if (iHashCode != 3553396) {
                                                                                                        if (iHashCode != 3553576) {
                                                                                                            b2 = -1;
                                                                                                        } else {
                                                                                                            b2 = 2;
                                                                                                        }
                                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                                        b2 = 1;
                                                                                                    } else {
                                                                                                        b2 = -1;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tb")) {
                                                                                                    b2 = 0;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                                if (b2 != 0) {
                                                                                                    i6 = 2;
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = Integer.MIN_VALUE;
                                                                                            }
                                                                                            zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f13, i6);
                                                                                        } catch (NumberFormatException unused5) {
                                                                                            zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                                            zzalsVar = null;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    str4 = str2;
                                                                                    f4 = 1.0f;
                                                                                    f5 = 1.0f;
                                                                                    strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                    if (strZza4 != null) {
                                                                                        strZza7 = zzfuk.zza(strZza4);
                                                                                        iHashCode2 = strZza7.hashCode();
                                                                                        if (iHashCode2 != -1364013995) {
                                                                                            if (iHashCode2 != 92734940) {
                                                                                                b3 = -1;
                                                                                            } else {
                                                                                                b3 = 1;
                                                                                            }
                                                                                        } else if (strZza7.equals("center")) {
                                                                                            b3 = 0;
                                                                                        } else {
                                                                                            b3 = -1;
                                                                                        }
                                                                                        if (b3 == 0) {
                                                                                            f6 = f + (f5 / 2.0f);
                                                                                            i5 = 1;
                                                                                        } else if (b3 != 1) {
                                                                                            f6 = f;
                                                                                            i5 = 0;
                                                                                        } else {
                                                                                            f6 = f + f5;
                                                                                            i5 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        f6 = f;
                                                                                        i5 = 0;
                                                                                    }
                                                                                    float f14 = 1.0f / i3;
                                                                                    strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                    if (strZza5 != null) {
                                                                                        strZza6 = zzfuk.zza(strZza5);
                                                                                        iHashCode = strZza6.hashCode();
                                                                                        if (iHashCode != 3694) {
                                                                                            if (iHashCode != 3553396) {
                                                                                                if (iHashCode != 3553576) {
                                                                                                    b2 = -1;
                                                                                                } else {
                                                                                                    b2 = 2;
                                                                                                }
                                                                                            } else if (strZza6.equals("tblr")) {
                                                                                                b2 = 1;
                                                                                            } else {
                                                                                                b2 = -1;
                                                                                            }
                                                                                        } else if (strZza6.equals("tb")) {
                                                                                            b2 = 0;
                                                                                        } else {
                                                                                            b2 = -1;
                                                                                        }
                                                                                        if (b2 != 0) {
                                                                                            i6 = 2;
                                                                                        } else {
                                                                                            i6 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = Integer.MIN_VALUE;
                                                                                    }
                                                                                    zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f14, i6);
                                                                                }
                                                                            } catch (NumberFormatException unused6) {
                                                                                zzea.zzf("TtmlParser", "Ignoring region with malformed origin: ".concat(strZza2));
                                                                                str4 = str2;
                                                                            }
                                                                        } else if (!matcher4.matches()) {
                                                                            zzea.zzf("TtmlParser", "Ignoring region with unsupported origin: ".concat(strZza2));
                                                                            str4 = str2;
                                                                            zzalsVar = null;
                                                                        } else if (zzalqVar == null) {
                                                                            zzea.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZza2));
                                                                            str4 = str2;
                                                                            zzalsVar = null;
                                                                        } else {
                                                                            try {
                                                                                String strGroup11 = matcher4.group(1);
                                                                                strGroup11.getClass();
                                                                                int i19 = Integer.parseInt(strGroup11);
                                                                                String strGroup12 = matcher4.group(2);
                                                                                strGroup12.getClass();
                                                                                int i20 = Integer.parseInt(strGroup12);
                                                                                f2 = i19 / zzalqVar.zza;
                                                                                f7 = i20;
                                                                                f8 = zzalqVar.zzb;
                                                                                f = f7 / f8;
                                                                                f3 = f2;
                                                                                strZza3 = zzey.zza(xmlPullParserNewPullParser, "extent");
                                                                                if (strZza3 == null) {
                                                                                    strZza3 = zzaluVar.zzF();
                                                                                }
                                                                                if (strZza3 != null) {
                                                                                    matcher = zzb.matcher(strZza3);
                                                                                    str4 = str2;
                                                                                    matcher2 = zzf.matcher(strZza3);
                                                                                    if (matcher.matches()) {
                                                                                        try {
                                                                                            String strGroup13 = matcher.group(1);
                                                                                            strGroup13.getClass();
                                                                                            float f15 = Float.parseFloat(strGroup13) / 100.0f;
                                                                                            String strGroup14 = matcher.group(2);
                                                                                            strGroup14.getClass();
                                                                                            f5 = Float.parseFloat(strGroup14) / 100.0f;
                                                                                            f4 = f15;
                                                                                            strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                            if (strZza4 != null) {
                                                                                                strZza7 = zzfuk.zza(strZza4);
                                                                                                iHashCode2 = strZza7.hashCode();
                                                                                                if (iHashCode2 != -1364013995) {
                                                                                                    if (iHashCode2 != 92734940) {
                                                                                                        b3 = -1;
                                                                                                    } else {
                                                                                                        b3 = 1;
                                                                                                    }
                                                                                                } else if (strZza7.equals("center")) {
                                                                                                    b3 = 0;
                                                                                                } else {
                                                                                                    b3 = -1;
                                                                                                }
                                                                                                if (b3 == 0) {
                                                                                                    f6 = f + (f5 / 2.0f);
                                                                                                    i5 = 1;
                                                                                                } else if (b3 != 1) {
                                                                                                    f6 = f;
                                                                                                    i5 = 0;
                                                                                                } else {
                                                                                                    f6 = f + f5;
                                                                                                    i5 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                f6 = f;
                                                                                                i5 = 0;
                                                                                            }
                                                                                            float f16 = 1.0f / i3;
                                                                                            strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                            if (strZza5 != null) {
                                                                                                strZza6 = zzfuk.zza(strZza5);
                                                                                                iHashCode = strZza6.hashCode();
                                                                                                if (iHashCode != 3694) {
                                                                                                    if (iHashCode != 3553396) {
                                                                                                        if (iHashCode != 3553576) {
                                                                                                            b2 = -1;
                                                                                                        } else {
                                                                                                            b2 = 2;
                                                                                                        }
                                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                                        b2 = 1;
                                                                                                    } else {
                                                                                                        b2 = -1;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tb")) {
                                                                                                    b2 = 0;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                                if (b2 != 0) {
                                                                                                    i6 = 2;
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = Integer.MIN_VALUE;
                                                                                            }
                                                                                            zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f16, i6);
                                                                                        } catch (NumberFormatException unused7) {
                                                                                            zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                                            zzalsVar = null;
                                                                                        }
                                                                                    } else if (!matcher2.matches()) {
                                                                                        zzea.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strZza2)));
                                                                                        zzalsVar = null;
                                                                                    } else if (zzalqVar == null) {
                                                                                        zzea.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strZza2)));
                                                                                        zzalsVar = null;
                                                                                    } else {
                                                                                        try {
                                                                                            String strGroup15 = matcher2.group(1);
                                                                                            strGroup15.getClass();
                                                                                            int i110 = Integer.parseInt(strGroup15);
                                                                                            String strGroup16 = matcher2.group(2);
                                                                                            strGroup16.getClass();
                                                                                            int i111 = Integer.parseInt(strGroup16);
                                                                                            float f17 = i110 / zzalqVar.zza;
                                                                                            f5 = i111 / zzalqVar.zzb;
                                                                                            f4 = f17;
                                                                                            strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                            if (strZza4 != null) {
                                                                                                strZza7 = zzfuk.zza(strZza4);
                                                                                                iHashCode2 = strZza7.hashCode();
                                                                                                if (iHashCode2 != -1364013995) {
                                                                                                    if (iHashCode2 != 92734940) {
                                                                                                        b3 = -1;
                                                                                                    } else {
                                                                                                        b3 = 1;
                                                                                                    }
                                                                                                } else if (strZza7.equals("center")) {
                                                                                                    b3 = 0;
                                                                                                } else {
                                                                                                    b3 = -1;
                                                                                                }
                                                                                                if (b3 == 0) {
                                                                                                    f6 = f + (f5 / 2.0f);
                                                                                                    i5 = 1;
                                                                                                } else if (b3 != 1) {
                                                                                                    f6 = f;
                                                                                                    i5 = 0;
                                                                                                } else {
                                                                                                    f6 = f + f5;
                                                                                                    i5 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                f6 = f;
                                                                                                i5 = 0;
                                                                                            }
                                                                                            float f18 = 1.0f / i3;
                                                                                            strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                            if (strZza5 != null) {
                                                                                                strZza6 = zzfuk.zza(strZza5);
                                                                                                iHashCode = strZza6.hashCode();
                                                                                                if (iHashCode != 3694) {
                                                                                                    if (iHashCode != 3553396) {
                                                                                                        if (iHashCode != 3553576) {
                                                                                                            b2 = -1;
                                                                                                        } else {
                                                                                                            b2 = 2;
                                                                                                        }
                                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                                        b2 = 1;
                                                                                                    } else {
                                                                                                        b2 = -1;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tb")) {
                                                                                                    b2 = 0;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                                if (b2 != 0) {
                                                                                                    i6 = 2;
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = Integer.MIN_VALUE;
                                                                                            }
                                                                                            zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f18, i6);
                                                                                        } catch (NumberFormatException unused8) {
                                                                                            zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                                            zzalsVar = null;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    str4 = str2;
                                                                                    f4 = 1.0f;
                                                                                    f5 = 1.0f;
                                                                                    strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                    if (strZza4 != null) {
                                                                                        strZza7 = zzfuk.zza(strZza4);
                                                                                        iHashCode2 = strZza7.hashCode();
                                                                                        if (iHashCode2 != -1364013995) {
                                                                                            if (iHashCode2 != 92734940) {
                                                                                                b3 = -1;
                                                                                            } else {
                                                                                                b3 = 1;
                                                                                            }
                                                                                        } else if (strZza7.equals("center")) {
                                                                                            b3 = 0;
                                                                                        } else {
                                                                                            b3 = -1;
                                                                                        }
                                                                                        if (b3 == 0) {
                                                                                            f6 = f + (f5 / 2.0f);
                                                                                            i5 = 1;
                                                                                        } else if (b3 != 1) {
                                                                                            f6 = f;
                                                                                            i5 = 0;
                                                                                        } else {
                                                                                            f6 = f + f5;
                                                                                            i5 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        f6 = f;
                                                                                        i5 = 0;
                                                                                    }
                                                                                    float f19 = 1.0f / i3;
                                                                                    strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                    if (strZza5 != null) {
                                                                                        strZza6 = zzfuk.zza(strZza5);
                                                                                        iHashCode = strZza6.hashCode();
                                                                                        if (iHashCode != 3694) {
                                                                                            if (iHashCode != 3553396) {
                                                                                                if (iHashCode != 3553576) {
                                                                                                    b2 = -1;
                                                                                                } else {
                                                                                                    b2 = 2;
                                                                                                }
                                                                                            } else if (strZza6.equals("tblr")) {
                                                                                                b2 = 1;
                                                                                            } else {
                                                                                                b2 = -1;
                                                                                            }
                                                                                        } else if (strZza6.equals("tb")) {
                                                                                            b2 = 0;
                                                                                        } else {
                                                                                            b2 = -1;
                                                                                        }
                                                                                        if (b2 != 0) {
                                                                                            i6 = 2;
                                                                                        } else {
                                                                                            i6 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = Integer.MIN_VALUE;
                                                                                    }
                                                                                    zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f19, i6);
                                                                                }
                                                                            } catch (NumberFormatException unused9) {
                                                                                zzea.zzf("TtmlParser", "Ignoring region with malformed origin: ".concat(strZza2));
                                                                                str4 = str2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        f = 0.0f;
                                                                        f2 = 0.0f;
                                                                        f3 = f2;
                                                                        strZza3 = zzey.zza(xmlPullParserNewPullParser, "extent");
                                                                        if (strZza3 == null) {
                                                                            strZza3 = zzaluVar.zzF();
                                                                        }
                                                                        if (strZza3 != null) {
                                                                            matcher = zzb.matcher(strZza3);
                                                                            str4 = str2;
                                                                            matcher2 = zzf.matcher(strZza3);
                                                                            if (matcher.matches()) {
                                                                                try {
                                                                                    String strGroup17 = matcher.group(1);
                                                                                    strGroup17.getClass();
                                                                                    float f110 = Float.parseFloat(strGroup17) / 100.0f;
                                                                                    String strGroup18 = matcher.group(2);
                                                                                    strGroup18.getClass();
                                                                                    f5 = Float.parseFloat(strGroup18) / 100.0f;
                                                                                    f4 = f110;
                                                                                    strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                    if (strZza4 != null) {
                                                                                        strZza7 = zzfuk.zza(strZza4);
                                                                                        iHashCode2 = strZza7.hashCode();
                                                                                        if (iHashCode2 != -1364013995) {
                                                                                            if (iHashCode2 != 92734940) {
                                                                                                b3 = -1;
                                                                                            } else {
                                                                                                b3 = 1;
                                                                                            }
                                                                                        } else if (strZza7.equals("center")) {
                                                                                            b3 = 0;
                                                                                        } else {
                                                                                            b3 = -1;
                                                                                        }
                                                                                        if (b3 == 0) {
                                                                                            f6 = f + (f5 / 2.0f);
                                                                                            i5 = 1;
                                                                                        } else if (b3 != 1) {
                                                                                            f6 = f;
                                                                                            i5 = 0;
                                                                                        } else {
                                                                                            f6 = f + f5;
                                                                                            i5 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        f6 = f;
                                                                                        i5 = 0;
                                                                                    }
                                                                                    float f111 = 1.0f / i3;
                                                                                    strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                    if (strZza5 != null) {
                                                                                        strZza6 = zzfuk.zza(strZza5);
                                                                                        iHashCode = strZza6.hashCode();
                                                                                        if (iHashCode != 3694) {
                                                                                            if (iHashCode != 3553396) {
                                                                                                if (iHashCode != 3553576) {
                                                                                                    b2 = -1;
                                                                                                } else {
                                                                                                    b2 = 2;
                                                                                                }
                                                                                            } else if (strZza6.equals("tblr")) {
                                                                                                b2 = 1;
                                                                                            } else {
                                                                                                b2 = -1;
                                                                                            }
                                                                                        } else if (strZza6.equals("tb")) {
                                                                                            b2 = 0;
                                                                                        } else {
                                                                                            b2 = -1;
                                                                                        }
                                                                                        if (b2 != 0) {
                                                                                            i6 = 2;
                                                                                        } else {
                                                                                            i6 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = Integer.MIN_VALUE;
                                                                                    }
                                                                                    zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f111, i6);
                                                                                } catch (NumberFormatException unused10) {
                                                                                    zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                                    zzalsVar = null;
                                                                                }
                                                                            } else if (!matcher2.matches()) {
                                                                                zzea.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strZza2)));
                                                                                zzalsVar = null;
                                                                            } else if (zzalqVar == null) {
                                                                                zzea.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strZza2)));
                                                                                zzalsVar = null;
                                                                            } else {
                                                                                try {
                                                                                    String strGroup19 = matcher2.group(1);
                                                                                    strGroup19.getClass();
                                                                                    int i112 = Integer.parseInt(strGroup19);
                                                                                    String strGroup110 = matcher2.group(2);
                                                                                    strGroup110.getClass();
                                                                                    int i113 = Integer.parseInt(strGroup110);
                                                                                    float f112 = i112 / zzalqVar.zza;
                                                                                    f5 = i113 / zzalqVar.zzb;
                                                                                    f4 = f112;
                                                                                    strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                    if (strZza4 != null) {
                                                                                        strZza7 = zzfuk.zza(strZza4);
                                                                                        iHashCode2 = strZza7.hashCode();
                                                                                        if (iHashCode2 != -1364013995) {
                                                                                            if (iHashCode2 != 92734940) {
                                                                                                b3 = -1;
                                                                                            } else {
                                                                                                b3 = 1;
                                                                                            }
                                                                                        } else if (strZza7.equals("center")) {
                                                                                            b3 = 0;
                                                                                        } else {
                                                                                            b3 = -1;
                                                                                        }
                                                                                        if (b3 == 0) {
                                                                                            f6 = f + (f5 / 2.0f);
                                                                                            i5 = 1;
                                                                                        } else if (b3 != 1) {
                                                                                            f6 = f;
                                                                                            i5 = 0;
                                                                                        } else {
                                                                                            f6 = f + f5;
                                                                                            i5 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        f6 = f;
                                                                                        i5 = 0;
                                                                                    }
                                                                                    float f113 = 1.0f / i3;
                                                                                    strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                    if (strZza5 != null) {
                                                                                        strZza6 = zzfuk.zza(strZza5);
                                                                                        iHashCode = strZza6.hashCode();
                                                                                        if (iHashCode != 3694) {
                                                                                            if (iHashCode != 3553396) {
                                                                                                if (iHashCode != 3553576) {
                                                                                                    b2 = -1;
                                                                                                } else {
                                                                                                    b2 = 2;
                                                                                                }
                                                                                            } else if (strZza6.equals("tblr")) {
                                                                                                b2 = 1;
                                                                                            } else {
                                                                                                b2 = -1;
                                                                                            }
                                                                                        } else if (strZza6.equals("tb")) {
                                                                                            b2 = 0;
                                                                                        } else {
                                                                                            b2 = -1;
                                                                                        }
                                                                                        if (b2 != 0) {
                                                                                            i6 = 2;
                                                                                        } else {
                                                                                            i6 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = Integer.MIN_VALUE;
                                                                                    }
                                                                                    zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f113, i6);
                                                                                } catch (NumberFormatException unused11) {
                                                                                    zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                                    zzalsVar = null;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            str4 = str2;
                                                                            f4 = 1.0f;
                                                                            f5 = 1.0f;
                                                                            strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                            if (strZza4 != null) {
                                                                                strZza7 = zzfuk.zza(strZza4);
                                                                                iHashCode2 = strZza7.hashCode();
                                                                                if (iHashCode2 != -1364013995) {
                                                                                    if (iHashCode2 != 92734940) {
                                                                                        b3 = -1;
                                                                                    } else {
                                                                                        b3 = 1;
                                                                                    }
                                                                                } else if (strZza7.equals("center")) {
                                                                                    b3 = 0;
                                                                                } else {
                                                                                    b3 = -1;
                                                                                }
                                                                                if (b3 == 0) {
                                                                                    f6 = f + (f5 / 2.0f);
                                                                                    i5 = 1;
                                                                                } else if (b3 != 1) {
                                                                                    f6 = f;
                                                                                    i5 = 0;
                                                                                } else {
                                                                                    f6 = f + f5;
                                                                                    i5 = 2;
                                                                                }
                                                                            } else {
                                                                                f6 = f;
                                                                                i5 = 0;
                                                                            }
                                                                            float f114 = 1.0f / i3;
                                                                            strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                            if (strZza5 != null) {
                                                                                strZza6 = zzfuk.zza(strZza5);
                                                                                iHashCode = strZza6.hashCode();
                                                                                if (iHashCode != 3694) {
                                                                                    if (iHashCode != 3553396) {
                                                                                        if (iHashCode != 3553576) {
                                                                                            b2 = -1;
                                                                                        } else {
                                                                                            b2 = 2;
                                                                                        }
                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                        b2 = 1;
                                                                                    } else {
                                                                                        b2 = -1;
                                                                                    }
                                                                                } else if (strZza6.equals("tb")) {
                                                                                    b2 = 0;
                                                                                } else {
                                                                                    b2 = -1;
                                                                                }
                                                                                if (b2 != 0) {
                                                                                    i6 = 2;
                                                                                } else {
                                                                                    i6 = 2;
                                                                                }
                                                                            } else {
                                                                                i6 = Integer.MIN_VALUE;
                                                                            }
                                                                            zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f114, i6);
                                                                        }
                                                                    }
                                                                } else {
                                                                    str4 = str2;
                                                                    zzalsVar = null;
                                                                }
                                                                if (zzalsVar != null) {
                                                                    map2.put(zzalsVar.zza, zzalsVar);
                                                                }
                                                            } else if (zzey.zzc(xmlPullParserNewPullParser, str2)) {
                                                                do {
                                                                    xmlPullParserNewPullParser.next();
                                                                    if (zzey.zzc(xmlPullParserNewPullParser, "image")) {
                                                                        map3.put(strZza10, xmlPullParserNewPullParser.nextText());
                                                                    }
                                                                } while (!zzey.zzb(xmlPullParserNewPullParser, str2));
                                                            }
                                                            if (zzey.zzb(xmlPullParserNewPullParser, "head")) {
                                                                zzalpVar3 = zzalpVar;
                                                                arrayDeque = arrayDeque2;
                                                            } else {
                                                                zzalpVar = zzalpVar;
                                                                str2 = str4;
                                                            }
                                                        }
                                                        str4 = str2;
                                                        if (zzey.zzb(xmlPullParserNewPullParser, "head")) {
                                                            zzalpVar3 = zzalpVar;
                                                            arrayDeque = arrayDeque2;
                                                        } else {
                                                            zzalpVar = zzalpVar;
                                                            str2 = str4;
                                                        }
                                                    }
                                                } else {
                                                    zzalpVar2 = zzalpVar;
                                                    try {
                                                        attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                                        zzalpVar4 = null;
                                                        zzaluVarZzf = zzf(xmlPullParserNewPullParser, null);
                                                        strArr = null;
                                                        strSubstring = null;
                                                        str3 = str;
                                                        i4 = 0;
                                                        jZzc = -9223372036854775807L;
                                                        jZzc2 = -9223372036854775807L;
                                                        jZzc3 = -9223372036854775807L;
                                                        while (i4 < attributeCount) {
                                                            try {
                                                                try {
                                                                    attributeName = xmlPullParserNewPullParser.getAttributeName(i4);
                                                                    attributeValue = xmlPullParserNewPullParser.getAttributeValue(i4);
                                                                    int i21 = attributeCount;
                                                                    switch (attributeName.hashCode()) {
                                                                        case -934795532:
                                                                            if (attributeName.equals("region")) {
                                                                                b = 4;
                                                                            } else {
                                                                                b = -1;
                                                                            }
                                                                            break;
                                                                        case 99841:
                                                                            if (attributeName.equals("dur")) {
                                                                                b = 2;
                                                                            } else {
                                                                                b = -1;
                                                                            }
                                                                            break;
                                                                        case 100571:
                                                                            if (attributeName.equals("end")) {
                                                                                b = 1;
                                                                            } else {
                                                                                b = -1;
                                                                            }
                                                                            break;
                                                                        case 93616297:
                                                                            if (attributeName.equals("begin")) {
                                                                                b = 0;
                                                                            } else {
                                                                                b = -1;
                                                                            }
                                                                            break;
                                                                        case 109780401:
                                                                            if (attributeName.equals("style")) {
                                                                                b = 3;
                                                                            } else {
                                                                                b = -1;
                                                                            }
                                                                            break;
                                                                        case 1292595405:
                                                                            if (attributeName.equals("backgroundImage")) {
                                                                                b = 5;
                                                                            } else {
                                                                                b = -1;
                                                                            }
                                                                            break;
                                                                        default:
                                                                            b = -1;
                                                                            break;
                                                                    }
                                                                    if (b == 0) {
                                                                        zzalpVar6 = zzalpVar2;
                                                                        jZzc2 = zzc(attributeValue, zzalpVar6);
                                                                    } else if (b == 1) {
                                                                        zzalpVar6 = zzalpVar2;
                                                                        jZzc = zzc(attributeValue, zzalpVar6);
                                                                    } else if (b != 2) {
                                                                        if (b == 3) {
                                                                            strArrZzg = zzg(attributeValue);
                                                                            if (strArrZzg.length > 0) {
                                                                                strArr = strArrZzg;
                                                                            }
                                                                        } else if (b != 4) {
                                                                            if (b != 5) {
                                                                                strSubstring = attributeValue.substring(1);
                                                                            }
                                                                        } else if (map2.containsKey(attributeValue)) {
                                                                            str3 = attributeValue;
                                                                        }
                                                                        zzalpVar6 = zzalpVar2;
                                                                    } else {
                                                                        zzalpVar6 = zzalpVar2;
                                                                        jZzc3 = zzc(attributeValue, zzalpVar6);
                                                                    }
                                                                    i4++;
                                                                    zzalpVar2 = zzalpVar6;
                                                                    attributeCount = i21;
                                                                    zzalpVar4 = null;
                                                                } catch (zzakn e2) {
                                                                    zzaknVar = e2;
                                                                    zzalpVar3 = zzalpVar2;
                                                                    arrayDeque = arrayDeque2;
                                                                    zzea.zzg("TtmlParser", "Suppressing parser error", zzaknVar);
                                                                    zzalpVar8 = zzalpVar3;
                                                                    i9 = 1;
                                                                    xmlPullParserNewPullParser.next();
                                                                    eventType = xmlPullParserNewPullParser.getEventType();
                                                                    arrayDeque2 = arrayDeque;
                                                                    str5 = str;
                                                                    zzalpVar7 = zzalpVar7;
                                                                    str6 = str6;
                                                                }
                                                            } catch (zzakn e3) {
                                                                zzaknVar = e3;
                                                                zzalpVar3 = zzalpVar4;
                                                            }
                                                        }
                                                        zzalpVar5 = zzalpVar2;
                                                        if (zzaloVar2 != null) {
                                                            j5 = zzaloVar2.zzd;
                                                            if (j5 != -9223372036854775807L) {
                                                                if (jZzc2 != -9223372036854775807L) {
                                                                    j = jZzc2 + j5;
                                                                } else {
                                                                    j = -9223372036854775807L;
                                                                }
                                                                if (jZzc != -9223372036854775807L) {
                                                                    jZzc += j5;
                                                                    zzaloVar = zzaloVar2;
                                                                    j2 = -9223372036854775807L;
                                                                } else {
                                                                    zzaloVar = zzaloVar2;
                                                                    j2 = -9223372036854775807L;
                                                                    jZzc = -9223372036854775807L;
                                                                }
                                                            } else {
                                                                zzaloVar = zzaloVar2;
                                                                j = jZzc2;
                                                                j2 = -9223372036854775807L;
                                                            }
                                                        } else {
                                                            j = jZzc2;
                                                            zzaloVar = null;
                                                            j2 = -9223372036854775807L;
                                                        }
                                                        if (jZzc != j2) {
                                                            zzalpVar3 = zzalpVar5;
                                                            j3 = jZzc;
                                                        } else if (jZzc3 != j2) {
                                                            zzalpVar3 = zzalpVar5;
                                                            j3 = j + jZzc3;
                                                        } else if (zzaloVar != null) {
                                                            zzalpVar3 = zzalpVar5;
                                                            try {
                                                                j4 = zzaloVar.zze;
                                                                if (j4 != j2) {
                                                                    j3 = j4;
                                                                } else {
                                                                    j3 = j2;
                                                                }
                                                            } catch (zzakn e4) {
                                                                zzaknVar = e4;
                                                                arrayDeque = arrayDeque2;
                                                                zzea.zzg("TtmlParser", "Suppressing parser error", zzaknVar);
                                                                zzalpVar8 = zzalpVar3;
                                                                i9 = 1;
                                                            }
                                                        } else {
                                                            zzalpVar3 = zzalpVar5;
                                                            j3 = j2;
                                                        }
                                                        try {
                                                            zzaloVarZzb = zzalo.zzb(xmlPullParserNewPullParser.getName(), j, j3, zzaluVarZzf, strArr, str3, strSubstring, zzaloVar);
                                                            arrayDeque = arrayDeque2;
                                                            try {
                                                                arrayDeque.push(zzaloVarZzb);
                                                                if (zzaloVar2 != null) {
                                                                    zzaloVar2.zzf(zzaloVarZzb);
                                                                }
                                                            } catch (zzakn e5) {
                                                                e = e5;
                                                                zzaknVar = e;
                                                                zzea.zzg("TtmlParser", "Suppressing parser error", zzaknVar);
                                                                zzalpVar8 = zzalpVar3;
                                                                i9 = 1;
                                                            }
                                                        } catch (zzakn e6) {
                                                            e = e6;
                                                            arrayDeque = arrayDeque2;
                                                            zzaknVar = e;
                                                            zzea.zzg("TtmlParser", "Suppressing parser error", zzaknVar);
                                                            zzalpVar8 = zzalpVar3;
                                                            i9 = 1;
                                                            xmlPullParserNewPullParser.next();
                                                            eventType = xmlPullParserNewPullParser.getEventType();
                                                            arrayDeque2 = arrayDeque;
                                                            str5 = str;
                                                            zzalpVar7 = zzalpVar7;
                                                            str6 = str6;
                                                        }
                                                    } catch (zzakn e7) {
                                                        e = e7;
                                                        zzalpVar3 = zzalpVar2;
                                                    }
                                                }
                                                i10 = i3;
                                                zzalqVar2 = zzalqVar;
                                                zzalpVar8 = zzalpVar3;
                                                zzalvVar = zzalvVar;
                                                i9 = i9;
                                            } else {
                                                if ("head".equals(name)) {
                                                    while (true) {
                                                        xmlPullParserNewPullParser.next();
                                                        if (zzey.zzc(xmlPullParserNewPullParser, "style")) {
                                                            strZza11 = zzey.zza(xmlPullParserNewPullParser, "style");
                                                            zzaluVarZzf2 = zzf(xmlPullParserNewPullParser, new zzalu());
                                                            if (strZza11 != null) {
                                                                strArrZzg2 = zzg(strZza11);
                                                                i7 = 0;
                                                                while (i7 < length) {
                                                                    zzaluVarZzf2.zzl((zzalu) map.get(strArrZzg2[i7]));
                                                                    i7++;
                                                                }
                                                            }
                                                            strZzH = zzaluVarZzf2.zzH();
                                                            if (strZzH != null) {
                                                                map.put(strZzH, zzaluVarZzf2);
                                                            }
                                                        } else {
                                                            zzalpVar = zzalpVar;
                                                            if (zzey.zzc(xmlPullParserNewPullParser, "region")) {
                                                                strZza = zzey.zza(xmlPullParserNewPullParser, "id");
                                                                if (strZza != null) {
                                                                    strZza2 = zzey.zza(xmlPullParserNewPullParser, AppMeasurementSdk.ConditionalUserProperty.ORIGIN);
                                                                    if (strZza2 == null) {
                                                                        strZza2 = zzaluVar2.zzI();
                                                                    }
                                                                    if (strZza2 != null) {
                                                                        matcher3 = zzb.matcher(strZza2);
                                                                        matcher4 = zzf.matcher(strZza2);
                                                                        if (matcher3.matches()) {
                                                                            try {
                                                                                String strGroup20 = matcher3.group(1);
                                                                                strGroup20.getClass();
                                                                                f2 = Float.parseFloat(strGroup20) / 100.0f;
                                                                                String strGroup21 = matcher3.group(2);
                                                                                strGroup21.getClass();
                                                                                f7 = Float.parseFloat(strGroup21);
                                                                                f8 = 100.0f;
                                                                                f = f7 / f8;
                                                                                f3 = f2;
                                                                                strZza3 = zzey.zza(xmlPullParserNewPullParser, "extent");
                                                                                if (strZza3 == null) {
                                                                                    strZza3 = zzaluVar.zzF();
                                                                                }
                                                                                if (strZza3 != null) {
                                                                                    matcher = zzb.matcher(strZza3);
                                                                                    str4 = str2;
                                                                                    matcher2 = zzf.matcher(strZza3);
                                                                                    if (matcher.matches()) {
                                                                                        try {
                                                                                            String strGroup111 = matcher.group(1);
                                                                                            strGroup111.getClass();
                                                                                            float f115 = Float.parseFloat(strGroup111) / 100.0f;
                                                                                            String strGroup112 = matcher.group(2);
                                                                                            strGroup112.getClass();
                                                                                            f5 = Float.parseFloat(strGroup112) / 100.0f;
                                                                                            f4 = f115;
                                                                                            strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                            if (strZza4 != null) {
                                                                                                strZza7 = zzfuk.zza(strZza4);
                                                                                                iHashCode2 = strZza7.hashCode();
                                                                                                if (iHashCode2 != -1364013995) {
                                                                                                    if (iHashCode2 != 92734940) {
                                                                                                        b3 = -1;
                                                                                                    } else {
                                                                                                        b3 = 1;
                                                                                                    }
                                                                                                } else if (strZza7.equals("center")) {
                                                                                                    b3 = 0;
                                                                                                } else {
                                                                                                    b3 = -1;
                                                                                                }
                                                                                                if (b3 == 0) {
                                                                                                    f6 = f + (f5 / 2.0f);
                                                                                                    i5 = 1;
                                                                                                } else if (b3 != 1) {
                                                                                                    f6 = f;
                                                                                                    i5 = 0;
                                                                                                } else {
                                                                                                    f6 = f + f5;
                                                                                                    i5 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                f6 = f;
                                                                                                i5 = 0;
                                                                                            }
                                                                                            float f116 = 1.0f / i3;
                                                                                            strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                            if (strZza5 != null) {
                                                                                                strZza6 = zzfuk.zza(strZza5);
                                                                                                iHashCode = strZza6.hashCode();
                                                                                                if (iHashCode != 3694) {
                                                                                                    if (iHashCode != 3553396) {
                                                                                                        if (iHashCode != 3553576) {
                                                                                                            b2 = -1;
                                                                                                        } else {
                                                                                                            b2 = 2;
                                                                                                        }
                                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                                        b2 = 1;
                                                                                                    } else {
                                                                                                        b2 = -1;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tb")) {
                                                                                                    b2 = 0;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                                if (b2 != 0) {
                                                                                                    i6 = 2;
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = Integer.MIN_VALUE;
                                                                                            }
                                                                                            zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f116, i6);
                                                                                        } catch (NumberFormatException unused12) {
                                                                                            zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                                            zzalsVar = null;
                                                                                        }
                                                                                    } else if (!matcher2.matches()) {
                                                                                        zzea.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strZza2)));
                                                                                        zzalsVar = null;
                                                                                    } else if (zzalqVar == null) {
                                                                                        zzea.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strZza2)));
                                                                                        zzalsVar = null;
                                                                                    } else {
                                                                                        try {
                                                                                            String strGroup113 = matcher2.group(1);
                                                                                            strGroup113.getClass();
                                                                                            int i114 = Integer.parseInt(strGroup113);
                                                                                            String strGroup114 = matcher2.group(2);
                                                                                            strGroup114.getClass();
                                                                                            int i115 = Integer.parseInt(strGroup114);
                                                                                            float f117 = i114 / zzalqVar.zza;
                                                                                            f5 = i115 / zzalqVar.zzb;
                                                                                            f4 = f117;
                                                                                            strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                            if (strZza4 != null) {
                                                                                                strZza7 = zzfuk.zza(strZza4);
                                                                                                iHashCode2 = strZza7.hashCode();
                                                                                                if (iHashCode2 != -1364013995) {
                                                                                                    if (iHashCode2 != 92734940) {
                                                                                                        b3 = -1;
                                                                                                    } else {
                                                                                                        b3 = 1;
                                                                                                    }
                                                                                                } else if (strZza7.equals("center")) {
                                                                                                    b3 = 0;
                                                                                                } else {
                                                                                                    b3 = -1;
                                                                                                }
                                                                                                if (b3 == 0) {
                                                                                                    f6 = f + (f5 / 2.0f);
                                                                                                    i5 = 1;
                                                                                                } else if (b3 != 1) {
                                                                                                    f6 = f;
                                                                                                    i5 = 0;
                                                                                                } else {
                                                                                                    f6 = f + f5;
                                                                                                    i5 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                f6 = f;
                                                                                                i5 = 0;
                                                                                            }
                                                                                            float f118 = 1.0f / i3;
                                                                                            strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                            if (strZza5 != null) {
                                                                                                strZza6 = zzfuk.zza(strZza5);
                                                                                                iHashCode = strZza6.hashCode();
                                                                                                if (iHashCode != 3694) {
                                                                                                    if (iHashCode != 3553396) {
                                                                                                        if (iHashCode != 3553576) {
                                                                                                            b2 = -1;
                                                                                                        } else {
                                                                                                            b2 = 2;
                                                                                                        }
                                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                                        b2 = 1;
                                                                                                    } else {
                                                                                                        b2 = -1;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tb")) {
                                                                                                    b2 = 0;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                                if (b2 != 0) {
                                                                                                    i6 = 2;
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = Integer.MIN_VALUE;
                                                                                            }
                                                                                            zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f118, i6);
                                                                                        } catch (NumberFormatException unused13) {
                                                                                            zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                                            zzalsVar = null;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    str4 = str2;
                                                                                    f4 = 1.0f;
                                                                                    f5 = 1.0f;
                                                                                    strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                    if (strZza4 != null) {
                                                                                        strZza7 = zzfuk.zza(strZza4);
                                                                                        iHashCode2 = strZza7.hashCode();
                                                                                        if (iHashCode2 != -1364013995) {
                                                                                            if (iHashCode2 != 92734940) {
                                                                                                b3 = -1;
                                                                                            } else {
                                                                                                b3 = 1;
                                                                                            }
                                                                                        } else if (strZza7.equals("center")) {
                                                                                            b3 = 0;
                                                                                        } else {
                                                                                            b3 = -1;
                                                                                        }
                                                                                        if (b3 == 0) {
                                                                                            f6 = f + (f5 / 2.0f);
                                                                                            i5 = 1;
                                                                                        } else if (b3 != 1) {
                                                                                            f6 = f;
                                                                                            i5 = 0;
                                                                                        } else {
                                                                                            f6 = f + f5;
                                                                                            i5 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        f6 = f;
                                                                                        i5 = 0;
                                                                                    }
                                                                                    float f119 = 1.0f / i3;
                                                                                    strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                    if (strZza5 != null) {
                                                                                        strZza6 = zzfuk.zza(strZza5);
                                                                                        iHashCode = strZza6.hashCode();
                                                                                        if (iHashCode != 3694) {
                                                                                            if (iHashCode != 3553396) {
                                                                                                if (iHashCode != 3553576) {
                                                                                                    b2 = -1;
                                                                                                } else {
                                                                                                    b2 = 2;
                                                                                                }
                                                                                            } else if (strZza6.equals("tblr")) {
                                                                                                b2 = 1;
                                                                                            } else {
                                                                                                b2 = -1;
                                                                                            }
                                                                                        } else if (strZza6.equals("tb")) {
                                                                                            b2 = 0;
                                                                                        } else {
                                                                                            b2 = -1;
                                                                                        }
                                                                                        if (b2 != 0) {
                                                                                            i6 = 2;
                                                                                        } else {
                                                                                            i6 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = Integer.MIN_VALUE;
                                                                                    }
                                                                                    zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f119, i6);
                                                                                }
                                                                            } catch (NumberFormatException unused14) {
                                                                                zzea.zzf("TtmlParser", "Ignoring region with malformed origin: ".concat(strZza2));
                                                                                str4 = str2;
                                                                            }
                                                                        } else if (!matcher4.matches()) {
                                                                            zzea.zzf("TtmlParser", "Ignoring region with unsupported origin: ".concat(strZza2));
                                                                            str4 = str2;
                                                                            zzalsVar = null;
                                                                        } else if (zzalqVar == null) {
                                                                            zzea.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZza2));
                                                                            str4 = str2;
                                                                            zzalsVar = null;
                                                                        } else {
                                                                            try {
                                                                                String strGroup115 = matcher4.group(1);
                                                                                strGroup115.getClass();
                                                                                int i116 = Integer.parseInt(strGroup115);
                                                                                String strGroup116 = matcher4.group(2);
                                                                                strGroup116.getClass();
                                                                                int i22 = Integer.parseInt(strGroup116);
                                                                                f2 = i116 / zzalqVar.zza;
                                                                                f7 = i22;
                                                                                f8 = zzalqVar.zzb;
                                                                                f = f7 / f8;
                                                                                f3 = f2;
                                                                                strZza3 = zzey.zza(xmlPullParserNewPullParser, "extent");
                                                                                if (strZza3 == null) {
                                                                                    strZza3 = zzaluVar.zzF();
                                                                                }
                                                                                if (strZza3 != null) {
                                                                                    matcher = zzb.matcher(strZza3);
                                                                                    str4 = str2;
                                                                                    matcher2 = zzf.matcher(strZza3);
                                                                                    if (matcher.matches()) {
                                                                                        try {
                                                                                            String strGroup117 = matcher.group(1);
                                                                                            strGroup117.getClass();
                                                                                            float f1110 = Float.parseFloat(strGroup117) / 100.0f;
                                                                                            String strGroup118 = matcher.group(2);
                                                                                            strGroup118.getClass();
                                                                                            f5 = Float.parseFloat(strGroup118) / 100.0f;
                                                                                            f4 = f1110;
                                                                                            strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                            if (strZza4 != null) {
                                                                                                strZza7 = zzfuk.zza(strZza4);
                                                                                                iHashCode2 = strZza7.hashCode();
                                                                                                if (iHashCode2 != -1364013995) {
                                                                                                    if (iHashCode2 != 92734940) {
                                                                                                        b3 = -1;
                                                                                                    } else {
                                                                                                        b3 = 1;
                                                                                                    }
                                                                                                } else if (strZza7.equals("center")) {
                                                                                                    b3 = 0;
                                                                                                } else {
                                                                                                    b3 = -1;
                                                                                                }
                                                                                                if (b3 == 0) {
                                                                                                    f6 = f + (f5 / 2.0f);
                                                                                                    i5 = 1;
                                                                                                } else if (b3 != 1) {
                                                                                                    f6 = f;
                                                                                                    i5 = 0;
                                                                                                } else {
                                                                                                    f6 = f + f5;
                                                                                                    i5 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                f6 = f;
                                                                                                i5 = 0;
                                                                                            }
                                                                                            float f1111 = 1.0f / i3;
                                                                                            strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                            if (strZza5 != null) {
                                                                                                strZza6 = zzfuk.zza(strZza5);
                                                                                                iHashCode = strZza6.hashCode();
                                                                                                if (iHashCode != 3694) {
                                                                                                    if (iHashCode != 3553396) {
                                                                                                        if (iHashCode != 3553576) {
                                                                                                            b2 = -1;
                                                                                                        } else {
                                                                                                            b2 = 2;
                                                                                                        }
                                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                                        b2 = 1;
                                                                                                    } else {
                                                                                                        b2 = -1;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tb")) {
                                                                                                    b2 = 0;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                                if (b2 != 0) {
                                                                                                    i6 = 2;
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = Integer.MIN_VALUE;
                                                                                            }
                                                                                            zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f1111, i6);
                                                                                        } catch (NumberFormatException unused15) {
                                                                                            zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                                            zzalsVar = null;
                                                                                        }
                                                                                    } else if (!matcher2.matches()) {
                                                                                        zzea.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strZza2)));
                                                                                        zzalsVar = null;
                                                                                    } else if (zzalqVar == null) {
                                                                                        zzea.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strZza2)));
                                                                                        zzalsVar = null;
                                                                                    } else {
                                                                                        try {
                                                                                            String strGroup119 = matcher2.group(1);
                                                                                            strGroup119.getClass();
                                                                                            int i117 = Integer.parseInt(strGroup119);
                                                                                            String strGroup1110 = matcher2.group(2);
                                                                                            strGroup1110.getClass();
                                                                                            int i118 = Integer.parseInt(strGroup1110);
                                                                                            float f1112 = i117 / zzalqVar.zza;
                                                                                            f5 = i118 / zzalqVar.zzb;
                                                                                            f4 = f1112;
                                                                                            strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                            if (strZza4 != null) {
                                                                                                strZza7 = zzfuk.zza(strZza4);
                                                                                                iHashCode2 = strZza7.hashCode();
                                                                                                if (iHashCode2 != -1364013995) {
                                                                                                    if (iHashCode2 != 92734940) {
                                                                                                        b3 = -1;
                                                                                                    } else {
                                                                                                        b3 = 1;
                                                                                                    }
                                                                                                } else if (strZza7.equals("center")) {
                                                                                                    b3 = 0;
                                                                                                } else {
                                                                                                    b3 = -1;
                                                                                                }
                                                                                                if (b3 == 0) {
                                                                                                    f6 = f + (f5 / 2.0f);
                                                                                                    i5 = 1;
                                                                                                } else if (b3 != 1) {
                                                                                                    f6 = f;
                                                                                                    i5 = 0;
                                                                                                } else {
                                                                                                    f6 = f + f5;
                                                                                                    i5 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                f6 = f;
                                                                                                i5 = 0;
                                                                                            }
                                                                                            float f1113 = 1.0f / i3;
                                                                                            strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                            if (strZza5 != null) {
                                                                                                strZza6 = zzfuk.zza(strZza5);
                                                                                                iHashCode = strZza6.hashCode();
                                                                                                if (iHashCode != 3694) {
                                                                                                    if (iHashCode != 3553396) {
                                                                                                        if (iHashCode != 3553576) {
                                                                                                            b2 = -1;
                                                                                                        } else {
                                                                                                            b2 = 2;
                                                                                                        }
                                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                                        b2 = 1;
                                                                                                    } else {
                                                                                                        b2 = -1;
                                                                                                    }
                                                                                                } else if (strZza6.equals("tb")) {
                                                                                                    b2 = 0;
                                                                                                } else {
                                                                                                    b2 = -1;
                                                                                                }
                                                                                                if (b2 != 0) {
                                                                                                    i6 = 2;
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                }
                                                                                            } else {
                                                                                                i6 = Integer.MIN_VALUE;
                                                                                            }
                                                                                            zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f1113, i6);
                                                                                        } catch (NumberFormatException unused16) {
                                                                                            zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                                            zzalsVar = null;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    str4 = str2;
                                                                                    f4 = 1.0f;
                                                                                    f5 = 1.0f;
                                                                                    strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                    if (strZza4 != null) {
                                                                                        strZza7 = zzfuk.zza(strZza4);
                                                                                        iHashCode2 = strZza7.hashCode();
                                                                                        if (iHashCode2 != -1364013995) {
                                                                                            if (iHashCode2 != 92734940) {
                                                                                                b3 = -1;
                                                                                            } else {
                                                                                                b3 = 1;
                                                                                            }
                                                                                        } else if (strZza7.equals("center")) {
                                                                                            b3 = 0;
                                                                                        } else {
                                                                                            b3 = -1;
                                                                                        }
                                                                                        if (b3 == 0) {
                                                                                            f6 = f + (f5 / 2.0f);
                                                                                            i5 = 1;
                                                                                        } else if (b3 != 1) {
                                                                                            f6 = f;
                                                                                            i5 = 0;
                                                                                        } else {
                                                                                            f6 = f + f5;
                                                                                            i5 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        f6 = f;
                                                                                        i5 = 0;
                                                                                    }
                                                                                    float f1114 = 1.0f / i3;
                                                                                    strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                    if (strZza5 != null) {
                                                                                        strZza6 = zzfuk.zza(strZza5);
                                                                                        iHashCode = strZza6.hashCode();
                                                                                        if (iHashCode != 3694) {
                                                                                            if (iHashCode != 3553396) {
                                                                                                if (iHashCode != 3553576) {
                                                                                                    b2 = -1;
                                                                                                } else {
                                                                                                    b2 = 2;
                                                                                                }
                                                                                            } else if (strZza6.equals("tblr")) {
                                                                                                b2 = 1;
                                                                                            } else {
                                                                                                b2 = -1;
                                                                                            }
                                                                                        } else if (strZza6.equals("tb")) {
                                                                                            b2 = 0;
                                                                                        } else {
                                                                                            b2 = -1;
                                                                                        }
                                                                                        if (b2 != 0) {
                                                                                            i6 = 2;
                                                                                        } else {
                                                                                            i6 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = Integer.MIN_VALUE;
                                                                                    }
                                                                                    zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f1114, i6);
                                                                                }
                                                                            } catch (NumberFormatException unused17) {
                                                                                zzea.zzf("TtmlParser", "Ignoring region with malformed origin: ".concat(strZza2));
                                                                                str4 = str2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        f = 0.0f;
                                                                        f2 = 0.0f;
                                                                        f3 = f2;
                                                                        strZza3 = zzey.zza(xmlPullParserNewPullParser, "extent");
                                                                        if (strZza3 == null) {
                                                                            strZza3 = zzaluVar.zzF();
                                                                        }
                                                                        if (strZza3 != null) {
                                                                            matcher = zzb.matcher(strZza3);
                                                                            str4 = str2;
                                                                            matcher2 = zzf.matcher(strZza3);
                                                                            if (matcher.matches()) {
                                                                                try {
                                                                                    String strGroup1111 = matcher.group(1);
                                                                                    strGroup1111.getClass();
                                                                                    float f1115 = Float.parseFloat(strGroup1111) / 100.0f;
                                                                                    String strGroup1112 = matcher.group(2);
                                                                                    strGroup1112.getClass();
                                                                                    f5 = Float.parseFloat(strGroup1112) / 100.0f;
                                                                                    f4 = f1115;
                                                                                    strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                    if (strZza4 != null) {
                                                                                        strZza7 = zzfuk.zza(strZza4);
                                                                                        iHashCode2 = strZza7.hashCode();
                                                                                        if (iHashCode2 != -1364013995) {
                                                                                            if (iHashCode2 != 92734940) {
                                                                                                b3 = -1;
                                                                                            } else {
                                                                                                b3 = 1;
                                                                                            }
                                                                                        } else if (strZza7.equals("center")) {
                                                                                            b3 = 0;
                                                                                        } else {
                                                                                            b3 = -1;
                                                                                        }
                                                                                        if (b3 == 0) {
                                                                                            f6 = f + (f5 / 2.0f);
                                                                                            i5 = 1;
                                                                                        } else if (b3 != 1) {
                                                                                            f6 = f;
                                                                                            i5 = 0;
                                                                                        } else {
                                                                                            f6 = f + f5;
                                                                                            i5 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        f6 = f;
                                                                                        i5 = 0;
                                                                                    }
                                                                                    float f1116 = 1.0f / i3;
                                                                                    strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                    if (strZza5 != null) {
                                                                                        strZza6 = zzfuk.zza(strZza5);
                                                                                        iHashCode = strZza6.hashCode();
                                                                                        if (iHashCode != 3694) {
                                                                                            if (iHashCode != 3553396) {
                                                                                                if (iHashCode != 3553576) {
                                                                                                    b2 = -1;
                                                                                                } else {
                                                                                                    b2 = 2;
                                                                                                }
                                                                                            } else if (strZza6.equals("tblr")) {
                                                                                                b2 = 1;
                                                                                            } else {
                                                                                                b2 = -1;
                                                                                            }
                                                                                        } else if (strZza6.equals("tb")) {
                                                                                            b2 = 0;
                                                                                        } else {
                                                                                            b2 = -1;
                                                                                        }
                                                                                        if (b2 != 0) {
                                                                                            i6 = 2;
                                                                                        } else {
                                                                                            i6 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = Integer.MIN_VALUE;
                                                                                    }
                                                                                    zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f1116, i6);
                                                                                } catch (NumberFormatException unused18) {
                                                                                    zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                                    zzalsVar = null;
                                                                                }
                                                                            } else if (!matcher2.matches()) {
                                                                                zzea.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strZza2)));
                                                                                zzalsVar = null;
                                                                            } else if (zzalqVar == null) {
                                                                                zzea.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strZza2)));
                                                                                zzalsVar = null;
                                                                            } else {
                                                                                try {
                                                                                    String strGroup1113 = matcher2.group(1);
                                                                                    strGroup1113.getClass();
                                                                                    int i119 = Integer.parseInt(strGroup1113);
                                                                                    String strGroup1114 = matcher2.group(2);
                                                                                    strGroup1114.getClass();
                                                                                    int i1110 = Integer.parseInt(strGroup1114);
                                                                                    float f1117 = i119 / zzalqVar.zza;
                                                                                    f5 = i1110 / zzalqVar.zzb;
                                                                                    f4 = f1117;
                                                                                    strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                                    if (strZza4 != null) {
                                                                                        strZza7 = zzfuk.zza(strZza4);
                                                                                        iHashCode2 = strZza7.hashCode();
                                                                                        if (iHashCode2 != -1364013995) {
                                                                                            if (iHashCode2 != 92734940) {
                                                                                                b3 = -1;
                                                                                            } else {
                                                                                                b3 = 1;
                                                                                            }
                                                                                        } else if (strZza7.equals("center")) {
                                                                                            b3 = 0;
                                                                                        } else {
                                                                                            b3 = -1;
                                                                                        }
                                                                                        if (b3 == 0) {
                                                                                            f6 = f + (f5 / 2.0f);
                                                                                            i5 = 1;
                                                                                        } else if (b3 != 1) {
                                                                                            f6 = f;
                                                                                            i5 = 0;
                                                                                        } else {
                                                                                            f6 = f + f5;
                                                                                            i5 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        f6 = f;
                                                                                        i5 = 0;
                                                                                    }
                                                                                    float f1118 = 1.0f / i3;
                                                                                    strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                                    if (strZza5 != null) {
                                                                                        strZza6 = zzfuk.zza(strZza5);
                                                                                        iHashCode = strZza6.hashCode();
                                                                                        if (iHashCode != 3694) {
                                                                                            if (iHashCode != 3553396) {
                                                                                                if (iHashCode != 3553576) {
                                                                                                    b2 = -1;
                                                                                                } else {
                                                                                                    b2 = 2;
                                                                                                }
                                                                                            } else if (strZza6.equals("tblr")) {
                                                                                                b2 = 1;
                                                                                            } else {
                                                                                                b2 = -1;
                                                                                            }
                                                                                        } else if (strZza6.equals("tb")) {
                                                                                            b2 = 0;
                                                                                        } else {
                                                                                            b2 = -1;
                                                                                        }
                                                                                        if (b2 != 0) {
                                                                                            i6 = 2;
                                                                                        } else {
                                                                                            i6 = 2;
                                                                                        }
                                                                                    } else {
                                                                                        i6 = Integer.MIN_VALUE;
                                                                                    }
                                                                                    zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f1118, i6);
                                                                                } catch (NumberFormatException unused19) {
                                                                                    zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                                    zzalsVar = null;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            str4 = str2;
                                                                            f4 = 1.0f;
                                                                            f5 = 1.0f;
                                                                            strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                            if (strZza4 != null) {
                                                                                strZza7 = zzfuk.zza(strZza4);
                                                                                iHashCode2 = strZza7.hashCode();
                                                                                if (iHashCode2 != -1364013995) {
                                                                                    if (iHashCode2 != 92734940) {
                                                                                        b3 = -1;
                                                                                    } else {
                                                                                        b3 = 1;
                                                                                    }
                                                                                } else if (strZza7.equals("center")) {
                                                                                    b3 = 0;
                                                                                } else {
                                                                                    b3 = -1;
                                                                                }
                                                                                if (b3 == 0) {
                                                                                    f6 = f + (f5 / 2.0f);
                                                                                    i5 = 1;
                                                                                } else if (b3 != 1) {
                                                                                    f6 = f;
                                                                                    i5 = 0;
                                                                                } else {
                                                                                    f6 = f + f5;
                                                                                    i5 = 2;
                                                                                }
                                                                            } else {
                                                                                f6 = f;
                                                                                i5 = 0;
                                                                            }
                                                                            float f1119 = 1.0f / i3;
                                                                            strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                            if (strZza5 != null) {
                                                                                strZza6 = zzfuk.zza(strZza5);
                                                                                iHashCode = strZza6.hashCode();
                                                                                if (iHashCode != 3694) {
                                                                                    if (iHashCode != 3553396) {
                                                                                        if (iHashCode != 3553576) {
                                                                                            b2 = -1;
                                                                                        } else {
                                                                                            b2 = 2;
                                                                                        }
                                                                                    } else if (strZza6.equals("tblr")) {
                                                                                        b2 = 1;
                                                                                    } else {
                                                                                        b2 = -1;
                                                                                    }
                                                                                } else if (strZza6.equals("tb")) {
                                                                                    b2 = 0;
                                                                                } else {
                                                                                    b2 = -1;
                                                                                }
                                                                                if (b2 != 0) {
                                                                                    i6 = 2;
                                                                                } else {
                                                                                    i6 = 2;
                                                                                }
                                                                            } else {
                                                                                i6 = Integer.MIN_VALUE;
                                                                            }
                                                                            zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f1119, i6);
                                                                        }
                                                                    }
                                                                } else {
                                                                    str4 = str2;
                                                                    zzalsVar = null;
                                                                }
                                                                if (zzalsVar != null) {
                                                                    map2.put(zzalsVar.zza, zzalsVar);
                                                                }
                                                            } else if (zzey.zzc(xmlPullParserNewPullParser, str2)) {
                                                                do {
                                                                    xmlPullParserNewPullParser.next();
                                                                    if (zzey.zzc(xmlPullParserNewPullParser, "image")) {
                                                                        map3.put(strZza10, xmlPullParserNewPullParser.nextText());
                                                                    }
                                                                } while (!zzey.zzb(xmlPullParserNewPullParser, str2));
                                                            }
                                                            if (zzey.zzb(xmlPullParserNewPullParser, "head")) {
                                                                zzalpVar3 = zzalpVar;
                                                                arrayDeque = arrayDeque2;
                                                            } else {
                                                                zzalpVar = zzalpVar;
                                                                str2 = str4;
                                                            }
                                                        }
                                                        str4 = str2;
                                                        if (zzey.zzb(xmlPullParserNewPullParser, "head")) {
                                                            zzalpVar3 = zzalpVar;
                                                            arrayDeque = arrayDeque2;
                                                        } else {
                                                            zzalpVar = zzalpVar;
                                                            str2 = str4;
                                                        }
                                                    }
                                                } else {
                                                    zzalpVar2 = zzalpVar;
                                                    try {
                                                        attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                                        zzalpVar4 = null;
                                                        zzaluVarZzf = zzf(xmlPullParserNewPullParser, null);
                                                        strArr = null;
                                                        strSubstring = null;
                                                        str3 = str;
                                                        i4 = 0;
                                                        jZzc = -9223372036854775807L;
                                                        jZzc2 = -9223372036854775807L;
                                                        jZzc3 = -9223372036854775807L;
                                                        while (i4 < attributeCount) {
                                                            try {
                                                                try {
                                                                    attributeName = xmlPullParserNewPullParser.getAttributeName(i4);
                                                                    attributeValue = xmlPullParserNewPullParser.getAttributeValue(i4);
                                                                    int i23 = attributeCount;
                                                                    switch (attributeName.hashCode()) {
                                                                        case -934795532:
                                                                            if (attributeName.equals("region")) {
                                                                                b = 4;
                                                                            } else {
                                                                                b = -1;
                                                                            }
                                                                            break;
                                                                        case 99841:
                                                                            if (attributeName.equals("dur")) {
                                                                                b = 2;
                                                                            } else {
                                                                                b = -1;
                                                                            }
                                                                            break;
                                                                        case 100571:
                                                                            if (attributeName.equals("end")) {
                                                                                b = 1;
                                                                            } else {
                                                                                b = -1;
                                                                            }
                                                                            break;
                                                                        case 93616297:
                                                                            if (attributeName.equals("begin")) {
                                                                                b = 0;
                                                                            } else {
                                                                                b = -1;
                                                                            }
                                                                            break;
                                                                        case 109780401:
                                                                            if (attributeName.equals("style")) {
                                                                                b = 3;
                                                                            } else {
                                                                                b = -1;
                                                                            }
                                                                            break;
                                                                        case 1292595405:
                                                                            if (attributeName.equals("backgroundImage")) {
                                                                                b = 5;
                                                                            } else {
                                                                                b = -1;
                                                                            }
                                                                            break;
                                                                        default:
                                                                            b = -1;
                                                                            break;
                                                                    }
                                                                    if (b == 0) {
                                                                        zzalpVar6 = zzalpVar2;
                                                                        jZzc2 = zzc(attributeValue, zzalpVar6);
                                                                    } else if (b == 1) {
                                                                        zzalpVar6 = zzalpVar2;
                                                                        jZzc = zzc(attributeValue, zzalpVar6);
                                                                    } else if (b != 2) {
                                                                        if (b == 3) {
                                                                            strArrZzg = zzg(attributeValue);
                                                                            if (strArrZzg.length > 0) {
                                                                                strArr = strArrZzg;
                                                                            }
                                                                        } else if (b != 4) {
                                                                            if (b != 5) {
                                                                                strSubstring = attributeValue.substring(1);
                                                                            }
                                                                        } else if (map2.containsKey(attributeValue)) {
                                                                            str3 = attributeValue;
                                                                        }
                                                                        zzalpVar6 = zzalpVar2;
                                                                    } else {
                                                                        zzalpVar6 = zzalpVar2;
                                                                        jZzc3 = zzc(attributeValue, zzalpVar6);
                                                                    }
                                                                    i4++;
                                                                    zzalpVar2 = zzalpVar6;
                                                                    attributeCount = i23;
                                                                    zzalpVar4 = null;
                                                                } catch (zzakn e8) {
                                                                    zzaknVar = e8;
                                                                    zzalpVar3 = zzalpVar2;
                                                                    arrayDeque = arrayDeque2;
                                                                    zzea.zzg("TtmlParser", "Suppressing parser error", zzaknVar);
                                                                    zzalpVar8 = zzalpVar3;
                                                                    i9 = 1;
                                                                    xmlPullParserNewPullParser.next();
                                                                    eventType = xmlPullParserNewPullParser.getEventType();
                                                                    arrayDeque2 = arrayDeque;
                                                                    str5 = str;
                                                                    zzalpVar7 = zzalpVar7;
                                                                    str6 = str6;
                                                                }
                                                            } catch (zzakn e9) {
                                                                zzaknVar = e9;
                                                                zzalpVar3 = zzalpVar4;
                                                            }
                                                        }
                                                        zzalpVar5 = zzalpVar2;
                                                        if (zzaloVar2 != null) {
                                                            j5 = zzaloVar2.zzd;
                                                            if (j5 != -9223372036854775807L) {
                                                                if (jZzc2 != -9223372036854775807L) {
                                                                    j = jZzc2 + j5;
                                                                } else {
                                                                    j = -9223372036854775807L;
                                                                }
                                                                if (jZzc != -9223372036854775807L) {
                                                                    jZzc += j5;
                                                                    zzaloVar = zzaloVar2;
                                                                    j2 = -9223372036854775807L;
                                                                } else {
                                                                    zzaloVar = zzaloVar2;
                                                                    j2 = -9223372036854775807L;
                                                                    jZzc = -9223372036854775807L;
                                                                }
                                                            } else {
                                                                zzaloVar = zzaloVar2;
                                                                j = jZzc2;
                                                                j2 = -9223372036854775807L;
                                                            }
                                                        } else {
                                                            j = jZzc2;
                                                            zzaloVar = null;
                                                            j2 = -9223372036854775807L;
                                                        }
                                                        if (jZzc != j2) {
                                                            zzalpVar3 = zzalpVar5;
                                                            j3 = jZzc;
                                                        } else if (jZzc3 != j2) {
                                                            zzalpVar3 = zzalpVar5;
                                                            j3 = j + jZzc3;
                                                        } else if (zzaloVar != null) {
                                                            zzalpVar3 = zzalpVar5;
                                                            try {
                                                                j4 = zzaloVar.zze;
                                                                if (j4 != j2) {
                                                                    j3 = j4;
                                                                } else {
                                                                    j3 = j2;
                                                                }
                                                            } catch (zzakn e10) {
                                                                zzaknVar = e10;
                                                                arrayDeque = arrayDeque2;
                                                                zzea.zzg("TtmlParser", "Suppressing parser error", zzaknVar);
                                                                zzalpVar8 = zzalpVar3;
                                                                i9 = 1;
                                                            }
                                                        } else {
                                                            zzalpVar3 = zzalpVar5;
                                                            j3 = j2;
                                                        }
                                                        try {
                                                            zzaloVarZzb = zzalo.zzb(xmlPullParserNewPullParser.getName(), j, j3, zzaluVarZzf, strArr, str3, strSubstring, zzaloVar);
                                                            arrayDeque = arrayDeque2;
                                                            try {
                                                                arrayDeque.push(zzaloVarZzb);
                                                                if (zzaloVar2 != null) {
                                                                    zzaloVar2.zzf(zzaloVarZzb);
                                                                }
                                                            } catch (zzakn e11) {
                                                                e = e11;
                                                                zzaknVar = e;
                                                                zzea.zzg("TtmlParser", "Suppressing parser error", zzaknVar);
                                                                zzalpVar8 = zzalpVar3;
                                                                i9 = 1;
                                                            }
                                                        } catch (zzakn e12) {
                                                            e = e12;
                                                            arrayDeque = arrayDeque2;
                                                            zzaknVar = e;
                                                            zzea.zzg("TtmlParser", "Suppressing parser error", zzaknVar);
                                                            zzalpVar8 = zzalpVar3;
                                                            i9 = 1;
                                                            xmlPullParserNewPullParser.next();
                                                            eventType = xmlPullParserNewPullParser.getEventType();
                                                            arrayDeque2 = arrayDeque;
                                                            str5 = str;
                                                            zzalpVar7 = zzalpVar7;
                                                            str6 = str6;
                                                        }
                                                    } catch (zzakn e13) {
                                                        e = e13;
                                                        zzalpVar3 = zzalpVar2;
                                                    }
                                                }
                                                i10 = i3;
                                                zzalqVar2 = zzalqVar;
                                                zzalpVar8 = zzalpVar3;
                                                zzalvVar = zzalvVar;
                                                i9 = i9;
                                            }
                                            xmlPullParserNewPullParser.next();
                                            eventType = xmlPullParserNewPullParser.getEventType();
                                            arrayDeque2 = arrayDeque;
                                            str5 = str;
                                            zzalpVar7 = zzalpVar7;
                                            str6 = str6;
                                        }
                                    } catch (NumberFormatException unused20) {
                                        str6 = str6;
                                    }
                                } else {
                                    zzea.zzf("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue6));
                                    str6 = str6;
                                    zzalpVar8 = zzalpVar9;
                                    i10 = 15;
                                }
                            }
                            strZza12 = zzey.zza(xmlPullParserNewPullParser, "extent");
                            if (strZza12 == null) {
                                zzalqVar2 = null;
                            } else {
                                matcher5 = zzf.matcher(strZza12);
                                if (matcher5.matches()) {
                                    zzea.zzf("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strZza12));
                                    zzalqVar2 = null;
                                } else {
                                    try {
                                        String strGroup22 = matcher5.group(1);
                                        strGroup22.getClass();
                                        int i120 = Integer.parseInt(strGroup22);
                                        String strGroup23 = matcher5.group(2);
                                        strGroup23.getClass();
                                        zzalqVar2 = new zzalq(i120, Integer.parseInt(strGroup23));
                                    } catch (NumberFormatException unused21) {
                                        zzea.zzf("TtmlParser", "Ignoring malformed tts extent: ".concat(strZza12));
                                        zzalqVar2 = null;
                                    }
                                }
                            }
                        } else {
                            str6 = str6;
                            arrayDeque2 = arrayDeque2;
                            zzalpVar7 = zzalpVar7;
                            zzalvVar = zzalvVar;
                            i9 = i9;
                        }
                        zzalpVar = zzalpVar8;
                        i3 = i10;
                        zzalqVar = zzalqVar2;
                        str2 = "metadata";
                        if (name.equals("tt") || name.equals("head") || name.equals("body") || name.equals("div") || name.equals("p") || name.equals("span") || name.equals("br") || name.equals("style") || name.equals("styling") || name.equals("layout") || name.equals("region") || name.equals("metadata") || name.equals("image") || name.equals("data") || name.equals("information")) {
                            if ("head".equals(name)) {
                                while (true) {
                                    xmlPullParserNewPullParser.next();
                                    if (zzey.zzc(xmlPullParserNewPullParser, "style")) {
                                        strZza11 = zzey.zza(xmlPullParserNewPullParser, "style");
                                        zzaluVarZzf2 = zzf(xmlPullParserNewPullParser, new zzalu());
                                        if (strZza11 != null) {
                                            strArrZzg2 = zzg(strZza11);
                                            i7 = 0;
                                            while (i7 < length) {
                                                zzaluVarZzf2.zzl((zzalu) map.get(strArrZzg2[i7]));
                                                i7++;
                                            }
                                        }
                                        strZzH = zzaluVarZzf2.zzH();
                                        if (strZzH != null) {
                                            map.put(strZzH, zzaluVarZzf2);
                                        }
                                    } else {
                                        zzalpVar = zzalpVar;
                                        if (zzey.zzc(xmlPullParserNewPullParser, "region")) {
                                            strZza = zzey.zza(xmlPullParserNewPullParser, "id");
                                            if (strZza != null) {
                                                strZza2 = zzey.zza(xmlPullParserNewPullParser, AppMeasurementSdk.ConditionalUserProperty.ORIGIN);
                                                if (strZza2 == null && (strZza9 = zzey.zza(xmlPullParserNewPullParser, "style")) != null && (zzaluVar2 = (zzalu) map.get(strZza9)) != null) {
                                                    strZza2 = zzaluVar2.zzI();
                                                }
                                                if (strZza2 != null) {
                                                    matcher3 = zzb.matcher(strZza2);
                                                    matcher4 = zzf.matcher(strZza2);
                                                    if (matcher3.matches()) {
                                                        try {
                                                            String strGroup24 = matcher3.group(1);
                                                            strGroup24.getClass();
                                                            f2 = Float.parseFloat(strGroup24) / 100.0f;
                                                            String strGroup25 = matcher3.group(2);
                                                            strGroup25.getClass();
                                                            f7 = Float.parseFloat(strGroup25);
                                                            f8 = 100.0f;
                                                            f = f7 / f8;
                                                            f3 = f2;
                                                            strZza3 = zzey.zza(xmlPullParserNewPullParser, "extent");
                                                            if (strZza3 == null && (strZza8 = zzey.zza(xmlPullParserNewPullParser, "style")) != null && (zzaluVar = (zzalu) map.get(strZza8)) != null) {
                                                                strZza3 = zzaluVar.zzF();
                                                            }
                                                            if (strZza3 != null) {
                                                                matcher = zzb.matcher(strZza3);
                                                                str4 = str2;
                                                                matcher2 = zzf.matcher(strZza3);
                                                                if (matcher.matches()) {
                                                                    try {
                                                                        String strGroup1115 = matcher.group(1);
                                                                        strGroup1115.getClass();
                                                                        float f11110 = Float.parseFloat(strGroup1115) / 100.0f;
                                                                        String strGroup1116 = matcher.group(2);
                                                                        strGroup1116.getClass();
                                                                        f5 = Float.parseFloat(strGroup1116) / 100.0f;
                                                                        f4 = f11110;
                                                                        strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                        if (strZza4 != null) {
                                                                            strZza7 = zzfuk.zza(strZza4);
                                                                            iHashCode2 = strZza7.hashCode();
                                                                            if (iHashCode2 != -1364013995) {
                                                                                if (iHashCode2 != 92734940 && strZza7.equals("after")) {
                                                                                    b3 = 1;
                                                                                } else {
                                                                                    b3 = -1;
                                                                                }
                                                                            } else if (strZza7.equals("center")) {
                                                                                b3 = 0;
                                                                            } else {
                                                                                b3 = -1;
                                                                            }
                                                                            if (b3 == 0) {
                                                                                f6 = f + (f5 / 2.0f);
                                                                                i5 = 1;
                                                                            } else if (b3 != 1) {
                                                                                f6 = f;
                                                                                i5 = 0;
                                                                            } else {
                                                                                f6 = f + f5;
                                                                                i5 = 2;
                                                                            }
                                                                        } else {
                                                                            f6 = f;
                                                                            i5 = 0;
                                                                        }
                                                                        float f11111 = 1.0f / i3;
                                                                        strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                        if (strZza5 != null) {
                                                                            strZza6 = zzfuk.zza(strZza5);
                                                                            iHashCode = strZza6.hashCode();
                                                                            if (iHashCode != 3694) {
                                                                                if (iHashCode != 3553396) {
                                                                                    if (iHashCode != 3553576 && strZza6.equals("tbrl")) {
                                                                                        b2 = 2;
                                                                                    } else {
                                                                                        b2 = -1;
                                                                                    }
                                                                                } else if (strZza6.equals("tblr")) {
                                                                                    b2 = 1;
                                                                                } else {
                                                                                    b2 = -1;
                                                                                }
                                                                            } else if (strZza6.equals("tb")) {
                                                                                b2 = 0;
                                                                            } else {
                                                                                b2 = -1;
                                                                            }
                                                                            if (b2 != 0 || b2 == 1) {
                                                                                i6 = 2;
                                                                            } else if (b2 != 2) {
                                                                                i6 = Integer.MIN_VALUE;
                                                                            } else {
                                                                                i6 = 1;
                                                                            }
                                                                        } else {
                                                                            i6 = Integer.MIN_VALUE;
                                                                        }
                                                                        zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f11111, i6);
                                                                    } catch (NumberFormatException unused110) {
                                                                        zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                        zzalsVar = null;
                                                                    }
                                                                } else if (!matcher2.matches()) {
                                                                    zzea.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strZza2)));
                                                                    zzalsVar = null;
                                                                } else if (zzalqVar == null) {
                                                                    zzea.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strZza2)));
                                                                    zzalsVar = null;
                                                                } else {
                                                                    try {
                                                                        String strGroup1117 = matcher2.group(1);
                                                                        strGroup1117.getClass();
                                                                        int i1111 = Integer.parseInt(strGroup1117);
                                                                        String strGroup1118 = matcher2.group(2);
                                                                        strGroup1118.getClass();
                                                                        int i1112 = Integer.parseInt(strGroup1118);
                                                                        float f11112 = i1111 / zzalqVar.zza;
                                                                        f5 = i1112 / zzalqVar.zzb;
                                                                        f4 = f11112;
                                                                        strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                        if (strZza4 != null) {
                                                                            strZza7 = zzfuk.zza(strZza4);
                                                                            iHashCode2 = strZza7.hashCode();
                                                                            if (iHashCode2 != -1364013995) {
                                                                                if (iHashCode2 != 92734940) {
                                                                                    b3 = -1;
                                                                                } else {
                                                                                    b3 = 1;
                                                                                }
                                                                            } else if (strZza7.equals("center")) {
                                                                                b3 = 0;
                                                                            } else {
                                                                                b3 = -1;
                                                                            }
                                                                            if (b3 == 0) {
                                                                                f6 = f + (f5 / 2.0f);
                                                                                i5 = 1;
                                                                            } else if (b3 != 1) {
                                                                                f6 = f;
                                                                                i5 = 0;
                                                                            } else {
                                                                                f6 = f + f5;
                                                                                i5 = 2;
                                                                            }
                                                                        } else {
                                                                            f6 = f;
                                                                            i5 = 0;
                                                                        }
                                                                        float f11113 = 1.0f / i3;
                                                                        strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                        if (strZza5 != null) {
                                                                            strZza6 = zzfuk.zza(strZza5);
                                                                            iHashCode = strZza6.hashCode();
                                                                            if (iHashCode != 3694) {
                                                                                if (iHashCode != 3553396) {
                                                                                    if (iHashCode != 3553576) {
                                                                                        b2 = -1;
                                                                                    } else {
                                                                                        b2 = 2;
                                                                                    }
                                                                                } else if (strZza6.equals("tblr")) {
                                                                                    b2 = 1;
                                                                                } else {
                                                                                    b2 = -1;
                                                                                }
                                                                            } else if (strZza6.equals("tb")) {
                                                                                b2 = 0;
                                                                            } else {
                                                                                b2 = -1;
                                                                            }
                                                                            if (b2 != 0) {
                                                                                i6 = 2;
                                                                            } else {
                                                                                i6 = 2;
                                                                            }
                                                                        } else {
                                                                            i6 = Integer.MIN_VALUE;
                                                                        }
                                                                        zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f11113, i6);
                                                                    } catch (NumberFormatException unused111) {
                                                                        zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                        zzalsVar = null;
                                                                    }
                                                                }
                                                            } else {
                                                                str4 = str2;
                                                                f4 = 1.0f;
                                                                f5 = 1.0f;
                                                                strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                if (strZza4 != null) {
                                                                    strZza7 = zzfuk.zza(strZza4);
                                                                    iHashCode2 = strZza7.hashCode();
                                                                    if (iHashCode2 != -1364013995) {
                                                                        if (iHashCode2 != 92734940) {
                                                                            b3 = -1;
                                                                        } else {
                                                                            b3 = 1;
                                                                        }
                                                                    } else if (strZza7.equals("center")) {
                                                                        b3 = 0;
                                                                    } else {
                                                                        b3 = -1;
                                                                    }
                                                                    if (b3 == 0) {
                                                                        f6 = f + (f5 / 2.0f);
                                                                        i5 = 1;
                                                                    } else if (b3 != 1) {
                                                                        f6 = f;
                                                                        i5 = 0;
                                                                    } else {
                                                                        f6 = f + f5;
                                                                        i5 = 2;
                                                                    }
                                                                } else {
                                                                    f6 = f;
                                                                    i5 = 0;
                                                                }
                                                                float f11114 = 1.0f / i3;
                                                                strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                if (strZza5 != null) {
                                                                    strZza6 = zzfuk.zza(strZza5);
                                                                    iHashCode = strZza6.hashCode();
                                                                    if (iHashCode != 3694) {
                                                                        if (iHashCode != 3553396) {
                                                                            if (iHashCode != 3553576) {
                                                                                b2 = -1;
                                                                            } else {
                                                                                b2 = 2;
                                                                            }
                                                                        } else if (strZza6.equals("tblr")) {
                                                                            b2 = 1;
                                                                        } else {
                                                                            b2 = -1;
                                                                        }
                                                                    } else if (strZza6.equals("tb")) {
                                                                        b2 = 0;
                                                                    } else {
                                                                        b2 = -1;
                                                                    }
                                                                    if (b2 != 0) {
                                                                        i6 = 2;
                                                                    } else {
                                                                        i6 = 2;
                                                                    }
                                                                } else {
                                                                    i6 = Integer.MIN_VALUE;
                                                                }
                                                                zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f11114, i6);
                                                            }
                                                        } catch (NumberFormatException unused112) {
                                                            zzea.zzf("TtmlParser", "Ignoring region with malformed origin: ".concat(strZza2));
                                                            str4 = str2;
                                                        }
                                                    } else if (!matcher4.matches()) {
                                                        zzea.zzf("TtmlParser", "Ignoring region with unsupported origin: ".concat(strZza2));
                                                        str4 = str2;
                                                        zzalsVar = null;
                                                    } else if (zzalqVar == null) {
                                                        zzea.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZza2));
                                                        str4 = str2;
                                                        zzalsVar = null;
                                                    } else {
                                                        try {
                                                            String strGroup1119 = matcher4.group(1);
                                                            strGroup1119.getClass();
                                                            int i1113 = Integer.parseInt(strGroup1119);
                                                            String strGroup1120 = matcher4.group(2);
                                                            strGroup1120.getClass();
                                                            int i24 = Integer.parseInt(strGroup1120);
                                                            f2 = i1113 / zzalqVar.zza;
                                                            f7 = i24;
                                                            f8 = zzalqVar.zzb;
                                                            f = f7 / f8;
                                                            f3 = f2;
                                                            strZza3 = zzey.zza(xmlPullParserNewPullParser, "extent");
                                                            if (strZza3 == null) {
                                                                strZza3 = zzaluVar.zzF();
                                                            }
                                                            if (strZza3 != null) {
                                                                matcher = zzb.matcher(strZza3);
                                                                str4 = str2;
                                                                matcher2 = zzf.matcher(strZza3);
                                                                if (matcher.matches()) {
                                                                    try {
                                                                        String strGroup11110 = matcher.group(1);
                                                                        strGroup11110.getClass();
                                                                        float f11115 = Float.parseFloat(strGroup11110) / 100.0f;
                                                                        String strGroup11111 = matcher.group(2);
                                                                        strGroup11111.getClass();
                                                                        f5 = Float.parseFloat(strGroup11111) / 100.0f;
                                                                        f4 = f11115;
                                                                        strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                        if (strZza4 != null) {
                                                                            strZza7 = zzfuk.zza(strZza4);
                                                                            iHashCode2 = strZza7.hashCode();
                                                                            if (iHashCode2 != -1364013995) {
                                                                                if (iHashCode2 != 92734940) {
                                                                                    b3 = -1;
                                                                                } else {
                                                                                    b3 = 1;
                                                                                }
                                                                            } else if (strZza7.equals("center")) {
                                                                                b3 = 0;
                                                                            } else {
                                                                                b3 = -1;
                                                                            }
                                                                            if (b3 == 0) {
                                                                                f6 = f + (f5 / 2.0f);
                                                                                i5 = 1;
                                                                            } else if (b3 != 1) {
                                                                                f6 = f;
                                                                                i5 = 0;
                                                                            } else {
                                                                                f6 = f + f5;
                                                                                i5 = 2;
                                                                            }
                                                                        } else {
                                                                            f6 = f;
                                                                            i5 = 0;
                                                                        }
                                                                        float f11116 = 1.0f / i3;
                                                                        strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                        if (strZza5 != null) {
                                                                            strZza6 = zzfuk.zza(strZza5);
                                                                            iHashCode = strZza6.hashCode();
                                                                            if (iHashCode != 3694) {
                                                                                if (iHashCode != 3553396) {
                                                                                    if (iHashCode != 3553576) {
                                                                                        b2 = -1;
                                                                                    } else {
                                                                                        b2 = 2;
                                                                                    }
                                                                                } else if (strZza6.equals("tblr")) {
                                                                                    b2 = 1;
                                                                                } else {
                                                                                    b2 = -1;
                                                                                }
                                                                            } else if (strZza6.equals("tb")) {
                                                                                b2 = 0;
                                                                            } else {
                                                                                b2 = -1;
                                                                            }
                                                                            if (b2 != 0) {
                                                                                i6 = 2;
                                                                            } else {
                                                                                i6 = 2;
                                                                            }
                                                                        } else {
                                                                            i6 = Integer.MIN_VALUE;
                                                                        }
                                                                        zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f11116, i6);
                                                                    } catch (NumberFormatException unused113) {
                                                                        zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                        zzalsVar = null;
                                                                    }
                                                                } else if (!matcher2.matches()) {
                                                                    zzea.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strZza2)));
                                                                    zzalsVar = null;
                                                                } else if (zzalqVar == null) {
                                                                    zzea.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strZza2)));
                                                                    zzalsVar = null;
                                                                } else {
                                                                    try {
                                                                        String strGroup11112 = matcher2.group(1);
                                                                        strGroup11112.getClass();
                                                                        int i1114 = Integer.parseInt(strGroup11112);
                                                                        String strGroup11113 = matcher2.group(2);
                                                                        strGroup11113.getClass();
                                                                        int i1115 = Integer.parseInt(strGroup11113);
                                                                        float f11117 = i1114 / zzalqVar.zza;
                                                                        f5 = i1115 / zzalqVar.zzb;
                                                                        f4 = f11117;
                                                                        strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                        if (strZza4 != null) {
                                                                            strZza7 = zzfuk.zza(strZza4);
                                                                            iHashCode2 = strZza7.hashCode();
                                                                            if (iHashCode2 != -1364013995) {
                                                                                if (iHashCode2 != 92734940) {
                                                                                    b3 = -1;
                                                                                } else {
                                                                                    b3 = 1;
                                                                                }
                                                                            } else if (strZza7.equals("center")) {
                                                                                b3 = 0;
                                                                            } else {
                                                                                b3 = -1;
                                                                            }
                                                                            if (b3 == 0) {
                                                                                f6 = f + (f5 / 2.0f);
                                                                                i5 = 1;
                                                                            } else if (b3 != 1) {
                                                                                f6 = f;
                                                                                i5 = 0;
                                                                            } else {
                                                                                f6 = f + f5;
                                                                                i5 = 2;
                                                                            }
                                                                        } else {
                                                                            f6 = f;
                                                                            i5 = 0;
                                                                        }
                                                                        float f11118 = 1.0f / i3;
                                                                        strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                        if (strZza5 != null) {
                                                                            strZza6 = zzfuk.zza(strZza5);
                                                                            iHashCode = strZza6.hashCode();
                                                                            if (iHashCode != 3694) {
                                                                                if (iHashCode != 3553396) {
                                                                                    if (iHashCode != 3553576) {
                                                                                        b2 = -1;
                                                                                    } else {
                                                                                        b2 = 2;
                                                                                    }
                                                                                } else if (strZza6.equals("tblr")) {
                                                                                    b2 = 1;
                                                                                } else {
                                                                                    b2 = -1;
                                                                                }
                                                                            } else if (strZza6.equals("tb")) {
                                                                                b2 = 0;
                                                                            } else {
                                                                                b2 = -1;
                                                                            }
                                                                            if (b2 != 0) {
                                                                                i6 = 2;
                                                                            } else {
                                                                                i6 = 2;
                                                                            }
                                                                        } else {
                                                                            i6 = Integer.MIN_VALUE;
                                                                        }
                                                                        zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f11118, i6);
                                                                    } catch (NumberFormatException unused114) {
                                                                        zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                        zzalsVar = null;
                                                                    }
                                                                }
                                                            } else {
                                                                str4 = str2;
                                                                f4 = 1.0f;
                                                                f5 = 1.0f;
                                                                strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                if (strZza4 != null) {
                                                                    strZza7 = zzfuk.zza(strZza4);
                                                                    iHashCode2 = strZza7.hashCode();
                                                                    if (iHashCode2 != -1364013995) {
                                                                        if (iHashCode2 != 92734940) {
                                                                            b3 = -1;
                                                                        } else {
                                                                            b3 = 1;
                                                                        }
                                                                    } else if (strZza7.equals("center")) {
                                                                        b3 = 0;
                                                                    } else {
                                                                        b3 = -1;
                                                                    }
                                                                    if (b3 == 0) {
                                                                        f6 = f + (f5 / 2.0f);
                                                                        i5 = 1;
                                                                    } else if (b3 != 1) {
                                                                        f6 = f;
                                                                        i5 = 0;
                                                                    } else {
                                                                        f6 = f + f5;
                                                                        i5 = 2;
                                                                    }
                                                                } else {
                                                                    f6 = f;
                                                                    i5 = 0;
                                                                }
                                                                float f11119 = 1.0f / i3;
                                                                strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                if (strZza5 != null) {
                                                                    strZza6 = zzfuk.zza(strZza5);
                                                                    iHashCode = strZza6.hashCode();
                                                                    if (iHashCode != 3694) {
                                                                        if (iHashCode != 3553396) {
                                                                            if (iHashCode != 3553576) {
                                                                                b2 = -1;
                                                                            } else {
                                                                                b2 = 2;
                                                                            }
                                                                        } else if (strZza6.equals("tblr")) {
                                                                            b2 = 1;
                                                                        } else {
                                                                            b2 = -1;
                                                                        }
                                                                    } else if (strZza6.equals("tb")) {
                                                                        b2 = 0;
                                                                    } else {
                                                                        b2 = -1;
                                                                    }
                                                                    if (b2 != 0) {
                                                                        i6 = 2;
                                                                    } else {
                                                                        i6 = 2;
                                                                    }
                                                                } else {
                                                                    i6 = Integer.MIN_VALUE;
                                                                }
                                                                zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f11119, i6);
                                                            }
                                                        } catch (NumberFormatException unused115) {
                                                            zzea.zzf("TtmlParser", "Ignoring region with malformed origin: ".concat(strZza2));
                                                            str4 = str2;
                                                        }
                                                    }
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                    f3 = f2;
                                                    strZza3 = zzey.zza(xmlPullParserNewPullParser, "extent");
                                                    if (strZza3 == null) {
                                                        strZza3 = zzaluVar.zzF();
                                                    }
                                                    if (strZza3 != null) {
                                                        matcher = zzb.matcher(strZza3);
                                                        str4 = str2;
                                                        matcher2 = zzf.matcher(strZza3);
                                                        if (matcher.matches()) {
                                                            try {
                                                                String strGroup11114 = matcher.group(1);
                                                                strGroup11114.getClass();
                                                                float f111110 = Float.parseFloat(strGroup11114) / 100.0f;
                                                                String strGroup11115 = matcher.group(2);
                                                                strGroup11115.getClass();
                                                                f5 = Float.parseFloat(strGroup11115) / 100.0f;
                                                                f4 = f111110;
                                                                strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                if (strZza4 != null) {
                                                                    strZza7 = zzfuk.zza(strZza4);
                                                                    iHashCode2 = strZza7.hashCode();
                                                                    if (iHashCode2 != -1364013995) {
                                                                        if (iHashCode2 != 92734940) {
                                                                            b3 = -1;
                                                                        } else {
                                                                            b3 = 1;
                                                                        }
                                                                    } else if (strZza7.equals("center")) {
                                                                        b3 = 0;
                                                                    } else {
                                                                        b3 = -1;
                                                                    }
                                                                    if (b3 == 0) {
                                                                        f6 = f + (f5 / 2.0f);
                                                                        i5 = 1;
                                                                    } else if (b3 != 1) {
                                                                        f6 = f;
                                                                        i5 = 0;
                                                                    } else {
                                                                        f6 = f + f5;
                                                                        i5 = 2;
                                                                    }
                                                                } else {
                                                                    f6 = f;
                                                                    i5 = 0;
                                                                }
                                                                float f111111 = 1.0f / i3;
                                                                strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                if (strZza5 != null) {
                                                                    strZza6 = zzfuk.zza(strZza5);
                                                                    iHashCode = strZza6.hashCode();
                                                                    if (iHashCode != 3694) {
                                                                        if (iHashCode != 3553396) {
                                                                            if (iHashCode != 3553576) {
                                                                                b2 = -1;
                                                                            } else {
                                                                                b2 = 2;
                                                                            }
                                                                        } else if (strZza6.equals("tblr")) {
                                                                            b2 = 1;
                                                                        } else {
                                                                            b2 = -1;
                                                                        }
                                                                    } else if (strZza6.equals("tb")) {
                                                                        b2 = 0;
                                                                    } else {
                                                                        b2 = -1;
                                                                    }
                                                                    if (b2 != 0) {
                                                                        i6 = 2;
                                                                    } else {
                                                                        i6 = 2;
                                                                    }
                                                                } else {
                                                                    i6 = Integer.MIN_VALUE;
                                                                }
                                                                zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f111111, i6);
                                                            } catch (NumberFormatException unused116) {
                                                                zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                zzalsVar = null;
                                                            }
                                                        } else if (!matcher2.matches()) {
                                                            zzea.zzf("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strZza2)));
                                                            zzalsVar = null;
                                                        } else if (zzalqVar == null) {
                                                            zzea.zzf("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strZza2)));
                                                            zzalsVar = null;
                                                        } else {
                                                            try {
                                                                String strGroup11116 = matcher2.group(1);
                                                                strGroup11116.getClass();
                                                                int i1116 = Integer.parseInt(strGroup11116);
                                                                String strGroup11117 = matcher2.group(2);
                                                                strGroup11117.getClass();
                                                                int i1117 = Integer.parseInt(strGroup11117);
                                                                float f111112 = i1116 / zzalqVar.zza;
                                                                f5 = i1117 / zzalqVar.zzb;
                                                                f4 = f111112;
                                                                strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                                if (strZza4 != null) {
                                                                    strZza7 = zzfuk.zza(strZza4);
                                                                    iHashCode2 = strZza7.hashCode();
                                                                    if (iHashCode2 != -1364013995) {
                                                                        if (iHashCode2 != 92734940) {
                                                                            b3 = -1;
                                                                        } else {
                                                                            b3 = 1;
                                                                        }
                                                                    } else if (strZza7.equals("center")) {
                                                                        b3 = 0;
                                                                    } else {
                                                                        b3 = -1;
                                                                    }
                                                                    if (b3 == 0) {
                                                                        f6 = f + (f5 / 2.0f);
                                                                        i5 = 1;
                                                                    } else if (b3 != 1) {
                                                                        f6 = f;
                                                                        i5 = 0;
                                                                    } else {
                                                                        f6 = f + f5;
                                                                        i5 = 2;
                                                                    }
                                                                } else {
                                                                    f6 = f;
                                                                    i5 = 0;
                                                                }
                                                                float f111113 = 1.0f / i3;
                                                                strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                                if (strZza5 != null) {
                                                                    strZza6 = zzfuk.zza(strZza5);
                                                                    iHashCode = strZza6.hashCode();
                                                                    if (iHashCode != 3694) {
                                                                        if (iHashCode != 3553396) {
                                                                            if (iHashCode != 3553576) {
                                                                                b2 = -1;
                                                                            } else {
                                                                                b2 = 2;
                                                                            }
                                                                        } else if (strZza6.equals("tblr")) {
                                                                            b2 = 1;
                                                                        } else {
                                                                            b2 = -1;
                                                                        }
                                                                    } else if (strZza6.equals("tb")) {
                                                                        b2 = 0;
                                                                    } else {
                                                                        b2 = -1;
                                                                    }
                                                                    if (b2 != 0) {
                                                                        i6 = 2;
                                                                    } else {
                                                                        i6 = 2;
                                                                    }
                                                                } else {
                                                                    i6 = Integer.MIN_VALUE;
                                                                }
                                                                zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f111113, i6);
                                                            } catch (NumberFormatException unused117) {
                                                                zzea.zzf("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZza2)));
                                                                zzalsVar = null;
                                                            }
                                                        }
                                                    } else {
                                                        str4 = str2;
                                                        f4 = 1.0f;
                                                        f5 = 1.0f;
                                                        strZza4 = zzey.zza(xmlPullParserNewPullParser, "displayAlign");
                                                        if (strZza4 != null) {
                                                            strZza7 = zzfuk.zza(strZza4);
                                                            iHashCode2 = strZza7.hashCode();
                                                            if (iHashCode2 != -1364013995) {
                                                                if (iHashCode2 != 92734940) {
                                                                    b3 = -1;
                                                                } else {
                                                                    b3 = 1;
                                                                }
                                                            } else if (strZza7.equals("center")) {
                                                                b3 = 0;
                                                            } else {
                                                                b3 = -1;
                                                            }
                                                            if (b3 == 0) {
                                                                f6 = f + (f5 / 2.0f);
                                                                i5 = 1;
                                                            } else if (b3 != 1) {
                                                                f6 = f;
                                                                i5 = 0;
                                                            } else {
                                                                f6 = f + f5;
                                                                i5 = 2;
                                                            }
                                                        } else {
                                                            f6 = f;
                                                            i5 = 0;
                                                        }
                                                        float f111114 = 1.0f / i3;
                                                        strZza5 = zzey.zza(xmlPullParserNewPullParser, "writingMode");
                                                        if (strZza5 != null) {
                                                            strZza6 = zzfuk.zza(strZza5);
                                                            iHashCode = strZza6.hashCode();
                                                            if (iHashCode != 3694) {
                                                                if (iHashCode != 3553396) {
                                                                    if (iHashCode != 3553576) {
                                                                        b2 = -1;
                                                                    } else {
                                                                        b2 = 2;
                                                                    }
                                                                } else if (strZza6.equals("tblr")) {
                                                                    b2 = 1;
                                                                } else {
                                                                    b2 = -1;
                                                                }
                                                            } else if (strZza6.equals("tb")) {
                                                                b2 = 0;
                                                            } else {
                                                                b2 = -1;
                                                            }
                                                            if (b2 != 0) {
                                                                i6 = 2;
                                                            } else {
                                                                i6 = 2;
                                                            }
                                                        } else {
                                                            i6 = Integer.MIN_VALUE;
                                                        }
                                                        zzalsVar = new zzals(strZza, f3, f6, 0, i5, f4, f5, 1, f111114, i6);
                                                    }
                                                }
                                            } else {
                                                str4 = str2;
                                                zzalsVar = null;
                                            }
                                            if (zzalsVar != null) {
                                                map2.put(zzalsVar.zza, zzalsVar);
                                            }
                                        } else if (zzey.zzc(xmlPullParserNewPullParser, str2)) {
                                            do {
                                                xmlPullParserNewPullParser.next();
                                                if (zzey.zzc(xmlPullParserNewPullParser, "image") && (strZza10 = zzey.zza(xmlPullParserNewPullParser, "id")) != null) {
                                                    map3.put(strZza10, xmlPullParserNewPullParser.nextText());
                                                }
                                            } while (!zzey.zzb(xmlPullParserNewPullParser, str2));
                                        }
                                        if (zzey.zzb(xmlPullParserNewPullParser, "head")) {
                                            zzalpVar3 = zzalpVar;
                                            arrayDeque = arrayDeque2;
                                        } else {
                                            zzalpVar = zzalpVar;
                                            str2 = str4;
                                        }
                                    }
                                    str4 = str2;
                                    if (zzey.zzb(xmlPullParserNewPullParser, "head")) {
                                        zzalpVar3 = zzalpVar;
                                        arrayDeque = arrayDeque2;
                                    } else {
                                        zzalpVar = zzalpVar;
                                        str2 = str4;
                                    }
                                }
                            } else {
                                zzalpVar2 = zzalpVar;
                                try {
                                    attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                    zzalpVar4 = null;
                                    zzaluVarZzf = zzf(xmlPullParserNewPullParser, null);
                                    strArr = null;
                                    strSubstring = null;
                                    str3 = str;
                                    i4 = 0;
                                    jZzc = -9223372036854775807L;
                                    jZzc2 = -9223372036854775807L;
                                    jZzc3 = -9223372036854775807L;
                                    while (i4 < attributeCount) {
                                        try {
                                            try {
                                                attributeName = xmlPullParserNewPullParser.getAttributeName(i4);
                                                attributeValue = xmlPullParserNewPullParser.getAttributeValue(i4);
                                                int i25 = attributeCount;
                                                switch (attributeName.hashCode()) {
                                                    case -934795532:
                                                        if (attributeName.equals("region")) {
                                                            b = 4;
                                                        } else {
                                                            b = -1;
                                                        }
                                                        break;
                                                    case 99841:
                                                        if (attributeName.equals("dur")) {
                                                            b = 2;
                                                        } else {
                                                            b = -1;
                                                        }
                                                        break;
                                                    case 100571:
                                                        if (attributeName.equals("end")) {
                                                            b = 1;
                                                        } else {
                                                            b = -1;
                                                        }
                                                        break;
                                                    case 93616297:
                                                        if (attributeName.equals("begin")) {
                                                            b = 0;
                                                        } else {
                                                            b = -1;
                                                        }
                                                        break;
                                                    case 109780401:
                                                        if (attributeName.equals("style")) {
                                                            b = 3;
                                                        } else {
                                                            b = -1;
                                                        }
                                                        break;
                                                    case 1292595405:
                                                        if (attributeName.equals("backgroundImage")) {
                                                            b = 5;
                                                        } else {
                                                            b = -1;
                                                        }
                                                        break;
                                                    default:
                                                        b = -1;
                                                        break;
                                                }
                                                if (b == 0) {
                                                    zzalpVar6 = zzalpVar2;
                                                    jZzc2 = zzc(attributeValue, zzalpVar6);
                                                } else if (b == 1) {
                                                    zzalpVar6 = zzalpVar2;
                                                    jZzc = zzc(attributeValue, zzalpVar6);
                                                } else if (b != 2) {
                                                    if (b == 3) {
                                                        strArrZzg = zzg(attributeValue);
                                                        if (strArrZzg.length > 0) {
                                                            strArr = strArrZzg;
                                                        }
                                                    } else if (b != 4) {
                                                        if (b != 5 && attributeValue.startsWith("#")) {
                                                            strSubstring = attributeValue.substring(1);
                                                        }
                                                    } else if (map2.containsKey(attributeValue)) {
                                                        str3 = attributeValue;
                                                    }
                                                    zzalpVar6 = zzalpVar2;
                                                } else {
                                                    zzalpVar6 = zzalpVar2;
                                                    jZzc3 = zzc(attributeValue, zzalpVar6);
                                                }
                                                i4++;
                                                zzalpVar2 = zzalpVar6;
                                                attributeCount = i25;
                                                zzalpVar4 = null;
                                            } catch (zzakn e14) {
                                                zzaknVar = e14;
                                                zzalpVar3 = zzalpVar2;
                                                arrayDeque = arrayDeque2;
                                                zzea.zzg("TtmlParser", "Suppressing parser error", zzaknVar);
                                                zzalpVar8 = zzalpVar3;
                                                i9 = 1;
                                                xmlPullParserNewPullParser.next();
                                                eventType = xmlPullParserNewPullParser.getEventType();
                                                arrayDeque2 = arrayDeque;
                                                str5 = str;
                                                zzalpVar7 = zzalpVar7;
                                                str6 = str6;
                                            }
                                        } catch (zzakn e15) {
                                            zzaknVar = e15;
                                            zzalpVar3 = zzalpVar4;
                                        }
                                    }
                                    zzalpVar5 = zzalpVar2;
                                    if (zzaloVar2 != null) {
                                        j5 = zzaloVar2.zzd;
                                        if (j5 != -9223372036854775807L) {
                                            if (jZzc2 != -9223372036854775807L) {
                                                j = jZzc2 + j5;
                                            } else {
                                                j = -9223372036854775807L;
                                            }
                                            if (jZzc != -9223372036854775807L) {
                                                jZzc += j5;
                                                zzaloVar = zzaloVar2;
                                                j2 = -9223372036854775807L;
                                            } else {
                                                zzaloVar = zzaloVar2;
                                                j2 = -9223372036854775807L;
                                                jZzc = -9223372036854775807L;
                                            }
                                        } else {
                                            zzaloVar = zzaloVar2;
                                            j = jZzc2;
                                            j2 = -9223372036854775807L;
                                        }
                                    } else {
                                        j = jZzc2;
                                        zzaloVar = null;
                                        j2 = -9223372036854775807L;
                                    }
                                    if (jZzc != j2) {
                                        zzalpVar3 = zzalpVar5;
                                        j3 = jZzc;
                                    } else if (jZzc3 != j2) {
                                        zzalpVar3 = zzalpVar5;
                                        j3 = j + jZzc3;
                                    } else if (zzaloVar != null) {
                                        zzalpVar3 = zzalpVar5;
                                        try {
                                            j4 = zzaloVar.zze;
                                            if (j4 != j2) {
                                                j3 = j4;
                                            } else {
                                                j3 = j2;
                                            }
                                        } catch (zzakn e16) {
                                            zzaknVar = e16;
                                            arrayDeque = arrayDeque2;
                                            zzea.zzg("TtmlParser", "Suppressing parser error", zzaknVar);
                                            zzalpVar8 = zzalpVar3;
                                            i9 = 1;
                                        }
                                    } else {
                                        zzalpVar3 = zzalpVar5;
                                        j3 = j2;
                                    }
                                    try {
                                        zzaloVarZzb = zzalo.zzb(xmlPullParserNewPullParser.getName(), j, j3, zzaluVarZzf, strArr, str3, strSubstring, zzaloVar);
                                        arrayDeque = arrayDeque2;
                                        try {
                                            arrayDeque.push(zzaloVarZzb);
                                            if (zzaloVar2 != null) {
                                                zzaloVar2.zzf(zzaloVarZzb);
                                            }
                                        } catch (zzakn e17) {
                                            e = e17;
                                            zzaknVar = e;
                                            zzea.zzg("TtmlParser", "Suppressing parser error", zzaknVar);
                                            zzalpVar8 = zzalpVar3;
                                            i9 = 1;
                                        }
                                    } catch (zzakn e18) {
                                        e = e18;
                                        arrayDeque = arrayDeque2;
                                        zzaknVar = e;
                                        zzea.zzg("TtmlParser", "Suppressing parser error", zzaknVar);
                                        zzalpVar8 = zzalpVar3;
                                        i9 = 1;
                                        xmlPullParserNewPullParser.next();
                                        eventType = xmlPullParserNewPullParser.getEventType();
                                        arrayDeque2 = arrayDeque;
                                        str5 = str;
                                        zzalpVar7 = zzalpVar7;
                                        str6 = str6;
                                    }
                                } catch (zzakn e19) {
                                    e = e19;
                                    zzalpVar3 = zzalpVar2;
                                }
                            }
                            i10 = i3;
                            zzalqVar2 = zzalqVar;
                            zzalpVar8 = zzalpVar3;
                        } else {
                            zzea.zze("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            zzalpVar8 = zzalpVar;
                            arrayDeque = arrayDeque2;
                        }
                        i9 = 1;
                    } else {
                        str6 = str6;
                        arrayDeque = arrayDeque2;
                        zzalpVar7 = zzalpVar7;
                        zzalvVar = zzalvVar;
                        i9 = i9;
                        if (eventType == 4) {
                            zzaloVar2.getClass();
                            zzaloVar2.zzf(zzalo.zzc(xmlPullParserNewPullParser.getText()));
                        } else if (eventType == 3) {
                            if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                zzalo zzaloVar3 = (zzalo) arrayDeque.peek();
                                zzaloVar3.getClass();
                                zzalvVar = new zzalv(zzaloVar3, map, map2, map3);
                            } else {
                                zzalvVar = zzalvVar;
                            }
                            arrayDeque.pop();
                        }
                        i9 = i9;
                    }
                    zzalvVar = zzalvVar;
                    i9 = i9;
                } else {
                    str = str5;
                    str6 = str6;
                    arrayDeque = arrayDeque2;
                    zzalpVar7 = zzalpVar7;
                    zzalvVar = zzalvVar;
                    i9 = i9;
                    if (eventType == 2) {
                        i9++;
                        zzalvVar = zzalvVar;
                    } else if (eventType == 3) {
                        i9--;
                        zzalvVar = zzalvVar;
                    } else {
                        zzalvVar = zzalvVar;
                        i9 = i9;
                    }
                }
                xmlPullParserNewPullParser.next();
                eventType = xmlPullParserNewPullParser.getEventType();
                arrayDeque2 = arrayDeque;
                str5 = str;
                zzalpVar7 = zzalpVar7;
                str6 = str6;
            }
            zzalv zzalvVar2 = zzalvVar;
            zzalvVar2.getClass();
            return zzalvVar2;
        } catch (IOException e20) {
            throw new IllegalStateException("Unexpected error when reading input.", e20);
        } catch (XmlPullParserException e21) {
            throw new IllegalStateException("Unable to decode source", e21);
        }
    }

    public zzalr() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.zzi = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0042 */
    @Nullable
    private static Layout.Alignment zzd(String str) {
        byte b;
        switch (zzfuk.zza(str)) {
            case "center":
                b = 4;
                break;
            case "end":
                b = 3;
                break;
            case "left":
                b = 0;
                break;
            case "right":
                b = 2;
                break;
            case "start":
                b = 1;
                break;
            default:
                b = -1;
                break;
        }
        if (b != 0 && b != 1) {
            if (b != 2 && b != 3) {
                if (b != 4) {
                    return null;
                }
                return Layout.Alignment.ALIGN_CENTER;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_NORMAL;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static zzalu zzf(XmlPullParser xmlPullParser, zzalu zzaluVar) {
        Matcher matcher;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            byte b = -1;
            switch (xmlPullParser.getAttributeName(i)) {
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        zzaluVar = zze(zzaluVar);
                        zzaluVar.zzt(attributeValue);
                        break;
                    }
                    break;
                case "backgroundColor":
                    zzaluVar = zze(zzaluVar);
                    try {
                        zzaluVar.zzm(zzdl.zzb(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        zzea.zzf("TtmlParser", "Failed parsing background value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                    break;
                case "color":
                    zzaluVar = zze(zzaluVar);
                    try {
                        zzaluVar.zzp(zzdl.zzb(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused2) {
                        zzea.zzf("TtmlParser", "Failed parsing color value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                    break;
                case "fontFamily":
                    zzaluVar = zze(zzaluVar);
                    zzaluVar.zzq(attributeValue);
                    break;
                case "fontSize":
                    try {
                        zzaluVar = zze(zzaluVar);
                        String str = zzex.zza;
                        String[] strArrSplit = attributeValue.split("\\s+", -1);
                        int length = strArrSplit.length;
                        if (length == 1) {
                            matcher = zze.matcher(attributeValue);
                        } else if (length == 2) {
                            matcher = zze.matcher(strArrSplit[1]);
                            zzea.zzf("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                        } else {
                            throw new zzakn("Invalid number of entries for fontSize: " + length + ".");
                        }
                        if (matcher.matches()) {
                            String strGroup = matcher.group(3);
                            strGroup.getClass();
                            int iHashCode = strGroup.hashCode();
                            if (iHashCode != 37) {
                                if (iHashCode != 3240) {
                                    if (iHashCode == 3592 && strGroup.equals("px")) {
                                        b = 0;
                                    }
                                } else if (strGroup.equals("em")) {
                                    b = 1;
                                }
                            } else if (strGroup.equals("%")) {
                                b = 2;
                            }
                            if (b != 0) {
                                if (b != 1) {
                                    if (b == 2) {
                                        zzaluVar.zzs(3);
                                    } else {
                                        throw new zzakn("Invalid unit for fontSize: '" + strGroup + "'.");
                                    }
                                } else {
                                    zzaluVar.zzs(2);
                                }
                            } else {
                                zzaluVar.zzs(1);
                            }
                            String strGroup2 = matcher.group(1);
                            strGroup2.getClass();
                            zzaluVar.zzr(Float.parseFloat(strGroup2));
                        } else {
                            throw new zzakn("Invalid expression for fontSize: '" + attributeValue + "'.");
                        }
                        break;
                    } catch (zzakn unused3) {
                        zzea.zzf("TtmlParser", "Failed parsing fontSize value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                    break;
                case "fontWeight":
                    zzaluVar = zze(zzaluVar);
                    zzaluVar.zzn("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "fontStyle":
                    zzaluVar = zze(zzaluVar);
                    zzaluVar.zzu("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "textAlign":
                    zzaluVar = zze(zzaluVar);
                    zzaluVar.zzB(zzd(attributeValue));
                    break;
                case "multiRowAlign":
                    zzaluVar = zze(zzaluVar);
                    zzaluVar.zzw(zzd(attributeValue));
                    break;
                case "textCombine":
                    String strZza = zzfuk.zza(attributeValue);
                    int iHashCode2 = strZza.hashCode();
                    if (iHashCode2 != 96673) {
                        if (iHashCode2 == 3387192 && strZza.equals("none")) {
                            b = 0;
                        }
                    } else if (strZza.equals("all")) {
                        b = 1;
                    }
                    if (b != 0) {
                        if (b == 1) {
                            zzaluVar = zze(zzaluVar);
                            zzaluVar.zzC(true);
                        }
                        break;
                    } else {
                        zzaluVar = zze(zzaluVar);
                        zzaluVar.zzC(false);
                        break;
                    }
                    break;
                case "ruby":
                    String strZza2 = zzfuk.zza(attributeValue);
                    switch (strZza2.hashCode()) {
                        case -618561360:
                            if (strZza2.equals("baseContainer")) {
                                b = 2;
                            }
                            break;
                        case -410956671:
                            if (strZza2.equals("container")) {
                                b = 0;
                            }
                            break;
                        case -250518009:
                            if (strZza2.equals("delimiter")) {
                                b = 5;
                            }
                            break;
                        case -136074796:
                            if (strZza2.equals("textContainer")) {
                                b = 4;
                            }
                            break;
                        case 3016401:
                            if (strZza2.equals("base")) {
                                b = 1;
                            }
                            break;
                        case 3556653:
                            if (strZza2.equals("text")) {
                                b = 3;
                            }
                            break;
                    }
                    if (b != 0) {
                        if (b != 1 && b != 2) {
                            if (b != 3 && b != 4) {
                                if (b == 5) {
                                    zzaluVar = zze(zzaluVar);
                                    zzaluVar.zzz(4);
                                }
                            } else {
                                zzaluVar = zze(zzaluVar);
                                zzaluVar.zzz(3);
                            }
                        } else {
                            zzaluVar = zze(zzaluVar);
                            zzaluVar.zzz(2);
                        }
                        break;
                    } else {
                        zzaluVar = zze(zzaluVar);
                        zzaluVar.zzz(1);
                        break;
                    }
                    break;
                case "rubyPosition":
                    String strZza3 = zzfuk.zza(attributeValue);
                    int iHashCode3 = strZza3.hashCode();
                    if (iHashCode3 != -1392885889) {
                        if (iHashCode3 == 92734940 && strZza3.equals("after")) {
                            b = 1;
                        }
                    } else if (strZza3.equals("before")) {
                        b = 0;
                    }
                    if (b != 0) {
                        if (b == 1) {
                            zzaluVar = zze(zzaluVar);
                            zzaluVar.zzy(2);
                        }
                        break;
                    } else {
                        zzaluVar = zze(zzaluVar);
                        zzaluVar.zzy(1);
                        break;
                    }
                    break;
                case "textDecoration":
                    String strZza4 = zzfuk.zza(attributeValue);
                    switch (strZza4.hashCode()) {
                        case -1461280213:
                            if (strZza4.equals("nounderline")) {
                                b = 3;
                            }
                            break;
                        case -1026963764:
                            if (strZza4.equals("underline")) {
                                b = 2;
                            }
                            break;
                        case 913457136:
                            if (strZza4.equals("nolinethrough")) {
                                b = 1;
                            }
                            break;
                        case 1679736913:
                            if (strZza4.equals("linethrough")) {
                                b = 0;
                            }
                            break;
                    }
                    if (b != 0) {
                        if (b != 1) {
                            if (b != 2) {
                                if (b == 3) {
                                    zzaluVar = zze(zzaluVar);
                                    zzaluVar.zzE(false);
                                }
                            } else {
                                zzaluVar = zze(zzaluVar);
                                zzaluVar.zzE(true);
                            }
                        } else {
                            zzaluVar = zze(zzaluVar);
                            zzaluVar.zzv(false);
                        }
                        break;
                    } else {
                        zzaluVar = zze(zzaluVar);
                        zzaluVar.zzv(true);
                        break;
                    }
                    break;
                case "textEmphasis":
                    zzaluVar = zze(zzaluVar);
                    zzaluVar.zzD(zzaln.zza(attributeValue));
                    break;
                case "shear":
                    zzaluVar = zze(zzaluVar);
                    Matcher matcher2 = zza.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (!matcher2.matches()) {
                        zzea.zzf("TtmlParser", "Invalid value for shear: ".concat(String.valueOf(attributeValue)));
                    } else {
                        try {
                            String strGroup3 = matcher2.group(1);
                            strGroup3.getClass();
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup3)));
                        } catch (NumberFormatException e) {
                            zzea.zzg("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(attributeValue)), e);
                        }
                        break;
                    }
                    zzaluVar.zzA(fMin);
                    break;
                case "origin":
                    zzaluVar = zze(zzaluVar);
                    zzaluVar.zzx(attributeValue);
                    break;
                case "extent":
                    zzaluVar = zze(zzaluVar);
                    zzaluVar.zzo(attributeValue);
                    break;
            }
        }
        return zzaluVar;
    }

    private static String[] zzg(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return new String[0];
        }
        String str2 = zzex.zza;
        return strTrim.split("\\s+", -1);
    }

    public final void zza(byte[] bArr, int i, int i2, zzakq zzakqVar, zzdn zzdnVar) {
        zzakl.zza(zzb(bArr, i, i2), zzakqVar, zzdnVar);
    }
}
