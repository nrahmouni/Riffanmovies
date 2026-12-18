package io.bidmachine.internal;

import hi.h;
import hi.i0;
import hi.i2;
import hi.j0;
import hi.u0;
import ih.f;
import ih.s;
import io.bidmachine.core.Logger;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: KotlinEngine.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class KotlinEngine {
    public static final KotlinEngine INSTANCE = new KotlinEngine();
    private static final i0 scope = j0.a(i2.b(null, 1, null).plus(u0.a()));

    private KotlinEngine() {
    }

    /* JADX INFO: renamed from: io.bidmachine.internal.KotlinEngine$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: KotlinEngine.kt */
    @d(c = "io.bidmachine.internal.KotlinEngine$init$1", f = "KotlinEngine.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public int label;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(cVar);
        }

        @Override // vh.p
        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                Logger.d("BidMachine", "Kotlin runtime version is " + f.f);
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static final void init() {
        Logger.d("BidMachine", "Init Kt");
        h.d(scope, null, null, new AnonymousClass1(null), 3, null);
    }
}
