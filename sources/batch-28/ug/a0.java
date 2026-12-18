package ug;

/* JADX INFO: compiled from: ObservableDoOnLifecycle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a0<T> extends a<T, T> {
    public final lg.g<? super jg.b> b;
    public final lg.a c;

    public void subscribeActual(fg.r<? super T> rVar) {
        ((a) this).a.subscribe(new pg.g(rVar, this.b, this.c));
    }

    public a0(fg.k<T> kVar, lg.g<? super jg.b> gVar, lg.a aVar) {
        super(kVar);
        this.b = gVar;
        this.c = aVar;
    }
}
