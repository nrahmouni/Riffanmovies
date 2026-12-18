package qm;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.logging.Logger;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: XmlPullParserUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class c {
    public static final Logger a = Logger.getLogger(c.class.getName());
    public static XmlPullParserFactory b;

    static {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            b = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            a.severe("cannot create XmlPullParserFactory instance: " + e);
        }
    }

    public static XmlPullParser a() throws XmlPullParserException {
        XmlPullParserFactory xmlPullParserFactory = b;
        if (xmlPullParserFactory != null) {
            return xmlPullParserFactory.newPullParser();
        }
        throw new XmlPullParserException("no XML Pull parser factory");
    }

    public static XmlPullParser b(String str) throws XmlPullParserException {
        XmlPullParser xmlPullParserA = a();
        try {
            xmlPullParserA.setInput(new ByteArrayInputStream(str.getBytes("UTF-8")), "UTF-8");
            return xmlPullParserA;
        } catch (UnsupportedEncodingException unused) {
            throw new XmlPullParserException("UTF-8: unsupported encoding");
        }
    }

    public static String c(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        boolean z = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '&') {
                String strSubstring = str.substring(i, Math.min(i + 10, str.length()));
                if (strSubstring.startsWith("&#") || strSubstring.startsWith("&lt;") || strSubstring.startsWith("&gt;") || strSubstring.startsWith("&amp;") || strSubstring.startsWith("&apos;") || strSubstring.startsWith("&quot;")) {
                    sb.append(cCharAt);
                } else {
                    sb.append("&amp;");
                    z = true;
                }
            } else {
                sb.append(cCharAt);
            }
        }
        if (z) {
            a.warning("fixed badly encoded entities in XML");
        }
        return sb.toString();
    }

    public static boolean d(String str) {
        return str == null || str.length() == 0;
    }

    public static void e(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                if (next == 2 && xmlPullParser.getName().equals(str)) {
                    return;
                }
            } else {
                throw new IOException(String.format("tag '%s' not found", str));
            }
        }
    }
}
