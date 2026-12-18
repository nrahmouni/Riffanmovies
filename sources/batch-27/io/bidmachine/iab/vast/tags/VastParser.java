package io.bidmachine.iab.vast.tags;

import android.text.TextUtils;
import android.util.Xml;
import androidx.annotation.Nullable;
import io.bidmachine.iab.vast.VastLog;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class VastParser {
    @Nullable
    public static VastTag parseVast(@Nullable InputStream inputStream) throws Exception {
        if (inputStream == null) {
            throw new Exception();
        }
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
        xmlPullParserNewPullParser.setInput(inputStream, null);
        int next = xmlPullParserNewPullParser.next();
        if (next == 1) {
            throw new Exception();
        }
        while (next != 3 && next != 1) {
            if (xmlPullParserNewPullParser.getEventType() == 2 && VastXmlTag.a(xmlPullParserNewPullParser.getName(), VastTagName.VAST)) {
                return new VastTag(xmlPullParserNewPullParser);
            }
            next = xmlPullParserNewPullParser.next();
        }
        return null;
    }

    @Nullable
    public static VastTag parseVast(@Nullable String str) throws Exception {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream;
        Exception e2;
        if (TextUtils.isEmpty(str)) {
            throw new Exception();
        }
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(str.getBytes(Charset.defaultCharset().name()));
                try {
                    VastTag vast = parseVast(byteArrayInputStream);
                    try {
                        byteArrayInputStream.close();
                    } catch (Exception e3) {
                        VastLog.e("VastXmlParser", e3);
                    }
                    return vast;
                } catch (Exception e4) {
                    e2 = e4;
                    byteArrayInputStream2 = byteArrayInputStream;
                    VastLog.e("VastXmlParser", e2);
                    throw new Exception();
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception e7) {
                            VastLog.e("VastXmlParser", e7);
                        }
                    }
                    throw th;
                }
            } catch (Exception e8) {
                e2 = e8;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream = byteArrayInputStream2;
        }
    }
}
