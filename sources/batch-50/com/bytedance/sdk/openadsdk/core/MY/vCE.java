package com.bytedance.sdk.openadsdk.core.MY;

import android.util.SparseArray;
import android.view.MotionEvent;
import com.bytedance.sdk.openadsdk.core.cl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class vCE {
    public static int NV = 8;
    private static float bWL;
    private static long cl;
    private static float ea;
    private static float hp;
    private static float zPa;
    public float IlO = -1.0f;
    public float MY = -1.0f;
    public float EO = -1.0f;
    public float tV = -1.0f;
    public long Cc = -1L;
    public long vCE = -1L;
    public int Bc = -1;
    public int lEW = -1024;
    public int DmF = -1;
    public boolean EV = true;
    public SparseArray<EO.IlO> rp = new SparseArray<>();
    private int cL = 0;
    private int es = 0;

    static {
        if (cl.IlO() != null) {
            NV = cl.MY();
        }
        hp = 0.0f;
        bWL = 0.0f;
        ea = 0.0f;
        zPa = 0.0f;
        cl = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0072 */
    public void IlO(MotionEvent motionEvent) {
        int i;
        this.lEW = motionEvent.getDeviceId();
        int i2 = 0;
        this.Bc = motionEvent.getToolType(0);
        this.DmF = motionEvent.getSource();
        int actionMasked = motionEvent.getActionMasked();
        int i3 = 1;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        i2 = -1;
                    } else {
                        i2 = 4;
                    }
                } else {
                    ea += Math.abs(motionEvent.getX() - hp);
                    zPa += Math.abs(motionEvent.getY() - bWL);
                    hp = motionEvent.getX();
                    bWL = motionEvent.getY();
                    if (System.currentTimeMillis() - cl > 200) {
                        float f = ea;
                        int i4 = NV;
                        if (f <= i4 && zPa <= i4) {
                            i3 = 2;
                        }
                    } else {
                        i3 = 2;
                    }
                    this.EO = motionEvent.getRawX();
                    this.tV = motionEvent.getRawY();
                    if (Math.abs(this.EO - this.cL) >= NV || Math.abs(this.tV - this.es) >= NV) {
                        this.EV = false;
                    }
                    i = i3;
                }
            } else {
                this.EO = motionEvent.getRawX();
                this.tV = motionEvent.getRawY();
                this.vCE = System.currentTimeMillis();
                if (Math.abs(this.EO - this.cL) >= NV || Math.abs(this.tV - this.es) >= NV) {
                    this.EV = false;
                }
                i = 3;
            }
            this.rp.put(motionEvent.getActionMasked(), new EO.IlO(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        }
        this.cL = (int) motionEvent.getRawX();
        this.es = (int) motionEvent.getRawY();
        this.IlO = motionEvent.getRawX();
        this.MY = motionEvent.getRawY();
        this.Cc = System.currentTimeMillis();
        this.Bc = motionEvent.getToolType(0);
        this.lEW = motionEvent.getDeviceId();
        this.DmF = motionEvent.getSource();
        cl = System.currentTimeMillis();
        this.EV = true;
        i = i2;
        this.rp.put(motionEvent.getActionMasked(), new EO.IlO(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
    }
}
