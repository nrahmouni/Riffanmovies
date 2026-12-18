package com.bytedance.sdk.openadsdk.core.EV.IlO.IlO;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import java.io.IOException;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x00e0 */
    public static com.bytedance.sdk.openadsdk.core.EV.EO IlO(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        char c;
        byte b;
        int i;
        Cc.IlO ilO;
        int i2;
        int i3;
        int i4;
        int i5;
        if (context == null) {
            Cc.IlO(xmlPullParser);
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i6 = displayMetrics.widthPixels;
        int i7 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        int i8 = (int) (i6 / f);
        int i9 = (int) (i7 / f);
        float f2 = Float.MIN_VALUE;
        com.bytedance.sdk.openadsdk.core.EV.EO eo = null;
        while (true) {
            int i10 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("CompanionAds")) {
                return eo;
            }
            xmlPullParser.next();
            int i11 = 2;
            if (xmlPullParser.getEventType() == 2) {
                String str = "Companion";
                if (xmlPullParser.getName().equals("Companion")) {
                    String str2 = Cc.Bc;
                    int iMY = Cc.MY(xmlPullParser.getAttributeValue(str2, "width"));
                    int iMY2 = Cc.MY(xmlPullParser.getAttributeValue(str2, "height"));
                    if (iMY < 300 || iMY2 < 250) {
                        Cc.IlO(xmlPullParser);
                        eo = eo;
                        i9 = i9;
                    } else {
                        Cc.IlO ilO2 = new Cc.IlO();
                        while (true) {
                            if (xmlPullParser.getEventType() != i10 || !xmlPullParser.getName().equals(str)) {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == i11) {
                                    String name = xmlPullParser.getName();
                                    name.hashCode();
                                    com.bytedance.sdk.openadsdk.core.EV.EO eo2 = eo;
                                    String str3 = str;
                                    switch (name.hashCode()) {
                                        case -375340334:
                                            if (!name.equals("IFrameResource")) {
                                                b = -1;
                                            } else {
                                                c = 0;
                                                b = c;
                                            }
                                            break;
                                        case -348198615:
                                            if (!name.equals("CompanionClickThrough")) {
                                                b = -1;
                                            } else {
                                                c = 1;
                                                b = c;
                                            }
                                            break;
                                        case 611554000:
                                            if (!name.equals("TrackingEvents")) {
                                                b = -1;
                                            } else {
                                                b = 2;
                                            }
                                            break;
                                        case 676623548:
                                            if (!name.equals("StaticResource")) {
                                                b = -1;
                                            } else {
                                                b = 3;
                                            }
                                            break;
                                        case 1877773523:
                                            if (!name.equals("CompanionClickTracking")) {
                                                b = -1;
                                            } else {
                                                c = 4;
                                                b = c;
                                            }
                                            break;
                                        case 1928285401:
                                            if (!name.equals("HTMLResource")) {
                                                b = -1;
                                            } else {
                                                c = 5;
                                                b = c;
                                            }
                                            break;
                                        default:
                                            b = -1;
                                            break;
                                    }
                                    switch (b) {
                                        case 0:
                                            i4 = i9;
                                            Cc.IlO ilO3 = ilO2;
                                            int i12 = iMY2;
                                            int i13 = iMY;
                                            i5 = 2;
                                            Point pointIlO = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO(context, i13, i12, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.IlO);
                                            int i14 = pointIlO.x;
                                            int i15 = pointIlO.y;
                                            com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY my = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.EO;
                                            com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO4 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.IlO;
                                            float fIlO = com.bytedance.sdk.openadsdk.core.EV.EO.IlO(i8, i4, i14, i15, my, ilO4);
                                            String strMY = Cc.MY(xmlPullParser, "IFrameResource");
                                            if (!TextUtils.isEmpty(strMY) && fIlO > ilO3.Bc && fIlO > f2) {
                                                ilO3.Bc = fIlO;
                                                ilO3.IlO(strMY, ilO4, my);
                                                iMY2 = i12;
                                                ilO2 = ilO3;
                                                iMY = i13;
                                                i11 = i5;
                                                eo = eo2;
                                                str = str3;
                                                i9 = i4;
                                                i10 = 3;
                                            } else {
                                                Cc.IlO(xmlPullParser, "IFrameResource", 3);
                                                iMY2 = i12;
                                                ilO2 = ilO3;
                                                iMY = i13;
                                                i11 = 2;
                                                eo = eo2;
                                                str = str3;
                                                i9 = i4;
                                                i10 = 3;
                                            }
                                            break;
                                        case 1:
                                            i4 = i9;
                                            i5 = 2;
                                            ilO2.tV = Cc.MY(xmlPullParser, "CompanionClickThrough");
                                            i11 = i5;
                                            eo = eo2;
                                            str = str3;
                                            i9 = i4;
                                            i10 = 3;
                                            break;
                                        case 2:
                                            i = i9;
                                            ilO = ilO2;
                                            i2 = iMY2;
                                            i3 = iMY;
                                            while (true) {
                                                if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                                                    iMY2 = i2;
                                                    iMY = i3;
                                                    ilO2 = ilO;
                                                    i9 = i;
                                                    i10 = 3;
                                                    i11 = 2;
                                                    break;
                                                } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Tracking")) {
                                                    ilO.MY(Cc.MY(xmlPullParser, "Tracking"));
                                                }
                                            }
                                            break;
                                        case 3:
                                            ilO = ilO2;
                                            i2 = iMY2;
                                            i3 = iMY;
                                            com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO5 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.IlO;
                                            String lowerCase = xmlPullParser.getAttributeValue(Cc.Bc, "creativeType").toLowerCase();
                                            Set set = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO;
                                            com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO6 = set.contains(lowerCase) ? com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.MY : com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.EO;
                                            com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY my2 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.MY;
                                            Point pointIlO2 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO(context, i3, i2, my2);
                                            i = i9;
                                            float fIlO2 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO(i8, i9, pointIlO2.x, pointIlO2.y, my2, ilO6);
                                            String strMY2 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.contains(lowerCase)) ? Cc.MY(xmlPullParser, "StaticResource") : null;
                                            if (fIlO2 >= ilO.Bc && fIlO2 > f2 && !TextUtils.isEmpty(strMY2)) {
                                                ilO.Bc = fIlO2;
                                                ilO.IlO(strMY2, ilO6, my2);
                                                iMY2 = i2;
                                                iMY = i3;
                                                ilO2 = ilO;
                                                i9 = i;
                                                i10 = 3;
                                                i11 = 2;
                                            } else {
                                                Cc.IlO(xmlPullParser, "StaticResource", 3);
                                                i10 = 3;
                                                i9 = i;
                                                i11 = 2;
                                            }
                                            break;
                                        case 4:
                                            ilO2.IlO(Cc.MY(xmlPullParser, "CompanionClickTracking"));
                                            i10 = 3;
                                            i11 = 2;
                                            break;
                                        case 5:
                                            com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY my3 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY.IlO;
                                            Point pointIlO3 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO(context, iMY, iMY2, my3);
                                            int i16 = pointIlO3.x;
                                            int i17 = pointIlO3.y;
                                            com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO7 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO.IlO;
                                            Cc.IlO ilO8 = ilO2;
                                            int i18 = iMY2;
                                            int i19 = iMY;
                                            float fIlO3 = com.bytedance.sdk.openadsdk.core.EV.EO.IlO(i8, i9, i16, i17, my3, ilO7);
                                            String strMY3 = Cc.MY(xmlPullParser, "HTMLResource");
                                            if (!TextUtils.isEmpty(strMY3) && fIlO3 > ilO8.Bc && fIlO3 > f2) {
                                                ilO8.Bc = fIlO3;
                                                ilO8.IlO(strMY3, ilO7, my3);
                                                iMY = i19;
                                                ilO2 = ilO8;
                                                iMY2 = i18;
                                                i10 = 3;
                                                i11 = 2;
                                            } else {
                                                Cc.IlO(xmlPullParser, "HTMLResource", 3);
                                                i10 = 3;
                                                i11 = 2;
                                            }
                                            break;
                                        default:
                                            Cc.IlO(xmlPullParser);
                                            i = i9;
                                            ilO = ilO2;
                                            i2 = iMY2;
                                            i3 = iMY;
                                            iMY2 = i2;
                                            iMY = i3;
                                            ilO2 = ilO;
                                            i9 = i;
                                            i10 = 3;
                                            i11 = 2;
                                            break;
                                    }
                                }
                            } else if (!TextUtils.isEmpty(ilO2.IlO) && ilO2.Bc >= f2) {
                                eo = new com.bytedance.sdk.openadsdk.core.EV.EO(iMY, iMY2, ilO2.MY, ilO2.EO, ilO2.IlO, ilO2.Cc, ilO2.vCE, ilO2.tV);
                                f2 = ilO2.Bc;
                            }
                        }
                    }
                }
            }
            eo = eo;
            i9 = i9;
        }
    }
}
