package com.bytedance.sdk.openadsdk.core.EV.IlO.IlO;

import android.content.Context;
import android.text.TextUtils;
import android.util.Xml;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class Cc extends com.bytedance.sdk.openadsdk.core.EV.IlO.MY {
    public static final String Bc = null;

    public static class IlO {
        public com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY EO;
        public String IlO;
        public com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO MY;
        public String tV;
        public final List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> Cc = new ArrayList();
        public final List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> vCE = new ArrayList();
        public float Bc = Float.MIN_VALUE;

        public IlO() {
        }

        public void IlO(String str, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY my) {
            this.IlO = str;
            this.MY = ilO;
            this.EO = my;
        }

        public void MY(String str) {
            this.vCE.add(new com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(str).IlO());
        }

        public void IlO(String str) {
            this.Cc.add(new com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(str).IlO());
        }

        public IlO(String str, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY my) {
            IlO(str, ilO, my);
        }
    }

    public static int MY(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return Integer.MIN_VALUE;
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> tV(String str) {
        return IlO(str, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.ByteArrayInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.Cc, com.bytedance.sdk.openadsdk.core.EV.IlO.MY] */
    /* JADX WARN: Type inference failed for: r6v6, types: [org.xmlpull.v1.XmlPullParser] */
    public com.bytedance.sdk.openadsdk.core.EV.IlO IlO(String str, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list) throws Throwable {
        Throwable th;
        ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).Cc = 0;
        ?? r3 = 0;
        if (((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).MY == null) {
            ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).Cc = -1;
            return null;
        }
        ?? IsEmpty = TextUtils.isEmpty(str);
        try {
            if (IsEmpty != 0) {
                ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).Cc = -2;
                return null;
            }
            try {
                IsEmpty = new ByteArrayInputStream(str.getBytes("UTF-8"));
                try {
                    ?? NewPullParser = Xml.newPullParser();
                    NewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                    NewPullParser.setInput(IsEmpty, "UTF-8");
                    NewPullParser.nextTag();
                    com.bytedance.sdk.openadsdk.core.EV.IlO IlO2 = IlO(NewPullParser, list);
                    IlO(IlO2);
                    try {
                        IsEmpty.close();
                    } catch (IOException unused) {
                    }
                    return IlO2;
                } catch (Exception unused2) {
                    ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).Cc = -3;
                    IlO(null);
                    if (IsEmpty != 0) {
                        try {
                            IsEmpty.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                }
            } catch (Exception unused4) {
                IsEmpty = 0;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            r3 = IsEmpty;
        }
        if (r3 != 0) {
            try {
                r3.close();
            } catch (IOException unused5) {
            }
        }
        throw th;
    }

    public Cc(Context context, int i, int i2) {
        super(context, i, i2);
    }

    private void EO(String str) {
        com.bytedance.sdk.openadsdk.core.EV.IlO.IlO ilO;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        List listSingletonList = Collections.singletonList(new com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(str).IlO());
        if (((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).IlO > 0) {
            ilO = com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.tV;
        } else {
            ilO = com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.Bc;
        }
        com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(listSingletonList, ilO, -1L, null), null);
    }

    public static String MY(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strTrim;
        String str2 = Bc;
        xmlPullParser.require(2, str2, str);
        if (xmlPullParser.next() == 4) {
            strTrim = xmlPullParser.getText().trim();
            xmlPullParser.nextTag();
        } else {
            strTrim = "";
        }
        xmlPullParser.require(3, str2, str);
        return strTrim;
    }

    private com.bytedance.sdk.openadsdk.core.EV.IlO MY(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list) throws Throwable {
        if (((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).IlO >= 5) {
            IlO(xmlPullParser);
            return null;
        }
        com.bytedance.sdk.openadsdk.core.EV.tV tVVar = new com.bytedance.sdk.openadsdk.core.EV.tV(null);
        String str = null;
        com.bytedance.sdk.openadsdk.core.EV.EO eoIlO = null;
        while (true) {
            if (xmlPullParser.getEventType() == 3 && "Wrapper".equals(xmlPullParser.getName())) {
                com.bytedance.sdk.openadsdk.core.EV.IlO IlO2 = IlO(str, list);
                if (IlO2 != null) {
                    if (IlO2.EO() == null) {
                        IlO2.IlO(eoIlO);
                    }
                    IlO2.IlO().IlO(tVVar);
                }
                return IlO2;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                switch (name) {
                    case "VASTAdTagURI":
                        String strMY = MY(MY(xmlPullParser, "VASTAdTagURI"), list);
                        if (!TextUtils.isEmpty(strMY)) {
                            str = strMY;
                            break;
                        } else {
                            IlO(xmlPullParser, "Wrapper", 3);
                            ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).Cc = -2;
                            return null;
                        }
                        break;
                    case "Error":
                        list.add(new com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(MY(xmlPullParser, "Error")).IlO());
                        break;
                    case "TrackingEvents":
                        EO.IlO(xmlPullParser, tVVar);
                        break;
                    case "CompanionAds":
                        eoIlO = com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.IlO.IlO(((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).MY, xmlPullParser);
                        break;
                    case "ClickTracking":
                        tVVar.Bc(IlO(xmlPullParser, "ClickTracking"));
                        break;
                    case "Impression":
                        tVVar.IlO(IlO(xmlPullParser, name));
                        break;
                }
            }
        }
    }

    private void IlO(com.bytedance.sdk.openadsdk.core.EV.IlO ilO) {
        if (((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).vCE == null) {
            ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).vCE = new com.bytedance.sdk.openadsdk.core.EV.IlO.MY.IlO();
        }
        com.bytedance.sdk.openadsdk.core.EV.IlO.MY.IlO ilO2 = ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).vCE;
        ilO2.IlO = ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).Cc;
        ilO2.MY = ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).IlO;
        if (ilO != null) {
            ilO2.EO = ilO.IlO().MY.size() <= 0;
        }
    }

    private com.bytedance.sdk.openadsdk.core.EV.IlO IlO(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list) throws Throwable {
        xmlPullParser.require(2, Bc, "VAST");
        boolean z = false;
        String strMY = null;
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if ("Error".equals(name)) {
                    strMY = MY(xmlPullParser, name);
                } else if ("Ad".equals(name)) {
                    if (IlO(xmlPullParser.getAttributeValue(Bc, "sequence"))) {
                        while (true) {
                            if (xmlPullParser.next() == 3 && "Ad".equals(xmlPullParser.getName())) {
                                break;
                            }
                            if (xmlPullParser.getEventType() == 2) {
                                String name2 = xmlPullParser.getName();
                                if ("InLine".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.EV.IlO IlO2 = MY.IlO(((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).MY, xmlPullParser, list, ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).EO, ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).tV);
                                    if (IlO2 != null) {
                                        if (!TextUtils.isEmpty(IlO2.Bc())) {
                                            return IlO2;
                                        }
                                        ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).Cc = -6;
                                        return null;
                                    }
                                } else if ("Wrapper".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.EV.IlO ilOMY = MY(xmlPullParser, list);
                                    if (ilOMY != null) {
                                        return ilOMY;
                                    }
                                } else {
                                    IlO(xmlPullParser);
                                }
                            }
                        }
                    } else {
                        IlO(xmlPullParser);
                    }
                    z = true;
                } else {
                    IlO(xmlPullParser);
                }
            }
        }
        if (!z) {
            ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).Cc = -4;
            EO(strMY);
        }
        if (((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).Cc == 0) {
            ((com.bytedance.sdk.openadsdk.core.EV.IlO.MY) this).Cc = -5;
        }
        return null;
    }

    public static List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> IlO(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        return tV(MY(xmlPullParser, str));
    }

    public static void IlO(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i = 1;
        while (i != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static void IlO(XmlPullParser xmlPullParser, String str, int i) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            if (str.equals(xmlPullParser.getName()) && xmlPullParser.getEventType() == i) {
                return;
            } else {
                xmlPullParser.next();
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> IlO(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Collections.singletonList(new com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(str).IlO(z).IlO());
    }
}
