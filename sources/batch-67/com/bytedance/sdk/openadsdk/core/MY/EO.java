package com.bytedance.sdk.openadsdk.core.MY;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.settings.DmF;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class EO implements View.OnClickListener, View.OnTouchListener {
    private static long Cc = 0;
    private static float EO = 0.0f;
    private static float IlO = 0.0f;
    private static float MY = 0.0f;
    private static float tV = 0.0f;
    public static int vSq = 8;
    public View lMM;
    public float AXM = -1.0f;
    public float oeT = -1.0f;
    public float vAh = -1.0f;
    public float kBB = -1.0f;
    public long pP = -1L;
    public long tl = -1L;
    public int OOq = -1;
    public int wPn = -1024;
    public int oc = -1;
    public boolean dY = true;
    public SparseArray<IlO> nvX = new SparseArray<>();
    private int vCE = 0;
    private int Bc = 0;

    public abstract void IlO(View view, float f, float f2, float f3, float f4, SparseArray<IlO> sparseArray, boolean z);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/MY/EO;->onClick(Landroid/view/View;)V");
        CreativeInfoManager.onViewClicked("com.bytedance.sdk", view);
        safedk_EO_onClick_504e0833f9ba83ba30825d2c4aa49870(view);
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/MY/EO;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        CreativeInfoManager.onViewTouched("com.bytedance.sdk", view, motionEvent);
        return safedk_EO_onTouch_4d76aa32d4f0cdeaf46020f5a1968d3f(view, motionEvent);
    }

    public static class IlO {
        public double EO;
        public int IlO;
        public double MY;
        public long tV;

        public IlO(int i, double d, double d2, long j) {
            this.IlO = i;
            this.MY = d;
            this.EO = d2;
            this.tV = j;
        }
    }

    private boolean IlO(View view, Point point) {
        int i;
        int i2;
        int i3;
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (MY.EO(childAt)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    return view.isShown() && (i = point.x) >= (i2 = iArr[0]) && i <= i2 + childAt.getWidth() && (i3 = point.y) >= (i4 = iArr[1]) && i3 <= i4 + childAt.getHeight();
                }
                if (IlO(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean Bc() {
        return this.dY;
    }

    static {
        if (cl.IlO() != null) {
            vSq = cl.MY();
        }
        IlO = 0.0f;
        MY = 0.0f;
        EO = 0.0f;
        tV = 0.0f;
        Cc = 0L;
    }

    public void safedk_EO_onClick_504e0833f9ba83ba30825d2c4aa49870(View p0) {
        if (!DmF.IlO()) {
            return;
        }
        IlO(p0, this.AXM, this.oeT, this.vAh, this.kBB, this.nvX, this.dY);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0073 */
    public boolean safedk_EO_onTouch_4d76aa32d4f0cdeaf46020f5a1968d3f(View p0, MotionEvent p1) {
        int i;
        this.wPn = p1.getDeviceId();
        this.OOq = p1.getToolType(0);
        this.oc = p1.getSource();
        int actionMasked = p1.getActionMasked();
        int i2 = 3;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    i2 = actionMasked != 3 ? -1 : 4;
                } else {
                    EO += Math.abs(p1.getX() - IlO);
                    tV += Math.abs(p1.getY() - MY);
                    IlO = p1.getX();
                    MY = p1.getY();
                    if (System.currentTimeMillis() - Cc > 200) {
                        float f = EO;
                        int i3 = vSq;
                        if (f > i3 || tV > i3) {
                            i2 = 1;
                        } else {
                            i2 = 2;
                        }
                    } else {
                        i2 = 2;
                    }
                    this.vAh = p1.getRawX();
                    this.kBB = p1.getRawY();
                    if (Math.abs(this.vAh - this.vCE) >= vSq || Math.abs(this.kBB - this.Bc) >= vSq) {
                        this.dY = false;
                    }
                }
            } else {
                this.vAh = p1.getRawX();
                this.kBB = p1.getRawY();
                this.tl = System.currentTimeMillis();
                if (Math.abs(this.vAh - this.vCE) >= vSq || Math.abs(this.kBB - this.Bc) >= vSq) {
                    this.dY = false;
                }
                Point point = new Point((int) this.vAh, (int) this.kBB);
                if (p0 != null && !MY.EO(p0) && IlO((View) p0.getParent(), point)) {
                    return true;
                }
            }
            i = i2;
        } else {
            this.vCE = (int) p1.getRawX();
            this.Bc = (int) p1.getRawY();
            this.AXM = p1.getRawX();
            this.oeT = p1.getRawY();
            this.pP = System.currentTimeMillis();
            this.OOq = p1.getToolType(0);
            this.wPn = p1.getDeviceId();
            this.oc = p1.getSource();
            Cc = System.currentTimeMillis();
            this.dY = true;
            this.lMM = p0;
            com.bytedance.sdk.openadsdk.core.DmF.EO.IlO(p1);
            i = 0;
        }
        this.nvX.put(p1.getActionMasked(), new IlO(i, p1.getSize(), p1.getPressure(), System.currentTimeMillis()));
        return false;
    }
}
