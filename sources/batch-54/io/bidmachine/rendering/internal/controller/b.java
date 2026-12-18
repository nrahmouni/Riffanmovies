package io.bidmachine.rendering.internal.controller;

import android.content.Context;
import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.model.AdParams;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.CacheType;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.Orientation;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.Tag;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.Utils;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import wf.i;
import wf.j;
import wf.k;
import wf.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b implements io.bidmachine.rendering.internal.controller.a {
    private final Tag a;
    private final Context b;
    private final AdParams c;
    private final io.bidmachine.rendering.internal.controller.c d;
    private final io.bidmachine.rendering.internal.animation.b e;
    private final io.bidmachine.rendering.internal.state.a f;
    public final Queue g;
    private final AtomicBoolean h;
    private final AtomicBoolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f2j;
    public io.bidmachine.rendering.internal.view.f k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile e f3l;
    public volatile e m;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CacheType.values().length];
            a = iArr;
            try {
                iArr[CacheType.FullLoad.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[CacheType.PartialLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[CacheType.StreamLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.controller.b$b, reason: collision with other inner class name */
    public class C0003b implements f {
        public C0003b() {
        }

        @Override // io.bidmachine.rendering.internal.controller.f
        public void a(e eVar, Error error) {
            o.a(b.this.a, "onAdPhaseFailToLoad (%s) - %s", eVar, error);
            b.this.d(eVar);
            if (!b.this.l()) {
                b.this.a(error);
                return;
            }
            if (!b.this.f.d()) {
                b.this.o();
                return;
            }
            b.this.b(eVar, new Error("Fail to load after show (CacheType - " + b.this.h() + ") - " + error));
        }

        @Override // io.bidmachine.rendering.internal.controller.f
        public void a(e eVar) {
            o.b(b.this.a, "onAdPhaseLoaded (%s)", eVar);
            if (b.this.k()) {
                b.this.u();
                b.this.p();
            }
        }
    }

    public class c implements g {
        private final io.bidmachine.rendering.internal.controller.c a;

        public c(io.bidmachine.rendering.internal.controller.c cVar) {
            this.a = cVar;
        }

        @Override // io.bidmachine.rendering.internal.controller.g
        public void a(PrivacySheetParams privacySheetParams) {
            this.a.a(privacySheetParams);
        }

        @Override // io.bidmachine.rendering.internal.controller.g
        public void b() {
            b.this.g();
        }

        @Override // io.bidmachine.rendering.internal.controller.g
        public void c() {
            this.a.c();
        }

        @Override // io.bidmachine.rendering.internal.controller.g
        public void d() {
            this.a.onAdClicked();
        }

        @Override // io.bidmachine.rendering.internal.controller.g
        public void e() {
            if (!b.this.j()) {
                b();
            } else {
                b.this.u();
                b.this.v();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.g
        public void a() {
            this.a.a();
        }

        @Override // io.bidmachine.rendering.internal.controller.g
        public void a(BrokenCreativeEvent brokenCreativeEvent) {
            b.this.a(brokenCreativeEvent);
        }
    }

    public class d implements io.bidmachine.rendering.internal.view.f.d {
        private d() {
        }

        public void a(BrokenCreativeEvent brokenCreativeEvent) {
            b.this.a(brokenCreativeEvent);
        }

        public void onLoaded() {
            b.this.s();
        }

        public /* synthetic */ d(b bVar, a aVar) {
            this();
        }

        public void a() {
            b.this.q();
        }
    }

    public b(Context context, AdParams adParams, io.bidmachine.rendering.internal.controller.c cVar, io.bidmachine.rendering.internal.animation.b bVar) {
        Tag tag = new Tag("AdController");
        this.a = tag;
        this.f = new io.bidmachine.rendering.internal.state.d(tag.toString());
        this.b = context.getApplicationContext();
        this.c = adParams;
        this.d = cVar;
        this.e = bVar;
        this.g = new ConcurrentLinkedQueue();
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.f2j = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        io.bidmachine.rendering.internal.controller.c cVar = this.d;
        Objects.requireNonNull(cVar);
        wf.b bVar = new wf.b(cVar);
        e eVar = this.f3l;
        if (eVar == null) {
            bVar.run();
        } else {
            eVar.a(true);
            this.e.a(eVar.e(), AnimationEventType.Disappear, null, bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        Utils.ifNotNull(this.f3l, new wf.d(this));
    }

    public void e() {
        this.g.clear();
    }

    public CacheType h() {
        return this.c.getCacheType();
    }

    public e i() {
        return (e) this.g.peek();
    }

    public boolean j() {
        return i() != null;
    }

    public boolean k() {
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            if (!((e) it.next()).b()) {
                return false;
            }
        }
        return true;
    }

    public boolean l() {
        return this.f.b();
    }

    public void m() {
        if (this.h.compareAndSet(false, true)) {
            for (e eVar : this.g) {
                o.b(this.a, "loadAdPhase (%s)", eVar);
                eVar.c();
            }
        }
    }

    public void n() {
        UiUtils.onUiThread(new wf.h(this, this.c.getPlaceholderParams()));
    }

    public void o() {
        if (this.f.k()) {
            this.d.a(this);
        }
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public void onShown() {
        o.b(this.a, "onShown", new Object[0]);
        Utils.ifNotNull(this.f3l, new k(this));
    }

    public boolean p() {
        if (!this.f.a(true)) {
            return false;
        }
        this.d.b(this);
        return true;
    }

    public void q() {
        this.d.e();
    }

    public void r() {
        io.bidmachine.rendering.internal.view.f fVar = this.k;
        if (fVar != null && this.f2j.compareAndSet(true, false)) {
            fVar.i();
            this.d.b(fVar);
        }
    }

    public void s() {
        p();
    }

    public void t() {
        io.bidmachine.rendering.internal.view.f fVar = this.k;
        if (fVar != null && this.f2j.compareAndSet(false, true)) {
            this.d.a(fVar);
            fVar.j();
        }
    }

    public String toString() {
        return this.a.toString();
    }

    public void u() {
        if (this.i.compareAndSet(false, true)) {
            this.d.d();
            this.m = this.f3l;
            e eVarI = i();
            if (eVarI == null) {
                b(this.m, this.m == null ? new Error("No ad phase to show") : null);
            } else {
                if (this.m != eVarI) {
                    i(eVarI);
                    eVarI.a(new c(this.d));
                    this.f3l = eVarI;
                    io.bidmachine.rendering.internal.d dVarE = eVarI.e();
                    this.e.b(dVarE);
                    this.e.a(dVarE, AnimationEventType.Appear);
                }
                this.d.a(eVarI);
                r();
            }
            this.i.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(e eVar) {
        j jVar = new j(this, eVar);
        eVar.a(true);
        this.e.a(eVar.e(), AnimationEventType.Disappear, null, jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(e eVar) {
        if (this.f.i()) {
            v();
            this.d.c(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(e eVar) {
        a(eVar, this.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(e eVar) {
        eVar.d();
        eVar.onShown();
    }

    public boolean a(e eVar) {
        return this.g.add(eVar);
    }

    public void b(e eVar) {
        o.b(this.a, "destroyAdPhaseController (%s)", eVar);
        Utils.ifNotNull(eVar, new wf.e());
        if (this.f3l == eVar) {
            this.f3l = null;
        }
        if (this.m == eVar) {
            this.m = null;
        }
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public void f() {
        o.b(this.a, "performHide", new Object[0]);
        Utils.ifNotNull(this.f3l, new i());
        r();
    }

    public boolean i(e eVar) {
        return this.g.remove(eVar);
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(e eVar) {
        o.b(this.a, "removeAndDestroyAdPhaseController (%s)", eVar);
        Utils.ifNotNull(eVar, new wf.a(this));
        b(eVar);
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public void a() {
        o.b(this.a, "destroy", new Object[0]);
        this.e.a();
        b(this.f3l);
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            b((e) it.next());
        }
        e();
        Utils.ifNotNull(this.k, new wf.c());
        this.k = null;
        this.f.a();
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public Orientation b() {
        return this.c.getOrientation();
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public void c() {
        o.b(this.a, "load (cacheType - %s)", h());
        io.bidmachine.rendering.internal.f.b(this.b);
        Queue<AdPhaseParams> adPhaseParamsQueue = this.c.getAdPhaseParamsQueue();
        if (adPhaseParamsQueue.isEmpty()) {
            this.d.a(this, new Error("Ad phase queue is empty"));
            return;
        }
        if (l()) {
            this.d.b(this);
            return;
        }
        if (this.f.c()) {
            for (AdPhaseParams adPhaseParams : adPhaseParamsQueue) {
                Tag tag = new Tag("AdPhaseController");
                a(new h(this.b, adPhaseParams, tag, new io.bidmachine.rendering.internal.state.c(tag.toString(), io.bidmachine.rendering.internal.h.f()), new C0003b(), this.e));
            }
            int i = a.a[h().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return;
                    }
                    n();
                    return;
                }
                n();
            }
            m();
        }
    }

    @Override // io.bidmachine.rendering.internal.controller.a
    public boolean d() {
        o.b(this.a, "performShow", new Object[0]);
        this.f.l();
        e eVar = this.f3l;
        if (eVar == null) {
            t();
            m();
            return false;
        }
        if (!this.f.m()) {
            return true;
        }
        eVar.d();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AdPhaseParams adPhaseParams) {
        if (this.k != null) {
            return;
        }
        io.bidmachine.rendering.internal.view.f fVar = new io.bidmachine.rendering.internal.view.f(this.b, adPhaseParams, this.e);
        this.k = fVar;
        fVar.setListener(new d(this, null));
        this.k.e();
    }

    public void b(e eVar, Error error) {
        Utils.ifNotNull(error, new l(this, eVar));
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(e eVar, Error error) {
        this.d.a(eVar, error);
    }

    public boolean a(Error error) {
        if (!this.f.a(false)) {
            return false;
        }
        this.d.a(this, error);
        return true;
    }

    public void a(BrokenCreativeEvent brokenCreativeEvent) {
        if (this.f.h()) {
            return;
        }
        this.d.a(brokenCreativeEvent);
    }

    private void a(e eVar, e eVar2) {
        Utils.ifNotNull(eVar2, new wf.f(this));
        this.e.a(eVar.e(), AnimationEventType.Appear, null, new wf.g(eVar));
    }
}
