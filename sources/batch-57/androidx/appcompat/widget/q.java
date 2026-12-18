package androidx.appcompat.widget;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TooltipCompatHandler f43a;

    public /* synthetic */ q(TooltipCompatHandler tooltipCompatHandler) {
        this.f43a = tooltipCompatHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TooltipCompatHandler.a(this.f43a);
    }
}
