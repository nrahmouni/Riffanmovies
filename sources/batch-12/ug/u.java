package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableDematerialize.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u<T> extends ug.a<fg.j<T>, T> {

    /* JADX INFO: compiled from: ObservableDematerialize.java */
    public static final class a<T> implements fg.r<fg.j<T>>, jg.b {
        public final fg.r<? super T> a;
        public boolean b;
        public jg.b c;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(fg.j<T> jVar) {
            if (this.b) {
                if (jVar.g()) {
                    bh.a.s(jVar.d());
                }
            } else if (jVar.g()) {
                this.c.dispose();
                onError(jVar.d());
            } else if (!jVar.f()) {
                this.a.onNext(jVar.e());
            } else {
                this.c.dispose();
                onComplete();
            }
        }

        public void dispose() {
            this.c.dispose();
        }

        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        public void onComplete() {
            if (this.b) {
                return;
            }
            this.b = true;
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            if (this.b) {
                bh.a.s(th);
            } else {
                this.b = true;
                this.a.onError(th);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super T> rVar) {
            this.a = rVar;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        this.a.subscribe(new a(rVar));
    }

    public u(fg.p<fg.j<T>> pVar) {
        super(pVar);
    }
}
