package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class HorizontalChainReference extends ChainReference {

    /* JADX INFO: renamed from: androidx.constraintlayout.core.state.helpers.HorizontalChainReference$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$state$State$Chain;

        static {
            int[] iArr = new int[State.Chain.values().length];
            $SwitchMap$androidx$constraintlayout$core$state$State$Chain = iArr;
            try {
                iArr[State.Chain.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$state$State$Chain[State.Chain.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$state$State$Chain[State.Chain.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public HorizontalChainReference(State state) {
        super(state, State.Helper.HORIZONTAL_CHAIN);
    }

    public void apply() {
        Iterator it = ((HelperReference) this).mReferences.iterator();
        while (it.hasNext()) {
            ((HelperReference) this).mState.constraints(it.next()).clearHorizontal();
        }
        Iterator it2 = ((HelperReference) this).mReferences.iterator();
        ConstraintReference constraintReference = null;
        ConstraintReference constraintReference2 = null;
        while (it2.hasNext()) {
            ConstraintReference constraintReferenceConstraints = ((HelperReference) this).mState.constraints(it2.next());
            if (constraintReference2 == null) {
                Object obj = ((ConstraintReference) this).mStartToStart;
                if (obj != null) {
                    constraintReferenceConstraints.startToStart(obj).margin(((ConstraintReference) this).mMarginStart).marginGone(((ConstraintReference) this).mMarginStartGone);
                } else {
                    Object obj2 = ((ConstraintReference) this).mStartToEnd;
                    if (obj2 != null) {
                        constraintReferenceConstraints.startToEnd(obj2).margin(((ConstraintReference) this).mMarginStart).marginGone(((ConstraintReference) this).mMarginStartGone);
                    } else {
                        Object obj3 = ((ConstraintReference) this).mLeftToLeft;
                        if (obj3 != null) {
                            constraintReferenceConstraints.startToStart(obj3).margin(((ConstraintReference) this).mMarginLeft).marginGone(((ConstraintReference) this).mMarginLeftGone);
                        } else {
                            Object obj4 = ((ConstraintReference) this).mLeftToRight;
                            if (obj4 != null) {
                                constraintReferenceConstraints.startToEnd(obj4).margin(((ConstraintReference) this).mMarginLeft).marginGone(((ConstraintReference) this).mMarginLeftGone);
                            } else {
                                constraintReferenceConstraints.startToStart(State.PARENT);
                            }
                        }
                    }
                }
                constraintReference2 = constraintReferenceConstraints;
            }
            if (constraintReference != null) {
                constraintReference.endToStart(constraintReferenceConstraints.getKey());
                constraintReferenceConstraints.startToEnd(constraintReference.getKey());
            }
            constraintReference = constraintReferenceConstraints;
        }
        if (constraintReference != null) {
            Object obj5 = ((ConstraintReference) this).mEndToStart;
            if (obj5 != null) {
                constraintReference.endToStart(obj5).margin(((ConstraintReference) this).mMarginEnd).marginGone(((ConstraintReference) this).mMarginEndGone);
            } else {
                Object obj6 = ((ConstraintReference) this).mEndToEnd;
                if (obj6 != null) {
                    constraintReference.endToEnd(obj6).margin(((ConstraintReference) this).mMarginEnd).marginGone(((ConstraintReference) this).mMarginEndGone);
                } else {
                    Object obj7 = ((ConstraintReference) this).mRightToLeft;
                    if (obj7 != null) {
                        constraintReference.endToStart(obj7).margin(((ConstraintReference) this).mMarginRight).marginGone(((ConstraintReference) this).mMarginRightGone);
                    } else {
                        Object obj8 = ((ConstraintReference) this).mRightToRight;
                        if (obj8 != null) {
                            constraintReference.endToEnd(obj8).margin(((ConstraintReference) this).mMarginRight).marginGone(((ConstraintReference) this).mMarginRightGone);
                        } else {
                            constraintReference.endToEnd(State.PARENT);
                        }
                    }
                }
            }
        }
        if (constraintReference2 == null) {
            return;
        }
        float f = ((ChainReference) this).mBias;
        if (f != 0.5f) {
            constraintReference2.horizontalBias(f);
        }
        int i = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$state$State$Chain[((ChainReference) this).mStyle.ordinal()];
        if (i == 1) {
            constraintReference2.setHorizontalChainStyle(0);
        } else if (i == 2) {
            constraintReference2.setHorizontalChainStyle(1);
        } else {
            if (i != 3) {
                return;
            }
            constraintReference2.setHorizontalChainStyle(2);
        }
    }
}
