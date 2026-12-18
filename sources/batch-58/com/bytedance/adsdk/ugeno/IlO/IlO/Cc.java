package com.bytedance.adsdk.ugeno.IlO.IlO;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class Cc extends IlO {
    private String Bc;
    private Paint Cc;
    private boolean DmF;
    private float EO;
    private Path EV;
    private Path NV;
    private PorterDuffXfermode hp;
    private boolean lEW;
    private Path rp;
    private float tV;
    private float vCE;

    private void EO(Canvas canvas) {
        if (((IlO) this).MY.quf() > 0.0f) {
            int iQuf = (int) (this.EO * ((IlO) this).MY.quf());
            int iQuf2 = (int) (this.tV * ((IlO) this).MY.quf());
            this.Cc.setXfermode(this.hp);
            String str = this.Bc;
            str.hashCode();
            switch (str) {
                case "bottom":
                    canvas.drawRect(0.0f, iQuf2, this.EO, this.tV, this.Cc);
                    break;
                case "center":
                    this.NV.reset();
                    this.EV.reset();
                    this.rp.reset();
                    this.NV.addCircle(this.EO / 2.0f, this.tV / 2.0f, iQuf, Path.Direction.CW);
                    Path path = this.EV;
                    float f = this.EO;
                    path.addRect(f / 2.0f, 0.0f, f, this.tV, Path.Direction.CW);
                    this.EV.op(this.NV, Path.Op.DIFFERENCE);
                    this.rp.addRect(0.0f, 0.0f, this.EO / 2.0f, this.tV, Path.Direction.CW);
                    this.rp.op(this.NV, Path.Op.DIFFERENCE);
                    canvas.drawPath(this.EV, this.Cc);
                    canvas.drawPath(this.rp, this.Cc);
                    break;
                case "top":
                    canvas.drawRect(0.0f, 0.0f, this.EO, this.tV - iQuf2, this.Cc);
                    break;
                case "left":
                    canvas.drawRect(0.0f, 0.0f, this.EO - iQuf, this.tV, this.Cc);
                    break;
                case "right":
                    canvas.drawRect(iQuf, 0.0f, this.EO, this.tV, this.Cc);
                    break;
            }
        }
    }

    public void IlO(Canvas canvas) {
        EO(canvas);
    }

    public void MY() {
        this.vCE = (float) ((IlO) this).IlO.optDouble("start", 0.0d);
        this.Bc = ((IlO) this).IlO.optString("direction", "center");
    }

    public void IlO(int i, int i2) {
        if (i > 0 && this.lEW) {
            this.EO = i;
            this.lEW = false;
        }
        if (i2 <= 0 || !this.DmF) {
            return;
        }
        this.tV = i2;
        this.DmF = false;
    }

    public Cc(com.bytedance.adsdk.ugeno.MY.EO eo, JSONObject jSONObject) {
        super(eo, jSONObject);
        this.lEW = true;
        this.DmF = true;
        Paint paint = new Paint();
        this.Cc = paint;
        paint.setAntiAlias(true);
        ((IlO) this).MY.EV().setLayerType(2, null);
        this.hp = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.NV = new Path();
        this.EV = new Path();
        this.rp = new Path();
    }

    public void MY(Canvas canvas) {
        EO(canvas);
    }

    public List<PropertyValuesHolder> EO() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(tV(), this.vCE, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
