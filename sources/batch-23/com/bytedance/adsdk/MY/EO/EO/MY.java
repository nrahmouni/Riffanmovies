package com.bytedance.adsdk.MY.EO.EO;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MY extends IlO {
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> Bc;
    private final RectF DmF;
    private final Paint EV;
    private final RectF NV;
    private final List<IlO> lEW;
    private boolean rp;

    public void IlO(boolean z) {
        super.IlO(z);
        Iterator<IlO> it = this.lEW.iterator();
        while (it.hasNext()) {
            it.next().IlO(z);
        }
    }

    public void MY(boolean z) {
        this.rp = z;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.MY.EO.EO.MY$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[Cc.MY.values().length];
            IlO = iArr;
            try {
                iArr[Cc.MY.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[Cc.MY.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void MY(Canvas canvas, Matrix matrix, int i) {
        super.MY(canvas, matrix, i);
        com.bytedance.adsdk.MY.Cc.IlO("CompositionLayer#draw");
        this.NV.set(0.0f, 0.0f, ((IlO) this).EO.lEW(), ((IlO) this).EO.DmF());
        matrix.mapRect(this.NV);
        boolean z = ((IlO) this).MY.DmF() && this.lEW.size() > 1 && i != 255;
        if (z) {
            this.EV.setAlpha(i);
            com.bytedance.adsdk.MY.vCE.vCE.IlO(canvas, this.NV, this.EV);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.lEW.size() - 1; size >= 0; size--) {
            if (((!this.rp && "__container".equals(((IlO) this).EO.vCE())) || this.NV.isEmpty()) ? true : canvas.clipRect(this.NV)) {
                this.lEW.get(size).IlO(canvas, matrix, i);
            }
        }
        canvas.restore();
        com.bytedance.adsdk.MY.Cc.MY("CompositionLayer#draw");
    }

    public List<IlO> rp() {
        return this.lEW;
    }

    public MY(com.bytedance.adsdk.MY.DmF dmF, Cc cc, List<Cc> list, com.bytedance.adsdk.MY.Bc bc, Context context) {
        int i;
        IlO ilO;
        Cc.MY myRp;
        int i2;
        super(dmF, cc);
        this.lEW = new ArrayList();
        this.DmF = new RectF();
        this.NV = new RectF();
        this.EV = new Paint();
        this.rp = true;
        com.bytedance.adsdk.MY.EO.IlO.MY myAXM = cc.AXM();
        if (myAXM != null) {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO = myAXM.IlO();
            this.Bc = IlO;
            IlO(IlO);
            this.Bc.IlO(this);
        } else {
            this.Bc = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(bc.hp().size());
        int size = list.size() - 1;
        IlO ilO2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Cc cc2 = list.get(size);
            IlO IlO2 = IlO.IlO(this, cc2, dmF, bc, context);
            if (IlO2 != null) {
                longSparseArray.put(IlO2.MY().Cc(), IlO2);
                if (ilO2 != null) {
                    ilO2.IlO(IlO2);
                    ilO2 = null;
                } else {
                    this.lEW.add(0, IlO2);
                    if (cc2 != null && (myRp = cc2.rp()) != null && ((i2 = AnonymousClass1.IlO[myRp.ordinal()]) == 1 || i2 == 2)) {
                        ilO2 = IlO2;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            IlO ilO3 = (IlO) longSparseArray.get(longSparseArray.keyAt(i));
            if (ilO3 != null && (ilO = (IlO) longSparseArray.get(ilO3.MY().hp())) != null) {
                ilO3.MY(ilO);
            }
        }
    }

    public void IlO(RectF rectF, Matrix matrix, boolean z) {
        super.IlO(rectF, matrix, z);
        for (int size = this.lEW.size() - 1; size >= 0; size--) {
            this.DmF.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.lEW.get(size).IlO(this.DmF, ((IlO) this).IlO, true);
            rectF.union(this.DmF);
        }
    }

    public void IlO(float f) {
        super.IlO(f);
        if (this.Bc != null) {
            f = ((((Float) this.Bc.Bc()).floatValue() * ((IlO) this).EO.IlO().rp()) - ((IlO) this).EO.IlO().vCE()) / (((IlO) this).MY.tl().cl() + 0.01f);
        }
        if (this.Bc == null) {
            f -= ((IlO) this).EO.EO();
        }
        if (((IlO) this).EO.MY() != 0.0f && !"__container".equals(((IlO) this).EO.vCE())) {
            f /= ((IlO) this).EO.MY();
        }
        for (int size = this.lEW.size() - 1; size >= 0; size--) {
            this.lEW.get(size).IlO(f);
        }
    }
}
