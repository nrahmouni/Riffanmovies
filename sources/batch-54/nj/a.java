package nj;

import eh.c;
import fg.k;
import fg.m;
import fg.n;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: RxBus.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a {
    public static volatile a c;
    public final c<Object> a = PublishSubject.d().b();
    public final Map<Class<?>, Object> b = new ConcurrentHashMap();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: nj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RxBus.java */
    public class C0011a<T> implements n<T> {
        public final /* synthetic */ Class a;
        public final /* synthetic */ Object b;

        public C0011a(Class cls, Object obj) {
            this.a = cls;
            this.b = obj;
        }

        public void subscribe(m<T> mVar) throws Exception {
            mVar.onNext(this.a.cast(this.b));
        }
    }

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    public void b(Object obj) {
        this.a.onNext(obj);
    }

    public void c(Object obj) {
        synchronized (this.b) {
            this.b.put(obj.getClass(), obj);
        }
        b(obj);
    }

    public <T> k<T> d(Class<T> cls) {
        return this.a.ofType(cls);
    }

    public <T> k<T> e(Class<T> cls) {
        synchronized (this.b) {
            k<T> kVarOfType = this.a.ofType(cls);
            Object obj = this.b.get(cls);
            if (obj == null) {
                return kVarOfType;
            }
            return k.merge(kVarOfType, k.create(new C0011a(cls, obj)));
        }
    }
}
