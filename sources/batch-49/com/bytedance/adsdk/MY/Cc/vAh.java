package com.bytedance.adsdk.MY.Cc;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import androidx.appcompat.widget.VectorEnabledTintResources;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class vAh {
    public static com.bytedance.adsdk.MY.EO.EO.Cc IlO(com.bytedance.adsdk.MY.Bc bc) {
        Rect rectTV = bc.tV();
        return new com.bytedance.adsdk.MY.EO.EO.Cc(Collections.emptyList(), bc, "__container", -1L, com.bytedance.adsdk.MY.EO.EO.Cc.IlO.IlO, -1L, null, Collections.emptyList(), new com.bytedance.adsdk.MY.EO.IlO.rp(), 0, 0, 0, 0.0f, 0.0f, rectTV.width(), rectTV.height(), null, null, Collections.emptyList(), com.bytedance.adsdk.MY.EO.EO.Cc.MY.IlO, null, false, null, null);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.MY.Cc.vAh$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[com.bytedance.adsdk.MY.EO.EO.Cc.MY.values().length];
            IlO = iArr;
            try {
                iArr[com.bytedance.adsdk.MY.EO.EO.Cc.MY.tV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[com.bytedance.adsdk.MY.EO.EO.Cc.MY.Cc.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x006c */
    public static com.bytedance.adsdk.MY.EO.EO.Cc IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        byte b;
        byte b2;
        com.bytedance.adsdk.MY.EO.EO.Cc.MY my = com.bytedance.adsdk.MY.EO.EO.Cc.MY.IlO;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.beginObject();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        com.bytedance.adsdk.MY.EO.EO.Cc.MY my2 = my;
        float fNextDouble = 1.0f;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int color = 0;
        boolean zNextBoolean = false;
        com.bytedance.adsdk.MY.EO.EO.Cc.IlO ilO = null;
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.IlO.rp rpVarIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.NV nvVCE = null;
        com.bytedance.adsdk.MY.EO.IlO.EV evIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO = null;
        com.bytedance.adsdk.MY.EO.MY.IlO IlO = null;
        NV nvIlO = null;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        float fNextDouble5 = 0.0f;
        float fBc = 0.0f;
        long jNextInt = -1;
        long jNextInt2 = 0;
        String strNextString2 = null;
        String strNextString3 = "UNSET";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName.hashCode()) {
                case -995424086:
                    if (!strNextName.equals("parent")) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case -903568142:
                    if (!strNextName.equals("shapes")) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 104:
                    if (!strNextName.equals("h")) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case 116:
                    if (!strNextName.equals("t")) {
                        b = -1;
                    } else {
                        b2 = 3;
                        b = b2;
                    }
                    break;
                case 119:
                    if (!strNextName.equals("w")) {
                        b = -1;
                    } else {
                        b2 = 4;
                        b = b2;
                    }
                    break;
                case 3177:
                    if (!strNextName.equals("cl")) {
                        b = -1;
                    } else {
                        b2 = 5;
                        b = b2;
                    }
                    break;
                case 3233:
                    if (!strNextName.equals("ef")) {
                        b = -1;
                    } else {
                        b2 = 6;
                        b = b2;
                    }
                    break;
                case 3324:
                    if (!strNextName.equals("hd")) {
                        b = -1;
                    } else {
                        b2 = 7;
                        b = b2;
                    }
                    break;
                case 3367:
                    if (!strNextName.equals("ip")) {
                        b = -1;
                    } else {
                        b2 = 8;
                        b = b2;
                    }
                    break;
                case 3432:
                    if (!strNextName.equals("ks")) {
                        b = -1;
                    } else {
                        b2 = 9;
                        b = b2;
                    }
                    break;
                case 3519:
                    if (!strNextName.equals("nm")) {
                        b = -1;
                    } else {
                        b2 = 10;
                        b = b2;
                    }
                    break;
                case 3553:
                    if (!strNextName.equals("op")) {
                        b = -1;
                    } else {
                        b2 = 11;
                        b = b2;
                    }
                    break;
                case 3664:
                    if (!strNextName.equals("sc")) {
                        b = -1;
                    } else {
                        b2 = 12;
                        b = b2;
                    }
                    break;
                case 3669:
                    if (!strNextName.equals("sh")) {
                        b = -1;
                    } else {
                        b2 = 13;
                        b = b2;
                    }
                    break;
                case 3679:
                    if (!strNextName.equals("sr")) {
                        b = -1;
                    } else {
                        b2 = 14;
                        b = b2;
                    }
                    break;
                case 3681:
                    if (!strNextName.equals("st")) {
                        b = -1;
                    } else {
                        b2 = 15;
                        b = b2;
                    }
                    break;
                case 3684:
                    if (!strNextName.equals("sw")) {
                        b = -1;
                    } else {
                        b2 = 16;
                        b = b2;
                    }
                    break;
                case 3705:
                    if (!strNextName.equals("tm")) {
                        b = -1;
                    } else {
                        b2 = 17;
                        b = b2;
                    }
                    break;
                case 3712:
                    if (!strNextName.equals("tt")) {
                        b = -1;
                    } else {
                        b2 = 18;
                        b = b2;
                    }
                    break;
                case 3717:
                    if (!strNextName.equals("ty")) {
                        b = -1;
                    } else {
                        b2 = 19;
                        b = b2;
                    }
                    break;
                case 104415:
                    if (!strNextName.equals("ind")) {
                        b = -1;
                    } else {
                        b2 = 20;
                        b = b2;
                    }
                    break;
                case 108390670:
                    if (!strNextName.equals("refId")) {
                        b = -1;
                    } else {
                        b2 = 21;
                        b = b2;
                    }
                    break;
                case 1441620890:
                    if (!strNextName.equals("masksProperties")) {
                        b = -1;
                    } else {
                        b2 = 22;
                        b = b2;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    jNextInt = jsonReader.nextInt();
                    break;
                case 1:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.MY.EO.MY.EO eoIlO = lEW.IlO(jsonReader, bc);
                        if (eoIlO != null) {
                            arrayList2.add(eoIlO);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case 2:
                    fNextDouble5 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.MY.vCE.vCE.IlO()));
                    break;
                case 3:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals("a")) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                evIlO = MY.IlO(jsonReader, bc);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (!strNextName2.equals("d")) {
                            jsonReader.skipValue();
                        } else {
                            nvVCE = tV.vCE(jsonReader, bc);
                        }
                    }
                    jsonReader.endObject();
                    break;
                case 4:
                    fNextDouble4 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.MY.vCE.vCE.IlO()));
                    break;
                case 5:
                    strNextString2 = jsonReader.nextString();
                    break;
                case 6:
                    jsonReader.beginArray();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (strNextName3.equals("nm")) {
                                arrayList3.add(jsonReader.nextString());
                            } else if (!strNextName3.equals("ty")) {
                                jsonReader.skipValue();
                            } else {
                                int iNextInt3 = jsonReader.nextInt();
                                if (iNextInt3 == 29) {
                                    IlO = Cc.IlO(jsonReader, bc);
                                } else if (iNextInt3 == 25) {
                                    nvIlO = new EV().IlO(jsonReader, bc);
                                }
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    bc.IlO("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList3)));
                    break;
                case 7:
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case 8:
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    break;
                case 9:
                    rpVarIlO = EO.IlO(jsonReader, bc);
                    break;
                case 10:
                    strNextString3 = jsonReader.nextString();
                    break;
                case 11:
                    fBc = (float) jsonReader.nextDouble();
                    break;
                case 12:
                    color = Color.parseColor(jsonReader.nextString());
                    break;
                case 13:
                    iNextInt2 = (int) (jsonReader.nextInt() * com.bytedance.adsdk.MY.vCE.vCE.IlO());
                    break;
                case 14:
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case 15:
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    break;
                case 16:
                    iNextInt = (int) (jsonReader.nextInt() * com.bytedance.adsdk.MY.vCE.vCE.IlO());
                    break;
                case 17:
                    myIlO = tV.IlO(jsonReader, bc, false);
                    break;
                case 18:
                    int iNextInt4 = jsonReader.nextInt();
                    if (iNextInt4 >= com.bytedance.adsdk.MY.EO.EO.Cc.MY.values().length) {
                        bc.IlO("Unsupported matte type: ".concat(String.valueOf(iNextInt4)));
                    } else {
                        my2 = com.bytedance.adsdk.MY.EO.EO.Cc.MY.values()[iNextInt4];
                        int i = AnonymousClass1.IlO[my2.ordinal()];
                        if (i == 1) {
                            bc.IlO("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            bc.IlO("Unsupported matte type: Luma Inverted");
                        }
                        bc.IlO(1);
                    }
                    break;
                case 19:
                    int iNextInt5 = jsonReader.nextInt();
                    ilO = com.bytedance.adsdk.MY.EO.EO.Cc.IlO.Bc;
                    if (iNextInt5 < ilO.ordinal()) {
                        ilO = com.bytedance.adsdk.MY.EO.EO.Cc.IlO.values()[iNextInt5];
                    }
                    break;
                case VectorEnabledTintResources.MAX_SDK_WHERE_REQUIRED /* 20 */:
                    jNextInt2 = jsonReader.nextInt();
                    break;
                case 21:
                    strNextString = jsonReader.nextString();
                    break;
                case 22:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList.add(pP.IlO(jsonReader, bc));
                    }
                    bc.IlO(arrayList.size());
                    jsonReader.endArray();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        ArrayList arrayList4 = new ArrayList();
        if (fNextDouble2 > 0.0f) {
            arrayList4.add(new com.bytedance.adsdk.MY.Bc.IlO(bc, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(fNextDouble2)));
        }
        if (fBc <= 0.0f) {
            fBc = bc.Bc();
        }
        arrayList4.add(new com.bytedance.adsdk.MY.Bc.IlO(bc, fValueOf, fValueOf, null, fNextDouble2, Float.valueOf(fBc)));
        arrayList4.add(new com.bytedance.adsdk.MY.Bc.IlO(bc, fValueOf2, fValueOf2, null, fBc, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString3.endsWith(".ai") || "ai".equals(strNextString2)) {
            bc.IlO("Convert your Illustrator layers to shape layers.");
        }
        return new com.bytedance.adsdk.MY.EO.EO.Cc(arrayList2, bc, strNextString3, jNextInt2, ilO, jNextInt, strNextString, arrayList, rpVarIlO, iNextInt, iNextInt2, color, fNextDouble, fNextDouble3, fNextDouble4, fNextDouble5, nvVCE, evIlO, arrayList4, my2, myIlO, zNextBoolean, IlO, nvIlO);
    }
}
