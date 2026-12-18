package kotlinx.coroutines.flow;

import hi.i0;
import ih.s;
import ki.b;
import ki.g;
import ki.m;
import ki.q;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@d(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", l = {214, 218, 219, 225}, m = "invokeSuspend")
public final class FlowKt__ShareKt$launchSharing$1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
    public final /* synthetic */ T $initialValue;
    public final /* synthetic */ g<T> $shared;
    public final /* synthetic */ a $started;
    public final /* synthetic */ b<T> $upstream;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ShareKt$launchSharing$1(a aVar, b<? extends T> bVar, g<T> gVar, T t, c<? super FlowKt__ShareKt$launchSharing$1> cVar) {
        super(2, cVar);
        this.$started = aVar;
        this.$upstream = bVar;
        this.$shared = gVar;
        this.$initialValue = t;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new FlowKt__ShareKt$launchSharing$1(this.$started, this.$upstream, this.$shared, this.$initialValue, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super s> cVar) {
        return ((FlowKt__ShareKt$launchSharing$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Share.kt */
    @d(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<Integer, c<? super Boolean>, Object> {
        public /* synthetic */ int I$0;
        public int label;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(cVar);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        public final Object invoke(int i, c<? super Boolean> cVar) {
            return ((AnonymousClass1) create(Integer.valueOf(i), cVar)).invokeSuspend(s.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), (c<? super Boolean>) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            boolean z;
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                if (this.I$0 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                return oh.a.a(z);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: Share.kt */
    @d(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", l = {227}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<SharingCommand, c<? super s>, Object> {
        public final /* synthetic */ T $initialValue;
        public final /* synthetic */ g<T> $shared;
        public final /* synthetic */ b<T> $upstream;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2$a */
        /* JADX INFO: compiled from: Share.kt */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SharingCommand.values().length];
                try {
                    iArr[SharingCommand.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SharingCommand.STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SharingCommand.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(b<? extends T> bVar, g<T> gVar, T t, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$upstream = bVar;
            this.$shared = gVar;
            this.$initialValue = t;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$upstream, this.$shared, this.$initialValue, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(SharingCommand sharingCommand, c<? super s> cVar) {
            return ((AnonymousClass2) create(sharingCommand, cVar)).invokeSuspend(s.a);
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
                int i2 = a.$EnumSwitchMapping$0[((SharingCommand) this.L$0).ordinal()];
                if (i2 != 1) {
                    if (i2 == 3) {
                        Object obj2 = this.$initialValue;
                        if (obj2 == m.a) {
                            this.$shared.b();
                        } else {
                            this.$shared.c(obj2);
                        }
                    }
                } else {
                    b<T> bVar = this.$upstream;
                    ki.c cVar = this.$shared;
                    this.label = 1;
                    if (bVar.collect(cVar, this) == objF) {
                        return objF;
                    }
                }
            }
            return s.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068 */
    public final Object invokeSuspend(Object obj) {
        b<T> bVar;
        ki.c cVar;
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                    bVar = this.$upstream;
                    cVar = this.$shared;
                    this.label = 3;
                    if (bVar.collect(cVar, this) == objF) {
                        return objF;
                    }
                }
            }
            kotlin.c.b(obj);
        } else {
            kotlin.c.b(obj);
            a aVar = this.$started;
            a.a aVar2 = a.a;
            if (aVar == aVar2.a()) {
                b<T> bVar2 = this.$upstream;
                ki.c cVar2 = this.$shared;
                this.label = 1;
                if (bVar2.collect(cVar2, this) == objF) {
                    return objF;
                }
            } else if (this.$started == aVar2.b()) {
                q qVarE = this.$shared.e();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                this.label = 2;
                if (ki.d.s(qVarE, anonymousClass1, this) == objF) {
                    return objF;
                }
                bVar = this.$upstream;
                cVar = this.$shared;
                this.label = 3;
                if (bVar.collect(cVar, this) == objF) {
                    return objF;
                }
            } else {
                b bVarL = ki.d.l(this.$started.a(this.$shared.e()));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$upstream, this.$shared, this.$initialValue, null);
                this.label = 4;
                if (ki.d.j(bVarL, anonymousClass2, this) == objF) {
                    return objF;
                }
            }
        }
        return s.a;
    }
}
