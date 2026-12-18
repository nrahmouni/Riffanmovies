package io.reactivex.internal.operators.observable;

import fg.p;
import fg.r;
import fg.s;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import jg.b;
import og.c;
import og.h;
import xg.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class ObservableObserveOn<T> extends ug.a<T, T> {
    public final s b;
    public final boolean c;
    public final int d;

    public static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements r<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        public final int bufferSize;
        public final boolean delayError;
        public volatile boolean disposed;
        public volatile boolean done;
        public final r<? super T> downstream;
        public Throwable error;
        public boolean outputFused;
        public h<T> queue;
        public int sourceMode;
        public b upstream;
        public final s.c worker;

        public void drainFused() {
            int iAddAndGet = 1;
            while (!this.disposed) {
                boolean z = this.done;
                Throwable th = this.error;
                if (!this.delayError && z && th != null) {
                    this.disposed = true;
                    this.downstream.onError(this.error);
                    this.worker.dispose();
                    return;
                }
                this.downstream.onNext(null);
                if (z) {
                    this.disposed = true;
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.downstream.onError(th2);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        public boolean checkTerminated(boolean z, boolean z2, r<? super T> rVar) {
            if (this.disposed) {
                this.queue.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.error;
            if (this.delayError) {
                if (!z2) {
                    return false;
                }
                this.disposed = true;
                if (th != null) {
                    rVar.onError(th);
                } else {
                    rVar.onComplete();
                }
                this.worker.dispose();
                return true;
            }
            if (th != null) {
                this.disposed = true;
                this.queue.clear();
                rVar.onError(th);
                this.worker.dispose();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.disposed = true;
            rVar.onComplete();
            this.worker.dispose();
            return true;
        }

        public void clear() {
            this.queue.clear();
        }

        public void dispose() {
            if (this.disposed) {
                return;
            }
            this.disposed = true;
            this.upstream.dispose();
            this.worker.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void drainNormal() {
            h<T> hVar = this.queue;
            r<? super T> rVar = this.downstream;
            int iAddAndGet = 1;
            while (!checkTerminated(this.done, hVar.isEmpty(), rVar)) {
                while (true) {
                    boolean z = this.done;
                    try {
                        Object objPoll = hVar.poll();
                        boolean z2 = objPoll == null;
                        if (checkTerminated(z, z2, rVar)) {
                            return;
                        }
                        if (z2) {
                            break;
                        } else {
                            rVar.onNext(objPoll);
                        }
                    } catch (Throwable th) {
                        kg.a.b(th);
                        this.disposed = true;
                        this.upstream.dispose();
                        hVar.clear();
                        rVar.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public boolean isDisposed() {
            return this.disposed;
        }

        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            schedule();
        }

        public void onError(Throwable th) {
            if (this.done) {
                bh.a.s(th);
                return;
            }
            this.error = th;
            this.done = true;
            schedule();
        }

        public void onNext(T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 2) {
                this.queue.offer(t);
            }
            schedule();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof c) {
                    c cVar = (c) bVar;
                    int iRequestFusion = cVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = cVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        schedule();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = cVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new wg.a(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        public T poll() throws Exception {
            return (T) this.queue.poll();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }

        public ObserveOnObserver(r<? super T> rVar, s.c cVar, boolean z, int i) {
            this.downstream = rVar;
            this.worker = cVar;
            this.delayError = z;
            this.bufferSize = i;
        }

        public void schedule() {
            if (getAndIncrement() == 0) {
                this.worker.b(this);
            }
        }
    }

    public void subscribeActual(r<? super T> rVar) {
        s sVar = this.b;
        if (sVar instanceof g) {
            ((ug.a) this).a.subscribe(rVar);
        } else {
            ((ug.a) this).a.subscribe(new ObserveOnObserver(rVar, sVar.a(), this.c, this.d));
        }
    }

    public ObservableObserveOn(p<T> pVar, s sVar, boolean z, int i) {
        super(pVar);
        this.b = sVar;
        this.c = z;
        this.d = i;
    }
}
