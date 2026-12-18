package com.bytedance.sdk.openadsdk.core.EV.IlO.IlO;

import android.text.TextUtils;
import androidx.recyclerview.widget.LayoutState;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class EO {
    public static void IlO(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.EV.IlO ilO, int i, double d) throws XmlPullParserException, IOException {
        boolean z = false;
        while (true) {
            if (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals("Linear")) {
                if (xmlPullParser.getEventType() == 2) {
                    if (z && TextUtils.isEmpty(ilO.Bc())) {
                        Cc.IlO(xmlPullParser);
                    }
                    String name = xmlPullParser.getName();
                    name.hashCode();
                    switch (name) {
                        case "VideoClicks":
                            IlO(xmlPullParser, ilO);
                            break;
                        case "Duration":
                            ilO.IlO(MY(xmlPullParser));
                            break;
                        case "MediaFiles":
                            IlO(xmlPullParser, i, d, ilO);
                            z = true;
                            break;
                        case "Icons":
                            com.bytedance.sdk.openadsdk.core.EV.MY myIlO = IlO(xmlPullParser);
                            if (myIlO != null && ilO.MY() == null) {
                                ilO.IlO(myIlO);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "TrackingEvents":
                            IlO(xmlPullParser, ilO.IlO());
                            break;
                        default:
                            Cc.IlO(xmlPullParser);
                            break;
                    }
                }
            } else {
                return;
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> EO(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return Cc.IlO(xmlPullParser, "Tracking");
    }

    public static double MY(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String[] strArrSplit = Cc.MY(xmlPullParser, "Duration").split(":");
        if (strArrSplit.length != 3) {
            return 0.0d;
        }
        try {
            return (Integer.parseInt(strArrSplit[0].trim()) * 60 * 60) + (Integer.parseInt(strArrSplit[1].trim()) * 60) + Float.parseFloat(strArrSplit[2].trim());
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    private static String IlO(XmlPullParser xmlPullParser, int i, double d, com.bytedance.sdk.openadsdk.core.EV.IlO ilO) throws XmlPullParserException, IOException {
        int i2 = LayoutState.INVALID_LAYOUT;
        String str = null;
        double d2 = Double.NEGATIVE_INFINITY;
        int i3 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            }
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String str2 = Cc.Bc;
                String attributeValue = xmlPullParser.getAttributeValue(str2, "type");
                int iMY = Cc.MY(xmlPullParser.getAttributeValue(str2, "width"));
                int iMY2 = Cc.MY(xmlPullParser.getAttributeValue(str2, "height"));
                int iMY3 = Cc.MY(xmlPullParser.getAttributeValue(str2, "bitrate"));
                String strMY = Cc.MY(xmlPullParser, "MediaFile");
                if (iMY > 0 && iMY2 > 0 && com.bytedance.sdk.openadsdk.core.EV.EO.tV.IlO.contains(attributeValue) && !TextUtils.isEmpty(strMY)) {
                    double dIlO = com.bytedance.sdk.openadsdk.core.EV.EO.tV.IlO(i, d, iMY, iMY2, iMY3, attributeValue);
                    if (dIlO > d2) {
                        str = strMY;
                        d2 = dIlO;
                        i2 = iMY;
                        i3 = iMY2;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            ilO.tV(str);
            ilO.IlO(i2);
            ilO.MY(i3);
        }
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0 */
    public static com.bytedance.sdk.openadsdk.core.EV.MY IlO(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i;
        int i2;
        ArrayList arrayList;
        char c2;
        byte b;
        ArrayList arrayList2;
        int i3;
        int i4;
        com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO;
        ArrayList arrayList3;
        com.bytedance.sdk.openadsdk.core.EV.MY my = null;
        while (true) {
            int i5 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("Icons")) {
                return my;
            }
            xmlPullParser.next();
            int i6 = 2;
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Icon")) {
                String str = Cc.Bc;
                int iMY = Cc.MY(xmlPullParser.getAttributeValue(str, "width"));
                int iMY2 = Cc.MY(xmlPullParser.getAttributeValue(str, "height"));
                if (iMY > 0 && iMY <= 300 && iMY2 > 0 && iMY2 <= 300) {
                    int iIlO = com.bytedance.sdk.openadsdk.core.EV.MY.IlO.IlO(xmlPullParser.getAttributeValue(str, "offset"));
                    int iIlO2 = com.bytedance.sdk.openadsdk.core.EV.MY.IlO.IlO(xmlPullParser.getAttributeValue(str, "duration"));
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    Cc.IlO ilO2 = null;
                    String strMY = null;
                    while (true) {
                        if (xmlPullParser.next() == i5 && xmlPullParser.getName().equals("Icon")) {
                            if (ilO2 != null && (my == null || TextUtils.isEmpty(my.vCE()))) {
                                my = new com.bytedance.sdk.openadsdk.core.EV.MY(iMY, iMY2, iIlO, iIlO2, ilO2.MY, ilO2.EO, ilO2.IlO, arrayList4, arrayList5, strMY);
                                Cc.IlO(xmlPullParser, "Icons", i5);
                            }
                        } else {
                            ArrayList arrayList6 = arrayList4;
                            ArrayList arrayList7 = arrayList5;
                            if (xmlPullParser.getEventType() == i6) {
                                String name = xmlPullParser.getName();
                                name.hashCode();
                                switch (name.hashCode()) {
                                    case -1044238411:
                                        if (!name.equals("IconViewTracking")) {
                                            b = -1;
                                        } else {
                                            c2 = 0;
                                            b = c2;
                                        }
                                        break;
                                    case -375340334:
                                        if (!name.equals("IFrameResource")) {
                                            b = -1;
                                        } else {
                                            c2 = 1;
                                            b = c2;
                                        }
                                        break;
                                    case 676623548:
                                        if (!name.equals("StaticResource")) {
                                            b = -1;
                                        } else {
                                            b = 2;
                                        }
                                        break;
                                    case 1030746596:
                                        if (!name.equals("IconClicks")) {
                                            b = -1;
                                        } else {
                                            b = 3;
                                        }
                                        break;
                                    case 1928285401:
                                        if (!name.equals("HTMLResource")) {
                                            b = -1;
                                        } else {
                                            c2 = 4;
                                            b = c2;
                                        }
                                        break;
                                    default:
                                        b = -1;
                                        break;
                                }
                                switch (b) {
                                    case 0:
                                        i = 3;
                                        i2 = 2;
                                        arrayList = arrayList7;
                                        arrayList.add(new com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(Cc.MY(xmlPullParser, "IconViewTracking")).IlO());
                                        break;
                                    case 1:
                                        arrayList2 = arrayList6;
                                        i3 = 3;
                                        i4 = 2;
                                        if (ilO2 == null) {
                                            ilO2 = new Cc.IlO(Cc.MY(xmlPullParser, "IFrameResource"), com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.IlO, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.EO);
                                        } else {
                                            Cc.IlO(xmlPullParser);
                                        }
                                        i5 = i3;
                                        i6 = i4;
                                        arrayList4 = arrayList2;
                                        arrayList5 = arrayList7;
                                        break;
                                    case 2:
                                        arrayList2 = arrayList6;
                                        i3 = 3;
                                        i4 = 2;
                                        com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO3 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.IlO;
                                        String lowerCase = xmlPullParser.getAttributeValue(Cc.Bc, "creativeType").toLowerCase();
                                        Set set = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO;
                                        String strMY2 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.contains(lowerCase)) ? Cc.MY(xmlPullParser, "StaticResource") : null;
                                        if (set.contains(lowerCase)) {
                                            ilO = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.MY;
                                        } else {
                                            ilO = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.EO;
                                        }
                                        ilO2 = new Cc.IlO(strMY2, ilO, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.MY);
                                        i5 = i3;
                                        i6 = i4;
                                        arrayList4 = arrayList2;
                                        arrayList5 = arrayList7;
                                        break;
                                    case 3:
                                        while (true) {
                                            i3 = 3;
                                            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("IconClicks")) {
                                                arrayList2 = arrayList6;
                                                i4 = 2;
                                                i5 = i3;
                                                i6 = i4;
                                                arrayList4 = arrayList2;
                                                arrayList5 = arrayList7;
                                            } else {
                                                if (xmlPullParser.getEventType() == 2) {
                                                    if (xmlPullParser.getName().equals("IconClickThrough")) {
                                                        strMY = Cc.MY(xmlPullParser, "IconClickThrough");
                                                    } else {
                                                        if (xmlPullParser.getName().equals("IconClickTracking")) {
                                                            arrayList3 = arrayList6;
                                                            arrayList3.add(new com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(Cc.MY(xmlPullParser, "IconClickTracking")).IlO());
                                                        }
                                                        arrayList6 = arrayList3;
                                                    }
                                                }
                                                arrayList3 = arrayList6;
                                                arrayList6 = arrayList3;
                                            }
                                            break;
                                        }
                                        break;
                                    case 4:
                                        if (ilO2 == null || ilO2.EO == com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.EO) {
                                            ilO2 = new Cc.IlO(Cc.MY(xmlPullParser, "HTMLResource"), com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.IlO, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.IlO);
                                            arrayList4 = arrayList6;
                                            arrayList5 = arrayList7;
                                            i5 = 3;
                                            i6 = 2;
                                        } else {
                                            arrayList2 = arrayList6;
                                            i3 = 3;
                                            i4 = 2;
                                            Cc.IlO(xmlPullParser);
                                            i5 = i3;
                                            i6 = i4;
                                            arrayList4 = arrayList2;
                                            arrayList5 = arrayList7;
                                        }
                                        break;
                                    default:
                                        arrayList2 = arrayList6;
                                        i3 = 3;
                                        i4 = 2;
                                        Cc.IlO(xmlPullParser);
                                        i5 = i3;
                                        i6 = i4;
                                        arrayList4 = arrayList2;
                                        arrayList5 = arrayList7;
                                        break;
                                }
                            } else {
                                i = i5;
                                i2 = i6;
                                arrayList = arrayList7;
                            }
                            i6 = i2;
                            arrayList4 = arrayList4;
                            arrayList5 = arrayList;
                            i5 = i;
                        }
                    }
                } else {
                    Cc.IlO(xmlPullParser);
                }
            }
        }
    }

    public static void IlO(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.EV.tV tVVar) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(Cc.Bc, "event");
                    if (TextUtils.isEmpty(attributeValue)) {
                        Cc.IlO(xmlPullParser, "Tracking", 3);
                    } else {
                        attributeValue.hashCode();
                        switch (attributeValue) {
                            case "midpoint":
                                tVVar.IlO(Cc.MY(xmlPullParser, "Tracking"), 0.5f);
                                break;
                            case "thirdQuartile":
                                tVVar.IlO(Cc.MY(xmlPullParser, "Tracking"), 0.75f);
                                break;
                            case "resume":
                                tVVar.EO(EO(xmlPullParser));
                                break;
                            case "unmute":
                                tVVar.rp(EO(xmlPullParser));
                                break;
                            case "complete":
                                tVVar.tV(EO(xmlPullParser));
                                break;
                            case "mute":
                                tVVar.EV(EO(xmlPullParser));
                                break;
                            case "skip":
                                tVVar.vCE(EO(xmlPullParser));
                                break;
                            case "close":
                                tVVar.Cc(EO(xmlPullParser));
                                break;
                            case "pause":
                                tVVar.MY(EO(xmlPullParser));
                                break;
                            case "start":
                            case "creativeView":
                                tVVar.IlO(Cc.MY(xmlPullParser, "Tracking"), 0L);
                                break;
                            case "firstQuartile":
                                tVVar.IlO(Cc.MY(xmlPullParser, "Tracking"), 0.25f);
                                break;
                        }
                    }
                } else if (xmlPullParser.getEventType() == 4) {
                    xmlPullParser.nextTag();
                } else {
                    Cc.IlO(xmlPullParser);
                }
            }
        }
    }

    private static void IlO(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.EV.IlO ilO) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                if (name.equals("ClickThrough")) {
                    ilO.EO(Cc.MY(xmlPullParser, "ClickThrough"));
                } else if (!name.equals("ClickTracking")) {
                    Cc.IlO(xmlPullParser);
                } else {
                    ilO.IlO().Bc(Cc.IlO(xmlPullParser, "ClickTracking"));
                }
            }
        }
    }
}
