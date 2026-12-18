package com.bytedance.adsdk.MY.Cc;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
class AXM {
    private static final Interpolator IlO = new LinearInterpolator();
    private static SparseArray<WeakReference<Interpolator>> MY;

    private static SparseArray<WeakReference<Interpolator>> IlO() {
        if (MY == null) {
            MY = new SparseArray<>();
        }
        return MY;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0275 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static <T> com.bytedance.adsdk.MY.Bc.IlO<T> MY(com.bytedance.adsdk.MY.Bc bc2, JsonReader jsonReader, float f, HSR<T> hsr) throws IOException {
        Interpolator interpolatorIlO;
        Interpolator interpolatorIlO2;
        Object obj;
        Interpolator interpolatorIlO3;
        com.bytedance.adsdk.MY.Bc.IlO<T> ilO;
        float f2;
        PointF pointF;
        PointF pointF2;
        Object obj2;
        String str;
        String str2;
        jsonReader.beginObject();
        PointF pointFMY = null;
        boolean z = false;
        PointF pointFMY2 = null;
        PointF pointFMY3 = null;
        PointF pointF3 = null;
        Object objMY = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        float fNextDouble = 0.0f;
        PointF pointFMY4 = null;
        Object objMY2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b = -1;
            switch (strNextName.hashCode()) {
                case 101:
                    if (strNextName.equals("e")) {
                        b = 0;
                    }
                    break;
                case 104:
                    if (strNextName.equals("h")) {
                        b = 1;
                    }
                    break;
                case 105:
                    if (strNextName.equals("i")) {
                        b = 2;
                    }
                    break;
                case 111:
                    if (strNextName.equals("o")) {
                        b = 3;
                    }
                    break;
                case 115:
                    if (strNextName.equals("s")) {
                        b = 4;
                    }
                    break;
                case 116:
                    if (strNextName.equals("t")) {
                        b = 5;
                    }
                    break;
                case 3701:
                    if (strNextName.equals("ti")) {
                        b = 6;
                    }
                    break;
                case 3707:
                    if (strNextName.equals("to")) {
                        b = 7;
                    }
                    break;
            }
            String str3 = "y";
            String str4 = "x";
            switch (b) {
                case 0:
                    f2 = fNextDouble;
                    objMY2 = hsr.MY(jsonReader, f);
                    fNextDouble = f2;
                    break;
                case 1:
                    pointF = pointFMY;
                    f2 = fNextDouble;
                    pointF2 = pointFMY4;
                    obj2 = objMY;
                    z = jsonReader.nextInt() == 1;
                    objMY = obj2;
                    pointFMY4 = pointF2;
                    pointFMY = pointF;
                    fNextDouble = f2;
                    break;
                case 2:
                    pointF = pointFMY;
                    f2 = fNextDouble;
                    pointF2 = pointFMY4;
                    obj2 = objMY;
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        float fNextDouble2 = 0.0f;
                        float fNextDouble3 = 0.0f;
                        float fNextDouble4 = 0.0f;
                        float fNextDouble5 = 0.0f;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            if (strNextName2.equals(str4)) {
                                str = str3;
                                str2 = str4;
                                if (jsonReader.peek() == JsonToken.NUMBER) {
                                    fNextDouble4 = (float) jsonReader.nextDouble();
                                    fNextDouble2 = fNextDouble4;
                                } else {
                                    jsonReader.beginArray();
                                    fNextDouble2 = (float) jsonReader.nextDouble();
                                    fNextDouble4 = jsonReader.peek() == JsonToken.NUMBER ? (float) jsonReader.nextDouble() : fNextDouble2;
                                    jsonReader.endArray();
                                }
                            } else if (!strNextName2.equals(str3)) {
                                jsonReader.skipValue();
                            } else if (jsonReader.peek() == JsonToken.NUMBER) {
                                str = str3;
                                str2 = str4;
                                fNextDouble5 = (float) jsonReader.nextDouble();
                                fNextDouble3 = fNextDouble5;
                            } else {
                                str = str3;
                                str2 = str4;
                                jsonReader.beginArray();
                                fNextDouble3 = (float) jsonReader.nextDouble();
                                fNextDouble5 = jsonReader.peek() == JsonToken.NUMBER ? (float) jsonReader.nextDouble() : fNextDouble3;
                                jsonReader.endArray();
                            }
                            str3 = str;
                            str4 = str2;
                        }
                        PointF pointF7 = new PointF(fNextDouble2, fNextDouble3);
                        PointF pointF8 = new PointF(fNextDouble4, fNextDouble5);
                        jsonReader.endObject();
                        pointF6 = pointF8;
                        pointF5 = pointF7;
                    } else {
                        pointFMY3 = xF.MY(jsonReader, f);
                    }
                    objMY = obj2;
                    pointFMY4 = pointF2;
                    pointFMY = pointF;
                    fNextDouble = f2;
                    break;
                case 3:
                    pointF2 = pointFMY4;
                    pointF = pointFMY;
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        float fNextDouble6 = 0.0f;
                        float fNextDouble7 = 0.0f;
                        float fNextDouble8 = 0.0f;
                        float fNextDouble9 = 0.0f;
                        while (jsonReader.hasNext()) {
                            float f3 = fNextDouble;
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (strNextName3.equals("x")) {
                                if (jsonReader.peek() == JsonToken.NUMBER) {
                                    fNextDouble8 = (float) jsonReader.nextDouble();
                                    fNextDouble6 = fNextDouble8;
                                } else {
                                    jsonReader.beginArray();
                                    fNextDouble6 = (float) jsonReader.nextDouble();
                                    fNextDouble8 = jsonReader.peek() == JsonToken.NUMBER ? (float) jsonReader.nextDouble() : fNextDouble6;
                                    jsonReader.endArray();
                                }
                                objMY = objMY;
                            } else if (!strNextName3.equals("y")) {
                                jsonReader.skipValue();
                            } else if (jsonReader.peek() == JsonToken.NUMBER) {
                                fNextDouble9 = (float) jsonReader.nextDouble();
                                fNextDouble7 = fNextDouble9;
                            } else {
                                jsonReader.beginArray();
                                fNextDouble7 = (float) jsonReader.nextDouble();
                                fNextDouble9 = jsonReader.peek() == JsonToken.NUMBER ? (float) jsonReader.nextDouble() : fNextDouble7;
                                jsonReader.endArray();
                            }
                            fNextDouble = f3;
                        }
                        f2 = fNextDouble;
                        PointF pointF9 = new PointF(fNextDouble6, fNextDouble7);
                        PointF pointF10 = new PointF(fNextDouble8, fNextDouble9);
                        jsonReader.endObject();
                        pointF4 = pointF10;
                        pointF3 = pointF9;
                    } else {
                        f2 = fNextDouble;
                        pointFMY2 = xF.MY(jsonReader, f);
                    }
                    pointFMY4 = pointF2;
                    pointFMY = pointF;
                    fNextDouble = f2;
                    break;
                case 4:
                    objMY = hsr.MY(jsonReader, f);
                    break;
                case 5:
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case 6:
                    pointFMY = xF.MY(jsonReader, f);
                    break;
                case 7:
                    pointFMY4 = xF.MY(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        PointF pointF11 = pointFMY;
        float f4 = fNextDouble;
        Object obj3 = objMY;
        jsonReader.endObject();
        if (!z) {
            if (pointFMY2 != null && pointFMY3 != null) {
                interpolatorIlO3 = IlO(pointFMY2, pointFMY3);
                obj = objMY2;
                interpolatorIlO = null;
                interpolatorIlO2 = null;
            } else if (pointF3 != null && pointF4 != null && pointF5 != null && pointF6 != null) {
                interpolatorIlO = IlO(pointF3, pointF5);
                interpolatorIlO2 = IlO(pointF4, pointF6);
                obj = objMY2;
                interpolatorIlO3 = null;
            }
            if (interpolatorIlO != null || interpolatorIlO2 == null) {
                ilO = new com.bytedance.adsdk.MY.Bc.IlO<>(bc2, obj3, obj, interpolatorIlO3, f4, null);
            } else {
                ilO = new com.bytedance.adsdk.MY.Bc.IlO<>(bc2, obj3, obj, interpolatorIlO, interpolatorIlO2, f4, null);
            }
            ilO.lEW = pointFMY4;
            ilO.DmF = pointF11;
            return ilO;
        }
        objMY2 = obj3;
        interpolatorIlO3 = IlO;
        obj = objMY2;
        interpolatorIlO = null;
        interpolatorIlO2 = null;
        if (interpolatorIlO != null) {
            ilO = new com.bytedance.adsdk.MY.Bc.IlO<>(bc2, obj3, obj, interpolatorIlO3, f4, null);
        } else {
            ilO = new com.bytedance.adsdk.MY.Bc.IlO<>(bc2, obj3, obj, interpolatorIlO3, f4, null);
        }
        ilO.lEW = pointFMY4;
        ilO.DmF = pointF11;
        return ilO;
    }

