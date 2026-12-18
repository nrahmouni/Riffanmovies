package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Helper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class HorizontalWidgetRun extends WidgetRun {
    private static int[] tempDimensions = new int[2];

    private void computeInsetRatio(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    public void clear() {
        ((WidgetRun) this).runGroup = null;
        ((WidgetRun) this).start.clear();
        ((WidgetRun) this).end.clear();
        ((WidgetRun) this).dimension.clear();
        ((WidgetRun) this).resolved = false;
    }

    public void reset() {
        ((WidgetRun) this).resolved = false;
        ((WidgetRun) this).start.clear();
        ((WidgetRun) this).start.resolved = false;
        ((WidgetRun) this).end.clear();
        ((WidgetRun) this).end.resolved = false;
        ((DependencyNode) ((WidgetRun) this).dimension).resolved = false;
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun$1, reason: invalid class name */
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
            ((WidgetRun) this).dimension.resolve(constraintWidget.getWidth());
        }
        if (((DependencyNode) ((WidgetRun) this).dimension).resolved) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ((WidgetRun) this).dimensionBehavior;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour == dimensionBehaviour2 && (parent = ((WidgetRun) this).widget.getParent()) != null && (parent.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED || parent.getHorizontalDimensionBehaviour() == dimensionBehaviour2)) {
                addTarget(((WidgetRun) this).start, ((WidgetRun) parent.horizontalRun).start, ((WidgetRun) this).widget.mLeft.getMargin());
                addTarget(((WidgetRun) this).end, ((WidgetRun) parent.horizontalRun).end, -((WidgetRun) this).widget.mRight.getMargin());
                return;
            }
        } else {
            ConstraintWidget.DimensionBehaviour horizontalDimensionBehaviour = ((WidgetRun) this).widget.getHorizontalDimensionBehaviour();
            ((WidgetRun) this).dimensionBehavior = horizontalDimensionBehaviour;
            if (horizontalDimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (horizontalDimensionBehaviour == dimensionBehaviour3 && (parent2 = ((WidgetRun) this).widget.getParent()) != null && (parent2.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED || parent2.getHorizontalDimensionBehaviour() == dimensionBehaviour3)) {
                    int width = (parent2.getWidth() - ((WidgetRun) this).widget.mLeft.getMargin()) - ((WidgetRun) this).widget.mRight.getMargin();
                    addTarget(((WidgetRun) this).start, ((WidgetRun) parent2.horizontalRun).start, ((WidgetRun) this).widget.mLeft.getMargin());
                    addTarget(((WidgetRun) this).end, ((WidgetRun) parent2.horizontalRun).end, -((WidgetRun) this).widget.mRight.getMargin());
                    ((WidgetRun) this).dimension.resolve(width);
                    return;
                }
                if (((WidgetRun) this).dimensionBehavior == ConstraintWidget.DimensionBehaviour.FIXED) {
                    ((WidgetRun) this).dimension.resolve(((WidgetRun) this).widget.getWidth());
                }
            }
        }
        DimensionDependency dimensionDependency = ((WidgetRun) this).dimension;
        if (((DependencyNode) dimensionDependency).resolved) {
            ConstraintWidget constraintWidget2 = ((WidgetRun) this).widget;
            if (constraintWidget2.measured) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.mListAnchors;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
                if (constraintAnchor2 != null && constraintAnchorArr[1].mTarget != null) {
                    if (constraintWidget2.isInHorizontalChain()) {
                        ((WidgetRun) this).start.margin = ((WidgetRun) this).widget.mListAnchors[0].getMargin();
                        ((WidgetRun) this).end.margin = -((WidgetRun) this).widget.mListAnchors[1].getMargin();
                        return;
                    }
                    DependencyNode target = getTarget(((WidgetRun) this).widget.mListAnchors[0]);
                    if (target != null) {
                        addTarget(((WidgetRun) this).start, target, ((WidgetRun) this).widget.mListAnchors[0].getMargin());
                    }
                    DependencyNode target2 = getTarget(((WidgetRun) this).widget.mListAnchors[1]);
                    if (target2 != null) {
                        addTarget(((WidgetRun) this).end, target2, -((WidgetRun) this).widget.mListAnchors[1].getMargin());
                    }
                    ((WidgetRun) this).start.delegateToWidgetRun = true;
                    ((WidgetRun) this).end.delegateToWidgetRun = true;
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode target3 = getTarget(constraintAnchor);
                    if (target3 != null) {
                        addTarget(((WidgetRun) this).start, target3, ((WidgetRun) this).widget.mListAnchors[0].getMargin());
                        addTarget(((WidgetRun) this).end, ((WidgetRun) this).start, ((DependencyNode) ((WidgetRun) this).dimension).value);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                if (constraintAnchor3.mTarget != null) {
                    DependencyNode target4 = getTarget(constraintAnchor3);
                    if (target4 != null) {
                        addTarget(((WidgetRun) this).end, target4, -((WidgetRun) this).widget.mListAnchors[1].getMargin());
                        addTarget(((WidgetRun) this).start, ((WidgetRun) this).end, -((DependencyNode) ((WidgetRun) this).dimension).value);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof Helper) || constraintWidget2.getParent() == null || ((WidgetRun) this).widget.getAnchor(ConstraintAnchor.Type.CENTER).mTarget != null) {
                    return;
                }
                addTarget(((WidgetRun) this).start, ((WidgetRun) ((WidgetRun) this).widget.getParent().horizontalRun).start, ((WidgetRun) this).widget.getX());
                addTarget(((WidgetRun) this).end, ((WidgetRun) this).start, ((DependencyNode) ((WidgetRun) this).dimension).value);
                return;
            }
        }
        if (((WidgetRun) this).dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = ((WidgetRun) this).widget;
            int i = constraintWidget3.mMatchConstraintDefaultWidth;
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
            } else if (i == 3) {
                if (constraintWidget3.mMatchConstraintDefaultHeight == 3) {
                    ((WidgetRun) this).start.updateDelegate = this;
                    ((WidgetRun) this).end.updateDelegate = this;
                    VerticalWidgetRun verticalWidgetRun = constraintWidget3.verticalRun;
                    ((WidgetRun) verticalWidgetRun).start.updateDelegate = this;
                    ((WidgetRun) verticalWidgetRun).end.updateDelegate = this;
                    ((DependencyNode) dimensionDependency).updateDelegate = this;
                    if (constraintWidget3.isInVerticalChain()) {
                        ((DependencyNode) ((WidgetRun) this).dimension).targets.add(((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension);
                        ((DependencyNode) ((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension).dependencies.add(((WidgetRun) this).dimension);
                        VerticalWidgetRun verticalWidgetRun2 = ((WidgetRun) this).widget.verticalRun;
                        ((DependencyNode) ((WidgetRun) verticalWidgetRun2).dimension).updateDelegate = this;
                        ((DependencyNode) ((WidgetRun) this).dimension).targets.add(((WidgetRun) verticalWidgetRun2).start);
                        ((DependencyNode) ((WidgetRun) this).dimension).targets.add(((WidgetRun) ((WidgetRun) this).widget.verticalRun).end);
                        ((WidgetRun) ((WidgetRun) this).widget.verticalRun).start.dependencies.add(((WidgetRun) this).dimension);
                        ((WidgetRun) ((WidgetRun) this).widget.verticalRun).end.dependencies.add(((WidgetRun) this).dimension);
                    } else if (((WidgetRun) this).widget.isInHorizontalChain()) {
                        ((DependencyNode) ((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension).targets.add(((WidgetRun) this).dimension);
                        ((DependencyNode) ((WidgetRun) this).dimension).dependencies.add(((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension);
                    } else {
                        ((DependencyNode) ((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension).targets.add(((WidgetRun) this).dimension);
                    }
                } else {
                    DimensionDependency dimensionDependency4 = ((WidgetRun) constraintWidget3.verticalRun).dimension;
                    ((DependencyNode) dimensionDependency).targets.add(dimensionDependency4);
                    ((DependencyNode) dimensionDependency4).dependencies.add(((WidgetRun) this).dimension);
                    ((WidgetRun) ((WidgetRun) this).widget.verticalRun).start.dependencies.add(((WidgetRun) this).dimension);
                    ((WidgetRun) ((WidgetRun) this).widget.verticalRun).end.dependencies.add(((WidgetRun) this).dimension);
                    DimensionDependency dimensionDependency5 = ((WidgetRun) this).dimension;
                    ((DependencyNode) dimensionDependency5).delegateToWidgetRun = true;
                    ((DependencyNode) dimensionDependency5).dependencies.add(((WidgetRun) this).start);
                    ((DependencyNode) ((WidgetRun) this).dimension).dependencies.add(((WidgetRun) this).end);
                    ((WidgetRun) this).start.targets.add(((WidgetRun) this).dimension);
                    ((WidgetRun) this).end.targets.add(((WidgetRun) this).dimension);
                }
            }
        }
        ConstraintWidget constraintWidget4 = ((WidgetRun) this).widget;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget4.mListAnchors;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.mTarget;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].mTarget != null) {
            if (constraintWidget4.isInHorizontalChain()) {
                ((WidgetRun) this).start.margin = ((WidgetRun) this).widget.mListAnchors[0].getMargin();
                ((WidgetRun) this).end.margin = -((WidgetRun) this).widget.mListAnchors[1].getMargin();
                return;
            }
            DependencyNode target5 = getTarget(((WidgetRun) this).widget.mListAnchors[0]);
            DependencyNode target6 = getTarget(((WidgetRun) this).widget.mListAnchors[1]);
            if (target5 != null) {
                target5.addDependency(this);
            }
            if (target6 != null) {
                target6.addDependency(this);
            }
            ((WidgetRun) this).mRunType = WidgetRun.RunType.CENTER;
            return;
        }
        if (constraintAnchor5 != null) {
            DependencyNode target7 = getTarget(constraintAnchor4);
            if (target7 != null) {
                addTarget(((WidgetRun) this).start, target7, ((WidgetRun) this).widget.mListAnchors[0].getMargin());
                addTarget(((WidgetRun) this).end, ((WidgetRun) this).start, 1, ((WidgetRun) this).dimension);
                return;
            }
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
        if (constraintAnchor6.mTarget != null) {
            DependencyNode target8 = getTarget(constraintAnchor6);
            if (target8 != null) {
                addTarget(((WidgetRun) this).end, target8, -((WidgetRun) this).widget.mListAnchors[1].getMargin());
                addTarget(((WidgetRun) this).start, ((WidgetRun) this).end, -1, ((WidgetRun) this).dimension);
                return;
            }
            return;
        }
        if ((constraintWidget4 instanceof Helper) || constraintWidget4.getParent() == null) {
            return;
        }
        addTarget(((WidgetRun) this).start, ((WidgetRun) ((WidgetRun) this).widget.getParent().horizontalRun).start, ((WidgetRun) this).widget.getX());
        addTarget(((WidgetRun) this).end, ((WidgetRun) this).start, 1, ((WidgetRun) this).dimension);
    }

    public void applyToWidget() {
        DependencyNode dependencyNode = ((WidgetRun) this).start;
        if (dependencyNode.resolved) {
            ((WidgetRun) this).widget.setX(dependencyNode.value);
        }
    }

    public boolean supportsWrapComputation() {
        return ((WidgetRun) this).dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || ((WidgetRun) this).widget.mMatchConstraintDefaultWidth == 0;
    }

    public String toString() {
        return "HorizontalRun " + ((WidgetRun) this).widget.getDebugName();
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02de */
    /* JADX WARN: Code duplicated, block: B:127:0x02ed */
    public void update(Dependency dependency) {
        int limitedDimension;
        int i;
        int limitedDimension2;
        float f;
        float dimensionRatio;
        float dimensionRatio2;
        int i2;
        int i3 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType[((WidgetRun) this).mRunType.ordinal()];
        if (i3 == 1) {
            updateRunStart(dependency);
        } else if (i3 == 2) {
            updateRunEnd(dependency);
        } else if (i3 == 3) {
            ConstraintWidget constraintWidget = ((WidgetRun) this).widget;
            updateRunCenter(dependency, constraintWidget.mLeft, constraintWidget.mRight, 0);
            return;
        }
        if (!((DependencyNode) ((WidgetRun) this).dimension).resolved && ((WidgetRun) this).dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = ((WidgetRun) this).widget;
            int i4 = constraintWidget2.mMatchConstraintDefaultWidth;
            if (i4 == 2) {
                ConstraintWidget parent = constraintWidget2.getParent();
                if (parent != null) {
                    DimensionDependency dimensionDependency = ((WidgetRun) parent.horizontalRun).dimension;
                    if (((DependencyNode) dimensionDependency).resolved) {
                        ((WidgetRun) this).dimension.resolve((int) ((((DependencyNode) dimensionDependency).value * ((WidgetRun) this).widget.mMatchConstraintPercentWidth) + 0.5f));
                    }
                }
            } else if (i4 == 3) {
                int i5 = constraintWidget2.mMatchConstraintDefaultHeight;
                if (i5 == 0 || i5 == 3) {
                    VerticalWidgetRun verticalWidgetRun = constraintWidget2.verticalRun;
                    DependencyNode dependencyNode = ((WidgetRun) verticalWidgetRun).start;
                    DependencyNode dependencyNode2 = ((WidgetRun) verticalWidgetRun).end;
                    boolean z = constraintWidget2.mLeft.mTarget != null;
                    boolean z2 = constraintWidget2.mTop.mTarget != null;
                    boolean z3 = constraintWidget2.mRight.mTarget != null;
                    boolean z4 = constraintWidget2.mBottom.mTarget != null;
                    int dimensionRatioSide = constraintWidget2.getDimensionRatioSide();
                    if (z && z2 && z3 && z4) {
                        float dimensionRatio3 = ((WidgetRun) this).widget.getDimensionRatio();
                        if (dependencyNode.resolved && dependencyNode2.resolved) {
                            DependencyNode dependencyNode3 = ((WidgetRun) this).start;
                            if (dependencyNode3.readyToSolve && ((WidgetRun) this).end.readyToSolve) {
                                computeInsetRatio(tempDimensions, ((DependencyNode) dependencyNode3.targets.get(0)).value + ((WidgetRun) this).start.margin, ((DependencyNode) ((WidgetRun) this).end.targets.get(0)).value - ((WidgetRun) this).end.margin, dependencyNode.value + dependencyNode.margin, dependencyNode2.value - dependencyNode2.margin, dimensionRatio3, dimensionRatioSide);
                                ((WidgetRun) this).dimension.resolve(tempDimensions[0]);
                                ((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension.resolve(tempDimensions[1]);
                                return;
                            }
                            return;
                        }
                        DependencyNode dependencyNode4 = ((WidgetRun) this).start;
                        if (dependencyNode4.resolved) {
                            DependencyNode dependencyNode5 = ((WidgetRun) this).end;
                            if (dependencyNode5.resolved) {
                                if (!dependencyNode.readyToSolve || !dependencyNode2.readyToSolve) {
                                    return;
                                }
                                computeInsetRatio(tempDimensions, dependencyNode4.value + dependencyNode4.margin, dependencyNode5.value - dependencyNode5.margin, ((DependencyNode) dependencyNode.targets.get(0)).value + dependencyNode.margin, ((DependencyNode) dependencyNode2.targets.get(0)).value - dependencyNode2.margin, dimensionRatio3, dimensionRatioSide);
                                ((WidgetRun) this).dimension.resolve(tempDimensions[0]);
                                ((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension.resolve(tempDimensions[1]);
                            }
                        }
                        DependencyNode dependencyNode6 = ((WidgetRun) this).start;
                        if (!dependencyNode6.readyToSolve || !((WidgetRun) this).end.readyToSolve || !dependencyNode.readyToSolve || !dependencyNode2.readyToSolve) {
                            return;
                        }
                        computeInsetRatio(tempDimensions, ((DependencyNode) dependencyNode6.targets.get(0)).value + ((WidgetRun) this).start.margin, ((DependencyNode) ((WidgetRun) this).end.targets.get(0)).value - ((WidgetRun) this).end.margin, ((DependencyNode) dependencyNode.targets.get(0)).value + dependencyNode.margin, ((DependencyNode) dependencyNode2.targets.get(0)).value - dependencyNode2.margin, dimensionRatio3, dimensionRatioSide);
                        ((WidgetRun) this).dimension.resolve(tempDimensions[0]);
                        ((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension.resolve(tempDimensions[1]);
                    } else if (z && z3) {
                        if (!((WidgetRun) this).start.readyToSolve || !((WidgetRun) this).end.readyToSolve) {
                            return;
                        }
                        float dimensionRatio4 = ((WidgetRun) this).widget.getDimensionRatio();
                        int i6 = ((DependencyNode) ((WidgetRun) this).start.targets.get(0)).value + ((WidgetRun) this).start.margin;
                        int i7 = ((DependencyNode) ((WidgetRun) this).end.targets.get(0)).value - ((WidgetRun) this).end.margin;
                        if (dimensionRatioSide == -1 || dimensionRatioSide == 0) {
                            int limitedDimension3 = getLimitedDimension(i7 - i6, 0);
                            int i8 = (int) ((limitedDimension3 * dimensionRatio4) + 0.5f);
                            int limitedDimension4 = getLimitedDimension(i8, 1);
                            if (i8 != limitedDimension4) {
                                limitedDimension3 = (int) ((limitedDimension4 / dimensionRatio4) + 0.5f);
                            }
                            ((WidgetRun) this).dimension.resolve(limitedDimension3);
                            ((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension.resolve(limitedDimension4);
                        } else if (dimensionRatioSide == 1) {
                            int limitedDimension5 = getLimitedDimension(i7 - i6, 0);
                            int i9 = (int) ((limitedDimension5 / dimensionRatio4) + 0.5f);
                            int limitedDimension6 = getLimitedDimension(i9, 1);
                            if (i9 != limitedDimension6) {
                                limitedDimension5 = (int) ((limitedDimension6 * dimensionRatio4) + 0.5f);
                            }
                            ((WidgetRun) this).dimension.resolve(limitedDimension5);
                            ((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension.resolve(limitedDimension6);
                        }
                    } else if (z2 && z4) {
                        if (!dependencyNode.readyToSolve || !dependencyNode2.readyToSolve) {
                            return;
                        }
                        float dimensionRatio5 = ((WidgetRun) this).widget.getDimensionRatio();
                        int i10 = ((DependencyNode) dependencyNode.targets.get(0)).value + dependencyNode.margin;
                        int i11 = ((DependencyNode) dependencyNode2.targets.get(0)).value - dependencyNode2.margin;
                        if (dimensionRatioSide == -1) {
                            limitedDimension = getLimitedDimension(i11 - i10, 1);
                            i = (int) ((limitedDimension / dimensionRatio5) + 0.5f);
                            limitedDimension2 = getLimitedDimension(i, 0);
                            if (i != limitedDimension2) {
                                limitedDimension = (int) ((limitedDimension2 * dimensionRatio5) + 0.5f);
                            }
                            ((WidgetRun) this).dimension.resolve(limitedDimension2);
                            ((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension.resolve(limitedDimension);
                        } else if (dimensionRatioSide == 0) {
                            int limitedDimension7 = getLimitedDimension(i11 - i10, 1);
                            int i12 = (int) ((limitedDimension7 * dimensionRatio5) + 0.5f);
                            int limitedDimension8 = getLimitedDimension(i12, 0);
                            if (i12 != limitedDimension8) {
                                limitedDimension7 = (int) ((limitedDimension8 / dimensionRatio5) + 0.5f);
                            }
                            ((WidgetRun) this).dimension.resolve(limitedDimension8);
                            ((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension.resolve(limitedDimension7);
                        } else if (dimensionRatioSide == 1) {
                            limitedDimension = getLimitedDimension(i11 - i10, 1);
                            i = (int) ((limitedDimension / dimensionRatio5) + 0.5f);
                            limitedDimension2 = getLimitedDimension(i, 0);
                            if (i != limitedDimension2) {
                                limitedDimension = (int) ((limitedDimension2 * dimensionRatio5) + 0.5f);
                            }
                            ((WidgetRun) this).dimension.resolve(limitedDimension2);
                            ((WidgetRun) ((WidgetRun) this).widget.verticalRun).dimension.resolve(limitedDimension);
                        }
                    }
                } else {
                    int dimensionRatioSide2 = constraintWidget2.getDimensionRatioSide();
                    if (dimensionRatioSide2 != -1) {
                        if (dimensionRatioSide2 == 0) {
                            ConstraintWidget constraintWidget3 = ((WidgetRun) this).widget;
                            dimensionRatio2 = ((DependencyNode) ((WidgetRun) constraintWidget3.verticalRun).dimension).value / constraintWidget3.getDimensionRatio();
                            i2 = (int) (dimensionRatio2 + 0.5f);
                        } else if (dimensionRatioSide2 != 1) {
                            i2 = 0;
                        } else {
                            ConstraintWidget constraintWidget4 = ((WidgetRun) this).widget;
                            f = ((DependencyNode) ((WidgetRun) constraintWidget4.verticalRun).dimension).value;
                            dimensionRatio = constraintWidget4.getDimensionRatio();
                        }
                        ((WidgetRun) this).dimension.resolve(i2);
                    } else {
                        ConstraintWidget constraintWidget5 = ((WidgetRun) this).widget;
                        f = ((DependencyNode) ((WidgetRun) constraintWidget5.verticalRun).dimension).value;
                        dimensionRatio = constraintWidget5.getDimensionRatio();
                    }
                    dimensionRatio2 = f * dimensionRatio;
                    i2 = (int) (dimensionRatio2 + 0.5f);
                    ((WidgetRun) this).dimension.resolve(i2);
                }
            }
        }
        DependencyNode dependencyNode7 = ((WidgetRun) this).start;
        if (dependencyNode7.readyToSolve) {
            DependencyNode dependencyNode8 = ((WidgetRun) this).end;
            if (dependencyNode8.readyToSolve) {
                if (dependencyNode7.resolved && dependencyNode8.resolved && ((DependencyNode) ((WidgetRun) this).dimension).resolved) {
                    return;
                }
                if (!((DependencyNode) ((WidgetRun) this).dimension).resolved && ((WidgetRun) this).dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget6 = ((WidgetRun) this).widget;
                    if (constraintWidget6.mMatchConstraintDefaultWidth == 0 && !constraintWidget6.isInHorizontalChain()) {
                        DependencyNode dependencyNode9 = (DependencyNode) ((WidgetRun) this).start.targets.get(0);
                        DependencyNode dependencyNode10 = (DependencyNode) ((WidgetRun) this).end.targets.get(0);
                        int i13 = dependencyNode9.value;
                        DependencyNode dependencyNode11 = ((WidgetRun) this).start;
                        int i14 = i13 + dependencyNode11.margin;
                        int i15 = dependencyNode10.value + ((WidgetRun) this).end.margin;
                        dependencyNode11.resolve(i14);
                        ((WidgetRun) this).end.resolve(i15);
                        ((WidgetRun) this).dimension.resolve(i15 - i14);
                        return;
                    }
                }
                if (!((DependencyNode) ((WidgetRun) this).dimension).resolved && ((WidgetRun) this).dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && ((WidgetRun) this).matchConstraintsType == 1 && ((WidgetRun) this).start.targets.size() > 0 && ((WidgetRun) this).end.targets.size() > 0) {
                    int iMin = Math.min((((DependencyNode) ((WidgetRun) this).end.targets.get(0)).value + ((WidgetRun) this).end.margin) - (((DependencyNode) ((WidgetRun) this).start.targets.get(0)).value + ((WidgetRun) this).start.margin), ((WidgetRun) this).dimension.wrapValue);
                    ConstraintWidget constraintWidget7 = ((WidgetRun) this).widget;
                    int i16 = constraintWidget7.mMatchConstraintMaxWidth;
                    int iMax = Math.max(constraintWidget7.mMatchConstraintMinWidth, iMin);
                    if (i16 > 0) {
                        iMax = Math.min(i16, iMax);
                    }
                    ((WidgetRun) this).dimension.resolve(iMax);
                }
                if (((DependencyNode) ((WidgetRun) this).dimension).resolved) {
                    DependencyNode dependencyNode12 = (DependencyNode) ((WidgetRun) this).start.targets.get(0);
                    DependencyNode dependencyNode13 = (DependencyNode) ((WidgetRun) this).end.targets.get(0);
                    int i17 = dependencyNode12.value + ((WidgetRun) this).start.margin;
                    int i18 = dependencyNode13.value + ((WidgetRun) this).end.margin;
                    float horizontalBiasPercent = ((WidgetRun) this).widget.getHorizontalBiasPercent();
                    if (dependencyNode12 == dependencyNode13) {
                        i17 = dependencyNode12.value;
                        i18 = dependencyNode13.value;
                        horizontalBiasPercent = 0.5f;
                    }
                    ((WidgetRun) this).start.resolve((int) (i17 + 0.5f + (((i18 - i17) - ((DependencyNode) ((WidgetRun) this).dimension).value) * horizontalBiasPercent)));
                    ((WidgetRun) this).end.resolve(((WidgetRun) this).start.value + ((DependencyNode) ((WidgetRun) this).dimension).value);
                }
            }
        }
    }

    public HorizontalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        ((WidgetRun) this).start.type = DependencyNode.Type.LEFT;
        ((WidgetRun) this).end.type = DependencyNode.Type.RIGHT;
        ((WidgetRun) this).orientation = 0;
    }
}
