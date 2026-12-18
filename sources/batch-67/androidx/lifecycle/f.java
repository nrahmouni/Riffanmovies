package androidx.lifecycle;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProcessLifecycleOwner f32a;

    public /* synthetic */ f(ProcessLifecycleOwner processLifecycleOwner) {
        this.f32a = processLifecycleOwner;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProcessLifecycleOwner.a(this.f32a);
    }
}
