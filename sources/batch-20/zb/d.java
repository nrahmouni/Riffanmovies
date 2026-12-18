package zb;

/* JADX INFO: compiled from: SignalCallbackListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class d<T> implements a<T> {
    public wb.a a;
    public f b;

    public d(wb.a aVar, f fVar) {
        this(aVar, null, fVar);
    }

    public d(wb.a aVar, g<T> gVar, f fVar) {
        this.a = aVar;
        this.b = fVar;
    }

    @Override // zb.a
    public void a(String str, String str2, T t) {
        this.b.a(str, str2);
        this.a.b();
    }

    @Override // zb.a
    public void onFailure(String str) {
        this.b.d(str);
        this.a.b();
    }
}
