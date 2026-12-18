package kotlinx.coroutines.selects;

import hi.o0;
import ih.s;
import pi.c;
import pi.d;
import pi.h;
import vh.q;
import wh.p;
import wh.w;

/* JADX INFO: compiled from: OnTimeout.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class OnTimeout {
    public final long a;

    /* JADX INFO: compiled from: Runnable.kt */
    public static final class a implements Runnable {
        public final /* synthetic */ h a;
        public final /* synthetic */ OnTimeout b;

        public a(h hVar, OnTimeout onTimeout) {
            this.a = hVar;
            this.b = onTimeout;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.f(this.b, s.a);
        }
    }

    public final c b() {
        OnTimeout$selectClause$1 onTimeout$selectClause$1 = OnTimeout$selectClause$1.INSTANCE;
        p.e(onTimeout$selectClause$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        return new d(this, (q) w.d(onTimeout$selectClause$1, 3), null, 4, null);
    }

    public final void c(h<?> hVar, Object obj) {
        if (this.a <= 0) {
            hVar.d(s.a);
            return;
        }
        a aVar = new a(hVar, this);
        p.e(hVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        kotlin.coroutines.d context = hVar.getContext();
        hVar.a(o0.c(context).o(this.a, aVar, context));
    }

    public OnTimeout(long j2) {
        this.a = j2;
    }
}
