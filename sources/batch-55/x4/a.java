package x4;

import android.text.Layout;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e5.h0;
import e5.i0;
import e5.k;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: TtmlDecoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a extends r4.c {
    public static final Pattern p = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern q = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern r = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern s = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    public static final Pattern t = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    public static final Pattern u = Pattern.compile("^(\\d+) (\\d+)$");
    public static final b v = new b(30.0f, 1, 1);
    public static final C0000a w = new C0000a(32, 15);
    public final XmlPullParserFactory o;

    /* JADX INFO: renamed from: x4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TtmlDecoder.java */
    public static final class C0000a {
        public final int a;
        public final int b;

        public C0000a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    /* JADX INFO: compiled from: TtmlDecoder.java */
    public static final class b {
        public final float a;
        public final int b;
        public final int c;

        public b(float f, int i, int i2) {
            this.a = f;
            this.b = i;
            this.c = i2;
        }
    }

    /* JADX INFO: compiled from: TtmlDecoder.java */
    public static final class c {
        public final int a;
        public final int b;

        public c(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public a() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.o = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    public static void A(String str, e eVar) throws SubtitleDecoderException {
        Matcher matcher;
        String[] strArrU0 = h0.u0(str, "\\s+");
        if (strArrU0.length == 1) {
            matcher = r.matcher(str);
        } else {
            if (strArrU0.length != 2) {
                throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + strArrU0.length + ".");
            }
            matcher = r.matcher(strArrU0[1]);
            k.h("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
        }
        String strGroup = matcher.group(3);
        strGroup.hashCode();
        switch (strGroup) {
            case "%":
                eVar.t(3);
                break;
            case "em":
                eVar.t(2);
                break;
            case "px":
                eVar.t(1);
                break;
            default:
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + strGroup + "'.");
        }
        eVar.s(Float.valueOf(matcher.group(1)).floatValue());
    }

    public static long I(String str, b bVar) throws SubtitleDecoderException {
        double d;
        double d2;
        Matcher matcher = p.matcher(str);
        if (matcher.matches()) {
            double d3 = (Long.parseLong(matcher.group(1)) * 3600) + (Long.parseLong(matcher.group(2)) * 60) + Long.parseLong(matcher.group(3));
            String strGroup = matcher.group(4);
            double d4 = d3 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d5 = d4 + (strGroup2 != null ? Long.parseLong(strGroup2) / bVar.a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d5 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) bVar.b)) / ((double) bVar.a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = q.matcher(str);
        if (!matcher2.matches()) {
            throw new SubtitleDecoderException("Malformed time expression: " + str);
        }
        double d6 = Double.parseDouble(matcher2.group(1));
        String strGroup4 = matcher2.group(2);
        strGroup4.hashCode();
        switch (strGroup4) {
            case "f":
                d = bVar.a;
                d6 /= d;
                return (long) (d6 * 1000000.0d);
            case "h":
                d2 = 3600.0d;
                break;
            case "m":
                d2 = 60.0d;
                break;
            case "t":
                d = bVar.c;
                d6 /= d;
                return (long) (d6 * 1000000.0d);
            case "ms":
                d = 1000.0d;
                d6 /= d;
                return (long) (d6 * 1000000.0d);
            default:
                return (long) (d6 * 1000000.0d);
        }
        d6 *= d2;
        return (long) (d6 * 1000000.0d);
    }

    public static boolean y(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public final b B(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrU0 = h0.u0(attributeValue2, " ");
            if (strArrU0.length != 2) {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
            f = Integer.parseInt(strArrU0[0]) / Integer.parseInt(strArrU0[1]);
        }
        b bVar = v;
        int i2 = bVar.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = bVar.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new b(i * f, i2, i3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:66:0x00ec */
    /* JADX WARN: Code duplicated, block: B:6:0x003a */
    public final x4.b E(XmlPullParser xmlPullParser, x4.b bVar, Map<String, x4.c> map, b bVar2) throws SubtitleDecoderException {
        long j;
        long j2;
        int attributeCount = xmlPullParser.getAttributeCount();
        e eVarG = G(xmlPullParser, null);
        String[] strArr = null;
        String strSubstring = null;
        String str = "";
        long jI = -9223372036854775807L;
        long jI2 = -9223372036854775807L;
        long jI3 = -9223372036854775807L;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.hashCode();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    break;
                case "dur":
                    jI3 = I(attributeValue, bVar2);
                    break;
                case "end":
                    jI2 = I(attributeValue, bVar2);
                    break;
                case "begin":
                    jI = I(attributeValue, bVar2);
                    break;
                case "style":
                    String[] strArrH = H(attributeValue);
                    if (strArrH.length > 0) {
                        strArr = strArrH;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (bVar != null) {
            long j3 = bVar.d;
            j = -9223372036854775807L;
            if (j3 != -9223372036854775807L) {
                if (jI != -9223372036854775807L) {
                    jI += j3;
                }
                if (jI2 != -9223372036854775807L) {
                    jI2 += j3;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        long j4 = jI;
        if (jI2 != j) {
            j2 = jI2;
        } else if (jI3 != j) {
            j2 = j4 + jI3;
        } else if (bVar != null) {
            long j5 = bVar.e;
            if (j5 != j) {
                j2 = j5;
            } else {
                j2 = jI2;
            }
        } else {
            j2 = jI2;
        }
        return x4.b.c(xmlPullParser.getName(), j4, j2, eVarG, strArr, str, strSubstring);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0135 */
    public final x4.c F(XmlPullParser xmlPullParser, C0000a c0000a, c cVar) {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        String strA = i0.a(xmlPullParser, "id");
        if (strA == null) {
            return null;
        }
        String strA2 = i0.a(xmlPullParser, "origin");
        if (strA2 == null) {
            k.h("TtmlDecoder", "Ignoring region without an origin");
            return null;
        }
        Pattern pattern = s;
        Matcher matcher = pattern.matcher(strA2);
        Pattern pattern2 = t;
        Matcher matcher2 = pattern2.matcher(strA2);
        if (matcher.matches()) {
            try {
                float f6 = Float.parseFloat(matcher.group(1)) / 100.0f;
                f = Float.parseFloat(matcher.group(2)) / 100.0f;
                f2 = f6;
            } catch (NumberFormatException unused) {
                k.h("TtmlDecoder", "Ignoring region with malformed origin: " + strA2);
                return null;
            }
        } else {
            if (!matcher2.matches()) {
                k.h("TtmlDecoder", "Ignoring region with unsupported origin: " + strA2);
                return null;
            }
            if (cVar == null) {
                k.h("TtmlDecoder", "Ignoring region with missing tts:extent: " + strA2);
                return null;
            }
            try {
                int i2 = Integer.parseInt(matcher2.group(1));
                int i3 = Integer.parseInt(matcher2.group(2));
                f2 = i2 / cVar.a;
                f = i3 / cVar.b;
            } catch (NumberFormatException unused2) {
                k.h("TtmlDecoder", "Ignoring region with malformed origin: " + strA2);
                return null;
            }
        }
        String strA3 = i0.a(xmlPullParser, "extent");
        if (strA3 == null) {
            k.h("TtmlDecoder", "Ignoring region without an extent");
            return null;
        }
        Matcher matcher3 = pattern.matcher(strA3);
        Matcher matcher4 = pattern2.matcher(strA3);
        if (matcher3.matches()) {
            try {
                f3 = Float.parseFloat(matcher3.group(1)) / 100.0f;
                f4 = Float.parseFloat(matcher3.group(2)) / 100.0f;
            } catch (NumberFormatException unused3) {
                k.h("TtmlDecoder", "Ignoring region with malformed extent: " + strA2);
                return null;
            }
        } else {
            if (!matcher4.matches()) {
                k.h("TtmlDecoder", "Ignoring region with unsupported extent: " + strA2);
                return null;
            }
            if (cVar == null) {
                k.h("TtmlDecoder", "Ignoring region with missing tts:extent: " + strA2);
                return null;
            }
            try {
                int i4 = Integer.parseInt(matcher4.group(1));
                int i5 = Integer.parseInt(matcher4.group(2));
                f3 = i4 / cVar.a;
                f4 = i5 / cVar.b;
            } catch (NumberFormatException unused4) {
                k.h("TtmlDecoder", "Ignoring region with malformed extent: " + strA2);
                return null;
            }
        }
        String strA4 = i0.a(xmlPullParser, "displayAlign");
        if (strA4 != null) {
            String strB0 = h0.B0(strA4);
            strB0.hashCode();
            if (strB0.equals("center")) {
                f5 = f + (f4 / 2.0f);
                i = 1;
            } else if (strB0.equals("after")) {
                f5 = f + f4;
                i = 2;
            } else {
                i = 0;
                f5 = f;
            }
        } else {
            i = 0;
            f5 = f;
        }
        return new x4.c(strA, f2, f5, 0, i, f3, f4, 1, 1.0f / c0000a.b);
    }

    public final c J(XmlPullParser xmlPullParser) {
        String strA = i0.a(xmlPullParser, "extent");
        if (strA == null) {
            return null;
        }
        Matcher matcher = t.matcher(strA);
        if (!matcher.matches()) {
            k.h("TtmlDecoder", "Ignoring non-pixel tts extent: " + strA);
            return null;
        }
        try {
            return new c(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)));
        } catch (NumberFormatException unused) {
            k.h("TtmlDecoder", "Ignoring malformed tts extent: " + strA);
            return null;
        }
    }

    public r4.e v(byte[] bArr, int i, boolean z2) throws SubtitleDecoderException {
        f fVar;
        b bVar;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.o.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            c cVarJ = null;
            map2.put("", new x4.c(null));
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVarB = v;
            C0000a c0000aZ = w;
            int i2 = 0;
            f fVar2 = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                x4.b bVar2 = (x4.b) arrayDeque.peek();
                if (i2 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            bVarB = B(xmlPullParserNewPullParser);
                            c0000aZ = z(xmlPullParserNewPullParser, w);
                            cVarJ = J(xmlPullParserNewPullParser);
                        }
                        c cVar = cVarJ;
                        b bVar3 = bVarB;
                        C0000a c0000a = c0000aZ;
                        if (y(name)) {
                            if ("head".equals(name)) {
                                fVar = fVar2;
                                bVar = bVar3;
                                C(xmlPullParserNewPullParser, map, c0000a, cVar, map2, map3);
                            } else {
                                fVar = fVar2;
                                bVar = bVar3;
                                try {
                                    x4.b bVarE = E(xmlPullParserNewPullParser, bVar2, map2, bVar);
                                    arrayDeque.push(bVarE);
                                    if (bVar2 != null) {
                                        bVar2.a(bVarE);
                                    }
                                } catch (SubtitleDecoderException e) {
                                    k.i("TtmlDecoder", "Suppressing parser error", e);
                                    i2++;
                                }
                            }
                            bVarB = bVar;
                            cVarJ = cVar;
                            c0000aZ = c0000a;
                            fVar2 = fVar;
                        } else {
                            k.f("TtmlDecoder", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            i2++;
                            bVarB = bVar3;
                            cVarJ = cVar;
                            c0000aZ = c0000a;
                        }
                    } else {
                        fVar = fVar2;
                        if (eventType == 4) {
                            bVar2.a(x4.b.d(xmlPullParserNewPullParser.getText()));
                            fVar2 = fVar;
                        } else if (eventType == 3) {
                            fVar2 = xmlPullParserNewPullParser.getName().equals("tt") ? new f((x4.b) arrayDeque.peek(), map, map2, map3) : fVar;
                            arrayDeque.pop();
                        } else {
                            fVar2 = fVar;
                        }
                    }
                } else {
                    fVar = fVar2;
                    if (eventType == 2) {
                        i2++;
                    } else if (eventType == 3) {
                        i2--;
                    }
                    fVar2 = fVar;
                }
                xmlPullParserNewPullParser.next();
            }
            return fVar2;
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new SubtitleDecoderException("Unable to decode source", e3);
        }
    }

    public final e x(e eVar) {
        return eVar == null ? new e() : eVar;
    }

    public final C0000a z(XmlPullParser xmlPullParser, C0000a c0000a) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return c0000a;
        }
        Matcher matcher = u.matcher(attributeValue);
        if (!matcher.matches()) {
            k.h("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return c0000a;
        }
        try {
            int i = Integer.parseInt(matcher.group(1));
            int i2 = Integer.parseInt(matcher.group(2));
            if (i != 0 && i2 != 0) {
                return new C0000a(i, i2);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + i + " " + i2);
        } catch (NumberFormatException unused) {
            k.h("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return c0000a;
        }
    }

    public final Map<String, e> C(XmlPullParser xmlPullParser, Map<String, e> map, C0000a c0000a, c cVar, Map<String, x4.c> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (i0.f(xmlPullParser, "style")) {
                String strA = i0.a(xmlPullParser, "style");
                e eVarG = G(xmlPullParser, new e());
                if (strA != null) {
                    for (String str : H(strA)) {
                        eVarG.a(map.get(str));
                    }
                }
                if (eVarG.g() != null) {
                    map.put(eVarG.g(), eVarG);
                }
            } else if (i0.f(xmlPullParser, "region")) {
                x4.c cVarF = F(xmlPullParser, c0000a, cVar);
                if (cVarF != null) {
                    map2.put(cVarF.a, cVarF);
                }
            } else if (i0.f(xmlPullParser, "metadata")) {
                D(xmlPullParser, map3);
            }
        } while (!i0.d(xmlPullParser, "head"));
        return map;
    }

    public final void D(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String strA;
        do {
            xmlPullParser.next();
            if (i0.f(xmlPullParser, "image") && (strA = i0.a(xmlPullParser, "id")) != null) {
                map.put(strA, xmlPullParser.nextText());
            }
        } while (!i0.d(xmlPullParser, "metadata"));
    }

    public final e G(XmlPullParser xmlPullParser, e eVar) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            attributeName.hashCode();
            switch (attributeName) {
                case "fontStyle":
                    eVar = x(eVar).v("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "fontFamily":
                    eVar = x(eVar).r(attributeValue);
                    break;
                case "textAlign":
                    String strB0 = h0.B0(attributeValue);
                    strB0.hashCode();
                    switch (strB0) {
                        case "center":
                            eVar = x(eVar).x(Layout.Alignment.ALIGN_CENTER);
                            break;
                        case "end":
                            eVar = x(eVar).x(Layout.Alignment.ALIGN_OPPOSITE);
                            break;
                        case "left":
                            eVar = x(eVar).x(Layout.Alignment.ALIGN_NORMAL);
                            break;
                        case "right":
                            eVar = x(eVar).x(Layout.Alignment.ALIGN_OPPOSITE);
                            break;
                        case "start":
                            eVar = x(eVar).x(Layout.Alignment.ALIGN_NORMAL);
                            break;
                    }
                    break;
                case "textDecoration":
                    String strB1 = h0.B0(attributeValue);
                    strB1.hashCode();
                    switch (strB1) {
                        case "nounderline":
                            eVar = x(eVar).y(false);
                            break;
                        case "underline":
                            eVar = x(eVar).y(true);
                            break;
                        case "nolinethrough":
                            eVar = x(eVar).w(false);
                            break;
                        case "linethrough":
                            eVar = x(eVar).w(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    eVar = x(eVar).p("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if ("style".equals(xmlPullParser.getName())) {
                        eVar = x(eVar).u(attributeValue);
                        break;
                    } else {
                        break;
                    }
                    break;
                case "color":
                    eVar = x(eVar);
                    try {
                        eVar.q(e5.d.d(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        k.h("TtmlDecoder", "Failed parsing color value: " + attributeValue);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        eVar = x(eVar);
                        A(attributeValue, eVar);
                        break;
                    } catch (SubtitleDecoderException unused2) {
                        k.h("TtmlDecoder", "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                    break;
                case "backgroundColor":
                    eVar = x(eVar);
                    try {
                        eVar.o(e5.d.d(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        k.h("TtmlDecoder", "Failed parsing background value: " + attributeValue);
                        break;
                    }
                    break;
            }
        }
        return eVar;
    }

    public final String[] H(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return new String[0];
        }
        return h0.u0(strTrim, "\\s+");
    }
}
