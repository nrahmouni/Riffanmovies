package com.bytedance.adsdk.MY.IlO.MY;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EV extends Bc<PointF> {
    private final PointF tV;

    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public PointF IlO(com.bytedance.adsdk.MY.Bc.IlO<PointF> ilO, float f) {
        return IlO(ilO, f, f, f);
    }

    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public PointF IlO(com.bytedance.adsdk.MY.Bc.IlO<PointF> ilO, float f, float f2, float f3) {
        Object obj;
        Object obj2 = ilO.IlO;
        if (obj2 == null || (obj = ilO.MY) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) obj2;
        PointF pointF2 = (PointF) obj;
        if (((IlO) this).EO != null) {
            ilO.Bc.floatValue();
            tV();
            lEW();
            throw null;
        }
        PointF pointF3 = this.tV;
        float f4 = pointF.x;
        float f5 = f4 + (f2 * (pointF2.x - f4));
        float f6 = pointF.y;
        pointF3.set(f5, f6 + (f3 * (pointF2.y - f6)));
        return this.tV;
    }

    public EV(List<com.bytedance.adsdk.MY.Bc.IlO<PointF>> list) {
        super(list);
        this.tV = new PointF();
    }
}
