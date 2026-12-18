package com.bytedance.adsdk.MY.EO;

import android.annotation.SuppressLint;
import android.graphics.PointF;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IlO {
    private final PointF EO;
    private final PointF IlO;
    private final PointF MY;

    public IlO() {
        this.IlO = new PointF();
        this.MY = new PointF();
        this.EO = new PointF();
    }

    public void EO(float f, float f2) {
        this.EO.set(f, f2);
    }

    public void IlO(float f, float f2) {
        this.IlO.set(f, f2);
    }

    public void MY(float f, float f2) {
        this.MY.set(f, f2);
    }

    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.EO.x), Float.valueOf(this.EO.y), Float.valueOf(this.IlO.x), Float.valueOf(this.IlO.y), Float.valueOf(this.MY.x), Float.valueOf(this.MY.y));
    }

    public PointF EO() {
        return this.EO;
    }

    public PointF IlO() {
        return this.IlO;
    }

    public PointF MY() {
        return this.MY;
    }

    public IlO(PointF pointF, PointF pointF2, PointF pointF3) {
        this.IlO = pointF;
        this.MY = pointF2;
        this.EO = pointF3;
    }
}
