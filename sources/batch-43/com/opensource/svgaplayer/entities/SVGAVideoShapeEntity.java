package com.opensource.svgaplayer.entities;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import bb.b;
import bb.d;
import bb.e;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.opensource.svgaplayer.proto.Transform;
import fi.y;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: SVGAVideoShapeEntity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class SVGAVideoShapeEntity {
    public Type a;
    public Map<String, ? extends Object> b;
    public a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f81d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Path f82e;

    /* JADX INFO: compiled from: SVGAVideoShapeEntity.kt */
    public enum Type {
        shape,
        rect,
        ellipse,
        keep
    }

    /* JADX INFO: compiled from: SVGAVideoShapeEntity.kt */
    public static final class a {
        public int a;
        public int b;
        public float c;
        public int f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f83d = "butt";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f84e = "miter";
        public float[] g = new float[0];

        public final int a() {
            return this.a;
        }

        public final String b() {
            return this.f83d;
        }

        public final float[] c() {
            return this.g;
        }

        public final String d() {
            return this.f84e;
        }

        public final int e() {
            return this.f;
        }

        public final int f() {
            return this.b;
        }

        public final float g() {
            return this.c;
        }

        public final void h(int i) {
            this.a = i;
        }

        public final void i(String str) {
            p.h(str, "<set-?>");
            this.f83d = str;
        }

        public final void j(float[] fArr) {
            p.h(fArr, "<set-?>");
            this.g = fArr;
        }

        public final void k(String str) {
            p.h(str, "<set-?>");
            this.f84e = str;
        }

        public final void l(int i) {
            this.f = i;
        }

        public final void m(int i) {
            this.b = i;
        }

        public final void n(float f) {
            this.c = f;
        }
    }

    public SVGAVideoShapeEntity(JSONObject jSONObject) throws JSONException {
        p.h(jSONObject, "obj");
        this.a = Type.shape;
        m(jSONObject);
        g(jSONObject);
        i(jSONObject);
        k(jSONObject);
    }

    public final void a() {
        if (this.f82e != null) {
            return;
        }
        e.a().reset();
        Type type = this.a;
        if (type == Type.shape) {
            Map<String, ? extends Object> map = this.b;
            Object obj = map != null ? map.get("d") : null;
            String str = (String) (obj instanceof String ? obj : null);
            if (str != null) {
                new b(str).a(e.a());
            }
        } else if (type == Type.ellipse) {
            Map<String, ? extends Object> map2 = this.b;
            Object obj2 = map2 != null ? map2.get(VastAttributes.HORIZONTAL_POSITION) : null;
            if (!(obj2 instanceof Number)) {
                obj2 = null;
            }
            Number number = (Number) obj2;
            if (number == null) {
                return;
            }
            Map<String, ? extends Object> map3 = this.b;
            Object obj3 = map3 != null ? map3.get(VastAttributes.VERTICAL_POSITION) : null;
            if (!(obj3 instanceof Number)) {
                obj3 = null;
            }
            Number number2 = (Number) obj3;
            if (number2 == null) {
                return;
            }
            Map<String, ? extends Object> map4 = this.b;
            Object obj4 = map4 != null ? map4.get("radiusX") : null;
            if (!(obj4 instanceof Number)) {
                obj4 = null;
            }
            Number number3 = (Number) obj4;
            if (number3 == null) {
                return;
            }
            Map<String, ? extends Object> map5 = this.b;
            Object obj5 = map5 != null ? map5.get("radiusY") : null;
            Number number4 = (Number) (obj5 instanceof Number ? obj5 : null);
            if (number4 == null) {
                return;
            }
            float fFloatValue = number.floatValue();
            float fFloatValue2 = number2.floatValue();
            float fFloatValue3 = number3.floatValue();
            float fFloatValue4 = number4.floatValue();
            e.a().addOval(new RectF(fFloatValue - fFloatValue3, fFloatValue2 - fFloatValue4, fFloatValue + fFloatValue3, fFloatValue2 + fFloatValue4), Path.Direction.CW);
        } else if (type == Type.rect) {
            Map<String, ? extends Object> map6 = this.b;
            Object obj6 = map6 != null ? map6.get(VastAttributes.HORIZONTAL_POSITION) : null;
            if (!(obj6 instanceof Number)) {
                obj6 = null;
            }
            Number number5 = (Number) obj6;
            if (number5 == null) {
                return;
            }
            Map<String, ? extends Object> map7 = this.b;
            Object obj7 = map7 != null ? map7.get(VastAttributes.VERTICAL_POSITION) : null;
            if (!(obj7 instanceof Number)) {
                obj7 = null;
            }
            Number number6 = (Number) obj7;
            if (number6 == null) {
                return;
            }
            Map<String, ? extends Object> map8 = this.b;
            Object obj8 = map8 != null ? map8.get(VastAttributes.WIDTH) : null;
            if (!(obj8 instanceof Number)) {
                obj8 = null;
            }
            Number number7 = (Number) obj8;
            if (number7 == null) {
                return;
            }
            Map<String, ? extends Object> map9 = this.b;
            Object obj9 = map9 != null ? map9.get(VastAttributes.HEIGHT) : null;
            if (!(obj9 instanceof Number)) {
                obj9 = null;
            }
            Number number8 = (Number) obj9;
            if (number8 == null) {
                return;
            }
            Map<String, ? extends Object> map10 = this.b;
            Object obj10 = map10 != null ? map10.get("cornerRadius") : null;
            Number number9 = (Number) (obj10 instanceof Number ? obj10 : null);
            if (number9 == null) {
                return;
            }
            float fFloatValue5 = number5.floatValue();
            float fFloatValue6 = number6.floatValue();
            float fFloatValue7 = number7.floatValue();
            float fFloatValue8 = number8.floatValue();
            float fFloatValue9 = number9.floatValue();
            e.a().addRoundRect(new RectF(fFloatValue5, fFloatValue6, fFloatValue7 + fFloatValue5, fFloatValue8 + fFloatValue6), fFloatValue9, fFloatValue9, Path.Direction.CW);
        }
        Path path = new Path();
        this.f82e = path;
        path.set(e.a());
    }

    public final Path b() {
        return this.f82e;
    }

    public final a c() {
        return this.c;
    }

    public final Matrix d() {
        return this.f81d;
    }

    public final boolean e() {
        return this.a == Type.keep;
    }

    public final void f(ShapeEntity shapeEntity) {
        String str;
        HashMap map = new HashMap();
        ShapeEntity.ShapeArgs shapeArgs = shapeEntity.shape;
        if (shapeArgs != null && (str = shapeArgs.d) != null) {
            map.put("d", str);
        }
        ShapeEntity.EllipseArgs ellipseArgs = shapeEntity.ellipse;
        if (ellipseArgs != null) {
            Float fValueOf = ellipseArgs.x;
            if (fValueOf == null) {
                fValueOf = Float.valueOf(0.0f);
            }
            map.put(VastAttributes.HORIZONTAL_POSITION, fValueOf);
            Float fValueOf2 = ellipseArgs.y;
            if (fValueOf2 == null) {
                fValueOf2 = Float.valueOf(0.0f);
            }
            map.put(VastAttributes.VERTICAL_POSITION, fValueOf2);
            Float fValueOf3 = ellipseArgs.radiusX;
            if (fValueOf3 == null) {
                fValueOf3 = Float.valueOf(0.0f);
            }
            map.put("radiusX", fValueOf3);
            Float fValueOf4 = ellipseArgs.radiusY;
            if (fValueOf4 == null) {
                fValueOf4 = Float.valueOf(0.0f);
            }
            map.put("radiusY", fValueOf4);
        }
        ShapeEntity.RectArgs rectArgs = shapeEntity.rect;
        if (rectArgs != null) {
            Float fValueOf5 = rectArgs.x;
            if (fValueOf5 == null) {
                fValueOf5 = Float.valueOf(0.0f);
            }
            map.put(VastAttributes.HORIZONTAL_POSITION, fValueOf5);
            Float fValueOf6 = rectArgs.y;
            if (fValueOf6 == null) {
                fValueOf6 = Float.valueOf(0.0f);
            }
            map.put(VastAttributes.VERTICAL_POSITION, fValueOf6);
            Float fValueOf7 = rectArgs.width;
            if (fValueOf7 == null) {
                fValueOf7 = Float.valueOf(0.0f);
            }
            map.put(VastAttributes.WIDTH, fValueOf7);
            Float fValueOf8 = rectArgs.height;
            if (fValueOf8 == null) {
                fValueOf8 = Float.valueOf(0.0f);
            }
            map.put(VastAttributes.HEIGHT, fValueOf8);
            Float fValueOf9 = rectArgs.cornerRadius;
            if (fValueOf9 == null) {
                fValueOf9 = Float.valueOf(0.0f);
            }
            map.put("cornerRadius", fValueOf9);
        }
        this.b = map;
    }

    public final void g(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("args");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            p.c(itKeys, "values.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObjectOptJSONObject.get(next);
                if (obj != null) {
                    map.put(next, obj);
                }
            }
            this.b = map;
        }
    }

    public final Type getType() {
        return this.a;
    }

    public final void h(ShapeEntity shapeEntity) {
        ShapeEntity.ShapeStyle shapeStyle = shapeEntity.styles;
        if (shapeStyle != null) {
            a aVar = new a();
            ShapeEntity.ShapeStyle.RGBAColor rGBAColor = shapeStyle.fill;
            if (rGBAColor != null) {
                Float f = rGBAColor.a;
                float fFloatValue = f != null ? f.floatValue() : 0.0f;
                float f2 = OggPageHeader.MAX_SEGMENT_COUNT;
                int i = (int) (fFloatValue * f2);
                Float f3 = rGBAColor.r;
                int iFloatValue = (int) ((f3 != null ? f3.floatValue() : 0.0f) * f2);
                Float f4 = rGBAColor.g;
                int iFloatValue2 = (int) ((f4 != null ? f4.floatValue() : 0.0f) * f2);
                Float f5 = rGBAColor.b;
                aVar.h(Color.argb(i, iFloatValue, iFloatValue2, (int) ((f5 != null ? f5.floatValue() : 0.0f) * f2)));
            }
            ShapeEntity.ShapeStyle.RGBAColor rGBAColor2 = shapeStyle.stroke;
            if (rGBAColor2 != null) {
                Float f6 = rGBAColor2.a;
                float fFloatValue2 = f6 != null ? f6.floatValue() : 0.0f;
                float f7 = OggPageHeader.MAX_SEGMENT_COUNT;
                int i2 = (int) (fFloatValue2 * f7);
                Float f8 = rGBAColor2.r;
                int iFloatValue3 = (int) ((f8 != null ? f8.floatValue() : 0.0f) * f7);
                Float f10 = rGBAColor2.g;
                int iFloatValue4 = (int) ((f10 != null ? f10.floatValue() : 0.0f) * f7);
                Float f11 = rGBAColor2.b;
                aVar.m(Color.argb(i2, iFloatValue3, iFloatValue4, (int) ((f11 != null ? f11.floatValue() : 0.0f) * f7)));
            }
            Float f12 = shapeStyle.strokeWidth;
            aVar.n(f12 != null ? f12.floatValue() : 0.0f);
            ShapeEntity.ShapeStyle.LineCap lineCap = shapeStyle.lineCap;
            if (lineCap != null) {
                int i3 = d.$EnumSwitchMapping$1[lineCap.ordinal()];
                if (i3 == 1) {
                    aVar.i("butt");
                } else if (i3 == 2) {
                    aVar.i("round");
                } else if (i3 == 3) {
                    aVar.i("square");
                }
            }
            ShapeEntity.ShapeStyle.LineJoin lineJoin = shapeStyle.lineJoin;
            if (lineJoin != null) {
                int i5 = d.$EnumSwitchMapping$2[lineJoin.ordinal()];
                if (i5 == 1) {
                    aVar.k("bevel");
                } else if (i5 == 2) {
                    aVar.k("miter");
                } else if (i5 == 3) {
                    aVar.k("round");
                }
            }
            Float f13 = shapeStyle.miterLimit;
            aVar.l((int) (f13 != null ? f13.floatValue() : 0.0f));
            aVar.j(new float[3]);
            Float f14 = shapeStyle.lineDashI;
            if (f14 != null) {
                aVar.c()[0] = f14.floatValue();
            }
            Float f15 = shapeStyle.lineDashII;
            if (f15 != null) {
                aVar.c()[1] = f15.floatValue();
            }
            Float f16 = shapeStyle.lineDashIII;
            if (f16 != null) {
                aVar.c()[2] = f16.floatValue();
            }
            this.c = aVar;
        }
    }

    public final void i(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("styles");
        if (jSONObjectOptJSONObject != null) {
            a aVar = new a();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(VastAttributes.FILL_COLOR);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 4) {
                double dOptDouble = jSONArrayOptJSONArray.optDouble(3);
                double d2 = OggPageHeader.MAX_SEGMENT_COUNT;
                aVar.h(Color.argb((int) (dOptDouble * d2), (int) (jSONArrayOptJSONArray.optDouble(0) * d2), (int) (jSONArrayOptJSONArray.optDouble(1) * d2), (int) (jSONArrayOptJSONArray.optDouble(2) * d2)));
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(VastAttributes.STROKE_COLOR);
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() == 4) {
                double dOptDouble2 = jSONArrayOptJSONArray2.optDouble(3);
                double d3 = OggPageHeader.MAX_SEGMENT_COUNT;
                aVar.m(Color.argb((int) (dOptDouble2 * d3), (int) (jSONArrayOptJSONArray2.optDouble(0) * d3), (int) (jSONArrayOptJSONArray2.optDouble(1) * d3), (int) (jSONArrayOptJSONArray2.optDouble(2) * d3)));
            }
            aVar.n((float) jSONObjectOptJSONObject.optDouble("strokeWidth", 0.0d));
            String strOptString = jSONObjectOptJSONObject.optString("lineCap", "butt");
            p.c(strOptString, "it.optString(\"lineCap\", \"butt\")");
            aVar.i(strOptString);
            String strOptString2 = jSONObjectOptJSONObject.optString("lineJoin", "miter");
            p.c(strOptString2, "it.optString(\"lineJoin\", \"miter\")");
            aVar.k(strOptString2);
            aVar.l(jSONObjectOptJSONObject.optInt("miterLimit", 0));
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("lineDash");
            if (jSONArrayOptJSONArray3 != null) {
                aVar.j(new float[jSONArrayOptJSONArray3.length()]);
                int length = jSONArrayOptJSONArray3.length();
                for (int i = 0; i < length; i++) {
                    aVar.c()[i] = (float) jSONArrayOptJSONArray3.optDouble(i, 0.0d);
                }
            }
            this.c = aVar;
        }
    }

    public final void j(ShapeEntity shapeEntity) {
        Transform transform = shapeEntity.transform;
        if (transform != null) {
            Matrix matrix = new Matrix();
            float[] fArr = new float[9];
            Float f = transform.a;
            float fFloatValue = f != null ? f.floatValue() : 1.0f;
            Float f2 = transform.b;
            float fFloatValue2 = f2 != null ? f2.floatValue() : 0.0f;
            Float f3 = transform.c;
            float fFloatValue3 = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = transform.d;
            float fFloatValue4 = f4 != null ? f4.floatValue() : 1.0f;
            Float f5 = transform.tx;
            float fFloatValue5 = f5 != null ? f5.floatValue() : 0.0f;
            Float f6 = transform.ty;
            float fFloatValue6 = f6 != null ? f6.floatValue() : 0.0f;
            fArr[0] = fFloatValue;
            fArr[1] = fFloatValue3;
            fArr[2] = fFloatValue5;
            fArr[3] = fFloatValue2;
            fArr[4] = fFloatValue4;
            fArr[5] = fFloatValue6;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            matrix.setValues(fArr);
            this.f81d = matrix;
        }
    }

    public final void k(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("transform");
        if (jSONObjectOptJSONObject != null) {
            Matrix matrix = new Matrix();
            double dOptDouble = jSONObjectOptJSONObject.optDouble("a", 1.0d);
            double dOptDouble2 = jSONObjectOptJSONObject.optDouble("b", 0.0d);
            float f = (float) 0.0d;
            matrix.setValues(new float[]{(float) dOptDouble, (float) jSONObjectOptJSONObject.optDouble("c", 0.0d), (float) jSONObjectOptJSONObject.optDouble("tx", 0.0d), (float) dOptDouble2, (float) jSONObjectOptJSONObject.optDouble("d", 1.0d), (float) jSONObjectOptJSONObject.optDouble("ty", 0.0d), f, f, (float) 1.0d});
            this.f81d = matrix;
        }
    }

    public final void l(ShapeEntity shapeEntity) {
        Type type;
        ShapeEntity.ShapeType shapeType = shapeEntity.type;
        if (shapeType != null) {
            int i = d.$EnumSwitchMapping$0[shapeType.ordinal()];
            if (i == 1) {
                type = Type.shape;
            } else if (i == 2) {
                type = Type.rect;
            } else if (i == 3) {
                type = Type.ellipse;
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                type = Type.keep;
            }
            this.a = type;
        }
    }

    public final void m(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(VastAttributes.TYPE);
        if (strOptString != null) {
            if (y.B(strOptString, "shape", true)) {
                this.a = Type.shape;
                return;
            }
            if (y.B(strOptString, "rect", true)) {
                this.a = Type.rect;
            } else if (y.B(strOptString, "ellipse", true)) {
                this.a = Type.ellipse;
            } else if (y.B(strOptString, "keep", true)) {
                this.a = Type.keep;
            }
        }
    }

    public SVGAVideoShapeEntity(ShapeEntity shapeEntity) {
        p.h(shapeEntity, "obj");
        this.a = Type.shape;
        l(shapeEntity);
        f(shapeEntity);
        h(shapeEntity);
        j(shapeEntity);
    }
}
