package kotlinx.coroutines.flow;

import ih.s;
import ki.b;
import ki.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oh.d;
import vh.p;
import wh.n;

/* JADX INFO: compiled from: Transform.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class FlowKt__TransformKt {
    public static final <T> b<T> a(final b<? extends T> bVar) {
        return new b<T>() { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements c {
                public final /* synthetic */ c a;

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {223}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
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
                    this.a = cVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                public final Object emit(T t, mh.c<? super s> cVar) {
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
                    Object obj = anonymousClass1.result;
                    Object objF = nh.a.f();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        kotlin.c.b(obj);
                        c cVar2 = this.a;
                        if (t != null) {
                            anonymousClass1.label = 1;
                            if (cVar2.emit(t, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.c.b(obj);
                    }
                    return s.a;
                }
            }

            public Object collect(c cVar, mh.c cVar2) {
                Object objCollect = bVar.collect(new AnonymousClass2(cVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        };
    }

    public static final <T> b<T> b(final b<? extends T> bVar, final p<? super T, ? super mh.c<? super s>, ? extends Object> pVar) {
        return new b<T>() { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements c {
                public final /* synthetic */ c a;
                public final /* synthetic */ p b;

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @d(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {223, 224}, m = "emit")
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

                public AnonymousClass2(c cVar, p pVar) {
                    this.a = cVar;
                    this.b = pVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                public final Object emit(T t, mh.c<? super s> cVar) {
                    AnonymousClass1 anonymousClass1;
                    Object obj;
                    c cVar2;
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
                    if (i2 != 0) {
                        if (i2 == 1) {
                            cVar2 = (c) anonymousClass1.L$1;
                            obj = anonymousClass1.L$0;
                            kotlin.c.b(obj2);
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.c.b(obj2);
                        }
                        return s.a;
                    }
                    kotlin.c.b(obj2);
                    c cVar3 = this.a;
                    p pVar = this.b;
                    anonymousClass1.L$0 = t;
                    anonymousClass1.L$1 = cVar3;
                    anonymousClass1.label = 1;
                    n.c(6);
                    Object objInvoke = pVar.invoke(t, anonymousClass1);
                    n.c(7);
                    if (objInvoke == objF) {
                        return objF;
                    }
                    obj = t;
                    cVar2 = cVar3;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (cVar2.emit(obj, anonymousClass1) == objF) {
                        return objF;
                    }
                    return s.a;
                }
            }

            public Object collect(c cVar, mh.c cVar2) {
                Object objCollect = bVar.collect(new AnonymousClass2(cVar, pVar), cVar2);
                return objCollect == nh.a.f() ? objCollect : s.a;
            }
        };
    }
}
