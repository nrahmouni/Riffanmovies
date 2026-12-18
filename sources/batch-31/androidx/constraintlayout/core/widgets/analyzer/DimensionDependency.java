package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
class DimensionDependency extends DependencyNode {
    public int wrapValue;

    public void resolve(int i) {
        if (((DependencyNode) this).resolved) {
            return;
        }
        ((DependencyNode) this).resolved = true;
        ((DependencyNode) this).value = i;
        for (Dependency dependency : ((DependencyNode) this).dependencies) {
            dependency.update(dependency);
        }
    }

    public DimensionDependency(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof HorizontalWidgetRun) {
            ((DependencyNode) this).type = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            ((DependencyNode) this).type = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }
}
