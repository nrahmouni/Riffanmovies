package ug;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableGenerate.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class o0<T, S> extends fg.k<T> {
    public final Callable<S> a;
    public final lg.c<S, fg.d<T>, S> b;
    public final lg.g<? super S> c;

    /* JADX INFO: compiled from: ObservableGenerate.java */
    public static final class a<T, S> implements fg.d<T>, jg.b {
        public final fg.r<? super T> a;
        public final lg.c<S, ? super fg.d<T>, S> b;
        public final lg.g<? super S> c;
        public S d;
        public volatile boolean e;
        public boolean f;
        public boolean g;

        public void dispose() {
            this.e = true;
        }

        public final void a(S s) {
            try {
                this.c.accept(s);
            } catch (Throwable th) {
                kg.a.b(th);
                bh.a.s(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void b() {
            Object objApply = this.d;
            if (this.e) {
                this.d = null;
                a(objApply);
                return;
            }
            lg.c<S, ? super fg.d<T>, S> cVar = this.b;
            while (!this.e) {
                this.g = false;
                try {
                    objApply = cVar.apply(objApply, this);
                    if (this.f) {
                        this.e = true;
                        this.d = null;
                        a(objApply);
                        return;
                    }
                } catch (Throwable th) {
                    kg.a.b(th);
                    this.d = null;
                    this.e = true;
                    onError(th);
                    a(objApply);
                    return;
                }
            }
            this.d = null;
            a(objApply);
        }

        public boolean isDisposed() {
            return this.e;
        }

        public void onError(Throwable th) {
            if (this.f) {
                bh.a.s(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f = true;
            this.a.onError(th);
        }

        public a(fg.r<? super T> rVar, lg.c<S, ? super fg.d<T>, S> cVar, lg.g<? super S> gVar, S s) {
            this.a = rVar;
            this.b = cVar;
            this.c = gVar;
            this.d = s;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        try {
            a aVar = new a(rVar, this.b, this.c, this.a.call());
            rVar.onSubscribe(aVar);
            aVar.b();
        } catch (Throwable th) {
            kg.a.b(th);
            EmptyDisposable.error(th, rVar);
        }
    }

    public o0(Callable<S> callable, lg.c<S, fg.d<T>, S> cVar, lg.g<? super S> gVar) {
        this.a = callable;
        this.b = cVar;
        this.c = gVar;
    }
}
