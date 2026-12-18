package com.unity3d.ads.adplayer;

import hi.h;
import hi.i0;
import hi.j0;
import hi.m0;
import hi.w;
import hi.y;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.l;
import vh.p;

/* JADX INFO: compiled from: Invocation.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Invocation {
    private final w<s> _isHandled;
    private final w<Object> completableDeferred;
    private final String location;
    private final Object[] parameters;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.Invocation$handle$2, reason: invalid class name */
    /* JADX INFO: compiled from: Invocation.kt */
    @d(c = "com.unity3d.ads.adplayer.Invocation$handle$2", f = "Invocation.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements l<c<? super s>, Object> {
        public int label;

        public AnonymousClass2(c<? super AnonymousClass2> cVar) {
            super(1, cVar);
        }

        public final c<s> create(c<?> cVar) {
            return new AnonymousClass2(cVar);
        }

        public final Object invoke(c<? super s> cVar) {
            return ((AnonymousClass2) create(cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.Invocation$handle$3, reason: invalid class name */
    /* JADX INFO: compiled from: Invocation.kt */
    @d(c = "com.unity3d.ads.adplayer.Invocation$handle$3", f = "Invocation.kt", l = {23}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ l<c<Object>, Object> $handler;
        public int label;
        public final /* synthetic */ Invocation this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(l<? super c<Object>, ? extends Object> lVar, Invocation invocation, c<? super AnonymousClass3> cVar) {
            super(2, cVar);
            this.$handler = lVar;
            this.this$0 = invocation;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass3(this.$handler, this.this$0, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass3) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        kotlin.c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                    l<c<Object>, Object> lVar = this.$handler;
                    this.label = 1;
                    obj = lVar.invoke(this);
                    if (obj == objF) {
                        return objF;
                    }
                }
                this.this$0.completableDeferred.m(obj);
            } catch (Throwable th) {
                this.this$0.completableDeferred.i(th);
            }
            return s.a;
        }
    }

    public Invocation(String str, Object[] objArr) {
        wh.p.g(str, "location");
        wh.p.g(objArr, "parameters");
        this.location = str;
        this.parameters = objArr;
        this._isHandled = y.b(null, 1, null);
        this.completableDeferred = y.b(null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object handle$default(Invocation invocation, l lVar, c cVar, int i, Object obj) {
        if ((i & 1) != 0) {
            lVar = new AnonymousClass2(null);
        }
        return invocation.handle(lVar, cVar);
    }

    public final String getLocation() {
        return this.location;
    }

    public final Object[] getParameters() {
        return this.parameters;
    }

    public final Object getResult(c<Object> cVar) {
        return this.completableDeferred.q(cVar);
    }

    public final Object handle(l<? super c<Object>, ? extends Object> lVar, c<? super s> cVar) {
        w<s> wVar = this._isHandled;
        s sVar = s.a;
        wVar.m(sVar);
        h.d(j0.a(cVar.getContext()), null, null, new AnonymousClass3(lVar, this, null), 3, null);
        return sVar;
    }

    public final m0<s> isHandled() {
        return this._isHandled;
    }
}
