package wi;

/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class l {
    public static final a a(a aVar, vh.l<? super c, ih.s> lVar) {
        wh.p.g(aVar, "from");
        wh.p.g(lVar, "builderAction");
        c cVar = new c(aVar);
        lVar.invoke(cVar);
        return new k(cVar.a(), cVar.b());
    }

    public static /* synthetic */ a b(a aVar, vh.l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = a.d;
        }
        return a(aVar, lVar);
    }
}
