package com.bytedance.adsdk.ugeno.yoga;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.bytedance.adsdk.ugeno.yoga.IlO.IlO
public abstract class YogaNodeJNIBase extends NV implements Cloneable {
    private boolean Bc;
    private MY Cc;
    private List<YogaNodeJNIBase> EO;
    public long IlO;
    private YogaNodeJNIBase MY;

    @com.bytedance.adsdk.ugeno.yoga.IlO.IlO
    private float[] arr;

    @com.bytedance.adsdk.ugeno.yoga.IlO.IlO
    private int mLayoutDirection;
    private Bc tV;
    private Object vCE;

    private YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.Bc = true;
        if (j == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.IlO = j;
    }

    public void Bc(float f) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.IlO, f);
    }

    public void Cc(float f) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.IlO, f);
    }

    public void DmF(float f) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.IlO, f);
    }

    /* JADX INFO: renamed from: EO, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase IlO(int i) {
        List<YogaNodeJNIBase> list = this.EO;
        if (list != null) {
            return list.get(i);
        }
        throw new IllegalStateException("YogaNode does not have children");
    }

    /* JADX INFO: renamed from: EV, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase MY() {
        return this.MY;
    }

    public void NV(float f) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.IlO, f);
    }

    public void lEW(float f) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.IlO, f);
    }

    public void rp(float f) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.IlO, f);
    }

    /* JADX INFO: renamed from: tV, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase MY(int i) {
        List<YogaNodeJNIBase> list = this.EO;
        if (list == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBaseRemove = list.remove(i);
        yogaNodeJNIBaseRemove.MY = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.IlO, yogaNodeJNIBaseRemove.IlO);
        return yogaNodeJNIBaseRemove;
    }

    public void vCE(float f) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.IlO, f);
    }

    @com.bytedance.adsdk.ugeno.yoga.IlO.IlO
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i) {
        List<YogaNodeJNIBase> list = this.EO;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i);
        this.EO.add(i, yogaNodeJNIBase);
        yogaNodeJNIBase.MY = this;
        return yogaNodeJNIBase.IlO;
    }

    public float Bc() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    public void Cc() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.IlO);
    }

    public float DmF() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    public void EV(float f) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.IlO, f);
    }

    public int IlO() {
        List<YogaNodeJNIBase> list = this.EO;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Object NV() {
        return this.vCE;
    }

    @com.bytedance.adsdk.ugeno.yoga.IlO.IlO
    public final float baseline(float f, float f2) {
        return this.Cc.IlO(this, f, f2);
    }

    public float lEW() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    public boolean rp() {
        return this.tV != null;
    }

    public float vCE() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    private void MY(NV nv) {
        NV();
    }

    public void IlO(NV nv, int i) {
        if (nv instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) nv;
            if (yogaNodeJNIBase.MY == null) {
                if (this.EO == null) {
                    this.EO = new ArrayList(4);
                }
                this.EO.add(i, yogaNodeJNIBase);
                yogaNodeJNIBase.MY = this;
                YogaNative.jni_YGNodeInsertChildJNI(this.IlO, yogaNodeJNIBase.IlO, i);
                return;
            }
            throw new IllegalStateException("Child already has a parent, it must be removed first.");
        }
    }

    @com.bytedance.adsdk.ugeno.yoga.IlO.IlO
    public final long measure(float f, int i, float f2, int i2) {
        if (rp()) {
            return this.tV.IlO(this, f, lEW.IlO(i), f2, lEW.IlO(i2));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    public void EO(IlO ilO) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.IlO, ilO.IlO());
    }

    public void MY(IlO ilO) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.IlO, ilO.IlO());
    }

    public void EO(float f) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.IlO, f);
    }

    public void MY(float f) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.IlO, f);
    }

    public void EO() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.IlO);
    }

    public void MY(tV tVVar, float f) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.IlO, tVVar.IlO(), f);
    }

    public void tV(float f) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.IlO, f);
    }

    public YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    public void EO(tV tVVar, float f) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.IlO, tVVar.IlO(), f);
    }

    public void tV() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.IlO);
    }

    public int IlO(NV nv) {
        List<YogaNodeJNIBase> list = this.EO;
        if (list == null) {
            return -1;
        }
        return list.indexOf(nv);
    }

    public void IlO(float f, float f2) {
        MY((NV) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i = 0; i < arrayList.size(); i++) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.get(i);
            List<YogaNodeJNIBase> list = yogaNodeJNIBase.EO;
            if (list != null) {
                for (YogaNodeJNIBase yogaNodeJNIBase2 : list) {
                    yogaNodeJNIBase2.MY(yogaNodeJNIBase);
                    arrayList.add(yogaNodeJNIBase2);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i2 = 0; i2 < yogaNodeJNIBaseArr.length; i2++) {
            jArr[i2] = yogaNodeJNIBaseArr[i2].IlO;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.IlO, f, f2, jArr, yogaNodeJNIBaseArr);
    }

    public void IlO(EO eo) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.IlO, eo.IlO());
    }

    public void IlO(Cc cc) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.IlO, cc.IlO());
    }

    public void IlO(vCE vce) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.IlO, vce.IlO());
    }

    public void IlO(IlO ilO) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.IlO, ilO.IlO());
    }

    public void IlO(hp hpVar) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.IlO, hpVar.IlO());
    }

    public void IlO(bWL bwl) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.IlO, bwl.IlO());
    }

    public void IlO(float f) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.IlO, f);
    }

    public void IlO(tV tVVar, float f) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.IlO, tVVar.IlO(), f);
    }

    public void IlO(Bc bc) {
        this.tV = bc;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.IlO, bc != null);
    }

    public void IlO(boolean z) {
        YogaNative.jni_YGNodeSetAlwaysFormsContainingBlockJNI(this.IlO, z);
    }

    public void IlO(Object obj) {
        this.vCE = obj;
    }
}
