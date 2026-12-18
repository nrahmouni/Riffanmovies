package m4;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import e5.f0;
import e5.h0;
import e5.i0;
import e5.n;
import io.bidmachine.media3.ui.R;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: DashManifestParser.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class c extends DefaultHandler implements com.google.android.exoplayer2.upstream.e.a<b> {
    public static final Pattern b = Pattern.compile("(\\d+)(?:/(\\d+))?");
    public static final Pattern c = Pattern.compile("CC([1-4])=.*");
    public static final Pattern d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    public final XmlPullParserFactory a;

    public static int A(List<d> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            d dVar = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(dVar.a) && (str = dVar.b) != null) {
                Matcher matcher = c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                e5.k.h("MpdParser", "Unable to parse CEA-608 channel number from: " + dVar.b);
            }
        }
        return -1;
    }

    public static int B(List<d> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            d dVar = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(dVar.a) && (str = dVar.b) != null) {
                Matcher matcher = d.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                e5.k.h("MpdParser", "Unable to parse CEA-708 service block number from: " + dVar.b);
            }
        }
        return -1;
    }

    public static long F(XmlPullParser xmlPullParser, String str, long j2) throws ParserException {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j2 : h0.m0(attributeValue);
    }

    public static int H(XmlPullParser xmlPullParser) {
        String strB0 = h0.B0(xmlPullParser.getAttributeValue(null, "value"));
        if (strB0 == null) {
            return -1;
        }
        switch (strB0) {
            case "4000":
                return 1;
            case "a000":
                return 2;
            case "f801":
                return 6;
            case "fa01":
                return 8;
            default:
                return -1;
        }
    }

    public static long I(XmlPullParser xmlPullParser, String str, long j2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j2 : h0.n0(attributeValue);
    }

    public static String J(List<d> list) {
        for (int i = 0; i < list.size(); i++) {
            d dVar = list.get(i);
            String str = dVar.a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(dVar.b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(dVar.b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    public static float N(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f;
        }
        Matcher matcher = b.matcher(attributeValue);
        if (!matcher.matches()) {
            return f;
        }
        int i = Integer.parseInt(matcher.group(1));
        String strGroup = matcher.group(2);
        return !TextUtils.isEmpty(strGroup) ? i / Integer.parseInt(strGroup) : i;
    }

    public static int P(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    public static long R(List<d> list) {
        for (int i = 0; i < list.size(); i++) {
            d dVar = list.get(i);
            if ("http://dashif.org/guidelines/last-segment-number".equalsIgnoreCase(dVar.a)) {
                return Long.parseLong(dVar.b);
            }
        }
        return -1L;
    }

    public static long S(XmlPullParser xmlPullParser, String str, long j2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j2 : Long.parseLong(attributeValue);
    }

    public static String h0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    public static int o(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        e5.a.f(i == i2);
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0082 */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea */
    public Pair<String, DrmInitData.SchemeData> C(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue;
        String attributeValue2 = null;
        byte[] bArrA = null;
        UUID uuid = null;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue3 != null) {
            String strB0 = h0.B0(attributeValue3);
            strB0.hashCode();
            switch (strB0) {
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = j3.j.e;
                    attributeValue = null;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = j3.j.d;
                    attributeValue = null;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    String strB = i0.b(xmlPullParser, "default_KID");
                    if (!TextUtils.isEmpty(strB) && !"00000000-0000-0000-0000-000000000000".equals(strB)) {
                        String[] strArrSplit = strB.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i = 0; i < strArrSplit.length; i++) {
                            uuidArr[i] = UUID.fromString(strArrSplit[i]);
                        }
                        uuid = j3.j.b;
                        bArrA = u3.j.b(uuid, uuidArr, null);
                        break;
                    } else {
                        break;
                    }
                    break;
                default:
                    attributeValue = null;
                    break;
            }
        } else {
            attributeValue = null;
        }
        do {
            xmlPullParser.next();
            if (i0.f(xmlPullParser, "ms:laurl")) {
                attributeValue2 = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (bArrA == null && i0.g(xmlPullParser, "pssh") && xmlPullParser.next() == 4) {
                byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                UUID uuidD = u3.j.d(bArrDecode);
                if (uuidD == null) {
                    e5.k.h("MpdParser", "Skipping malformed cenc:pssh data");
                    uuid = uuidD;
                    bArrA = null;
                } else {
                    bArrA = bArrDecode;
                    uuid = uuidD;
                }
            } else if (bArrA == null) {
                UUID uuid2 = j3.j.e;
                if (uuid2.equals(uuid) && i0.f(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    bArrA = u3.j.a(uuid2, Base64.decode(xmlPullParser.getText(), 0));
                } else {
                    t(xmlPullParser);
                }
            } else {
                t(xmlPullParser);
            }
        } while (!i0.d(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new DrmInitData.SchemeData(uuid, attributeValue2, "video/mp4", bArrA) : null);
    }

    public int D(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        return "text".equals(attributeValue) ? 3 : -1;
    }

    public int E(@Nullable String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "subtitle":
                return 128;
            case "description":
                return 512;
            case "enhanced-audio-intelligibility":
                return 2048;
            case "alternate":
                return 2;
            case "dub":
                return 16;
            case "main":
                return 1;
            case "sign":
                return 256;
            case "caption":
                return 64;
            case "commentary":
                return 8;
            case "emergency":
                return 32;
            case "supplementary":
                return 4;
            default:
                return 0;
        }
    }

    public h W(XmlPullParser xmlPullParser, String str, String str2) {
        long j2;
        long j4;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j2 = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j4 = (Long.parseLong(strArrSplit[1]) - j2) + 1;
            }
            return h(attributeValue, j2, j4);
        }
        j2 = 0;
        j4 = -1;
        return h(attributeValue, j2, j4);
    }

    public a X(XmlPullParser xmlPullParser, String str, @Nullable String str2, @Nullable String str3, int i, int i2, float f, int i3, int i4, @Nullable String str4, List<d> list, List<d> list2, List<d> list3, List<d> list4, @Nullable j jVar, long j2) throws XmlPullParserException, IOException {
        String str5;
        j jVarD0;
        String str6;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        int iP = P(xmlPullParser, "bandwidth", -1);
        String strH0 = h0(xmlPullParser, "mimeType", str2);
        String strH1 = h0(xmlPullParser, "codecs", str3);
        int iP2 = P(xmlPullParser, "width", i);
        int iP3 = P(xmlPullParser, "height", i2);
        float fN = N(xmlPullParser, f);
        int iP4 = P(xmlPullParser, "audioSamplingRate", i4);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(list3);
        ArrayList arrayList4 = new ArrayList(list4);
        j jVarB0 = jVar;
        String str7 = null;
        boolean z = false;
        String strZ = str;
        int iY = i3;
        while (true) {
            xmlPullParser.next();
            if (i0.f(xmlPullParser, "BaseURL")) {
                if (z) {
                    str5 = strZ;
                    iP4 = iP4;
                    iP = iP;
                    iY = iY;
                    str6 = str5;
                } else {
                    strZ = z(xmlPullParser, strZ);
                    z = true;
                    str6 = strZ;
                }
            } else if (i0.f(xmlPullParser, "AudioChannelConfiguration")) {
                iY = y(xmlPullParser);
                str6 = strZ;
                iP4 = iP4;
                iP = iP;
            } else {
                if (i0.f(xmlPullParser, "SegmentBase")) {
                    jVarB0 = b0(xmlPullParser, (j.e) jVarB0);
                } else {
                    if (i0.f(xmlPullParser, "SegmentList")) {
                        iP4 = iP4;
                        iP = iP;
                        jVarD0 = c0(xmlPullParser, (j.b) jVarB0, j2);
                    } else {
                        iP4 = iP4;
                        iP = iP;
                        if (i0.f(xmlPullParser, "SegmentTemplate")) {
                            jVarD0 = d0(xmlPullParser, (j.c) jVarB0, list4, j2);
                        } else {
                            if (i0.f(xmlPullParser, "ContentProtection")) {
                                Pair<String, DrmInitData.SchemeData> pairC = C(xmlPullParser);
                                str5 = strZ;
                                Object obj = pairC.first;
                                if (obj != null) {
                                    str7 = (String) obj;
                                }
                                Object obj2 = pairC.second;
                                if (obj2 != null) {
                                    arrayList.add((DrmInitData.SchemeData) obj2);
                                }
                            } else {
                                str5 = strZ;
                                if (i0.f(xmlPullParser, "InbandEventStream")) {
                                    arrayList2.add(G(xmlPullParser, "InbandEventStream"));
                                } else if (i0.f(xmlPullParser, "EssentialProperty")) {
                                    arrayList3.add(G(xmlPullParser, "EssentialProperty"));
                                } else if (i0.f(xmlPullParser, "SupplementalProperty")) {
                                    arrayList4.add(G(xmlPullParser, "SupplementalProperty"));
                                } else {
                                    t(xmlPullParser);
                                }
                            }
                            iY = iY;
                            str6 = str5;
                        }
                    }
                    jVarB0 = jVarD0;
                }
                str6 = strZ;
            }
            if (i0.d(xmlPullParser, "Representation")) {
                break;
            }
            iP4 = iP4;
            strZ = str6;
            iP = iP;
            iY = iY;
        }
        return new a(e(attributeValue, strH0, iP2, iP3, fN, iY, iP4, iP, str4, list, list2, strH1, arrayList3, arrayList4), str6, jVarB0 != null ? jVarB0 : new j.e(), str7, arrayList, arrayList2, -1L);
    }

    public int Y(List<d> list) {
        int iJ0;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            d dVar = list.get(i2);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(dVar.a)) {
                iJ0 = E(dVar.b);
            } else {
                if ("urn:tva:metadata:cs:AudioPurposeCS:2007".equalsIgnoreCase(dVar.a)) {
                    iJ0 = j0(dVar.b);
                }
            }
            i |= iJ0;
        }
        return i;
    }

    public int Z(List<d> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if ("http://dashif.org/guidelines/trickmode".equalsIgnoreCase(list.get(i2).a)) {
                i |= 16384;
            }
        }
        return i;
    }

    public int a0(List<d> list) {
        int iE = 0;
        for (int i = 0; i < list.size(); i++) {
            d dVar = list.get(i);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(dVar.a)) {
                iE |= E(dVar.b);
            }
        }
        return iE;
    }

    public Format e(@Nullable String str, @Nullable String str2, int i, int i2, float f, int i3, int i4, int i5, @Nullable String str3, List<d> list, List<d> list2, @Nullable String str4, List<d> list3, List<d> list4) {
        String str5;
        int iB;
        String strS = s(str2, str4);
        int iG0 = g0(list);
        int iA0 = a0(list) | Y(list2) | Z(list3) | Z(list4);
        if (strS != null) {
            String strJ = "audio/eac3".equals(strS) ? J(list4) : strS;
            if (n.n(strJ)) {
                return Format.A(str, null, str2, strJ, str4, null, i5, i, i2, f, null, iG0, iA0);
            }
            if (n.l(strJ)) {
                return Format.m(str, null, str2, strJ, str4, null, i5, i3, i4, null, iG0, iA0, str3);
            }
            if (u(strJ)) {
                if ("application/cea-608".equals(strJ)) {
                    iB = A(list2);
                } else {
                    iB = "application/cea-708".equals(strJ) ? B(list2) : -1;
                }
                return Format.v(str, null, str2, strJ, str4, i5, iG0, iA0, str3, iB);
            }
            str5 = strJ;
        } else {
            str5 = strS;
        }
        return Format.q(str, null, str2, str5, str4, i5, iG0, iA0, str3);
    }

    public int g0(List<d> list) {
        for (int i = 0; i < list.size(); i++) {
            d dVar = list.get(i);
            if ("urn:mpeg:dash:role:2011".equalsIgnoreCase(dVar.a) && "main".equals(dVar.b)) {
                return 1;
            }
        }
        return 0;
    }

    public int j0(@Nullable String str) {
        if (str == null) {
            return 0;
        }
        byte b2 = -1;
        switch (str.hashCode()) {
            case R.styleable.PlayerView_time_bar_min_update_interval /* 49 */:
                if (str.equals("1")) {
                    b2 = 0;
                }
                break;
            case R.styleable.PlayerView_touch_target_height /* 50 */:
                if (str.equals("2")) {
                    b2 = 1;
                }
                break;
            case R.styleable.PlayerView_unplayed_color /* 51 */:
                if (str.equals("3")) {
                    b2 = 2;
                }
                break;
            case R.styleable.PlayerView_use_artwork /* 52 */:
                if (str.equals("4")) {
                    b2 = 3;
                }
                break;
            case R.styleable.PlayerView_vr_icon /* 54 */:
                if (str.equals("6")) {
                    b2 = 4;
                }
                break;
        }
        switch (b2) {
            case 0:
                return 512;
            case 1:
                return 2048;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 1;
            default:
                return 0;
        }
    }

    @Nullable
    public l k0(XmlPullParser xmlPullParser, String str, @Nullable l lVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? l.b(attributeValue) : lVar;
    }

    public m l0(XmlPullParser xmlPullParser) {
        return n(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    /* JADX INFO: compiled from: DashManifestParser.java */
    public static final class a {
        public final Format a;
        public final String b;
        public final j c;

        @Nullable
        public final String d;
        public final ArrayList<DrmInitData.SchemeData> e;
        public final ArrayList<d> f;
        public final long g;

        public a(Format format, String str, j jVar, @Nullable String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<d> arrayList2, long j2) {
            this.a = format;
            this.b = str;
            this.c = jVar;
            this.d = str2;
            this.e = arrayList;
            this.f = arrayList2;
            this.g = j2;
        }
    }

    public static d G(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strH0 = h0(xmlPullParser, "schemeIdUri", "");
        String strH1 = h0(xmlPullParser, "value", null);
        String strH2 = h0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!i0.d(xmlPullParser, str));
        return new d(strH0, strH1, strH2);
    }

    public static String i0(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                t(xmlPullParser);
            }
        } while (!i0.d(xmlPullParser, str));
        return text;
    }

    @Nullable
    public static String p(@Nullable String str, @Nullable String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        e5.a.f(str.equals(str2));
        return str;
    }

    public Pair<Long, EventMessage> K(XmlPullParser xmlPullParser, String str, String str2, long j2, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        long jS = S(xmlPullParser, "id", 0L);
        long jS2 = S(xmlPullParser, "duration", -9223372036854775807L);
        long jS3 = S(xmlPullParser, "presentationTime", 0L);
        long jR0 = h0.r0(jS2, 1000L, j2);
        long jR1 = h0.r0(jS3, te.i.MAX_MATCHING_FRAME_DIFFERENCE_NS, j2);
        String strH0 = h0(xmlPullParser, "messageData", null);
        byte[] bArrL = L(xmlPullParser, byteArrayOutputStream);
        Long lValueOf = Long.valueOf(jR1);
        if (strH0 != null) {
            bArrL = h0.W(strH0);
        }
        return Pair.create(lValueOf, c(str, str2, jS, jR0, bArrL));
    }

    public e M(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strH0 = h0(xmlPullParser, "schemeIdUri", "");
        String strH1 = h0(xmlPullParser, "value", "");
        long jS = S(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        do {
            xmlPullParser.next();
            if (i0.f(xmlPullParser, "Event")) {
                arrayList.add(K(xmlPullParser, strH0, strH1, jS, byteArrayOutputStream));
            } else {
                t(xmlPullParser);
            }
        } while (!i0.d(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            Pair pair = (Pair) arrayList.get(i);
            jArr[i] = ((Long) pair.first).longValue();
            eventMessageArr[i] = (EventMessage) pair.second;
        }
        return d(strH0, strH1, jS, jArr, eventMessageArr);
    }

    public h O(XmlPullParser xmlPullParser) {
        return W(xmlPullParser, "sourceURL", "range");
    }

    public String Q(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return i0(xmlPullParser, "Label");
    }

    public b T(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        long jF = F(xmlPullParser, "availabilityStartTime", -9223372036854775807L);
        long jI = I(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long jI2 = I(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jI3 = zEquals ? I(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long jI4 = zEquals ? I(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long jI5 = zEquals ? I(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        long jF2 = F(xmlPullParser, "publishTime", -9223372036854775807L);
        ArrayList arrayList = new ArrayList();
        long j2 = zEquals ? -9223372036854775807L : 0L;
        boolean z = false;
        boolean z2 = false;
        g gVarV = null;
        m mVarL0 = null;
        Uri uri = null;
        String strZ = str;
        while (true) {
            xmlPullParser.next();
            long j4 = jI4;
            if (i0.f(xmlPullParser, "BaseURL")) {
                if (z) {
                    strZ = strZ;
                    j2 = j2;
                } else {
                    strZ = z(xmlPullParser, strZ);
                    z = true;
                }
            } else if (i0.f(xmlPullParser, "ProgramInformation")) {
                gVarV = V(xmlPullParser);
            } else if (i0.f(xmlPullParser, "UTCTiming")) {
                mVarL0 = l0(xmlPullParser);
            } else if (i0.f(xmlPullParser, "Location")) {
                uri = Uri.parse(xmlPullParser.nextText());
            } else if (!i0.f(xmlPullParser, "Period") || z2) {
                t(xmlPullParser);
                strZ = strZ;
                j2 = j2;
            } else {
                Pair<f, Long> pairU = U(xmlPullParser, strZ, j2);
                String str2 = strZ;
                f fVar = (f) pairU.first;
                long j5 = j2;
                if (fVar.b != -9223372036854775807L) {
                    long jLongValue = ((Long) pairU.second).longValue();
                    j2 = jLongValue == -9223372036854775807L ? -9223372036854775807L : fVar.b + jLongValue;
                    arrayList.add(fVar);
                } else {
                    if (!zEquals) {
                        throw new ParserException("Unable to determine start of period " + arrayList.size());
                    }
                    z2 = true;
                    j2 = j5;
                }
                strZ = str2;
            }
            if (i0.d(xmlPullParser, "MPD")) {
                if (jI == -9223372036854775807L) {
                    if (j2 != -9223372036854775807L) {
                        jI = j2;
                    } else if (!zEquals) {
                        throw new ParserException("Unable to determine duration of static manifest.");
                    }
                }
                if (arrayList.isEmpty()) {
                    throw new ParserException("No periods found.");
                }
                return f(jF, jI, jI2, zEquals, jI3, j4, jI5, jF2, gVarV, mVarL0, uri, arrayList);
            }
            jI4 = j4;
        }
    }

    public Pair<f, Long> U(XmlPullParser xmlPullParser, String str, long j2) throws XmlPullParserException, IOException {
        String str2;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        long jI = I(xmlPullParser, "start", j2);
        long jI2 = I(xmlPullParser, "duration", -9223372036854775807L);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strZ = str;
        boolean z = false;
        j jVarD0 = null;
        d dVarG = null;
        do {
            xmlPullParser.next();
            if (i0.f(xmlPullParser, "BaseURL")) {
                if (z) {
                    str2 = strZ;
                } else {
                    strZ = z(xmlPullParser, strZ);
                    z = true;
                }
            } else if (i0.f(xmlPullParser, "AdaptationSet")) {
                str2 = strZ;
                arrayList.add(w(xmlPullParser, strZ, jVarD0, jI2));
            } else {
                str2 = strZ;
                if (i0.f(xmlPullParser, "EventStream")) {
                    arrayList2.add(M(xmlPullParser));
                } else if (i0.f(xmlPullParser, "SegmentBase")) {
                    jVarD0 = b0(xmlPullParser, null);
                } else if (i0.f(xmlPullParser, "SegmentList")) {
                    jVarD0 = c0(xmlPullParser, null, jI2);
                } else if (i0.f(xmlPullParser, "SegmentTemplate")) {
                    jVarD0 = d0(xmlPullParser, null, Collections.emptyList(), jI2);
                } else if (i0.f(xmlPullParser, "AssetIdentifier")) {
                    dVarG = G(xmlPullParser, "AssetIdentifier");
                } else {
                    t(xmlPullParser);
                }
            }
            strZ = str2;
        } while (!i0.d(xmlPullParser, "Period"));
        return Pair.create(g(attributeValue, jI, arrayList, arrayList2, dVarG), Long.valueOf(jI2));
    }

    public g V(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strNextText = null;
        String strH0 = h0(xmlPullParser, "moreInformationURL", null);
        String strH1 = h0(xmlPullParser, "lang", null);
        String strNextText2 = null;
        String strNextText3 = null;
        while (true) {
            xmlPullParser.next();
            if (i0.f(xmlPullParser, "Title")) {
                strNextText = xmlPullParser.nextText();
            } else if (i0.f(xmlPullParser, "Source")) {
                strNextText2 = xmlPullParser.nextText();
            } else if (i0.f(xmlPullParser, "Copyright")) {
                strNextText3 = xmlPullParser.nextText();
            } else {
                t(xmlPullParser);
            }
            String str = strNextText3;
            if (i0.d(xmlPullParser, "ProgramInformation")) {
                return new g(strNextText, strNextText2, str, strH0, strH1);
            }
            strNextText3 = str;
        }
    }

    public final long a(List<j.d> list, long j2, long j4, int i, long j5) {
        int iL = i >= 0 ? i + 1 : (int) h0.l(j5 - j2, j4);
        for (int i2 = 0; i2 < iL; i2++) {
            list.add(l(j2, j4));
            j2 += j4;
        }
        return j2;
    }

    public m4.a b(int i, int i2, List<i> list, List<d> list2, List<d> list3, List<d> list4) {
        return new m4.a(i, i2, list, list2, list3, list4);
    }

    public j.e b0(XmlPullParser xmlPullParser, @Nullable j.e eVar) throws XmlPullParserException, IOException {
        long j2;
        long j4;
        long jS = S(xmlPullParser, "timescale", eVar != null ? eVar.b : 1L);
        long jS2 = S(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.c : 0L);
        long j5 = eVar != null ? eVar.d : 0L;
        long j6 = eVar != null ? eVar.e : 0L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] strArrSplit = attributeValue.split("-");
            long j8 = Long.parseLong(strArrSplit[0]);
            j2 = (Long.parseLong(strArrSplit[1]) - j8) + 1;
            j4 = j8;
        } else {
            j2 = j6;
            j4 = j5;
        }
        h hVarO = eVar != null ? eVar.a : null;
        do {
            xmlPullParser.next();
            if (i0.f(xmlPullParser, "Initialization")) {
                hVarO = O(xmlPullParser);
            } else {
                t(xmlPullParser);
            }
        } while (!i0.d(xmlPullParser, "SegmentBase"));
        return m(hVarO, jS, jS2, j4, j2);
    }

    public EventMessage c(String str, String str2, long j2, long j4, byte[] bArr) {
        return new EventMessage(str, str2, j4, j2, bArr);
    }

    public j.b c0(XmlPullParser xmlPullParser, @Nullable j.b bVar, long j2) throws XmlPullParserException, IOException {
        long jS = S(xmlPullParser, "timescale", bVar != null ? bVar.b : 1L);
        long jS2 = S(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.c : 0L);
        long jS3 = S(xmlPullParser, "duration", bVar != null ? bVar.e : -9223372036854775807L);
        long jS4 = S(xmlPullParser, "startNumber", bVar != null ? bVar.d : 1L);
        List<j.d> listE0 = null;
        List<h> arrayList = null;
        h hVarO = null;
        do {
            xmlPullParser.next();
            if (i0.f(xmlPullParser, "Initialization")) {
                hVarO = O(xmlPullParser);
            } else if (i0.f(xmlPullParser, "SegmentTimeline")) {
                listE0 = e0(xmlPullParser, jS, j2);
            } else if (i0.f(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(f0(xmlPullParser));
            } else {
                t(xmlPullParser);
            }
        } while (!i0.d(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (hVarO == null) {
                hVarO = bVar.a;
            }
            if (listE0 == null) {
                listE0 = bVar.f;
            }
            if (arrayList == null) {
                arrayList = bVar.g;
            }
        }
        return j(hVarO, jS, jS2, jS4, jS3, listE0, arrayList);
    }

    public e d(String str, String str2, long j2, long[] jArr, EventMessage[] eventMessageArr) {
        return new e(str, str2, j2, jArr, eventMessageArr);
    }

    public j.c d0(XmlPullParser xmlPullParser, @Nullable j.c cVar, List<d> list, long j2) throws XmlPullParserException, IOException {
        long jS = S(xmlPullParser, "timescale", cVar != null ? cVar.b : 1L);
        long jS2 = S(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.c : 0L);
        long jS3 = S(xmlPullParser, "duration", cVar != null ? cVar.e : -9223372036854775807L);
        long jS4 = S(xmlPullParser, "startNumber", cVar != null ? cVar.d : 1L);
        long jR = R(list);
        List<j.d> listE0 = null;
        l lVarK0 = k0(xmlPullParser, "media", cVar != null ? cVar.h : null);
        l lVarK1 = k0(xmlPullParser, "initialization", cVar != null ? cVar.g : null);
        h hVarO = null;
        do {
            xmlPullParser.next();
            if (i0.f(xmlPullParser, "Initialization")) {
                hVarO = O(xmlPullParser);
            } else if (i0.f(xmlPullParser, "SegmentTimeline")) {
                listE0 = e0(xmlPullParser, jS, j2);
            } else {
                t(xmlPullParser);
            }
        } while (!i0.d(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (hVarO == null) {
                hVarO = cVar.a;
            }
            if (listE0 == null) {
                listE0 = cVar.f;
            }
        }
        return k(hVarO, jS, jS2, jS4, jR, jS3, listE0, lVarK1, lVarK0);
    }

    public List<j.d> e0(XmlPullParser xmlPullParser, long j2, long j4) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long jA = 0;
        boolean z = false;
        int iP = 0;
        long jS = -9223372036854775807L;
        do {
            xmlPullParser.next();
            if (i0.f(xmlPullParser, "S")) {
                long jS2 = S(xmlPullParser, "t", -9223372036854775807L);
                if (z) {
                    jA = a(arrayList, jA, jS, iP, jS2);
                }
                if (jS2 == -9223372036854775807L) {
                    jS2 = jA;
                }
                jS = S(xmlPullParser, "d", -9223372036854775807L);
                iP = P(xmlPullParser, "r", 0);
                z = true;
                jA = jS2;
            } else {
                t(xmlPullParser);
            }
        } while (!i0.d(xmlPullParser, "SegmentTimeline"));
        if (z) {
            a(arrayList, jA, jS, iP, h0.r0(j4, j2, 1000L));
        }
        return arrayList;
    }

    public b f(long j2, long j4, long j5, boolean z, long j6, long j8, long j10, long j11, @Nullable g gVar, @Nullable m mVar, @Nullable Uri uri, List<f> list) {
        return new b(j2, j4, j5, z, j6, j8, j10, j11, gVar, mVar, uri, list);
    }

    public h f0(XmlPullParser xmlPullParser) {
        return W(xmlPullParser, "media", "mediaRange");
    }

    public f g(@Nullable String str, long j2, List<m4.a> list, List<e> list2, @Nullable d dVar) {
        return new f(str, j2, list, list2, dVar);
    }

    public h h(String str, long j2, long j4) {
        return new h(str, j2, j4);
    }

    public i i(a aVar, @Nullable String str, @Nullable String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<d> arrayList2) {
        Format formatD = aVar.a;
        if (str != null) {
            formatD = formatD.h(str);
        }
        String str3 = aVar.d;
        if (str3 != null) {
            str2 = str3;
        }
        ArrayList<DrmInitData.SchemeData> arrayList3 = aVar.e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            q(arrayList3);
            formatD = formatD.d(new DrmInitData(str2, arrayList3));
        }
        ArrayList<d> arrayList4 = aVar.f;
        arrayList4.addAll(arrayList2);
        return i.e(aVar.g, formatD, aVar.b, aVar.c, arrayList4);
    }

    public j.b j(h hVar, long j2, long j4, long j5, long j6, @Nullable List<j.d> list, @Nullable List<h> list2) {
        return new j.b(hVar, j2, j4, j5, j6, list, list2);
    }

    public j.c k(h hVar, long j2, long j4, long j5, long j6, long j8, List<j.d> list, @Nullable l lVar, @Nullable l lVar2) {
        return new j.c(hVar, j2, j4, j5, j6, j8, list, lVar, lVar2);
    }

    public j.d l(long j2, long j4) {
        return new j.d(j2, j4);
    }

    public j.e m(h hVar, long j2, long j4, long j5, long j6) {
        return new j.e(hVar, j2, j4, j5, j6);
    }

    public m n(String str, String str2) {
        return new m(str, str2);
    }

    public int r(Format format) {
        String str = format.i;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (n.n(str)) {
            return 2;
        }
        if (n.l(str)) {
            return 1;
        }
        return u(str) ? 3 : -1;
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public b parse(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return T(xmlPullParserNewPullParser, uri.toString());
            }
            throw new ParserException("inputStream does not contain a valid media presentation description");
        } catch (XmlPullParserException e) {
            throw new ParserException(e);
        }
    }

    public m4.a w(XmlPullParser xmlPullParser, String str, @Nullable j jVar, long j2) throws XmlPullParserException, IOException {
        String str2;
        String str3;
        ArrayList<d> arrayList;
        int iO;
        ArrayList arrayList2;
        ArrayList<d> arrayList3;
        j jVarD0;
        c cVar = this;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int iP = P(xmlPullParser2, "id", -1);
        int iD = D(xmlPullParser);
        String str4 = null;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "codecs");
        int iP2 = P(xmlPullParser2, "width", -1);
        int iP3 = P(xmlPullParser2, "height", -1);
        float fN = N(xmlPullParser2, -1.0f);
        int iP4 = P(xmlPullParser2, "audioSamplingRate", -1);
        String str5 = "lang";
        String attributeValue3 = xmlPullParser2.getAttributeValue(null, "lang");
        String attributeValue4 = xmlPullParser2.getAttributeValue(null, "label");
        ArrayList<DrmInitData.SchemeData> arrayList4 = new ArrayList<>();
        ArrayList<d> arrayList5 = new ArrayList<>();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        String strZ = str;
        j jVar2 = jVar;
        int iY = -1;
        String strQ = attributeValue4;
        String str6 = null;
        boolean z = false;
        int i = iD;
        while (true) {
            xmlPullParser.next();
            if (i0.f(xmlPullParser2, "BaseURL")) {
                if (!z) {
                    z = true;
                    strZ = cVar.z(xmlPullParser2, strZ);
                    iO = i;
                    arrayList2 = arrayList10;
                    arrayList3 = arrayList5;
                }
                str2 = attributeValue3;
                str3 = strZ;
                arrayList9 = arrayList9;
                arrayList8 = arrayList8;
                arrayList7 = arrayList7;
                arrayList6 = arrayList6;
                arrayList4 = arrayList4;
                str5 = str5;
                str4 = str4;
                xmlPullParser2 = xmlPullParser2;
                cVar = cVar;
                iO = i;
                arrayList2 = arrayList10;
                arrayList3 = arrayList5;
                attributeValue3 = str2;
                strZ = str3;
            } else {
                if (i0.f(xmlPullParser2, "ContentProtection")) {
                    Pair<String, DrmInitData.SchemeData> pairC = C(xmlPullParser);
                    Object obj = pairC.first;
                    if (obj != null) {
                        str6 = (String) obj;
                    }
                    Object obj2 = pairC.second;
                    if (obj2 != null) {
                        arrayList4.add((DrmInitData.SchemeData) obj2);
                    }
                } else if (i0.f(xmlPullParser2, "ContentComponent")) {
                    attributeValue3 = p(attributeValue3, xmlPullParser2.getAttributeValue(str4, str5));
                    iO = o(i, D(xmlPullParser));
                    arrayList2 = arrayList10;
                    arrayList3 = arrayList5;
                } else {
                    if (i0.f(xmlPullParser2, "Role")) {
                        arrayList7.add(G(xmlPullParser2, "Role"));
                    } else if (i0.f(xmlPullParser2, "AudioChannelConfiguration")) {
                        iY = y(xmlPullParser);
                    } else if (i0.f(xmlPullParser2, "Accessibility")) {
                        arrayList6.add(G(xmlPullParser2, "Accessibility"));
                    } else if (i0.f(xmlPullParser2, "EssentialProperty")) {
                        arrayList8.add(G(xmlPullParser2, "EssentialProperty"));
                    } else if (i0.f(xmlPullParser2, "SupplementalProperty")) {
                        arrayList9.add(G(xmlPullParser2, "SupplementalProperty"));
                    } else {
                        if (i0.f(xmlPullParser2, "Representation")) {
                            str2 = attributeValue3;
                            str3 = strZ;
                            arrayList9 = arrayList9;
                            arrayList8 = arrayList8;
                            arrayList7 = arrayList7;
                            arrayList6 = arrayList6;
                            arrayList = arrayList5;
                            arrayList4 = arrayList4;
                            str5 = str5;
                            str4 = str4;
                            a aVarX = X(xmlPullParser, strZ, attributeValue, attributeValue2, iP2, iP3, fN, iY, iP4, str2, arrayList7, arrayList6, arrayList8, arrayList9, jVar2, j2);
                            cVar = this;
                            int iO2 = o(i, cVar.r(aVarX.a));
                            arrayList2 = arrayList10;
                            arrayList2.add(aVarX);
                            xmlPullParser2 = xmlPullParser;
                            iO = iO2;
                        } else {
                            str2 = attributeValue3;
                            str3 = strZ;
                            arrayList9 = arrayList9;
                            arrayList8 = arrayList8;
                            arrayList7 = arrayList7;
                            arrayList6 = arrayList6;
                            arrayList = arrayList5;
                            arrayList4 = arrayList4;
                            str5 = str5;
                            str4 = str4;
                            cVar = cVar;
                            iO = i;
                            arrayList2 = arrayList10;
                            xmlPullParser2 = xmlPullParser;
                            if (i0.f(xmlPullParser2, "SegmentBase")) {
                                jVarD0 = cVar.b0(xmlPullParser2, (j.e) jVar2);
                            } else if (i0.f(xmlPullParser2, "SegmentList")) {
                                jVarD0 = cVar.c0(xmlPullParser2, (j.b) jVar2, j2);
                            } else if (i0.f(xmlPullParser2, "SegmentTemplate")) {
                                jVarD0 = d0(xmlPullParser, (j.c) jVar2, arrayList9, j2);
                            } else {
                                if (i0.f(xmlPullParser2, "InbandEventStream")) {
                                    arrayList3 = arrayList;
                                    arrayList3.add(G(xmlPullParser2, "InbandEventStream"));
                                } else {
                                    arrayList3 = arrayList;
                                    if (i0.f(xmlPullParser2, "Label")) {
                                        strQ = Q(xmlPullParser);
                                    } else if (i0.e(xmlPullParser)) {
                                        x(xmlPullParser);
                                    }
                                }
                                attributeValue3 = str2;
                                strZ = str3;
                            }
                            jVar2 = jVarD0;
                        }
                        attributeValue3 = str2;
                        strZ = str3;
                        arrayList3 = arrayList;
                    }
                    str2 = attributeValue3;
                    str3 = strZ;
                    arrayList9 = arrayList9;
                    arrayList8 = arrayList8;
                    arrayList7 = arrayList7;
                    arrayList6 = arrayList6;
                    arrayList4 = arrayList4;
                    str5 = str5;
                    str4 = str4;
                    xmlPullParser2 = xmlPullParser2;
                    cVar = cVar;
                    iO = i;
                    arrayList2 = arrayList10;
                    arrayList3 = arrayList5;
                    attributeValue3 = str2;
                    strZ = str3;
                }
                iO = i;
                arrayList2 = arrayList10;
                arrayList3 = arrayList5;
            }
            if (i0.d(xmlPullParser2, "AdaptationSet")) {
                break;
            }
            i = iO;
            cVar = cVar;
            arrayList10 = arrayList2;
            xmlPullParser2 = xmlPullParser2;
            arrayList5 = arrayList3;
            arrayList9 = arrayList9;
            arrayList8 = arrayList8;
            arrayList7 = arrayList7;
            arrayList6 = arrayList6;
            arrayList4 = arrayList4;
            str5 = str5;
            str4 = str4;
        }
        ArrayList arrayList11 = new ArrayList(arrayList2.size());
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            arrayList11.add(i((a) arrayList2.get(i2), strQ, str6, arrayList4, arrayList3));
        }
        return b(iP, iO, arrayList11, arrayList6, arrayList8, arrayList9);
    }

    public int y(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strH0 = h0(xmlPullParser, "schemeIdUri", null);
        int iH = -1;
        if ("urn:mpeg:dash:23003:3:audio_channel_configuration:2011".equals(strH0)) {
            iH = P(xmlPullParser, "value", -1);
        } else if ("tag:dolby.com,2014:dash:audio_channel_configuration:2011".equals(strH0) || "urn:dolby:dash:audio_channel_configuration:2011".equals(strH0)) {
            iH = H(xmlPullParser);
        }
        do {
            xmlPullParser.next();
        } while (!i0.d(xmlPullParser, "AudioChannelConfiguration"));
        return iH;
    }

    public String z(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        return f0.c(str, i0(xmlPullParser, "BaseURL"));
    }

    public c() {
        try {
            this.a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    public static void q(ArrayList<DrmInitData.SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = arrayList.get(size);
            if (!schemeData.d()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (arrayList.get(i).b(schemeData)) {
                        arrayList.remove(size);
                        break;
                    }
                }
            }
        }
    }

    @Nullable
    public static String s(@Nullable String str, @Nullable String str2) {
        if (n.l(str)) {
            return n.b(str2);
        }
        if (n.n(str)) {
            return n.k(str2);
        }
        if (u(str)) {
            return str;
        }
        if ("application/mp4".equals(str)) {
            if (str2 != null) {
                if (str2.startsWith("stpp")) {
                    return "application/ttml+xml";
                }
                if (str2.startsWith("wvtt")) {
                    return "application/x-mp4-vtt";
                }
            }
        } else if ("application/x-rawcc".equals(str) && str2 != null) {
            if (str2.contains("cea708")) {
                return "application/cea-708";
            }
            if (str2.contains("eia608") || str2.contains("cea608")) {
                return "application/cea-608";
            }
        }
        return null;
    }

    public static void t(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (!i0.e(xmlPullParser)) {
            return;
        }
        int i = 1;
        while (i != 0) {
            xmlPullParser.next();
            if (i0.e(xmlPullParser)) {
                i++;
            } else if (i0.c(xmlPullParser)) {
                i--;
            }
        }
    }

    public static boolean u(@Nullable String str) {
        if (!n.m(str) && !"application/ttml+xml".equals(str) && !"application/x-mp4-vtt".equals(str) && !"application/cea-708".equals(str) && !"application/cea-608".equals(str)) {
            return false;
        }
        return true;
    }

    public byte[] L(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, "UTF-8");
        xmlPullParser.nextToken();
        while (!i0.d(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case 0:
                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    xmlSerializerNewSerializer.endDocument();
                    break;
                case 2:
                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i), xmlPullParser.getAttributeName(i), xmlPullParser.getAttributeValue(i));
                    }
                    break;
                case 3:
                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case 4:
                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                    break;
                case 5:
                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                    break;
                case 6:
                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                    break;
                case 7:
                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case 8:
                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case 9:
                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                    break;
                case 10:
                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                    break;
            }
            xmlPullParser.nextToken();
        }
        xmlSerializerNewSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    public void x(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        t(xmlPullParser);
    }
}
