package cc;

import android.content.Context;
import com.google.android.gms.ads.AdRequest;

/* JADX INFO: compiled from: ScarAdBase.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f100a;
    public Context b;
    public yb.c c;
    public bc.a d;
    public b e;
    public wb.c f;

    public abstract void b(AdRequest adRequest, yb.b bVar);

    public void a(yb.b bVar) {
        AdRequest adRequestB = this.d.b(this.c.a());
        if (bVar != null) {
            this.e.a(bVar);
        }
        b(adRequestB, bVar);
    }

    public void c(T t) {
        this.f100a = t;
    }

    public a(Context context, yb.c cVar, bc.a aVar, wb.c cVar2) {
        this.b = context;
        this.c = cVar;
        this.d = aVar;
        this.f = cVar2;
    }
}
