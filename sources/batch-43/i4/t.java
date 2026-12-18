package i4;

import java.io.IOException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ b0.a a;
    public final /* synthetic */ b0 b;
    public final /* synthetic */ b0.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0.c f144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IOException f145e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ t(b0.a aVar, b0 b0Var, b0.b bVar, b0.c cVar, IOException iOException, boolean z) {
        this.a = aVar;
        this.b = b0Var;
        this.c = bVar;
        this.f144d = cVar;
        this.f145e = iOException;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0.a.c(this.a, this.b, this.c, this.f144d, this.f145e, this.f);
    }
}