    private static WeakReference<Interpolator> IlO(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (AXM.class) {
            weakReference = IlO().get(i);
        }
        return weakReference;
    }

    private static void IlO(int i, WeakReference<Interpolator> weakReference) {
        synchronized (AXM.class) {
            MY.put(i, weakReference);
        }
    }

    public static <T> com.bytedance.adsdk.MY.Bc.IlO<T> IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc2, float f, HSR<T> hsr, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return MY(bc2, jsonReader, f, hsr);
        }
        if (z) {
            return IlO(bc2, jsonReader, f, hsr);
        }
        return IlO(jsonReader, f, hsr);
    }

    private static <T> com.bytedance.adsdk.MY.Bc.IlO<T> IlO(com.bytedance.adsdk.MY.Bc bc2, JsonReader jsonReader, float f, HSR<T> hsr) throws IOException {
        Interpolator interpolatorIlO;
        jsonReader.beginObject();
        PointF pointFMY = null;
        boolean z = false;
        Object objMY = null;
        Object objMY2 = null;
        PointF pointFMY2 = null;
        PointF pointFMY3 = null;
        float fNextDouble = 0.0f;
        PointF pointFMY4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    objMY = hsr.MY(jsonReader, f);
                    break;
                case "h":
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                    break;
                case "i":
                    pointFMY4 = xF.MY(jsonReader, 1.0f);
                    break;
                case "o":
                    pointFMY = xF.MY(jsonReader, 1.0f);
                    break;
                case "s":
                    objMY2 = hsr.MY(jsonReader, f);
                    break;
                case "t":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "ti":
                    pointFMY3 = xF.MY(jsonReader, f);
                    break;
                case "to":
                    pointFMY2 = xF.MY(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (!z) {
            if (pointFMY != null && pointFMY4 != null) {
                interpolatorIlO = IlO(pointFMY, pointFMY4);
            }
            com.bytedance.adsdk.MY.Bc.IlO<T> ilO = new com.bytedance.adsdk.MY.Bc.IlO<>(bc2, objMY2, objMY, interpolatorIlO, fNextDouble, null);
            ilO.lEW = pointFMY2;
            ilO.DmF = pointFMY3;
            return ilO;
        }
        objMY = objMY2;
        interpolatorIlO = IlO;
        com.bytedance.adsdk.MY.Bc.IlO<T> ilO2 = new com.bytedance.adsdk.MY.Bc.IlO<>(bc2, objMY2, objMY, interpolatorIlO, fNextDouble, null);
        ilO2.lEW = pointFMY2;
        ilO2.DmF = pointFMY3;
        return ilO2;
    }

    private static Interpolator IlO(PointF pointF, PointF pointF2) {
        Interpolator linearInterpolator;
        pointF.x = com.bytedance.adsdk.MY.vCE.Cc.MY(pointF.x, -1.0f, 1.0f);
        pointF.y = com.bytedance.adsdk.MY.vCE.Cc.MY(pointF.y, -100.0f, 100.0f);
        pointF2.x = com.bytedance.adsdk.MY.vCE.Cc.MY(pointF2.x, -1.0f, 1.0f);
        float fMY = com.bytedance.adsdk.MY.vCE.Cc.MY(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fMY;
        int iIlO = com.bytedance.adsdk.MY.vCE.vCE.IlO(pointF.x, pointF.y, pointF2.x, fMY);
        WeakReference<Interpolator> weakReferenceIlO = com.bytedance.adsdk.MY.Cc.IlO() ? null : IlO(iIlO);
        Interpolator interpolator = weakReferenceIlO != null ? weakReferenceIlO.get() : null;
        if (weakReferenceIlO == null || interpolator == null) {
            try {
                linearInterpolator = com.bytedance.adsdk.MY.cl.IlO(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e) {
                if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                    linearInterpolator = com.bytedance.adsdk.MY.cl.IlO(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    linearInterpolator = new LinearInterpolator();
                }
            }
            interpolator = linearInterpolator;
            if (!com.bytedance.adsdk.MY.Cc.IlO()) {
                try {
                    IlO(iIlO, (WeakReference<Interpolator>) new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    private static <T> com.bytedance.adsdk.MY.Bc.IlO<T> IlO(JsonReader jsonReader, float f, HSR<T> hsr) throws IOException {
        return new com.bytedance.adsdk.MY.Bc.IlO<>(hsr.MY(jsonReader, f));
    }
}
