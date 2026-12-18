package gc;

import android.content.Context;
import com.google.android.gms.ads.AdRequest;

/* JADX INFO: compiled from: ScarAdBase.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class a<T> {
    public T a;
    public Context b;
    public yb.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public fc.a f123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f124e;
    public wb.c f;

    public abstract void b(AdRequest adRequest, yb.b bVar);

    public void a(yb.b bVar) {
        AdRequest adRequestB = this.f123d.b(this.c.a());
        if (bVar != null) {
            this.f124e.a(bVar);
        }
        b(adRequestB, bVar);
    }

    public void c(T t) {
        this.a = t;
    }

    public a(Context context, yb.c cVar, fc.a aVar, wb.c cVar2) {
        this.b = context;
        this.c = cVar;
        this.f123d = aVar;
        this.f = cVar2;
    }
}
