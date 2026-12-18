package ah;

import fg.r;

/* JADX INFO: compiled from: DefaultObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class b<T> implements r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jg.b f20a;

    public void a() {
    }

    @Override // fg.r
    public final void onSubscribe(jg.b bVar) {
        if (yg.e.d(this.f20a, bVar, getClass())) {
            this.f20a = bVar;
            a();
        }
    }
}
