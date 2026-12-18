package com.unity3d.ads.core.domain;

import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.repository.SessionRepository;
import hi.i0;
import ih.s;
import ki.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.TimeoutKt;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: CommonAwaitInitialization.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class CommonAwaitInitialization implements AwaitInitialization {
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: CommonAwaitInitialization.kt */
    @d(c = "com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2", f = "CommonAwaitInitialization.kt", l = {LimitedConcurrentHashMap.a}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super InitializationState>, Object> {
        public int label;

        public AnonymousClass2(c<? super AnonymousClass2> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return CommonAwaitInitialization.this.new AnonymousClass2(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super InitializationState> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                final b observeInitializationState = CommonAwaitInitialization.this.sessionRepository.getObserveInitializationState();
                b<InitializationState> bVar = new b<InitializationState>() { // from class: com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    public static final class AnonymousClass2<T> implements ki.c {
                        public final /* synthetic */ ki.c $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @d(c = "com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2$invokeSuspend$$inlined$filter$1$2", f = "CommonAwaitInitialization.kt", l = {223}, m = "emit")
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            public Object L$0;
                            public Object L$1;
                            public int label;
                            public /* synthetic */ Object result;

                            public AnonymousClass1(c cVar) {
                                super(cVar);
                            }

                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(ki.c cVar) {
                            this.$this_unsafeFlow = cVar;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                        public final Object emit(Object obj, c cVar) {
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
                            Object objF = nh.a.f();
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                kotlin.c.b(obj2);
                                ki.c cVar2 = this.$this_unsafeFlow;
                                InitializationState initializationState = (InitializationState) obj;
                                if (initializationState == InitializationState.INITIALIZED || initializationState == InitializationState.FAILED) {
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

                    public Object collect(ki.c cVar, c cVar2) {
                        Object objCollect = observeInitializationState.collect(new AnonymousClass2(cVar), cVar2);
                        return objCollect == nh.a.f() ? objCollect : s.a;
                    }
                };
                this.label = 1;
                obj = ki.d.r(bVar, this);
                if (obj == objF) {
                    return objF;
                }
            }
            return obj;
        }
    }

    public CommonAwaitInitialization(SessionRepository sessionRepository) {
        wh.p.g(sessionRepository, "sessionRepository");
        this.sessionRepository = sessionRepository;
    }

    public Object invoke(long j, c<? super InitializationState> cVar) {
        return TimeoutKt.d(j, new AnonymousClass2(null), cVar);
    }
}
