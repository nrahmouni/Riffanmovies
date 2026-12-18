package bb;

import android.graphics.Matrix;
import androidx.core.graphics.drawable.IconCompat;
import com.opensource.svgaplayer.entities.SVGAVideoShapeEntity;
import com.opensource.svgaplayer.proto.FrameEntity;
import com.opensource.svgaplayer.proto.Layout;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.opensource.svgaplayer.proto.Transform;
import java.util.ArrayList;
import java.util.List;
import jh.b0;
import jh.s;
import jh.t;
import org.json.JSONArray;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: SVGAVideoSpriteFrameEntity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g {
    public double a;
    public cb.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f13c;
    public b d;
    public List<SVGAVideoShapeEntity> e;

    public g(JSONObject jSONObject) {
        int i;
        int i2;
        g gVar = this;
        p.h(jSONObject, IconCompat.EXTRA_OBJ);
        gVar.b = new cb.c(0.0d, 0.0d, 0.0d, 0.0d);
        gVar.f13c = new Matrix();
        gVar.e = s.h();
        gVar.a = jSONObject.optDouble("alpha", 0.0d);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("layout");
        if (jSONObjectOptJSONObject != null) {
            gVar.b = new cb.c(jSONObjectOptJSONObject.optDouble("x", 0.0d), jSONObjectOptJSONObject.optDouble("y", 0.0d), jSONObjectOptJSONObject.optDouble("width", 0.0d), jSONObjectOptJSONObject.optDouble("height", 0.0d));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transform");
        if (jSONObjectOptJSONObject2 != null) {
            double dOptDouble = jSONObjectOptJSONObject2.optDouble("a", 1.0d);
            double dOptDouble2 = jSONObjectOptJSONObject2.optDouble("b", 0.0d);
            double dOptDouble3 = jSONObjectOptJSONObject2.optDouble("c", 0.0d);
            double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("d", 1.0d);
            double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("tx", 0.0d);
            double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("ty", 0.0d);
            i2 = 0;
            float f = (float) dOptDouble3;
            i = 1;
            float f2 = (float) 0.0d;
            float[] fArr = {(float) dOptDouble, f, (float) dOptDouble5, (float) dOptDouble2, (float) dOptDouble4, (float) dOptDouble6, f2, f2, (float) 1.0d};
            gVar = this;
            gVar.f13c.setValues(fArr);
        } else {
            i = 1;
            i2 = 0;
        }
        String strOptString = jSONObject.optString("clipPath");
        if (strOptString != null) {
            if ((strOptString.length() <= 0 ? i2 : i) != 0) {
                gVar.d = new b(strOptString);
            }
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("shapes");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = i2; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject3 != null) {
                    arrayList.add(new SVGAVideoShapeEntity(jSONObjectOptJSONObject3));
                }
            }
            gVar.e = b0.B0(arrayList);
        }
    }

    public final double a() {
        return this.a;
    }

    public final cb.c b() {
        return this.b;
    }

    public final b c() {
        return this.d;
    }

    public final List<SVGAVideoShapeEntity> d() {
        return this.e;
    }

    public final Matrix e() {
        return this.f13c;
    }

    public final void f(List<SVGAVideoShapeEntity> list) {
        p.h(list, "<set-?>");
        this.e = list;
    }

    public g(FrameEntity frameEntity) {
        p.h(frameEntity, IconCompat.EXTRA_OBJ);
        this.b = new cb.c(0.0d, 0.0d, 0.0d, 0.0d);
        this.f13c = new Matrix();
        this.e = s.h();
        Float f = frameEntity.alpha;
        this.a = f != null ? f.floatValue() : 0.0f;
        Layout layout = frameEntity.layout;
        if (layout != null) {
            Float f2 = layout.x;
            double dFloatValue = f2 != null ? f2.floatValue() : 0.0f;
            Float f3 = layout.y;
            double dFloatValue2 = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = layout.width;
            double dFloatValue3 = f4 != null ? f4.floatValue() : 0.0f;
            Float f5 = layout.height;
            this.b = new cb.c(dFloatValue, dFloatValue2, dFloatValue3, f5 != null ? f5.floatValue() : 0.0f);
        }
        Transform transform = frameEntity.transform;
        if (transform != null) {
            float[] fArr = new float[9];
            Float f6 = transform.a;
            float fFloatValue = f6 != null ? f6.floatValue() : 1.0f;
            Float f7 = transform.b;
            float fFloatValue2 = f7 != null ? f7.floatValue() : 0.0f;
            Float f8 = transform.c;
            float fFloatValue3 = f8 != null ? f8.floatValue() : 0.0f;
            Float f9 = transform.d;
            float fFloatValue4 = f9 != null ? f9.floatValue() : 1.0f;
            Float f10 = transform.tx;
            float fFloatValue5 = f10 != null ? f10.floatValue() : 0.0f;
            Float f11 = transform.ty;
            float fFloatValue6 = f11 != null ? f11.floatValue() : 0.0f;
            fArr[0] = fFloatValue;
            fArr[1] = fFloatValue3;
            fArr[2] = fFloatValue5;
            fArr[3] = fFloatValue2;
            fArr[4] = fFloatValue4;
            fArr[5] = fFloatValue6;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            this.f13c.setValues(fArr);
        }
        String str = frameEntity.clipPath;
        if (str != null) {
            str = str.length() > 0 ? str : null;
            if (str != null) {
                this.d = new b(str);
            }
        }
        List<ShapeEntity> list = frameEntity.shapes;
        p.c(list, "obj.shapes");
        ArrayList arrayList = new ArrayList(t.r(list, 10));
        for (ShapeEntity shapeEntity : list) {
            p.c(shapeEntity, "it");
            arrayList.add(new SVGAVideoShapeEntity(shapeEntity));
        }
        this.e = arrayList;
    }
}
