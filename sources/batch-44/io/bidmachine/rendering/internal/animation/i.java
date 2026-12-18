package io.bidmachine.rendering.internal.animation;

import android.view.View;
import android.view.ViewGroup;
import hi.i0;
import ih.s;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.util.ViewUtilsKt;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import vh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class i implements io.bidmachine.rendering.internal.animation.b {
    private final i0 a;
    private final io.bidmachine.rendering.internal.h b;
    private final Map c;

    public static final class a extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ io.bidmachine.rendering.internal.c c;
        public final /* synthetic */ i d;
        public final /* synthetic */ boolean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(mh.c cVar, io.bidmachine.rendering.internal.c cVar2, i iVar, boolean z) {
            super(2, cVar);
            this.c = cVar2;
            this.d = iVar;
            this.e = z;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((a) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            a aVar = new a(cVar, this.c, this.d, this.e);
            aVar.b = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            View viewK = this.c.k();
            if (viewK != null) {
                this.d.a(viewK, io.bidmachine.rendering.internal.animation.d.a(this.c.h(), this.e));
            }
            return s.a;
        }
    }

    public static final class b extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ io.bidmachine.rendering.internal.d c;
        public final /* synthetic */ i d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(mh.c cVar, io.bidmachine.rendering.internal.d dVar, i iVar) {
            super(2, cVar);
            this.c = dVar;
            this.d = iVar;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((b) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            b bVar = new b(cVar, this.c, this.d);
            bVar.b = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            ViewGroup viewGroupC = this.c.c();
            if (viewGroupC != null) {
                this.d.a(viewGroupC, io.bidmachine.rendering.internal.animation.d.a(this.c.b()));
            }
            return s.a;
        }
    }

    public static final class c extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ i c;
        public final /* synthetic */ View d;
        public final /* synthetic */ io.bidmachine.rendering.internal.animation.a e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(mh.c cVar, i iVar, View view, io.bidmachine.rendering.internal.animation.a aVar) {
            super(2, cVar);
            this.c = iVar;
            this.d = view;
            this.e = aVar;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((c) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            c cVar2 = new c(cVar, this.c, this.d, this.e);
            cVar2.b = obj;
            return cVar2;
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            this.c.c.put(oh.a.c(this.d.getId()), this.e);
            return s.a;
        }
    }

    public static final class d extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ io.bidmachine.rendering.internal.c c;
        public final /* synthetic */ i d;
        public final /* synthetic */ AnimationEventType e;
        public final /* synthetic */ Runnable f;
        public final /* synthetic */ Runnable g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(mh.c cVar, io.bidmachine.rendering.internal.c cVar2, i iVar, AnimationEventType animationEventType, Runnable runnable, Runnable runnable2) {
            super(2, cVar);
            this.c = cVar2;
            this.d = iVar;
            this.e = animationEventType;
            this.f = runnable;
            this.g = runnable2;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((d) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            d dVar = new d(cVar, this.c, this.d, this.e, this.f, this.g);
            dVar.b = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            View viewK = this.c.k();
            if (viewK != null) {
                this.d.a(viewK, this.e, this.c.j(), this.f, this.g);
            }
            return s.a;
        }
    }

    public static final class e extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ io.bidmachine.rendering.internal.d c;
        public final /* synthetic */ i d;
        public final /* synthetic */ AnimationEventType e;
        public final /* synthetic */ Runnable f;
        public final /* synthetic */ Runnable g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(mh.c cVar, io.bidmachine.rendering.internal.d dVar, i iVar, AnimationEventType animationEventType, Runnable runnable, Runnable runnable2) {
            super(2, cVar);
            this.c = dVar;
            this.d = iVar;
            this.e = animationEventType;
            this.f = runnable;
            this.g = runnable2;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((e) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            e eVar = new e(cVar, this.c, this.d, this.e, this.f, this.g);
            eVar.b = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            ViewGroup viewGroupC = this.c.c();
            if (viewGroupC != null) {
                this.d.a(viewGroupC, this.e, true, this.f, this.g);
            }
            return s.a;
        }
    }

    public static final class f extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ i c;
        public final /* synthetic */ View d;
        public final /* synthetic */ Runnable e;
        public final /* synthetic */ Runnable f;
        public final /* synthetic */ boolean g;
        public final /* synthetic */ AnimationEventType h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(mh.c cVar, i iVar, View view, Runnable runnable, Runnable runnable2, boolean z, AnimationEventType animationEventType) {
            super(2, cVar);
            this.c = iVar;
            this.d = view;
            this.e = runnable;
            this.f = runnable2;
            this.g = z;
            this.h = animationEventType;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((f) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            f fVar = new f(cVar, this.c, this.d, this.e, this.f, this.g, this.h);
            fVar.b = obj;
            return fVar;
        }

        public final Object invokeSuspend(Object obj) {
            io.bidmachine.rendering.internal.animation.a aVar;
            Object objF = nh.a.f();
            int i = this.a;
            if (i == 0) {
                kotlin.c.b(obj);
                io.bidmachine.rendering.internal.animation.a aVar2 = (io.bidmachine.rendering.internal.animation.a) this.c.c.get(oh.a.c(this.d.getId()));
                if (aVar2 == null) {
                    Runnable runnable = this.e;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = this.f;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                } else {
                    if (this.g) {
                        View view = this.d;
                        this.b = aVar2;
                        this.a = 1;
                        if (ViewUtilsKt.awaitLayout(view, this) == objF) {
                            return objF;
                        }
                    }
                    aVar = aVar2;
                }
                return s.a;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (io.bidmachine.rendering.internal.animation.a) this.b;
            kotlin.c.b(obj);
            aVar.a(this.d, this.h);
            aVar.a(this.d, this.h, this.e, this.f);
            return s.a;
        }
    }

    public static final class g extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ io.bidmachine.rendering.internal.c c;
        public final /* synthetic */ i d;
        public final /* synthetic */ AnimationEventType e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(mh.c cVar, io.bidmachine.rendering.internal.c cVar2, i iVar, AnimationEventType animationEventType) {
            super(2, cVar);
            this.c = cVar2;
            this.d = iVar;
            this.e = animationEventType;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((g) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            g gVar = new g(cVar, this.c, this.d, this.e);
            gVar.b = obj;
            return gVar;
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            View viewK = this.c.k();
            if (viewK != null) {
                this.d.a(viewK, this.e, this.c.j());
            }
            return s.a;
        }
    }

    public static final class h extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ io.bidmachine.rendering.internal.d c;
        public final /* synthetic */ i d;
        public final /* synthetic */ AnimationEventType e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(mh.c cVar, io.bidmachine.rendering.internal.d dVar, i iVar, AnimationEventType animationEventType) {
            super(2, cVar);
            this.c = dVar;
            this.d = iVar;
            this.e = animationEventType;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((h) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            h hVar = new h(cVar, this.c, this.d, this.e);
            hVar.b = obj;
            return hVar;
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            ViewGroup viewGroupC = this.c.c();
            if (viewGroupC != null) {
                this.d.a(viewGroupC, this.e, true);
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.animation.i$i, reason: collision with other inner class name */
    public static final class C0001i extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ i c;
        public final /* synthetic */ View d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ AnimationEventType f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0001i(mh.c cVar, i iVar, View view, boolean z, AnimationEventType animationEventType) {
            super(2, cVar);
            this.c = iVar;
            this.d = view;
            this.e = z;
            this.f = animationEventType;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((C0001i) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            C0001i c0001i = new C0001i(cVar, this.c, this.d, this.e, this.f);
            c0001i.b = obj;
            return c0001i;
        }

        public final Object invokeSuspend(Object obj) {
            io.bidmachine.rendering.internal.animation.a aVar;
            Object objF = nh.a.f();
            int i = this.a;
            if (i == 0) {
                kotlin.c.b(obj);
                io.bidmachine.rendering.internal.animation.a aVar2 = (io.bidmachine.rendering.internal.animation.a) this.c.c.get(oh.a.c(this.d.getId()));
                if (aVar2 != null) {
                    if (this.e) {
                        View view = this.d;
                        this.b = aVar2;
                        this.a = 1;
                        if (ViewUtilsKt.awaitLayout(view, this) == objF) {
                            return objF;
                        }
                    }
                    aVar = aVar2;
                }
                return s.a;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (io.bidmachine.rendering.internal.animation.a) this.b;
            kotlin.c.b(obj);
            aVar.a(this.d, this.f);
            return s.a;
        }
    }

    public static final class j extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ io.bidmachine.rendering.internal.c c;
        public final /* synthetic */ i d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(mh.c cVar, io.bidmachine.rendering.internal.c cVar2, i iVar) {
            super(2, cVar);
            this.c = cVar2;
            this.d = iVar;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((j) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            j jVar = new j(cVar, this.c, this.d);
            jVar.b = obj;
            return jVar;
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            View viewK = this.c.k();
            if (viewK != null) {
                this.d.a(viewK);
            }
            return s.a;
        }
    }

    public static final class k extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ io.bidmachine.rendering.internal.d c;
        public final /* synthetic */ i d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(mh.c cVar, io.bidmachine.rendering.internal.d dVar, i iVar) {
            super(2, cVar);
            this.c = dVar;
            this.d = iVar;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((k) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            k kVar = new k(cVar, this.c, this.d);
            kVar.b = obj;
            return kVar;
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            ViewGroup viewGroupC = this.c.c();
            if (viewGroupC != null) {
                this.d.a(viewGroupC);
            }
            return s.a;
        }
    }

    public static final class l extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ i c;
        public final /* synthetic */ View d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(mh.c cVar, i iVar, View view) {
            super(2, cVar);
            this.c = iVar;
            this.d = view;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((l) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            l lVar = new l(cVar, this.c, this.d);
            lVar.b = obj;
            return lVar;
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            io.bidmachine.rendering.internal.animation.a aVar = (io.bidmachine.rendering.internal.animation.a) this.c.c.remove(oh.a.c(this.d.getId()));
            if (aVar != null) {
                aVar.a();
            }
            return s.a;
        }
    }

    public static final class m extends SuspendLambda implements p {
        public int a;
        private /* synthetic */ Object b;
        public final /* synthetic */ i c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(mh.c cVar, i iVar) {
            super(2, cVar);
            this.c = iVar;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((m) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            m mVar = new m(cVar, this.c);
            mVar.b = obj;
            return mVar;
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            Iterator it = this.c.c.entrySet().iterator();
            while (it.hasNext()) {
                ((io.bidmachine.rendering.internal.animation.a) ((Map.Entry) it.next()).getValue()).a();
            }
            this.c.c.clear();
            return s.a;
        }
    }

    public i(i0 i0Var, io.bidmachine.rendering.internal.h hVar) {
        wh.p.g(i0Var, "coroutineScope");
        wh.p.g(hVar, "coroutineDispatchers");
        this.a = i0Var;
        this.b = hVar;
        this.c = new ConcurrentHashMap();
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void b(io.bidmachine.rendering.internal.d dVar) {
        wh.p.g(dVar, "adPhase");
        hi.h.d(this.a, this.b.d(), null, new b(null, dVar, this), 2, null);
    }

    public void a(View view, io.bidmachine.rendering.internal.animation.a aVar) {
        wh.p.g(view, "view");
        wh.p.g(aVar, "animation");
        hi.h.d(this.a, this.b.d(), null, new c(null, this, view, aVar), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.c cVar, boolean z) {
        wh.p.g(cVar, "adElement");
        hi.h.d(this.a, this.b.d(), null, new a(null, cVar, this, z), 2, null);
    }

    public void a(View view, AnimationEventType animationEventType, boolean z, Runnable runnable, Runnable runnable2) {
        wh.p.g(view, "view");
        wh.p.g(animationEventType, "eventType");
        hi.h.d(this.a, this.b.d(), null, new f(null, this, view, runnable, runnable2, z, animationEventType), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.c cVar, AnimationEventType animationEventType, Runnable runnable, Runnable runnable2) {
        wh.p.g(cVar, "adElement");
        wh.p.g(animationEventType, "eventType");
        hi.h.d(this.a, this.b.d(), null, new d(null, cVar, this, animationEventType, runnable, runnable2), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.d dVar, AnimationEventType animationEventType, Runnable runnable, Runnable runnable2) {
        wh.p.g(dVar, "adPhase");
        wh.p.g(animationEventType, "eventType");
        hi.h.d(this.a, this.b.d(), null, new e(null, dVar, this, animationEventType, runnable, runnable2), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public boolean a(int i) {
        io.bidmachine.rendering.internal.animation.a aVar = (io.bidmachine.rendering.internal.animation.a) this.c.get(Integer.valueOf(i));
        return aVar != null && aVar.b();
    }

    public void a(View view, AnimationEventType animationEventType, boolean z) {
        wh.p.g(view, "view");
        wh.p.g(animationEventType, "eventType");
        hi.h.d(this.a, this.b.d(), null, new C0001i(null, this, view, z, animationEventType), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.c cVar, AnimationEventType animationEventType) {
        wh.p.g(cVar, "adElement");
        wh.p.g(animationEventType, "eventType");
        hi.h.d(this.a, this.b.d(), null, new g(null, cVar, this, animationEventType), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.d dVar, AnimationEventType animationEventType) {
        wh.p.g(dVar, "adPhase");
        wh.p.g(animationEventType, "eventType");
        hi.h.d(this.a, this.b.d(), null, new h(null, dVar, this, animationEventType), 2, null);
    }

    public void a(View view) {
        wh.p.g(view, "view");
        hi.h.d(this.a, this.b.d(), null, new l(null, this, view), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.c cVar) {
        wh.p.g(cVar, "adElement");
        hi.h.d(this.a, this.b.d(), null, new j(null, cVar, this), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a(io.bidmachine.rendering.internal.d dVar) {
        wh.p.g(dVar, "adPhase");
        hi.h.d(this.a, this.b.d(), null, new k(null, dVar, this), 2, null);
    }

    @Override // io.bidmachine.rendering.internal.animation.b
    public void a() {
        hi.h.d(this.a, this.b.d(), null, new m(null, this), 2, null);
    }
}
