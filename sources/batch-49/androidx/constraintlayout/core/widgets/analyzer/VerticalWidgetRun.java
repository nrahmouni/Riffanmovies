package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Helper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class VerticalWidgetRun extends WidgetRun {
    public DependencyNode baseline;
    public DimensionDependency baselineDimension;

    public void clear() {
        ((WidgetRun) this).runGroup = null;
        ((WidgetRun) this).start.clear();
        ((WidgetRun) this).end.clear();
        this.baseline.clear();
        ((WidgetRun) this).dimension.clear();
        ((WidgetRun) this).resolved = false;
    }

    public void reset() {
        ((WidgetRun) this).resolved = false;
        ((WidgetRun) this).start.clear();
        ((WidgetRun) this).start.resolved = false;
        ((WidgetRun) this).end.clear();
        ((WidgetRun) this).end.resolved = false;
        this.baseline.clear();
        this.baseline.resolved = false;
        ((DependencyNode) ((WidgetRun) this).dimension).resolved = false;
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            $SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void apply() {
        ConstraintWidget parent;
        ConstraintWidget parent2;
        ConstraintWidget constraintWidget = ((WidgetRun) this).widget;
        if (constraintWidget.measured) {
            ((WidgetRun) this).dimension.resolve(constraintWidget.getHeight());
        }
        if (!((DependencyNode) ((WidgetRun) this).dimension).resolved) {
            ((WidgetRun) this).dimensionBehavior = ((WidgetRun) this).widget.getVerticalDimensionBehaviour();
            if (((WidgetRun) this).widget.hasBaseline()) {
                this.baselineDimension = new BaselineDimensionDependency(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ((WidgetRun) this).dimensionBehavior;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (parent2 = ((WidgetRun) this).widget.getParent()) != null && parent2.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int height = (parent2.getHeight() - ((WidgetRun) this).widget.mTop.getMargin()) - ((WidgetRun) this).widget.mBottom.getMargin();
                    addTarget(((WidgetRun) this).start, ((WidgetRun) parent2.verticalRun).start, ((WidgetRun) this).widget.mTop.getMargin());
                    addTarget(((WidgetRun) this).end, ((WidgetRun) parent2.verticalRun).end, -((WidgetRun) this).widget.mBottom.getMargin());
                    ((WidgetRun) this).dimension.resolve(height);
                    return;
                }
                if (((WidgetRun) this).dimensionBehavior == ConstraintWidget.DimensionBehaviour.FIXED) {
                    ((WidgetRun) this).dimension.resolve(((WidgetRun) this).widget.getHeight());
                }
            }
        } else if (((WidgetRun) this).dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (parent = ((WidgetRun) this).widget.getParent()) != null && parent.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED) {
            addTarget(((WidgetRun) this).start, ((WidgetRun) parent.verticalRun).start, ((WidgetRun) this).widget.mTop.getMargin());
            addTarget(((WidgetRun) this).end, ((WidgetRun) parent.verticalRun).end, -((WidgetRun) this).widget.mBottom.getMargin());
            return;
        }
        DimensionDependency dimensionDependency = ((WidgetRun) this).dimension;
        boolean z = ((DependencyNode) dimensionDependency).resolved;
        if (z) {
            ConstraintWidget constraintWidget2 = ((WidgetRun) this).widget;
            if (constraintWidget2.measured) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.mListAnchors;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
                if (constraintAnchor2 != null && constraintAnchorArr[3].mTarget != null) {
                    if (constraintWidget2.isInVerticalChain()) {
                        ((WidgetRun) this).start.margin = ((WidgetRun) this).widget.mListAnchors[2].getMargin();
                        ((WidgetRun) this).end.margin = -((WidgetRun) this).widget.mListAnchors[3].getMargin();
                    } else {
                        DependencyNode target = getTarget(((WidgetRun) this).widget.mListAnchors[2]);
                        if (target != null) {
                            addTarget(((WidgetRun) this).start, target, ((WidgetRun) this).widget.mListAnchors[2].getMargin());
                        }
                        DependencyNode target2 = getTarget(((WidgetRun) this).widget.mListAnchors[3]);
                        if (target2 != null) {
                            addTarget(((WidgetRun) this).end, target2, -((WidgetRun) this).widget.mListAnchors[3].getMargin());
                        }
                        ((WidgetRun) this).start.delegateToWidgetRun = true;
                        ((WidgetRun) this).end.delegateToWidgetRun = true;
                    }
                    if (((WidgetRun) this).widget.hasBaseline()) {
                        addTarget(this.baseline, ((WidgetRun) this).start, ((WidgetRun) this).widget.getBaselineDistance());
                        return;
                    }
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode target3 = getTarget(constraintAnchor);
                    if (target3 != null) {
                        addTarget(((WidgetRun) this).start, target3, ((WidgetRun) this).widget.mListAnchors[2].getMargin());
                        addTarget(((WidgetRun) this).end, ((WidgetRun) this).start, ((DependencyNode) ((WidgetRun) this).dimension).value);
                        if (((WidgetRun) this).widget.hasBaseline()) {
                            addTarget(this.baseline, ((WidgetRun) this).start, ((WidgetRun) this).widget.getBaselineDistance());
                            return;
                        }
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                if (constraintAnchor3.mTarget != null) {
                    DependencyNode target4 = getTarget(constraintAnchor3);
                    if (target4 != null) {
                        addTarget(((WidgetRun) this).end, target4, -((WidgetRun) this).widget.mListAnchors[3].getMargin());
                        addTarget(((WidgetRun) this).start, ((WidgetRun) this).end, -((DependencyNode) ((WidgetRun) this).dimension).value);
                    }
                    if (((WidgetRun) this).widget.hasBaseline()) {
                        addTarget(this.baseline, ((WidgetRun) this).start, ((WidgetRun) this).widget.getBaselineDistance());
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                if (constraintAnchor4.mTarget != null) {
                    DependencyNode target5 = getTarget(constraintAnchor4);
                    if (target5 != null) {
                        addTarget(this.baseline, target5, 0);
                        addTarget(((WidgetRun) this).start, this.baseline, -((WidgetRun) this).widget.getBaselineDistance());
                        addTarget(((WidgetRun) this).end, ((WidgetRun) this).start, ((DependencyNode) ((WidgetRun) this).dimension).value);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof Helper) || constraintWidget2.getParent() == null || ((WidgetRun) this).widget.getAnchor(ConstraintAnchor.Type.CENTER).mTarget != null) {
                    return;
                }
                addTarget(((WidgetRun) this).start, ((WidgetRun) ((WidgetRun) this).widget.getParent().verticalRun).start, ((WidgetRun) this).widget.getY());
                addTarget(((WidgetRun) this).end, ((WidgetRun) this).start, ((DependencyNode) ((WidgetRun) this).dimension).value);
                if (((WidgetRun) this).widget.hasBaseline()) {
                    addTarget(this.baseline, ((WidgetRun) this).start, ((WidgetRun) this).widget.getBaselineDistance());
                    return;
                }
                return;
            }
        }
        if (z || ((WidgetRun) this).dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            dimensionDependency.addDependency(this);
        } else {
            ConstraintWidget constraintWidget3 = ((WidgetRun) this).widget;
            int i = constraintWidget3.mMatchConstraintDefaultHeight;
            if (i == 2) {
                ConstraintWidget parent3 = constraintWidget3.getParent();
                if (parent3 != null) {
                    DimensionDependency dimensionDependency2 = ((WidgetRun) parent3.verticalRun).dimension;
                    ((DependencyNode) ((WidgetRun) this).dimension).targets.add(dimensionDependency2);
                    ((DependencyNode) dimensionDependency2).dependencies.add(((WidgetRun) this).dimension);
                    DimensionDependency dimensionDependency3 = ((WidgetRun) this).dimension;
                    ((DependencyNode) dimensionDependency3).delegateToWidgetRun = true;
                    ((DependencyNode) dimensionDependency3).dependencies.add(((WidgetRun) this).start);
                    ((DependencyNode) ((WidgetRun) this).dimension).dependencies.add(((WidgetRun) this).end);
                }
            } else if (i == 3 && !constraintWidget3.isInVerticalChain()) {
                ConstraintWidget constraintWidget4 = ((WidgetRun) this).widget;
                if (constraintWidget4.mMatchConstraintDefaultWidth != 3) {
                    DimensionDependency dimensionDependency4 = ((WidgetRun) constraintWidget4.horizontalRun).dimension;
                    ((DependencyNode) ((WidgetRun) this).dimension).targets.add(dimensionDependency4);
                    ((DependencyNode) dimensionDependency4).dependencies.add(((WidgetRun) this).dimension);
                    DimensionDependency dimensionDependency5 = ((WidgetRun) this).dimension;
                    ((DependencyNode) dimensionDependency5).delegateToWidgetRun = true;
                    ((DependencyNode) dimensionDependency5).dependencies.add(((WidgetRun) this).start);
                    ((DependencyNode) ((WidgetRun) this).dimension).dependencies.add(((WidgetRun) this).end);
                }
            }
        }
        ConstraintWidget constraintWidget5 = ((WidgetRun) this).widget;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget5.mListAnchors;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.mTarget;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].mTarget != null) {
            if (constraintWidget5.isInVerticalChain()) {
                ((WidgetRun) this).start.margin = ((WidgetRun) this).widget.mListAnchors[2].getMargin();
                ((WidgetRun) this).end.margin = -((WidgetRun) this).widget.mListAnchors[3].getMargin();
            } else {
                DependencyNode target6 = getTarget(((WidgetRun) this).widget.mListAnchors[2]);
                DependencyNode target7 = getTarget(((WidgetRun) this).widget.mListAnchors[3]);
                if (target6 != null) {
                    target6.addDependency(this);
                }
                if (target7 != null) {
                    target7.addDependency(this);
                }
                ((WidgetRun) this).mRunType = WidgetRun.RunType.CENTER;
            }
            if (((WidgetRun) this).widget.hasBaseline()) {
                addTarget(this.baseline, ((WidgetRun) this).start, 1, this.baselineDimension);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode target8 = getTarget(constraintAnchor5);
            if (target8 != null) {
                addTarget(((WidgetRun) this).start, target8, ((WidgetRun) this).widget.mListAnchors[2].getMargin());
                addTarget(((WidgetRun) this).end, ((WidgetRun) this).start, 1, ((WidgetRun) this).dimension);
                if (((WidgetRun) this).widget.hasBaseline()) {
                    addTarget(this.baseline, ((WidgetRun) this).start, 1, this.baselineDimension);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ((WidgetRun) this).dimensionBehavior;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3 && ((WidgetRun) this).widget.getDimensionRatio() > 0.0f) {
                    HorizontalWidgetRun horizontalWidgetRun = ((WidgetRun) this).widget.horizontalRun;
                    if (((WidgetRun) horizontalWidgetRun).dimensionBehavior == dimensionBehaviour3) {
                        ((DependencyNode) ((WidgetRun) horizontalWidgetRun).dimension).dependencies.add(((WidgetRun) this).dimension);
                        ((DependencyNode) ((WidgetRun) this).dimension).targets.add(((WidgetRun) ((WidgetRun) this).widget.horizontalRun).dimension);
                        ((DependencyNode) ((WidgetRun) this).dimension).updateDelegate = this;
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.mTarget != null) {
                DependencyNode target9 = getTarget(constraintAnchor7);
                if (target9 != null) {
                    addTarget(((WidgetRun) this).end, target9, -((WidgetRun) this).widget.mListAnchors[3].getMargin());
                    addTarget(((WidgetRun) this).start, ((WidgetRun) this).end, -1, ((WidgetRun) this).dimension);
                    if (((WidgetRun) this).widget.hasBaseline()) {
                        addTarget(this.baseline, ((WidgetRun) this).start, 1, this.baselineDimension);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.mTarget != null) {
                    DependencyNode target10 = getTarget(constraintAnchor8);
                    if (target10 != null) {
                        addTarget(this.baseline, target10, 0);
                        addTarget(((WidgetRun) this).start, this.baseline, -1, this.baselineDimension);
                        addTarget(((WidgetRun) this).end, ((WidgetRun) this).start, 1, ((WidgetRun) this).dimension);
                    }
                } else if (!(constraintWidget5 instanceof Helper) && constraintWidget5.getParent() != null) {
                    addTarget(((WidgetRun) this).start, ((WidgetRun) ((WidgetRun) this).widget.getParent().verticalRun).start, ((WidgetRun) this).widget.getY());
                    addTarget(((WidgetRun) this).end, ((WidgetRun) this).start, 1, ((WidgetRun) this).dimension);
                    if (((WidgetRun) this).widget.hasBaseline()) {
                        addTarget(this.baseline, ((WidgetRun) this).start, 1, this.baselineDimension);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ((WidgetRun) this).dimensionBehavior;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5 && ((WidgetRun) this).widget.getDimensionRatio() > 0.0f) {
                        HorizontalWidgetRun horizontalWidgetRun2 = ((WidgetRun) this).widget.horizontalRun;
                        if (((WidgetRun) horizontalWidgetRun2).dimensionBehavior == dimensionBehaviour5) {
                            ((DependencyNode) ((WidgetRun) horizontalWidgetRun2).dimension).dependencies.add(((WidgetRun) this).dimension);
                            ((DependencyNode) ((WidgetRun) this).dimension).targets.add(((WidgetRun) ((WidgetRun) this).widget.horizontalRun).dimension);
                            ((DependencyNode) ((WidgetRun) this).dimension).updateDelegate = this;
                        }
                    }
                }
            }
        }
        if (((DependencyNode) ((WidgetRun) this).dimension).targets.size() == 0) {
            ((DependencyNode) ((WidgetRun) this).dimension).readyToSolve = true;
        }
    }

    public void applyToWidget() {
        DependencyNode dependencyNode = ((WidgetRun) this).start;
        if (dependencyNode.resolved) {
            ((WidgetRun) this).widget.setY(dependencyNode.value);
        }
    }

    public boolean supportsWrapComputation() {
        return ((WidgetRun) this).dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || ((WidgetRun) this).widget.mMatchConstraintDefaultHeight == 0;
    }

    public String toString() {
        return "VerticalRun " + ((WidgetRun) this).widget.getDebugName();
    }

    public void update(Dependency dependency) {
        float f;
        float dimensionRatio;
        float dimensionRatio2;
        int i;
        int i2 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType[((WidgetRun) this).mRunType.ordinal()];
        if (i2 == 1) {
            updateRunStart(dependency);
        } else if (i2 == 2) {
            updateRunEnd(dependency);
        } else if (i2 == 3) {
            ConstraintWidget constraintWidget = ((WidgetRun) this).widget;
            updateRunCenter(dependency, constraintWidget.mTop, constraintWidget.mBottom, 1);
            return;
        }
        DimensionDependency dimensionDependency = ((WidgetRun) this).dimension;
        if (((DependencyNode) dimensionDependency).readyToSolve && !((DependencyNode) dimensionDependency).resolved && ((WidgetRun) this).dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = ((WidgetRun) this).widget;
            int i3 = constraintWidget2.mMatchConstraintDefaultHeight;
            if (i3 == 2) {
                ConstraintWidget parent = constraintWidget2.getParent();
                if (parent != null) {
                    DimensionDependency dimensionDependency2 = ((WidgetRun) parent.verticalRun).dimension;
                    if (((DependencyNode) dimensionDependency2).resolved) {
                        ((WidgetRun) this).dimension.resolve((int) ((((DependencyNode) dimensionDependency2).value * ((WidgetRun) this).widget.mMatchConstraintPercentHeight) + 0.5f));
                    }
                }
            } else if (i3 == 3 && ((DependencyNode) ((WidgetRun) constraintWidget2.horizontalRun).dimension).resolved) {
                int dimensionRatioSide = constraintWidget2.getDimensionRatioSide();
                if (dimensionRatioSide != -1) {
                    if (dimensionRatioSide == 0) {
                        ConstraintWidget constraintWidget3 = ((WidgetRun) this).widget;
                        dimensionRatio2 = ((DependencyNode) ((WidgetRun) constraintWidget3.horizontalRun).dimension).value * constraintWidget3.getDimensionRatio();
                        i = (int) (dimensionRatio2 + 0.5f);
                    } else if (dimensionRatioSide != 1) {
                        i = 0;
                    } else {
                        ConstraintWidget constraintWidget4 = ((WidgetRun) this).widget;
                        f = ((DependencyNode) ((WidgetRun) constraintWidget4.horizontalRun).dimension).value;
                        dimensionRatio = constraintWidget4.getDimensionRatio();
                    }
                    ((WidgetRun) this).dimension.resolve(i);
                } else {
                    ConstraintWidget constraintWidget5 = ((WidgetRun) this).widget;
                    f = ((DependencyNode) ((WidgetRun) constraintWidget5.horizontalRun).dimension).value;
                    dimensionRatio = constraintWidget5.getDimensionRatio();
                }
                dimensionRatio2 = f / dimensionRatio;
                i = (int) (dimensionRatio2 + 0.5f);
                ((WidgetRun) this).dimension.resolve(i);
            }
        }
        DependencyNode dependencyNode = ((WidgetRun) this).start;
        if (dependencyNode.readyToSolve) {
            DependencyNode dependencyNode2 = ((WidgetRun) this).end;
            if (dependencyNode2.readyToSolve) {
                if (dependencyNode.resolved && dependencyNode2.resolved && ((DependencyNode) ((WidgetRun) this).dimension).resolved) {
                    return;
                }
                if (!((DependencyNode) ((WidgetRun) this).dimension).resolved && ((WidgetRun) this).dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget6 = ((WidgetRun) this).widget;
                    if (constraintWidget6.mMatchConstraintDefaultWidth == 0 && !constraintWidget6.isInVerticalChain()) {
                        DependencyNode dependencyNode3 = (DependencyNode) ((WidgetRun) this).start.targets.get(0);
                        DependencyNode dependencyNode4 = (DependencyNode) ((WidgetRun) this).end.targets.get(0);
                        int i4 = dependencyNode3.value;
                        DependencyNode dependencyNode5 = ((WidgetRun) this).start;
                        int i5 = i4 + dependencyNode5.margin;
                        int i6 = dependencyNode4.value + ((WidgetRun) this).end.margin;
                        dependencyNode5.resolve(i5);
                        ((WidgetRun) this).end.resolve(i6);
                        ((WidgetRun) this).dimension.resolve(i6 - i5);
                        return;
                    }
                }
                if (!((DependencyNode) ((WidgetRun) this).dimension).resolved && ((WidgetRun) this).dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && ((WidgetRun) this).matchConstraintsType == 1 && ((WidgetRun) this).start.targets.size() > 0 && ((WidgetRun) this).end.targets.size() > 0) {
                    DependencyNode dependencyNode6 = (DependencyNode) ((WidgetRun) this).start.targets.get(0);
                    int i7 = (((DependencyNode) ((WidgetRun) this).end.targets.get(0)).value + ((WidgetRun) this).end.margin) - (dependencyNode6.value + ((WidgetRun) this).start.margin);
                    DimensionDependency dimensionDependency3 = ((WidgetRun) this).dimension;
                    int i8 = dimensionDependency3.wrapValue;
                    if (i7 < i8) {
                        dimensionDependency3.resolve(i7);
                    } else {
                        dimensionDependency3.resolve(i8);
                    }
                }
                if (((DependencyNode) ((WidgetRun) this).dimension).resolved && ((WidgetRun) this).start.targets.size() > 0 && ((WidgetRun) this).end.targets.size() > 0) {
                    DependencyNode dependencyNode7 = (DependencyNode) ((WidgetRun) this).start.targets.get(0);
                    DependencyNode dependencyNode8 = (DependencyNode) ((WidgetRun) this).end.targets.get(0);
                    int i9 = dependencyNode7.value + ((WidgetRun) this).start.margin;
                    int i10 = dependencyNode8.value + ((WidgetRun) this).end.margin;
                    float verticalBiasPercent = ((WidgetRun) this).widget.getVerticalBiasPercent();
                    if (dependencyNode7 == dependencyNode8) {
                        i9 = dependencyNode7.value;
                        i10 = dependencyNode8.value;
                        verticalBiasPercent = 0.5f;
                    }
                    ((WidgetRun) this).start.resolve((int) (i9 + 0.5f + (((i10 - i9) - ((DependencyNode) ((WidgetRun) this).dimension).value) * verticalBiasPercent)));
                    ((WidgetRun) this).end.resolve(((WidgetRun) this).start.value + ((DependencyNode) ((WidgetRun) this).dimension).value);
                }
            }
        }
    }

    public VerticalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.baseline = dependencyNode;
        this.baselineDimension = null;
        ((WidgetRun) this).start.type = DependencyNode.Type.TOP;
        ((WidgetRun) this).end.type = DependencyNode.Type.BOTTOM;
        dependencyNode.type = DependencyNode.Type.BASELINE;
        ((WidgetRun) this).orientation = 1;
    }
}
