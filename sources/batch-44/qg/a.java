package qg;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CompletableAmb.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a extends fg.a {
    public final fg.c[] a;
    public final Iterable<? extends fg.c> b;

    /* JADX INFO: renamed from: qg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CompletableAmb.java */
    public static final class C0018a implements fg.b {
        public final AtomicBoolean a;
        public final jg.a b;
        public final fg.b c;

        public void onComplete() {
            if (this.a.compareAndSet(false, true)) {
                this.b.dispose();
                this.c.onComplete();
            }
        }

        public void onError(Throwable th) {
            if (!this.a.compareAndSet(false, true)) {
                bh.a.s(th);
            } else {
                this.b.dispose();
                this.c.onError(th);
            }
        }

        public void onSubscribe(jg.b bVar) {
            this.b.b(bVar);
        }

        public C0018a(AtomicBoolean atomicBoolean, jg.a aVar, fg.b bVar) {
            this.a = atomicBoolean;
            this.b = aVar;
            this.c = bVar;
        }
    }

    public void f(fg.b bVar) {
        int length;
        fg.c[] cVarArr = this.a;
        if (cVarArr == null) {
            cVarArr = new fg.c[8];
            try {
                length = 0;
                for (fg.c cVar : this.b) {
                    if (cVar == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), bVar);
                        return;
                    }
                    if (length == cVarArr.length) {
                        fg.c[] cVarArr2 = new fg.c[(length >> 2) + length];
                        System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
                        cVarArr = cVarArr2;
                    }
                    int i = length + 1;
                    cVarArr[length] = cVar;
                    length = i;
                }
            } catch (Throwable th) {
                kg.a.b(th);
                EmptyDisposable.error(th, bVar);
                return;
            }
        } else {
            length = cVarArr.length;
        }
        jg.a aVar = new jg.a();
        bVar.onSubscribe(aVar);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        C0018a c0018a = new C0018a(atomicBoolean, aVar, bVar);
        for (int i2 = 0; i2 < length; i2++) {
            fg.c cVar2 = cVarArr[i2];
            if (aVar.isDisposed()) {
                return;
            }
            if (cVar2 == null) {
                Throwable nullPointerException = new NullPointerException("One of the sources is null");
                if (!atomicBoolean.compareAndSet(false, true)) {
                    bh.a.s(nullPointerException);
                    return;
                } else {
                    aVar.dispose();
                    bVar.onError(nullPointerException);
                    return;
                }
            }
            cVar2.a(c0018a);
        }
        if (length == 0) {
            bVar.onComplete();
        }
    }

    public a(fg.c[] cVarArr, Iterable<? extends fg.c> iterable) {
        this.a = cVarArr;
        this.b = iterable;
    }
}
