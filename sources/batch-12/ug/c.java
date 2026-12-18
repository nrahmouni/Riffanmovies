package ug;

import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: BlockingObservableMostRecent.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c<T> implements Iterable<T> {
    public final fg.p<T> a;
    public final T b;

    /* JADX INFO: compiled from: BlockingObservableMostRecent.java */
    public static final class a<T> extends ah.b<T> {
        public volatile Object b;

        /* JADX INFO: renamed from: ug.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BlockingObservableMostRecent.java */
        public final class C0030a implements Iterator<T> {
            public Object a;

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.a == null) {
                        this.a = a.this.b;
                    }
                    if (NotificationLite.isComplete(this.a)) {
                        throw new NoSuchElementException();
                    }
                    if (NotificationLite.isError(this.a)) {
                        throw ExceptionHelper.d(NotificationLite.getError(this.a));
                    }
                    T t = (T) NotificationLite.getValue(this.a);
                    this.a = null;
                    return t;
                } catch (Throwable th) {
                    this.a = null;
                    throw th;
                }
            }

            public C0030a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                Object obj = a.this.b;
                this.a = obj;
                return !NotificationLite.isComplete(obj);
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        public a<T>.C0030a b() {
            return new C0030a();
        }

        public a(T t) {
            this.b = NotificationLite.next(t);
        }

        public void onComplete() {
            this.b = NotificationLite.complete();
        }

        public void onError(Throwable th) {
            this.b = NotificationLite.error(th);
        }

        public void onNext(T t) {
            this.b = NotificationLite.next(t);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.b);
        this.a.subscribe(aVar);
        return aVar.b();
    }

    public c(fg.p<T> pVar, T t) {
        this.a = pVar;
        this.b = t;
    }
}
