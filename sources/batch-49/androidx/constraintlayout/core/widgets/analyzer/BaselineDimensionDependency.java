package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
class BaselineDimensionDependency extends DimensionDependency {
    public void update(DependencyNode dependencyNode) {
        WidgetRun widgetRun = ((DependencyNode) this).run;
        ((VerticalWidgetRun) widgetRun).baseline.margin = widgetRun.widget.getBaselineDistance();
        ((DependencyNode) this).resolved = true;
    }

    public BaselineDimensionDependency(WidgetRun widgetRun) {
        super(widgetRun);
    }
}
