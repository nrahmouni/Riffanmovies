package androidx.activity;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class k implements ViewTreeObserver.OnScrollChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ji.j f37a;
    public final /* synthetic */ View b;

    public /* synthetic */ k(ji.j jVar, View view) {
        this.f37a = jVar;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        PipHintTrackerKt.trackPipAnimationHintView.flow.1.g(this.f37a, this.b);
    }
}
