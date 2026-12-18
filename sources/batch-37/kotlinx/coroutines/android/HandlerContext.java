package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import ci.i;
import hi.a2;
import hi.n;
import hi.p1;
import hi.u0;
import hi.w0;
import ih.s;
import ii.c;
import ii.d;
import java.util.concurrent.CancellationException;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class HandlerContext extends d {
    private volatile HandlerContext _immediate;
    public final Handler a;
    public final String b;
    public final boolean c;
    public final HandlerContext d;

    /* JADX INFO: compiled from: Runnable.kt */
    public static final class a implements Runnable {
        public final /* synthetic */ n a;
        public final /* synthetic */ HandlerContext b;

        public a(n nVar, HandlerContext handlerContext) {
            this.a = nVar;
            this.b = handlerContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.I(this.b, s.a);
        }
    }

    public HandlerContext(Handler handler, String str, boolean z) {
        super(null);
        this.a = handler;
        this.b = str;
        this.c = z;
        this._immediate = z ? this : null;
        HandlerContext handlerContext = this._immediate;
        if (handlerContext == null) {
            handlerContext = new HandlerContext(handler, str, true);
            this._immediate = handlerContext;
        }
        this.d = handlerContext;
    }

    public static final void A(HandlerContext handlerContext, Runnable runnable) {
        handlerContext.a.removeCallbacks(runnable);
    }

    public void dispatch(kotlin.coroutines.d dVar, Runnable runnable) {
        if (this.a.post(runnable)) {
            return;
        }
        y(dVar, runnable);
    }

    public boolean equals(Object obj) {
        return (obj instanceof HandlerContext) && ((HandlerContext) obj).a == this.a;
    }

    public int hashCode() {
        return System.identityHashCode(this.a);
    }

    public boolean isDispatchNeeded(kotlin.coroutines.d dVar) {
        return (this.c && p.b(Looper.myLooper(), this.a.getLooper())) ? false : true;
    }

    public w0 o(long j, Runnable runnable, kotlin.coroutines.d dVar) {
        if (this.a.postDelayed(runnable, i.e(j, 4611686018427387903L))) {
            return new c(this, runnable);
        }
        y(dVar, runnable);
        return a2.a;
    }

    public void p(long j, n<? super s> nVar) {
        final a aVar = new a(nVar, this);
        if (this.a.postDelayed(aVar, i.e(j, 4611686018427387903L))) {
            nVar.z(new l<Throwable, s>() { // from class: kotlinx.coroutines.android.HandlerContext$scheduleResumeAfterDelay$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return s.a;
                }

                public final void invoke(Throwable th2) {
                    this.this$0.a.removeCallbacks(aVar);
                }
            });
        } else {
            y(nVar.getContext(), aVar);
        }
    }

    public final void y(kotlin.coroutines.d dVar, Runnable runnable) {
        p1.c(dVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        u0.b().dispatch(dVar, runnable);
    }

    /* JADX INFO: renamed from: z, reason: from bridge method before code generation */
    public HandlerContext r() {
        return this.d;
    }

    public String toString() {
        String strV = v();
        if (strV == null) {
            String string = this.b;
            if (string == null) {
                string = this.a.toString();
            }
            if (this.c) {
                return string + ".immediate";
            }
            return string;
        }
        return strV;
    }

    public /* synthetic */ HandlerContext(Handler handler, String str, int i, wh.i iVar) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public HandlerContext(Handler handler, String str) {
        this(handler, str, false);
    }
}
