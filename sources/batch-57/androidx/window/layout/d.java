package androidx.window.layout;

import androidx.core.util.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ji.a f89a;

    public /* synthetic */ d(ji.a aVar) {
        this.f89a = aVar;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        WindowInfoTrackerImpl.windowLayoutInfo.1.f(this.f89a, (WindowLayoutInfo) obj);
    }
}
