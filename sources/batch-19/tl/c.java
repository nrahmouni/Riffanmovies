package tl;

import il.j;
import ql.f;
import ql.m;

/* JADX INFO: compiled from: StateVariableAccessor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class c {

    /* JADX INFO: compiled from: StateVariableAccessor.java */
    public class a implements il.a {
        public Object a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ m c;

        public a(Object obj, m mVar) {
            this.b = obj;
            this.c = mVar;
        }

        public void a(j jVar) throws Exception {
            this.a = c.this.b(this.b);
            if (((f) this.c.c()).t(this.a)) {
                this.a = this.a.toString();
            }
        }
    }

    public abstract Class<?> a();

    public abstract Object b(Object obj) throws Exception;

    public d c(m<f> mVar, Object obj) throws Exception {
        a aVar = new a(obj, mVar);
        ((f) mVar.c()).q().a(aVar);
        return new d(mVar, aVar.a);
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ")";
    }
}
