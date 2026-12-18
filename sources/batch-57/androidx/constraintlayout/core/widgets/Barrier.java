package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class Barrier extends HelperWidget {
    public static final int BOTTOM = 3;
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int TOP = 2;
    private static final boolean USE_RELAX_GONE = false;
    private static final boolean USE_RESOLUTION = true;
    private int mBarrierType = 0;
    private boolean mAllowsGoneWidget = USE_RESOLUTION;
    private int mMargin = 0;
    public boolean resolved = false;

    public Barrier() {
    }

    public boolean allSolved() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        boolean z = true;
        while (true) {
            i = ((HelperWidget) this).mWidgetsCount;
            if (i4 >= i) {
                break;
            }
            ConstraintWidget constraintWidget = ((HelperWidget) this).mWidgets[i4];
            if ((this.mAllowsGoneWidget || constraintWidget.allowedInBarrier()) && ((((i2 = this.mBarrierType) == 0 || i2 == 1) && !constraintWidget.isResolvedHorizontally()) || (((i3 = this.mBarrierType) == 2 || i3 == 3) && !constraintWidget.isResolvedVertically()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < ((HelperWidget) this).mWidgetsCount; i5++) {
            ConstraintWidget constraintWidget2 = ((HelperWidget) this).mWidgets[i5];
            if (this.mAllowsGoneWidget || constraintWidget2.allowedInBarrier()) {
                if (!z2) {
                    int i6 = this.mBarrierType;
                    if (i6 == 0) {
                        iMax = constraintWidget2.getAnchor(ConstraintAnchor.Type.LEFT).getFinalValue();
                    } else if (i6 == 1) {
                        iMax = constraintWidget2.getAnchor(ConstraintAnchor.Type.RIGHT).getFinalValue();
                    } else if (i6 == 2) {
                        iMax = constraintWidget2.getAnchor(ConstraintAnchor.Type.TOP).getFinalValue();
                    } else if (i6 == 3) {
                        iMax = constraintWidget2.getAnchor(ConstraintAnchor.Type.BOTTOM).getFinalValue();
                    }
                    z2 = true;
                }
                int i7 = this.mBarrierType;
                if (i7 == 0) {
                    iMax = Math.min(iMax, constraintWidget2.getAnchor(ConstraintAnchor.Type.LEFT).getFinalValue());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, constraintWidget2.getAnchor(ConstraintAnchor.Type.RIGHT).getFinalValue());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, constraintWidget2.getAnchor(ConstraintAnchor.Type.TOP).getFinalValue());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, constraintWidget2.getAnchor(ConstraintAnchor.Type.BOTTOM).getFinalValue());
                }
            }
        }
        int i8 = iMax + this.mMargin;
        int i9 = this.mBarrierType;
        if (i9 == 0 || i9 == 1) {
            setFinalHorizontal(i8, i8);
        } else {
            setFinalVertical(i8, i8);
        }
        this.resolved = USE_RESOLUTION;
        return USE_RESOLUTION;
    }

    public boolean allowedInBarrier() {
        return USE_RESOLUTION;
    }

    public void markWidgets() {
        for (int i = 0; i < ((HelperWidget) this).mWidgetsCount; i++) {
            ConstraintWidget constraintWidget = ((HelperWidget) this).mWidgets[i];
            if (this.mAllowsGoneWidget || constraintWidget.allowedInBarrier()) {
                int i2 = this.mBarrierType;
                if (i2 == 0 || i2 == 1) {
                    constraintWidget.setInBarrier(0, USE_RESOLUTION);
                } else if (i2 == 2 || i2 == 3) {
                    constraintWidget.setInBarrier(1, USE_RESOLUTION);
                }
            }
        }
    }

    public void addToSolver(LinearSystem linearSystem, boolean z) {
        ConstraintAnchor[] constraintAnchorArr;
        boolean z2;
        int i;
        int i2;
        int i3;
        ConstraintAnchor[] constraintAnchorArr2 = ((ConstraintWidget) this).mListAnchors;
        constraintAnchorArr2[0] = ((ConstraintWidget) this).mLeft;
        constraintAnchorArr2[2] = ((ConstraintWidget) this).mTop;
        constraintAnchorArr2[1] = ((ConstraintWidget) this).mRight;
        constraintAnchorArr2[3] = ((ConstraintWidget) this).mBottom;
        int i4 = 0;
        while (true) {
            constraintAnchorArr = ((ConstraintWidget) this).mListAnchors;
            if (i4 >= constraintAnchorArr.length) {
                break;
            }
            ConstraintAnchor constraintAnchor = constraintAnchorArr[i4];
            constraintAnchor.mSolverVariable = linearSystem.createObjectVariable(constraintAnchor);
            i4++;
        }
        int i5 = this.mBarrierType;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i5];
        if (!this.resolved) {
            allSolved();
        }
        if (this.resolved) {
            this.resolved = false;
            int i6 = this.mBarrierType;
            if (i6 == 0 || i6 == 1) {
                linearSystem.addEquality(((ConstraintWidget) this).mLeft.mSolverVariable, ((ConstraintWidget) this).mX);
                linearSystem.addEquality(((ConstraintWidget) this).mRight.mSolverVariable, ((ConstraintWidget) this).mX);
                return;
            } else {
                if (i6 == 2 || i6 == 3) {
                    linearSystem.addEquality(((ConstraintWidget) this).mTop.mSolverVariable, ((ConstraintWidget) this).mY);
                    linearSystem.addEquality(((ConstraintWidget) this).mBottom.mSolverVariable, ((ConstraintWidget) this).mY);
                    return;
                }
                return;
            }
        }
        int i7 = 0;
        while (true) {
            if (i7 >= ((HelperWidget) this).mWidgetsCount) {
                z2 = false;
                break;
            }
            ConstraintWidget constraintWidget = ((HelperWidget) this).mWidgets[i7];
            if ((this.mAllowsGoneWidget || constraintWidget.allowedInBarrier()) && ((((i2 = this.mBarrierType) == 0 || i2 == 1) && constraintWidget.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.mLeft.mTarget != null && constraintWidget.mRight.mTarget != null) || (((i3 = this.mBarrierType) == 2 || i3 == 3) && constraintWidget.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.mTop.mTarget != null && constraintWidget.mBottom.mTarget != null))) {
                z2 = true;
                break;
            }
            i7++;
        }
        boolean z3 = ((ConstraintWidget) this).mLeft.hasCenteredDependents() || ((ConstraintWidget) this).mRight.hasCenteredDependents();
        boolean z4 = ((ConstraintWidget) this).mTop.hasCenteredDependents() || ((ConstraintWidget) this).mBottom.hasCenteredDependents();
        int i8 = !z2 && (((i = this.mBarrierType) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4)))) ? 5 : 4;
        for (int i9 = 0; i9 < ((HelperWidget) this).mWidgetsCount; i9++) {
            ConstraintWidget constraintWidget2 = ((HelperWidget) this).mWidgets[i9];
            if (this.mAllowsGoneWidget || constraintWidget2.allowedInBarrier()) {
                SolverVariable solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget2.mListAnchors[this.mBarrierType]);
                ConstraintAnchor[] constraintAnchorArr3 = constraintWidget2.mListAnchors;
                int i10 = this.mBarrierType;
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr3[i10];
                constraintAnchor3.mSolverVariable = solverVariableCreateObjectVariable;
                ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
                int i11 = (constraintAnchor4 == null || constraintAnchor4.mOwner != this) ? 0 : constraintAnchor3.mMargin + 0;
                if (i10 == 0 || i10 == 2) {
                    linearSystem.addLowerBarrier(constraintAnchor2.mSolverVariable, solverVariableCreateObjectVariable, this.mMargin - i11, z2);
                } else {
                    linearSystem.addGreaterBarrier(constraintAnchor2.mSolverVariable, solverVariableCreateObjectVariable, this.mMargin + i11, z2);
                }
                linearSystem.addEquality(constraintAnchor2.mSolverVariable, solverVariableCreateObjectVariable, this.mMargin + i11, i8);
            }
        }
        int i12 = this.mBarrierType;
        if (i12 == 0) {
            linearSystem.addEquality(((ConstraintWidget) this).mRight.mSolverVariable, ((ConstraintWidget) this).mLeft.mSolverVariable, 0, 8);
            linearSystem.addEquality(((ConstraintWidget) this).mLeft.mSolverVariable, ((ConstraintWidget) this).mParent.mRight.mSolverVariable, 0, 4);
            linearSystem.addEquality(((ConstraintWidget) this).mLeft.mSolverVariable, ((ConstraintWidget) this).mParent.mLeft.mSolverVariable, 0, 0);
            return;
        }
        if (i12 == 1) {
            linearSystem.addEquality(((ConstraintWidget) this).mLeft.mSolverVariable, ((ConstraintWidget) this).mRight.mSolverVariable, 0, 8);
            linearSystem.addEquality(((ConstraintWidget) this).mLeft.mSolverVariable, ((ConstraintWidget) this).mParent.mLeft.mSolverVariable, 0, 4);
            linearSystem.addEquality(((ConstraintWidget) this).mLeft.mSolverVariable, ((ConstraintWidget) this).mParent.mRight.mSolverVariable, 0, 0);
        } else if (i12 == 2) {
            linearSystem.addEquality(((ConstraintWidget) this).mBottom.mSolverVariable, ((ConstraintWidget) this).mTop.mSolverVariable, 0, 8);
            linearSystem.addEquality(((ConstraintWidget) this).mTop.mSolverVariable, ((ConstraintWidget) this).mParent.mBottom.mSolverVariable, 0, 4);
            linearSystem.addEquality(((ConstraintWidget) this).mTop.mSolverVariable, ((ConstraintWidget) this).mParent.mTop.mSolverVariable, 0, 0);
        } else if (i12 == 3) {
            linearSystem.addEquality(((ConstraintWidget) this).mTop.mSolverVariable, ((ConstraintWidget) this).mBottom.mSolverVariable, 0, 8);
            linearSystem.addEquality(((ConstraintWidget) this).mTop.mSolverVariable, ((ConstraintWidget) this).mParent.mTop.mSolverVariable, 0, 4);
            linearSystem.addEquality(((ConstraintWidget) this).mTop.mSolverVariable, ((ConstraintWidget) this).mParent.mBottom.mSolverVariable, 0, 0);
        }
    }

    @Deprecated
    public boolean allowsGoneWidget() {
        return this.mAllowsGoneWidget;
    }

    public boolean getAllowsGoneWidget() {
        return this.mAllowsGoneWidget;
    }

    public int getBarrierType() {
        return this.mBarrierType;
    }

    public int getMargin() {
        return this.mMargin;
    }

    public int getOrientation() {
        int i = this.mBarrierType;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    public boolean isResolvedHorizontally() {
        return this.resolved;
    }

    public boolean isResolvedVertically() {
        return this.resolved;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.mAllowsGoneWidget = z;
    }

    public void setBarrierType(int i) {
        this.mBarrierType = i;
    }

    public void setMargin(int i) {
        this.mMargin = i;
    }

    public String toString() {
        String str = "[Barrier] " + getDebugName() + " {";
        for (int i = 0; i < ((HelperWidget) this).mWidgetsCount; i++) {
            ConstraintWidget constraintWidget = ((HelperWidget) this).mWidgets[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + constraintWidget.getDebugName();
        }
        return str + "}";
    }

    public void copy(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.copy(constraintWidget, map);
        Barrier barrier = (Barrier) constraintWidget;
        this.mBarrierType = barrier.mBarrierType;
        this.mAllowsGoneWidget = barrier.mAllowsGoneWidget;
        this.mMargin = barrier.mMargin;
    }

    public Barrier(String str) {
        setDebugName(str);
    }
}
