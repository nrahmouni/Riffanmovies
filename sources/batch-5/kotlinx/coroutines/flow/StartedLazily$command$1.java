package kotlinx.coroutines.flow;

import ih.s;
import ki.c;
import ki.q;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@d(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", l = {155}, m = "invokeSuspend")
public final class StartedLazily$command$1 extends SuspendLambda implements p<c<? super SharingCommand>, mh.c<? super s>, Object> {
    public final /* synthetic */ q<Integer> $subscriptionCount;
    private /* synthetic */ Object L$0;
    public int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.StartedLazily$command$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SharingStarted.kt */
    public static final class AnonymousClass1<T> implements c {
        public final /* synthetic */ Ref.BooleanRef a;
        public final /* synthetic */ c<SharingCommand> b;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Ref.BooleanRef booleanRef, c<? super SharingCommand> cVar) {
            this.a = booleanRef;
            this.b = cVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013 */
        public final Object d(int i, mh.c<? super s> cVar) {
            StartedLazily$command$1$1$emit$1 startedLazily$command$1$1$emit$1;
            if (cVar instanceof StartedLazily$command$1$1$emit$1) {
                startedLazily$command$1$1$emit$1 = (StartedLazily$command$1$1$emit$1) cVar;
                int i2 = startedLazily$command$1$1$emit$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    startedLazily$command$1$1$emit$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, cVar);
                }
            } else {
                startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, cVar);
            }
            Object obj = startedLazily$command$1$1$emit$1.result;
            Object objF = nh.a.f();
            int i3 = startedLazily$command$1$1$emit$1.label;
            if (i3 == 0) {
                kotlin.c.b(obj);
                if (i > 0) {
                    Ref.BooleanRef booleanRef = this.a;
                    if (!booleanRef.element) {
                        booleanRef.element = true;
                        c<SharingCommand> cVar2 = this.b;
                        SharingCommand sharingCommand = SharingCommand.START;
                        startedLazily$command$1$1$emit$1.label = 1;
                        if (cVar2.emit(sharingCommand, startedLazily$command$1$1$emit$1) == objF) {
                            return objF;
                        }
                    }
                }
                return s.a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            return s.a;
        }

        public /* bridge */ /* synthetic */ Object emit(Object obj, mh.c cVar) {
            return d(((Number) obj).intValue(), cVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartedLazily$command$1(q<Integer> qVar, mh.c<? super StartedLazily$command$1> cVar) {
        super(2, cVar);
        this.$subscriptionCount = qVar;
    }

    public final mh.c<s> create(Object obj, mh.c<?> cVar) {
        StartedLazily$command$1 startedLazily$command$1 = new StartedLazily$command$1(this.$subscriptionCount, cVar);
        startedLazily$command$1.L$0 = obj;
        return startedLazily$command$1;
    }

    public final Object invoke(c<? super SharingCommand> cVar, mh.c<? super s> cVar2) {
        return ((StartedLazily$command$1) create(cVar, cVar2)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
        } else {
            kotlin.c.b(obj);
            c cVar = (c) this.L$0;
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            q<Integer> qVar = this.$subscriptionCount;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(booleanRef, cVar);
            this.label = 1;
            if (qVar.collect(anonymousClass1, this) == objF) {
                return objF;
            }
        }
        throw new KotlinNothingValueException();
    }
}
