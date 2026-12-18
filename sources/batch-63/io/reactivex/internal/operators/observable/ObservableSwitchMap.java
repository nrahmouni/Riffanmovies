package io.reactivex.internal.operators.observable;

import androidx.lifecycle.e;
import fg.p;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import jg.b;
import lg.o;
import og.c;
import og.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ObservableSwitchMap<T, R> extends ug.a<T, R> {
    public final o<? super T, ? extends p<? extends R>> b;
    public final int c;
    public final boolean d;

    public static final class SwitchMapInnerObserver<T, R> extends AtomicReference<b> implements r<R> {
        private static final long serialVersionUID = 3837284832786408377L;
        public final int bufferSize;
        public volatile boolean done;
        public final long index;
        public final SwitchMapObserver<T, R> parent;
        public volatile h<R> queue;

        public void onComplete() {
            if (this.index == this.parent.unique) {
                this.done = true;
                this.parent.drain();
            }
        }

        public void onError(Throwable th) {
            this.parent.innerError(this, th);
        }

        public void onNext(R r2) {
            if (this.index == this.parent.unique) {
                if (r2 != null) {
                    this.queue.offer(r2);
                }
                this.parent.drain();
            }
        }

        public SwitchMapInnerObserver(SwitchMapObserver<T, R> switchMapObserver, long j2, int i) {
            this.parent = switchMapObserver;
            this.index = j2;
            this.bufferSize = i;
        }

        public void cancel() {
            DisposableHelper.dispose(this);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                if (bVar instanceof c) {
                    c cVar = (c) bVar;
                    int iRequestFusion = cVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.queue = cVar;
                        this.done = true;
                        this.parent.drain();
                        return;
                    } else if (iRequestFusion == 2) {
                        this.queue = cVar;
                        return;
                    }
                }
                this.queue = new wg.a(this.bufferSize);
            }
        }
    }

    public static final class SwitchMapObserver<T, R> extends AtomicInteger implements r<T>, b {
        public static final SwitchMapInnerObserver<Object, Object> CANCELLED;
        private static final long serialVersionUID = -3491074160481096299L;
        public final int bufferSize;
        public volatile boolean cancelled;
        public final boolean delayErrors;
        public volatile boolean done;
        public final r<? super R> downstream;
        public final o<? super T, ? extends p<? extends R>> mapper;
        public volatile long unique;
        public b upstream;
        public final AtomicReference<SwitchMapInnerObserver<T, R>> active = new AtomicReference<>();
        public final AtomicThrowable errors = new AtomicThrowable();

        static {
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver = new SwitchMapInnerObserver<>(null, -1L, 1);
            CANCELLED = switchMapInnerObserver;
            switchMapInnerObserver.cancel();
        }

        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.dispose();
            disposeInner();
        }

        public void disposeInner() {
            SwitchMapInnerObserver<T, R> andSet;
            SwitchMapInnerObserver<T, R> switchMapInnerObserver = this.active.get();
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver2 = CANCELLED;
            if (switchMapInnerObserver == switchMapInnerObserver2 || (andSet = this.active.getAndSet((SwitchMapInnerObserver<T, R>) switchMapInnerObserver2)) == switchMapInnerObserver2 || andSet == null) {
                return;
            }
            andSet.cancel();
        }

        public void innerError(SwitchMapInnerObserver<T, R> switchMapInnerObserver, Throwable th) {
            if (switchMapInnerObserver.index != this.unique || !this.errors.addThrowable(th)) {
                bh.a.s(th);
                return;
            }
            if (!this.delayErrors) {
                this.upstream.dispose();
            }
            switchMapInnerObserver.done = true;
            drain();
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        public void onError(Throwable th) {
            if (this.done || !this.errors.addThrowable(th)) {
                bh.a.s(th);
                return;
            }
            if (!this.delayErrors) {
                disposeInner();
            }
            this.done = true;
            drain();
        }

        public void onNext(T t) {
            SwitchMapInnerObserver<T, R> switchMapInnerObserver;
            long j2 = this.unique + 1;
            this.unique = j2;
            SwitchMapInnerObserver<T, R> switchMapInnerObserver2 = this.active.get();
            if (switchMapInnerObserver2 != null) {
                switchMapInnerObserver2.cancel();
            }
            try {
                p pVar = (p) ng.a.e(this.mapper.apply(t), "The ObservableSource returned is null");
                SwitchMapInnerObserver switchMapInnerObserver3 = new SwitchMapInnerObserver(this, j2, this.bufferSize);
                do {
                    switchMapInnerObserver = this.active.get();
                    if (switchMapInnerObserver == CANCELLED) {
                        return;
                    }
                } while (!e.a(this.active, switchMapInnerObserver, switchMapInnerObserver3));
                pVar.subscribe(switchMapInnerObserver3);
            } catch (Throwable th) {
                kg.a.b(th);
                this.upstream.dispose();
                onError(th);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public SwitchMapObserver(r<? super R> rVar, o<? super T, ? extends p<? extends R>> oVar, int i, boolean z) {
            this.downstream = rVar;
            this.mapper = oVar;
            this.bufferSize = i;
            this.delayErrors = z;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x000f */
        /* JADX WARN: Code duplicated, block: B:95:0x00e9 */
        public void drain() {
            h<R> hVar;
            Object objPoll;
            boolean z;
            boolean z2;
            if (getAndIncrement() != 0) {
                return;
            }
            r<? super R> rVar = this.downstream;
            AtomicReference<SwitchMapInnerObserver<T, R>> atomicReference = this.active;
            boolean z3 = this.delayErrors;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                if (this.done) {
                    if (atomicReference.get() == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3) {
                        if (z2) {
                            Throwable th = this.errors.get();
                            if (th != null) {
                                rVar.onError(th);
                                return;
                            } else {
                                rVar.onComplete();
                                return;
                            }
                        }
                    } else if (this.errors.get() != null) {
                        rVar.onError(this.errors.terminate());
                        return;
                    } else if (z2) {
                        rVar.onComplete();
                        return;
                    }
                }
                SwitchMapInnerObserver<T, R> switchMapInnerObserver = atomicReference.get();
                if (switchMapInnerObserver != null && (hVar = switchMapInnerObserver.queue) != null) {
                    if (switchMapInnerObserver.done) {
                        boolean zIsEmpty = hVar.isEmpty();
                        if (z3) {
                            if (zIsEmpty) {
                                e.a(atomicReference, switchMapInnerObserver, null);
                            }
                        } else if (this.errors.get() != null) {
                            rVar.onError(this.errors.terminate());
                            return;
                        } else if (zIsEmpty) {
                            e.a(atomicReference, switchMapInnerObserver, null);
                        }
                    }
                    boolean z4 = false;
                    while (!this.cancelled) {
                        if (switchMapInnerObserver == atomicReference.get()) {
                            if (!z3 && this.errors.get() != null) {
                                rVar.onError(this.errors.terminate());
                                return;
                            }
                            boolean z5 = switchMapInnerObserver.done;
                            try {
                                objPoll = hVar.poll();
                            } catch (Throwable th2) {
                                kg.a.b(th2);
                                this.errors.addThrowable(th2);
                                e.a(atomicReference, switchMapInnerObserver, null);
                                if (!z3) {
                                    disposeInner();
                                    this.upstream.dispose();
                                    this.done = true;
                                } else {
                                    switchMapInnerObserver.cancel();
                                }
                                z4 = true;
                                objPoll = null;
                            }
                            if (objPoll == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z5 && z) {
                                e.a(atomicReference, switchMapInnerObserver, null);
                            } else if (!z) {
                                rVar.onNext(objPoll);
                            }
                            if (z4) {
                                continue;
                            }
                        }
                        z4 = true;
                        if (z4) {
                            continue;
                        }
                    }
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    public void subscribeActual(r<? super R> rVar) {
        if (ObservableScalarXMap.b(((ug.a) this).a, rVar, this.b)) {
            return;
        }
        ((ug.a) this).a.subscribe(new SwitchMapObserver(rVar, this.b, this.c, this.d));
    }

    public ObservableSwitchMap(p<T> pVar, o<? super T, ? extends p<? extends R>> oVar, int i, boolean z) {
        super(pVar);
        this.b = oVar;
        this.c = i;
        this.d = z;
    }
}
