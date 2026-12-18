package io.bidmachine.rendering.internal.controller;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import fi.b0;
import hi.i0;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.rendering.internal.v;
import io.bidmachine.rendering.internal.w;
import io.bidmachine.rendering.internal.x;
import io.bidmachine.rendering.internal.y;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.BrokenCreativeDetectorParams;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.MethodParams;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.NetworkRequest;
import io.bidmachine.rendering.utils.Tag;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.rendering.utils.UrlHandler;
import io.bidmachine.rendering.utils.VisibilityChanger;
import io.bidmachine.util.taskmanager.TaskManager;
import io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class h implements io.bidmachine.rendering.internal.controller.e {
    public static final d s = new d(null);
    private final Tag a;
    private final io.bidmachine.rendering.internal.state.c b;
    private final io.bidmachine.rendering.internal.controller.f c;
    private final io.bidmachine.rendering.internal.animation.b d;
    private final Context e;
    private final io.bidmachine.rendering.internal.repository.a f;
    private final io.bidmachine.rendering.internal.d g;
    private io.bidmachine.rendering.internal.controller.g h;
    private final io.bidmachine.rendering.internal.event.f i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.detector.brokencreative.b f22j;
    private final ih.h k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ih.h f23l;
    private final TaskManager m;
    private final Map n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List f24o;
    private final List p;
    private final List q;
    private final ih.h r;

    public final class a extends b {
        public a() {
            super();
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b
        public void b(io.bidmachine.rendering.internal.adform.a aVar, Error error) {
            wh.p.g(aVar, "adForm");
            wh.p.g(error, "error");
            super.b(aVar, error);
            h.this.a(error);
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b
        public void c(io.bidmachine.rendering.internal.adform.a aVar, Error error) {
            wh.p.g(aVar, "adForm");
            wh.p.g(error, "error");
            super.c(aVar, error);
            h.this.a(error);
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b
        public void b(io.bidmachine.rendering.internal.adform.a aVar) {
            wh.p.g(aVar, "adForm");
            super.b(aVar);
            if (h.a(h.this, aVar, false, 2, (Object) null)) {
                if (!h.this.n.isEmpty()) {
                    return;
                }
                h.this.r();
            } else {
                c(aVar, new Error("Failed to setup ad element (" + aVar + ')'));
            }
        }
    }

    public abstract class b implements io.bidmachine.rendering.internal.adform.c {
        public b() {
        }

        public void a(io.bidmachine.rendering.internal.adform.a aVar, Error error) {
            wh.p.g(aVar, "adForm");
            wh.p.g(error, "error");
            io.bidmachine.rendering.internal.o.a(h.this.a, "AdsElement (" + aVar + ") - onAdFormFailToShow - " + error, new Object[0]);
        }

        public void b(io.bidmachine.rendering.internal.adform.a aVar, Error error) {
            wh.p.g(aVar, "adForm");
            wh.p.g(error, "error");
            io.bidmachine.rendering.internal.o.a(h.this.a, "AdsElement (" + aVar + ") - onAdFormExpired - " + error, new Object[0]);
        }

        public void c(io.bidmachine.rendering.internal.adform.a aVar, Error error) {
            wh.p.g(aVar, "adForm");
            wh.p.g(error, "error");
            io.bidmachine.rendering.internal.o.a(h.this.a, "AdsElement (" + aVar + ") - onAdFormFailToLoad - " + error, new Object[0]);
            h.this.n.remove(aVar);
        }

        public void a(io.bidmachine.rendering.internal.adform.a aVar) {
            wh.p.g(aVar, "adForm");
            io.bidmachine.rendering.internal.o.b(h.this.a, "AdsElement (" + aVar + ") - onAdFormShown", new Object[0]);
        }

        public void b(io.bidmachine.rendering.internal.adform.a aVar) {
            wh.p.g(aVar, "adForm");
            io.bidmachine.rendering.internal.o.b(h.this.a, "AdsElement (" + aVar + ") - onAdFormLoaded", new Object[0]);
            h.this.n.remove(aVar);
        }
    }

    public final class c implements io.bidmachine.rendering.internal.detector.brokencreative.b {
        public c() {
        }

        public void a(BrokenCreativeEvent brokenCreativeEvent) {
            wh.p.g(brokenCreativeEvent, "brokenCreativeEvent");
            h.this.a(brokenCreativeEvent);
        }
    }

    public final class e extends b {
        public e() {
            super();
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b
        public void b(io.bidmachine.rendering.internal.adform.a aVar, Error error) {
            wh.p.g(aVar, "adForm");
            wh.p.g(error, "error");
            super.b(aVar, error);
            h hVar = h.this;
            hVar.a((io.bidmachine.rendering.internal.c) aVar, hVar.j());
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b
        public void c(io.bidmachine.rendering.internal.adform.a aVar, Error error) {
            wh.p.g(aVar, "adForm");
            wh.p.g(error, "error");
            super.c(aVar, error);
            h hVar = h.this;
            hVar.a((io.bidmachine.rendering.internal.c) aVar, hVar.j());
        }

        @Override // io.bidmachine.rendering.internal.controller.h.b
        public void b(io.bidmachine.rendering.internal.adform.a aVar) {
            wh.p.g(aVar, "adForm");
            super.b(aVar);
            if (!h.this.a(aVar, true)) {
                c(aVar, new Error("Failed to setup ad element (" + aVar + ')'));
            }
            if (!h.this.n.isEmpty()) {
                return;
            }
            h.this.r();
        }
    }

    public final class f implements io.bidmachine.rendering.internal.event.f {
        private final Context a;
        public final /* synthetic */ h b;

        public static final class a implements io.bidmachine.rendering.internal.n {
            public final /* synthetic */ Object a;

            public a(Object obj) {
                this.a = obj;
            }

            public final void onRun() {
                ((io.bidmachine.rendering.internal.g) this.a).b();
            }

            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class b implements io.bidmachine.rendering.internal.n {
            public final /* synthetic */ Object a;

            public b(Object obj) {
                this.a = obj;
            }

            public final void onRun() {
                ((io.bidmachine.rendering.internal.g) this.a).b();
            }

            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class c implements io.bidmachine.rendering.internal.n {
            public final /* synthetic */ Object a;

            public c(Object obj) {
                this.a = obj;
            }

            public final void onRun() {
                ((io.bidmachine.rendering.internal.g) this.a).b();
            }

            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class d implements io.bidmachine.rendering.internal.n {
            public final /* synthetic */ Object a;

            public d(Object obj) {
                this.a = obj;
            }

            public final void onRun() {
                ((io.bidmachine.rendering.internal.g) this.a).b();
            }

            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class e extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ h b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Class e;
            public final /* synthetic */ String f;
            public final /* synthetic */ h g;

            public static final class a implements io.bidmachine.rendering.internal.n {
                public final /* synthetic */ Object a;
                public final /* synthetic */ h b;

                public a(Object obj, h hVar) {
                    this.a = obj;
                    this.b = hVar;
                }

                public final void onRun() {
                    VisibilityChanger visibilityChanger = (VisibilityChanger) this.a;
                    this.b.a(visibilityChanger, false, (Runnable) new C0003f(visibilityChanger));
                }

                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(h hVar, String str, String str2, Class cls, String str3, mh.c cVar, h hVar2) {
                super(2, cVar);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = hVar2;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((e) create(i0Var, cVar)).invokeSuspend(ih.s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return new e(this.b, this.c, this.d, this.e, this.f, cVar, this.g);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g));
                }
                return ih.s.a;
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$f$f, reason: collision with other inner class name */
        public static final class C0003f implements io.bidmachine.rendering.internal.n {
            public final /* synthetic */ VisibilityChanger a;

            public C0003f(VisibilityChanger visibilityChanger) {
                this.a = visibilityChanger;
            }

            public final void onRun() {
                this.a.setVisibility(false);
            }

            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class g extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ h b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Class e;
            public final /* synthetic */ String f;
            public final /* synthetic */ boolean g;

            public static final class a implements io.bidmachine.rendering.internal.n {
                public final /* synthetic */ Object a;
                public final /* synthetic */ boolean b;

                public a(Object obj, boolean z) {
                    this.a = obj;
                    this.b = z;
                }

                public final void onRun() {
                    ((VisibilityChanger) this.a).lockVisibility(this.b);
                }

                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(h hVar, String str, String str2, Class cls, String str3, mh.c cVar, boolean z) {
                super(2, cVar);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = z;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((g) create(i0Var, cVar)).invokeSuspend(ih.s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return new g(this.b, this.c, this.d, this.e, this.f, cVar, this.g);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g));
                }
                return ih.s.a;
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$f$h, reason: collision with other inner class name */
        public static final class C0004h extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ h b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Class e;
            public final /* synthetic */ String f;

            /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$f$h$a */
            public static final class a implements io.bidmachine.rendering.internal.n {
                public final /* synthetic */ Object a;

                public a(Object obj) {
                    this.a = obj;
                }

                public final void onRun() {
                    ((io.bidmachine.rendering.internal.q) this.a).l();
                }

                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0004h(h hVar, String str, String str2, Class cls, String str3, mh.c cVar) {
                super(2, cVar);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((C0004h) create(i0Var, cVar)).invokeSuspend(ih.s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return new C0004h(this.b, this.c, this.d, this.e, this.f, cVar);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB));
                }
                return ih.s.a;
            }
        }

        public static final class i implements io.bidmachine.rendering.internal.m {
            public final /* synthetic */ h a;

            public i(h hVar) {
                this.a = hVar;
            }

            public void a(boolean z) {
                io.bidmachine.rendering.internal.controller.g gVarM = this.a.m();
                if (gVarM != null) {
                    gVarM.c();
                }
            }

            @CallSuper
            public /* bridge */ /* synthetic */ void execute(Object obj) {
                super.execute(obj);
            }

            public /* bridge */ /* synthetic */ boolean executeSafely(Object obj) {
                return super.executeSafely(obj);
            }

            public /* bridge */ /* synthetic */ void onExecute(Object obj) {
                a(((Boolean) obj).booleanValue());
            }

            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }
        }

        public static final class j extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ h b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Class e;
            public final /* synthetic */ String f;
            public final /* synthetic */ long g;
            public final /* synthetic */ long h;
            public final /* synthetic */ float i;

            public static final class a implements io.bidmachine.rendering.internal.n {
                public final /* synthetic */ Object a;
                public final /* synthetic */ long b;
                public final /* synthetic */ long c;
                public final /* synthetic */ float d;

                public a(Object obj, long j2, long j4, float f) {
                    this.a = obj;
                    this.b = j2;
                    this.c = j4;
                    this.d = f;
                }

                public final void onRun() {
                    ((io.bidmachine.rendering.internal.s) this.a).a(this.b, this.c, this.d);
                }

                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(h hVar, String str, String str2, Class cls, String str3, mh.c cVar, long j2, long j4, float f) {
                super(2, cVar);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = j2;
                this.h = j4;
                this.i = f;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((j) create(i0Var, cVar)).invokeSuspend(ih.s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return new j(this.b, this.c, this.d, this.e, this.f, cVar, this.g, this.h, this.i);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g, this.h, this.i));
                }
                return ih.s.a;
            }
        }

        public static final class k extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ h b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Class e;
            public final /* synthetic */ String f;

            public static final class a implements io.bidmachine.rendering.internal.n {
                public final /* synthetic */ Object a;

                public a(Object obj) {
                    this.a = obj;
                }

                public final void onRun() {
                    ((io.bidmachine.rendering.internal.t) this.a).m();
                }

                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(h hVar, String str, String str2, Class cls, String str3, mh.c cVar) {
                super(2, cVar);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((k) create(i0Var, cVar)).invokeSuspend(ih.s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return new k(this.b, this.c, this.d, this.e, this.f, cVar);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB));
                }
                return ih.s.a;
            }
        }

        public static final class l extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ h b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Class e;
            public final /* synthetic */ String f;
            public final /* synthetic */ long g;

            public static final class a implements io.bidmachine.rendering.internal.n {
                public final /* synthetic */ Object a;
                public final /* synthetic */ long b;

                public a(Object obj, long j2) {
                    this.a = obj;
                    this.b = j2;
                }

                public final void onRun() {
                    ((io.bidmachine.rendering.internal.v) this.a).a(this.b);
                }

                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(h hVar, String str, String str2, Class cls, String str3, mh.c cVar, long j2) {
                super(2, cVar);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = j2;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((l) create(i0Var, cVar)).invokeSuspend(ih.s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return new l(this.b, this.c, this.d, this.e, this.f, cVar, this.g);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g));
                }
                return ih.s.a;
            }
        }

        public static final class m extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ h b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Class e;
            public final /* synthetic */ String f;
            public final /* synthetic */ h g;

            public static final class a implements io.bidmachine.rendering.internal.n {
                public final /* synthetic */ Object a;
                public final /* synthetic */ h b;

                public a(Object obj, h hVar) {
                    this.a = obj;
                    this.b = hVar;
                }

                public final void onRun() {
                    VisibilityChanger visibilityChanger = (VisibilityChanger) this.a;
                    this.b.a(visibilityChanger, true, (Runnable) new n(visibilityChanger));
                }

                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(h hVar, String str, String str2, Class cls, String str3, mh.c cVar, h hVar2) {
                super(2, cVar);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = hVar2;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((m) create(i0Var, cVar)).invokeSuspend(ih.s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return new m(this.b, this.c, this.d, this.e, this.f, cVar, this.g);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g));
                }
                return ih.s.a;
            }
        }

        public static final class n implements io.bidmachine.rendering.internal.n {
            public final /* synthetic */ VisibilityChanger a;

            public n(VisibilityChanger visibilityChanger) {
                this.a = visibilityChanger;
            }

            public final void onRun() {
                this.a.setVisibility(true);
            }

            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class o extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ h b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Class e;
            public final /* synthetic */ String f;

            public static final class a implements io.bidmachine.rendering.internal.n {
                public final /* synthetic */ Object a;

                public a(Object obj) {
                    this.a = obj;
                }

                public final void onRun() {
                    ((io.bidmachine.rendering.internal.c) this.a).o();
                }

                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(h hVar, String str, String str2, Class cls, String str3, mh.c cVar) {
                super(2, cVar);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((o) create(i0Var, cVar)).invokeSuspend(ih.s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return new o(this.b, this.c, this.d, this.e, this.f, cVar);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB));
                }
                return ih.s.a;
            }
        }

        public static final class p implements io.bidmachine.rendering.internal.n {
            public final /* synthetic */ Object a;

            public p(Object obj) {
                this.a = obj;
            }

            public final void onRun() {
                ((w) this.a).e();
            }

            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class q implements io.bidmachine.rendering.internal.n {
            public final /* synthetic */ Object a;

            public q(Object obj) {
                this.a = obj;
            }

            public final void onRun() {
                ((w) this.a).e();
            }

            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class r implements io.bidmachine.rendering.internal.n {
            public final /* synthetic */ Object a;

            public r(Object obj) {
                this.a = obj;
            }

            public final void onRun() {
                ((w) this.a).e();
            }

            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class s implements io.bidmachine.rendering.internal.n {
            public final /* synthetic */ Object a;

            public s(Object obj) {
                this.a = obj;
            }

            public final void onRun() {
                ((w) this.a).e();
            }

            public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                super.onThrows(th);
            }

            @Override // java.lang.Runnable
            @CallSuper
            public /* bridge */ /* synthetic */ void run() {
                super.run();
            }
        }

        public static final class t extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ h b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Class e;
            public final /* synthetic */ String f;
            public final /* synthetic */ String g;

            public static final class a implements io.bidmachine.rendering.internal.n {
                public final /* synthetic */ Object a;
                public final /* synthetic */ String b;

                public a(Object obj, String str) {
                    this.a = obj;
                    this.b = str;
                }

                public final void onRun() {
                    ((x) this.a).a(this.b);
                }

                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t(h hVar, String str, String str2, Class cls, String str3, mh.c cVar, String str4) {
                super(2, cVar);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
                this.g = str4;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((t) create(i0Var, cVar)).invokeSuspend(ih.s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return new t(this.b, this.c, this.d, this.e, this.f, cVar, this.g);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB, this.g));
                }
                return ih.s.a;
            }
        }

        public static final class u extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ h b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Class e;
            public final /* synthetic */ String f;

            public static final class a implements io.bidmachine.rendering.internal.n {
                public final /* synthetic */ Object a;

                public a(Object obj) {
                    this.a = obj;
                }

                public final void onRun() {
                    ((VisibilityChanger) this.a).unlockVisibility();
                }

                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public u(h hVar, String str, String str2, Class cls, String str3, mh.c cVar) {
                super(2, cVar);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((u) create(i0Var, cVar)).invokeSuspend(ih.s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return new u(this.b, this.c, this.d, this.e, this.f, cVar);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB));
                }
                return ih.s.a;
            }
        }

        public static final class v extends SuspendLambda implements vh.p {
            public int a;
            public final /* synthetic */ h b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Class e;
            public final /* synthetic */ String f;

            public static final class a implements io.bidmachine.rendering.internal.n {
                public final /* synthetic */ Object a;

                public a(Object obj) {
                    this.a = obj;
                }

                public final void onRun() {
                    ((io.bidmachine.rendering.internal.q) this.a).i();
                }

                public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
                    super.onThrows(th);
                }

                @Override // java.lang.Runnable
                @CallSuper
                public /* bridge */ /* synthetic */ void run() {
                    super.run();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public v(h hVar, String str, String str2, Class cls, String str3, mh.c cVar) {
                super(2, cVar);
                this.b = hVar;
                this.c = str;
                this.d = str2;
                this.e = cls;
                this.f = str3;
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Object invoke(i0 i0Var, mh.c cVar) {
                return ((v) create(i0Var, cVar)).invokeSuspend(ih.s.a);
            }

            public final mh.c create(Object obj, mh.c cVar) {
                return new v(this.b, this.c, this.d, this.e, this.f, cVar);
            }

            public final Object invokeSuspend(Object obj) {
                nh.a.f();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                Object objB = this.b.b(this.c);
                if (objB == null) {
                    this.b.a(this.d, this.c);
                } else if (!this.e.isInstance(objB)) {
                    this.b.a(this.d, this.c, this.f);
                } else if (this.e.isInstance(objB)) {
                    UiUtils.onUiThread(new a(objB));
                }
                return ih.s.a;
            }
        }

        public f(h hVar, Context context) {
            wh.p.g(context, "context");
            this.b = hVar;
            Context applicationContext = context.getApplicationContext();
            wh.p.f(applicationContext, "context.applicationContext");
            this.a = applicationContext;
        }

        private final void l(String str) {
            io.bidmachine.rendering.internal.controller.g gVarM = this.b.m();
            if (gVarM != null) {
                gVarM.a();
            }
            UrlHandler.openUrl(this.a, str, new i(this.b));
        }

        public void a(String str, boolean z) {
            wh.p.g(str, "targetElementName");
            h hVar = this.b;
            hi.h.d(hVar.h(hVar), hVar.g(hVar).b(), null, new g(hVar, str, "lockVisibility", VisibilityChanger.class, "VisibilityChanger", null, z), 2, null);
        }

        public void b() {
            h hVar = this.b;
            for (io.bidmachine.rendering.internal.c cVar : hVar.i()) {
                if (io.bidmachine.rendering.internal.g.class.isInstance(cVar)) {
                    UiUtils.onUiThread(new a(cVar));
                }
            }
            for (io.bidmachine.rendering.internal.c cVar2 : hVar.j()) {
                if (io.bidmachine.rendering.internal.g.class.isInstance(cVar2)) {
                    UiUtils.onUiThread(new b(cVar2));
                }
            }
            for (io.bidmachine.rendering.internal.p pVar : hVar.l()) {
                if (io.bidmachine.rendering.internal.g.class.isInstance(pVar)) {
                    UiUtils.onUiThread(new c(pVar));
                }
            }
            y yVarK = hVar.k();
            if (io.bidmachine.rendering.internal.g.class.isInstance(yVarK)) {
                UiUtils.onUiThread(new d(yVarK));
            }
        }

        public void c(String str) {
            wh.p.g(str, "targetElementName");
            h hVar = this.b;
            hi.h.d(hVar.h(hVar), hVar.g(hVar).b(), null, new e(hVar, str, "hide", VisibilityChanger.class, "VisibilityChanger", null, hVar), 2, null);
        }

        public void d(String str) {
            wh.p.g(str, "targetElementName");
            h hVar = this.b;
            hi.h.d(hVar.h(hVar), hVar.g(hVar).b(), null, new C0004h(hVar, str, "mute", io.bidmachine.rendering.internal.q.class, "Mutable", null), 2, null);
        }

        public void e(String str) {
            wh.p.g(str, "url");
            l(str);
        }

        public void f(String str) {
            wh.p.g(str, "targetElementName");
            h hVar = this.b;
            hi.h.d(hVar.h(hVar), hVar.g(hVar).b(), null, new k(hVar, str, "repeat", io.bidmachine.rendering.internal.t.class, "Repeatable", null), 2, null);
        }

        public void g(String str) {
            wh.p.g(str, "url");
            io.bidmachine.rendering.internal.controller.g gVarM = this.b.m();
            if (gVarM != null) {
                gVarM.d();
            }
            l(str);
        }

        public void h(String str) {
            wh.p.g(str, "targetElementName");
            h hVar = this.b;
            hi.h.d(hVar.h(hVar), hVar.g(hVar).b(), null, new u(hVar, str, "unlockVisibility", VisibilityChanger.class, "VisibilityChanger", null), 2, null);
        }

        public void i(String str) {
            wh.p.g(str, "targetElementName");
            h hVar = this.b;
            hi.h.d(hVar.h(hVar), hVar.g(hVar).b(), null, new o(hVar, str, "simulateClick", io.bidmachine.rendering.internal.c.class, "AdElement", null), 2, null);
        }

        public void j(String str) {
            wh.p.g(str, "url");
            new NetworkRequest.Builder(str, NetworkRequest.Method.Get).setUserAgent(Rendering.getUserAgent()).send();
        }

        public void k(String str) {
            wh.p.g(str, "targetElementName");
            h hVar = this.b;
            hi.h.d(hVar.h(hVar), hVar.g(hVar).b(), null, new v(hVar, str, "unmute", io.bidmachine.rendering.internal.q.class, "Mutable", null), 2, null);
        }

        public void a(PrivacySheetParams privacySheetParams) {
            wh.p.g(privacySheetParams, "privacySheetParams");
            io.bidmachine.rendering.internal.controller.g gVarM = this.b.m();
            if (gVarM != null) {
                gVarM.a(privacySheetParams);
            }
        }

        public void b(String str) {
            wh.p.g(str, "stateGroups");
            this.b.n().a(str);
        }

        public void e() {
            h hVar = this.b;
            for (io.bidmachine.rendering.internal.c cVar : hVar.i()) {
                if (w.class.isInstance(cVar)) {
                    UiUtils.onUiThread(new p(cVar));
                }
            }
            for (io.bidmachine.rendering.internal.c cVar2 : hVar.j()) {
                if (w.class.isInstance(cVar2)) {
                    UiUtils.onUiThread(new q(cVar2));
                }
            }
            for (io.bidmachine.rendering.internal.p pVar : hVar.l()) {
                if (w.class.isInstance(pVar)) {
                    UiUtils.onUiThread(new r(pVar));
                }
            }
            y yVarK = hVar.k();
            if (w.class.isInstance(yVarK)) {
                UiUtils.onUiThread(new s(yVarK));
            }
        }

        public void a(String str, long j2, long j4, float f) {
            wh.p.g(str, "targetElementName");
            h hVar = this.b;
            hi.h.d(hVar.h(hVar), hVar.g(hVar).b(), null, new j(hVar, str, "progress", io.bidmachine.rendering.internal.s.class, "Progress", null, j2, j4, f), 2, null);
        }

        public void a(String str, long j2) {
            wh.p.g(str, "targetElementName");
            h hVar = this.b;
            hi.h.d(hVar.h(hVar), hVar.g(hVar).b(), null, new l(hVar, str, "schedule", io.bidmachine.rendering.internal.v.class, "Schedule", null, j2), 2, null);
        }

        public void a(String str) {
            wh.p.g(str, "targetElementName");
            h hVar = this.b;
            hi.h.d(hVar.h(hVar), hVar.g(hVar).b(), null, new m(hVar, str, "show", VisibilityChanger.class, "VisibilityChanger", null, hVar), 2, null);
        }

        public void a(String str, String str2) {
            wh.p.g(str, "targetElementName");
            h hVar = this.b;
            hi.h.d(hVar.h(hVar), hVar.g(hVar).b(), null, new t(hVar, str, "start", x.class, "Startable", null, str2), 2, null);
        }
    }

    public final class g extends y {
        public final /* synthetic */ h c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(h hVar, io.bidmachine.rendering.internal.event.b bVar) {
            super(bVar);
            wh.p.g(bVar, "eventCallback");
            this.c = hVar;
        }

        public void b() {
            io.bidmachine.rendering.internal.controller.g gVarM = this.c.m();
            if (gVarM != null) {
                gVarM.b();
            }
        }

        public void e() {
            io.bidmachine.rendering.internal.controller.g gVarM = this.c.m();
            if (gVarM != null) {
                gVarM.e();
            }
        }

        public void i() {
            q().c();
        }

        public void l() {
            q().f();
        }

        public String r() {
            return q().g();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.h$h, reason: collision with other inner class name */
    public static final class C0005h extends Lambda implements vh.a {
        public C0005h() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final io.bidmachine.rendering.internal.adform.b invoke() {
            Context context = h.this.e;
            wh.p.f(context, "applicationContext");
            return new io.bidmachine.rendering.internal.adform.b(context, h.this.f);
        }
    }

    public static final class i extends Lambda implements vh.a {
        public i() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Integer invoke() {
            ViewGroup viewGroupC = h.this.e().c();
            if (viewGroupC != null) {
                return Integer.valueOf(viewGroupC.getId());
            }
            return null;
        }
    }

    public static final class j extends Lambda implements vh.a {
        public j() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final g invoke() {
            h hVar = h.this;
            return new g(hVar, hVar.a("system"));
        }
    }

    public static final class k extends SuspendLambda implements vh.p {
        public int a;

        public k(mh.c cVar) {
            super(2, cVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(i0 i0Var, mh.c cVar) {
            return ((k) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final mh.c create(Object obj, mh.c cVar) {
            return h.this.new k(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            if (h.this.o()) {
                h.this.p();
                h.this.q();
            }
            return ih.s.a;
        }
    }

    public static final class l implements io.bidmachine.rendering.internal.n {
        public final /* synthetic */ Object a;

        public l(Object obj) {
            this.a = obj;
        }

        public final void onRun() {
            ((v) this.a).pause();
        }

        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class m implements io.bidmachine.rendering.internal.n {
        public final /* synthetic */ Object a;

        public m(Object obj) {
            this.a = obj;
        }

        public final void onRun() {
            ((v) this.a).pause();
        }

        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class n implements io.bidmachine.rendering.internal.n {
        public final /* synthetic */ Object a;

        public n(Object obj) {
            this.a = obj;
        }

        public final void onRun() {
            ((v) this.a).pause();
        }

        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class o implements io.bidmachine.rendering.internal.n {
        public final /* synthetic */ Object a;

        public o(Object obj) {
            this.a = obj;
        }

        public final void onRun() {
            ((v) this.a).pause();
        }

        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class p implements io.bidmachine.rendering.internal.n {
        public final /* synthetic */ Object a;

        public p(Object obj) {
            this.a = obj;
        }

        public final void onRun() {
            ((v) this.a).n();
        }

        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class q implements io.bidmachine.rendering.internal.n {
        public final /* synthetic */ Object a;

        public q(Object obj) {
            this.a = obj;
        }

        public final void onRun() {
            ((v) this.a).n();
        }

        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class r implements io.bidmachine.rendering.internal.n {
        public final /* synthetic */ Object a;

        public r(Object obj) {
            this.a = obj;
        }

        public final void onRun() {
            ((v) this.a).n();
        }

        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class s implements io.bidmachine.rendering.internal.n {
        public final /* synthetic */ Object a;

        public s(Object obj) {
            this.a = obj;
        }

        public final void onRun() {
            ((v) this.a).n();
        }

        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public static final class t extends Lambda implements vh.a {
        public final /* synthetic */ AdPhaseParams a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(AdPhaseParams adPhaseParams) {
            super(0);
            this.a = adPhaseParams;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final io.bidmachine.rendering.internal.groups.a invoke() {
            return new io.bidmachine.rendering.internal.groups.a(this.a.getStateGroups());
        }
    }

    public h(Context context, AdPhaseParams adPhaseParams, Tag tag, io.bidmachine.rendering.internal.state.c cVar, io.bidmachine.rendering.internal.controller.f fVar, io.bidmachine.rendering.internal.animation.b bVar) {
        wh.p.g(context, "context");
        wh.p.g(adPhaseParams, "adPhaseParams");
        wh.p.g(tag, "tag");
        wh.p.g(cVar, "adState");
        wh.p.g(fVar, "adPhaseControllerListener");
        wh.p.g(bVar, "adAnimationController");
        this.a = tag;
        this.b = cVar;
        this.c = fVar;
        this.d = bVar;
        Context applicationContext = context.getApplicationContext();
        this.e = applicationContext;
        wh.p.f(applicationContext, "applicationContext");
        io.bidmachine.rendering.internal.repository.b bVar2 = new io.bidmachine.rendering.internal.repository.b(applicationContext, h(this), g(this));
        this.f = bVar2;
        wh.p.f(applicationContext, "applicationContext");
        this.g = new io.bidmachine.rendering.internal.d(applicationContext, bVar2, adPhaseParams);
        this.i = new f(this, context);
        this.f22j = new c();
        this.k = kotlin.b.b(new t(adPhaseParams));
        this.f23l = kotlin.b.b(new j());
        this.m = new CoroutineTaskManager(h(this).getCoroutineContext().plus(g(this).c()));
        this.n = new ConcurrentHashMap();
        this.f24o = new CopyOnWriteArrayList();
        this.p = new CopyOnWriteArrayList();
        this.q = new CopyOnWriteArrayList();
        this.r = kotlin.b.b(new C0005h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final y k() {
        return (y) this.f23l.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.bidmachine.rendering.internal.groups.b n() {
        return (io.bidmachine.rendering.internal.groups.b) this.k.getValue();
    }

    public final void g() {
        io.bidmachine.rendering.internal.o.b(this.a, "Destroy AdPhase", new Object[0]);
        this.d.a(e());
        UiUtils.onUiThread(new wf.o(e()));
    }

    public final io.bidmachine.rendering.internal.adform.b h() {
        return (io.bidmachine.rendering.internal.adform.b) this.r.getValue();
    }

    public final List i() {
        return this.f24o;
    }

    public final List j() {
        return this.p;
    }

    public final List l() {
        return this.q;
    }

    public io.bidmachine.rendering.internal.controller.g m() {
        return this.h;
    }

    public final boolean o() {
        Error error;
        List adsList = e().b().getAdsList();
        if (adsList.isEmpty()) {
            error = new Error("AdPhase does not contain any ads part");
        } else {
            if (b()) {
                r();
                return false;
            }
            if (!this.b.c()) {
                return false;
            }
            this.f24o.addAll(a(adsList, new a()));
            if (!this.f24o.isEmpty()) {
                return true;
            }
            error = new Error("No supported ads found for the given parameters");
        }
        a(error);
        return false;
    }

    public void onShown() {
        if (this.b.i()) {
            io.bidmachine.rendering.internal.o.b(this.a, "AdPhase - onShown", new Object[0]);
            b(this.f24o, true);
            b(this.p, true);
            k().q().m();
        }
    }

    public final void p() {
        this.p.addAll(a(e().b().getControlsList(), new e()));
    }

    public final void q() {
        List<MethodParams> methodParamsList = e().b().getMethodParamsList();
        List list = this.q;
        ArrayList arrayList = new ArrayList(jh.t.r(methodParamsList, 10));
        for (MethodParams methodParams : methodParamsList) {
            arrayList.add(new io.bidmachine.rendering.internal.p(methodParams, a(methodParams.getName())));
        }
        list.addAll(arrayList);
    }

    public final void r() {
        if (this.b.a(true)) {
            this.c.a(this);
        }
    }

    public String toString() {
        String string = this.a.toString();
        wh.p.f(string, "tag.toString()");
        return string;
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(wh.i iVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.bidmachine.rendering.internal.h g(h hVar) {
        return hVar.b.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i0 h(h hVar) {
        return hVar.b.o();
    }

    public void c() {
        io.bidmachine.rendering.internal.o.b(this.a, "AdPhase - load", new Object[0]);
        hi.h.d(h(this), g(this).c(), null, new k(null), 2, null);
    }

    public void d() {
        io.bidmachine.rendering.internal.o.b(this.a, "AdPhase - performShow", new Object[0]);
        for (io.bidmachine.rendering.internal.c cVar : i()) {
            if (v.class.isInstance(cVar)) {
                UiUtils.onUiThread(new p(cVar));
            }
        }
        for (io.bidmachine.rendering.internal.c cVar2 : j()) {
            if (v.class.isInstance(cVar2)) {
                UiUtils.onUiThread(new q(cVar2));
            }
        }
        for (io.bidmachine.rendering.internal.p pVar : l()) {
            if (v.class.isInstance(pVar)) {
                UiUtils.onUiThread(new r(pVar));
            }
        }
        y yVarK = k();
        if (v.class.isInstance(yVarK)) {
            UiUtils.onUiThread(new s(yVarK));
        }
        if (this.b.m()) {
            b(this.f24o, false);
            b(this.p, false);
        }
        this.b.l();
    }

    public io.bidmachine.rendering.internal.d e() {
        return this.g;
    }

    public final void f() {
        io.bidmachine.rendering.internal.o.b(this.a, "Cancel loading AdElements", new Object[0]);
        Iterator it = this.n.entrySet().iterator();
        while (it.hasNext()) {
            this.m.cancel((Runnable) ((Map.Entry) it.next()).getValue());
        }
        this.n.clear();
    }

    public final void b(List list) {
        wh.p.g(list, "items");
        io.bidmachine.rendering.internal.o.b(this.a, "Destroy TargetObjects", new Object[0]);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((y) it.next(), list);
        }
        list.clear();
    }

    public final Object b(String str) {
        Object next;
        Object next2;
        wh.p.g(str, "name");
        if (b0.k0(str)) {
            return null;
        }
        Iterator it = this.f24o.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!fi.y.B(((io.bidmachine.rendering.internal.c) next).h().getName(), str, true));
        Object next3 = (io.bidmachine.rendering.internal.c) next;
        if (next3 == null) {
            Iterator it2 = this.p.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!fi.y.B(((io.bidmachine.rendering.internal.c) next2).h().getName(), str, true));
            next3 = (io.bidmachine.rendering.internal.c) next2;
            if (next3 == null) {
                Iterator it3 = this.q.iterator();
                do {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                } while (!fi.y.B(((io.bidmachine.rendering.internal.p) next3).s().getName(), str, true));
            }
        }
        if (next3 != null) {
            return next3;
        }
        if (wh.p.b(k().r(), str)) {
            return k();
        }
        return null;
    }

    public boolean b() {
        return this.b.b();
    }

    public final void b(io.bidmachine.rendering.internal.c cVar, boolean z) {
        wh.p.g(cVar, "item");
        io.bidmachine.rendering.internal.o.b(this.a, "Show AdElement - " + cVar.h().getName() + ", animated: " + z, new Object[0]);
        wf.n nVar = new wf.n(cVar);
        if (z) {
            io.bidmachine.rendering.internal.animation.b.a.a(this.d, cVar, AnimationEventType.Appear, nVar, null, 8, null);
        } else {
            nVar.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(VisibilityChanger visibilityChanger, boolean z, Runnable runnable) {
        if (!(visibilityChanger instanceof io.bidmachine.rendering.internal.c) || !this.b.d() || this.b.h()) {
            runnable.run();
            return;
        }
        AnimationEventType animationEventType = z ? AnimationEventType.Appear : AnimationEventType.Disappear;
        Runnable runnable2 = z ? runnable : null;
        if (z) {
            runnable = null;
        }
        this.d.a((io.bidmachine.rendering.internal.c) visibilityChanger, animationEventType, runnable2, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(io.bidmachine.rendering.internal.c cVar) {
        wh.p.g(cVar, "$item");
        cVar.d();
    }

    private final io.bidmachine.rendering.internal.detector.brokencreative.a a(AdElementParams adElementParams) {
        BrokenCreativeDetectorParams brokenCreativeDetectorParams = adElementParams.getBrokenCreativeDetectorParams();
        if (brokenCreativeDetectorParams != null) {
            return new io.bidmachine.rendering.internal.detector.brokencreative.a(e().b().getSequence(), adElementParams.getName(), brokenCreativeDetectorParams, this.f22j);
        }
        return null;
    }

    public final void b(List list, boolean z) {
        wh.p.g(list, "items");
        io.bidmachine.rendering.internal.o.b(this.a, "Show AdElements, animated: " + z, new Object[0]);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b((io.bidmachine.rendering.internal.c) it.next(), z);
        }
    }

    public final io.bidmachine.rendering.internal.adform.a a(AdElementParams adElementParams, io.bidmachine.rendering.internal.adform.c cVar) {
        wh.p.g(adElementParams, "elementParams");
        wh.p.g(cVar, "adFormListener");
        io.bidmachine.rendering.internal.o.b(this.a, "Create AdElement - " + adElementParams.getName(), new Object[0]);
        return h().a(adElementParams, cVar, a(adElementParams.getName()), a(adElementParams));
    }

    public final List a(List list, io.bidmachine.rendering.internal.adform.c cVar) {
        wh.p.g(list, "elementsParams");
        wh.p.g(cVar, "adFormListener");
        ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((AdElementParams) it.next(), cVar));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a((io.bidmachine.rendering.internal.adform.a) it2.next(), cVar);
        }
        return arrayList;
    }

    public final io.bidmachine.rendering.internal.event.b a(String str) {
        wh.p.g(str, "sourceName");
        return new io.bidmachine.rendering.internal.event.c(str, new io.bidmachine.rendering.internal.groups.c(n()), new io.bidmachine.rendering.internal.animation.c(this.d, new i()), new io.bidmachine.rendering.internal.event.a(this.i, str), h(this), g(this), e().b().getEventTypeMap(str));
    }

    public void a() {
        io.bidmachine.rendering.internal.o.b(this.a, "AdPhase - destroy", new Object[0]);
        f();
        a(this.f24o);
        a(this.p);
        g();
        b(this.q);
        a(this, k(), (List) null, 2, (Object) null);
        a((io.bidmachine.rendering.internal.controller.g) null);
        this.b.a();
    }

    public final void a(io.bidmachine.rendering.internal.c cVar, List list) {
        wh.p.g(cVar, "item");
        io.bidmachine.rendering.internal.o.b(this.a, "Destroy AdElement - " + cVar.h().getName(), new Object[0]);
        this.d.a(cVar);
        if (list != null) {
            list.remove(cVar);
        }
        UiUtils.onUiThread(new wf.m(cVar));
    }

    public final void a(List list) {
        wh.p.g(list, "item");
        io.bidmachine.rendering.internal.o.b(this.a, "Destroy AdElements", new Object[0]);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((io.bidmachine.rendering.internal.c) it.next(), list);
        }
        list.clear();
    }

    public final void a(y yVar, List list) {
        wh.p.g(yVar, "item");
        io.bidmachine.rendering.internal.o.b(this.a, "Destroy TargetObject - " + yVar.r(), new Object[0]);
        if (list != null) {
            wh.w.a(list).remove(yVar);
        }
        UiUtils.onUiThread(new wf.q(yVar));
    }

    public static /* synthetic */ void a(h hVar, y yVar, List list, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            list = null;
        }
        hVar.a(yVar, list);
    }

    public final void a(io.bidmachine.rendering.internal.c cVar, boolean z) {
        wh.p.g(cVar, "item");
        io.bidmachine.rendering.internal.o.b(this.a, "Hide AdElement - " + cVar.h().getName() + ", animated: " + z, new Object[0]);
        wf.p pVar = new wf.p(cVar);
        if (z) {
            io.bidmachine.rendering.internal.animation.b.a.a(this.d, cVar, AnimationEventType.Disappear, null, pVar, 4, null);
        } else {
            pVar.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(io.bidmachine.rendering.internal.c cVar) {
        wh.p.g(cVar, "$item");
        cVar.f();
    }

    public final void a(List list, boolean z) {
        wh.p.g(list, "items");
        io.bidmachine.rendering.internal.o.b(this.a, "Hide AdElements, animated: " + z, new Object[0]);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((io.bidmachine.rendering.internal.c) it.next(), z);
        }
    }

    public final void a(io.bidmachine.rendering.internal.adform.a aVar, io.bidmachine.rendering.internal.adform.c cVar) {
        wh.p.g(aVar, "adForm");
        wh.p.g(cVar, "adFormListener");
        io.bidmachine.rendering.internal.o.b(this.a, "Load AdElement - " + aVar.h().getName(), new Object[0]);
        io.bidmachine.rendering.internal.controller.d dVar = new io.bidmachine.rendering.internal.controller.d(aVar);
        this.n.put(aVar, dVar);
        try {
            this.m.execute(dVar);
        } catch (Throwable th) {
            cVar.c(aVar, Error.Companion.create(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        io.bidmachine.rendering.internal.o.a(this.a, "EventTask - " + str + ", target object (" + str2 + ") not found", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, String str3) {
        io.bidmachine.rendering.internal.o.a(this.a, "EventTask - " + str + ", target object (" + str2 + ") not " + str3, new Object[0]);
    }

    public final void a(Error error) {
        wh.p.g(error, "error");
        if (this.b.a(false)) {
            this.c.a(this, error);
        }
    }

    public void a(boolean z) {
        io.bidmachine.rendering.internal.o.b(this.a, "AdPhase - performHide, isFinishing: " + z, new Object[0]);
        for (io.bidmachine.rendering.internal.c cVar : i()) {
            if (v.class.isInstance(cVar)) {
                UiUtils.onUiThread(new l(cVar));
            }
        }
        for (io.bidmachine.rendering.internal.c cVar2 : j()) {
            if (v.class.isInstance(cVar2)) {
                UiUtils.onUiThread(new m(cVar2));
            }
        }
        for (io.bidmachine.rendering.internal.p pVar : l()) {
            if (v.class.isInstance(pVar)) {
                UiUtils.onUiThread(new n(pVar));
            }
        }
        y yVarK = k();
        if (v.class.isInstance(yVarK)) {
            UiUtils.onUiThread(new o(yVarK));
        }
        a(this.f24o, z);
        a(this.p, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(BrokenCreativeEvent brokenCreativeEvent) {
        io.bidmachine.rendering.internal.controller.g gVarM;
        if (this.b.h() || (gVarM = m()) == null) {
            return;
        }
        gVarM.a(brokenCreativeEvent);
    }

    public void a(io.bidmachine.rendering.internal.controller.g gVar) {
        this.h = gVar;
    }

    public final boolean a(io.bidmachine.rendering.internal.adform.a aVar, boolean z) {
        wh.p.g(aVar, "item");
        boolean zD = aVar.D();
        if (zD) {
            this.d.a(aVar, z);
            this.d.a(aVar, AnimationEventType.Appear);
        }
        return zD;
    }

    public static /* synthetic */ boolean a(h hVar, io.bidmachine.rendering.internal.adform.a aVar, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return hVar.a(aVar, z);
    }

    public boolean a(ViewGroup viewGroup) {
        wh.p.g(viewGroup, "container");
        return e().a(viewGroup, this.f24o, this.p);
    }
}
