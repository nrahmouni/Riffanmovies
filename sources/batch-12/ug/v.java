package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EmptyComponent;

/* JADX INFO: compiled from: ObservableDetach.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v<T> extends ug.a<T, T> {

    /* JADX INFO: compiled from: ObservableDetach.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public fg.r<? super T> a;
        public jg.b b;

        public void dispose() {
            jg.b bVar = this.b;
            this.b = EmptyComponent.INSTANCE;
            this.a = EmptyComponent.asObserver();
            bVar.dispose();
        }

        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        public void onComplete() {
            fg.r<? super T> rVar = this.a;
            this.b = EmptyComponent.INSTANCE;
            this.a = EmptyComponent.asObserver();
            rVar.onComplete();
        }

        public void onError(Throwable th) {
            fg.r<? super T> rVar = this.a;
            this.b = EmptyComponent.INSTANCE;
            this.a = EmptyComponent.asObserver();
            rVar.onError(th);
        }

        public void onNext(T t) {
            this.a.onNext(t);
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.b, bVar)) {
                this.b = bVar;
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

    public v(fg.p<T> pVar) {
        super(pVar);
    }
}
