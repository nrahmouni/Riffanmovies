package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.Iterator;

/* JADX INFO: compiled from: ObservableFlattenIterable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h0<T, R> extends ug.a<T, R> {
    public final lg.o<? super T, ? extends Iterable<? extends R>> b;

    /* JADX INFO: compiled from: ObservableFlattenIterable.java */
    public static final class a<T, R> implements fg.r<T>, jg.b {
        public final fg.r<? super R> a;
        public final lg.o<? super T, ? extends Iterable<? extends R>> b;
        public jg.b c;

        public void dispose() {
            this.c.dispose();
            this.c = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        public void onComplete() {
            jg.b bVar = this.c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper) {
                return;
            }
            this.c = disposableHelper;
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            jg.b bVar = this.c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper) {
                bh.a.s(th);
            } else {
                this.c = disposableHelper;
                this.a.onError(th);
            }
        }

        public void onNext(T t) {
            if (this.c == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                Iterator<T> it = ((Iterable) this.b.apply(t)).iterator();
                fg.r<? super R> rVar = this.a;
                while (it.hasNext()) {
                    try {
                        try {
                            rVar.onNext(ng.a.e(it.next(), "The iterator returned a null value"));
                        } catch (Throwable th) {
                            kg.a.b(th);
                            this.c.dispose();
                            onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        kg.a.b(th2);
                        this.c.dispose();
                        onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                kg.a.b(th3);
                this.c.dispose();
                onError(th3);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super R> rVar, lg.o<? super T, ? extends Iterable<? extends R>> oVar) {
            this.a = rVar;
            this.b = oVar;
        }
    }

    public void subscribeActual(fg.r<? super R> rVar) {
        this.a.subscribe(new a(rVar, this.b));
    }

    public h0(fg.p<T> pVar, lg.o<? super T, ? extends Iterable<? extends R>> oVar) {
        super(pVar);
        this.b = oVar;
    }
}
