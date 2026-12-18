package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.domain.AndroidGetLifecycleFlow;
import com.unity3d.ads.core.domain.LifecycleEvent;
import com.unity3d.services.core.log.DeviceLog;
import hi.j0;
import ih.s;
import ki.b;
import ki.c;
import ki.l;
import ki.m;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import nh.a;
import oh.d;
import wh.p;

/* JADX INFO: compiled from: FocusRepository.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class FocusRepository {
    private final l<FocusState> focusState;

    public FocusRepository(AndroidGetLifecycleFlow androidGetLifecycleFlow, CoroutineDispatcher coroutineDispatcher) {
        l<FocusState> lVarB;
        p.g(androidGetLifecycleFlow, "getLifecycleFlow");
        p.g(coroutineDispatcher, "defaultDispatcher");
        try {
            final b bVarInvoke = androidGetLifecycleFlow.invoke();
            final b<LifecycleEvent> bVar = new b<LifecycleEvent>() { // from class: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$filter$1

                /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$filter$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                public static final class AnonymousClass2<T> implements c {
                    public final /* synthetic */ c $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$filter$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @d(c = "com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$filter$1$2", f = "FocusRepository.kt", l = {223}, m = "emit")
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        public Object L$0;
                        public Object L$1;
                        public int label;
                        public /* synthetic */ Object result;

                        public AnonymousClass1(mh.c cVar) {
                            super(cVar);
                        }

                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(c cVar) {
                        this.$this_unsafeFlow = cVar;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                    public final Object emit(Object obj, mh.c cVar) {
                        AnonymousClass1 anonymousClass1;
                        if (cVar instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) cVar;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(cVar);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object objF = a.f();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            kotlin.c.b(obj2);
                            c cVar2 = this.$this_unsafeFlow;
                            LifecycleEvent lifecycleEvent = (LifecycleEvent) obj;
                            if ((lifecycleEvent instanceof LifecycleEvent.Paused) || (lifecycleEvent instanceof LifecycleEvent.Resumed)) {
                                anonymousClass1.label = 1;
                                if (cVar2.emit(obj, anonymousClass1) == objF) {
                                    return objF;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.c.b(obj2);
                        }
                        return s.a;
                    }
                }

                public Object collect(c cVar, mh.c cVar2) {
                    Object objCollect = bVarInvoke.collect(new AnonymousClass2(cVar), cVar2);
                    return objCollect == a.f() ? objCollect : s.a;
                }
            };
            lVarB = ki.d.C(new b<FocusState>() { // from class: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$map$1

                /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                public static final class AnonymousClass2<T> implements c {
                    public final /* synthetic */ c $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$map$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @d(c = "com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$map$1$2", f = "FocusRepository.kt", l = {223}, m = "emit")
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        public Object L$0;
                        public int label;
                        public /* synthetic */ Object result;

                        public AnonymousClass1(mh.c cVar) {
                            super(cVar);
                        }

                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(c cVar) {
                        this.$this_unsafeFlow = cVar;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                    public final Object emit(Object obj, mh.c cVar) {
                        AnonymousClass1 anonymousClass1;
                        if (cVar instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) cVar;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(cVar);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(cVar);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object objF = a.f();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            kotlin.c.b(obj2);
                            c cVar2 = this.$this_unsafeFlow;
                            LifecycleEvent lifecycleEvent = (LifecycleEvent) obj;
                            Object focused = lifecycleEvent instanceof LifecycleEvent.Resumed ? new FocusState.Focused(lifecycleEvent.getActivity()) : new FocusState.Unfocused(lifecycleEvent.getActivity());
                            anonymousClass1.label = 1;
                            if (cVar2.emit(focused, anonymousClass1) == objF) {
                                return objF;
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.c.b(obj2);
                        }
                        return s.a;
                    }
                }

                public Object collect(c cVar, mh.c cVar2) {
                    Object objCollect = bVar.collect(new AnonymousClass2(cVar), cVar2);
                    return objCollect == a.f() ? objCollect : s.a;
                }
            }, j0.a(coroutineDispatcher), kotlinx.coroutines.flow.a.a.a(), 1);
        } catch (Exception e2) {
            DeviceLog.error("Could not subscribe to lifecycle flow", new Object[]{e2});
            lVarB = m.b(0, 0, null, 7, null);
        }
        this.focusState = lVarB;
    }

    public final l<FocusState> getFocusState() {
        return this.focusState;
    }
}
