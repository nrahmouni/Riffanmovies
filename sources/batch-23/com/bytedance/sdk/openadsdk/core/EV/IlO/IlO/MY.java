package com.bytedance.sdk.openadsdk.core.EV.IlO.IlO;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MY {
    public static com.bytedance.sdk.openadsdk.core.EV.IlO IlO(Context context, XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list, int i, double d) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, Cc.Bc, "InLine");
        com.bytedance.sdk.openadsdk.core.EV.IlO ilO = new com.bytedance.sdk.openadsdk.core.EV.IlO();
        while (true) {
            if (xmlPullParser.next() == 3 && "InLine".equals(xmlPullParser.getName())) {
                ilO.IlO().NV(list);
                return ilO;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                switch (name) {
                    case "AdVerifications":
                        ilO.IlO(tV.IlO(xmlPullParser));
                        continue;
                        break;
                    case "Creatives":
                        if (!TextUtils.isEmpty(ilO.Bc()) && ilO.EO() != null) {
                            break;
                        } else {
                            while (xmlPullParser.next() != 3) {
                                if (xmlPullParser.getEventType() == 2) {
                                    if ("Creative".equals(xmlPullParser.getName())) {
                                        IlO(context, xmlPullParser, ilO, i, d);
                                    } else {
                                        Cc.IlO(xmlPullParser);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    case "Description":
                        ilO.MY(Cc.MY(xmlPullParser, name));
                        continue;
                        break;
                    case "Error":
                        list.addAll(Cc.IlO(xmlPullParser, name));
                        continue;
                        break;
                    case "Extensions":
                        while (true) {
                            if (xmlPullParser.getEventType() == 3 && "Extensions".equals(xmlPullParser.getName())) {
                                continue;
                                break;
                            } else {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                                    ilO.IlO(tV.IlO(xmlPullParser));
                                }
                            }
                        }
                        break;
                    case "AdTitle":
                        ilO.IlO(Cc.MY(xmlPullParser, name));
                        continue;
                        break;
                    case "Impression":
                        ilO.IlO().IlO(Cc.IlO(xmlPullParser, name));
                        continue;
                        break;
                }
                Cc.IlO(xmlPullParser);
            }
        }
    }

    public static void IlO(Context context, XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.EV.IlO ilO, int i, double d) throws XmlPullParserException, IOException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Linear".equals(xmlPullParser.getName()) && TextUtils.isEmpty(ilO.Bc())) {
                    EO.IlO(xmlPullParser, ilO, i, d);
                } else if ("CompanionAds".equals(xmlPullParser.getName()) && ilO.EO() == null) {
                    ilO.IlO(IlO.IlO(context, xmlPullParser));
                } else {
                    Cc.IlO(xmlPullParser);
                }
            }
        }
    }
}
