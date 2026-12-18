package io.bidmachine.rendering.internal.detector.brokencreative;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import hi.i2;
import hi.j0;
import hi.u0;
import ih.h;
import ih.s;
import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.model.BrokenCreativeAlgorithmParams;
import io.bidmachine.rendering.model.BrokenCreativeAlgorithmResult;
import io.bidmachine.rendering.model.BrokenCreativeDetectorParams;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.StopDetectorAfter;
import io.bidmachine.util.ImageUtilsKt;
import io.bidmachine.util.taskmanager.CancelableTask;
import io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager;
import io.bidmachine.util.taskmanager.handler.HandlerTaskManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import jh.t;
import kotlin.jvm.internal.Lambda;
import vh.l;
import vh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a {
    private final int a;
    private final String b;
    private final BrokenCreativeDetectorParams c;
    private final io.bidmachine.rendering.internal.detector.brokencreative.b d;
    private final h e;
    private final List f;
    private final AtomicBoolean g;
    private final AtomicBoolean h;
    private final AtomicBoolean i;
    private final Object j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile long f1k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f2l;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.detector.brokencreative.a$a, reason: collision with other inner class name */
    public static final class C0001a extends CancelableTask {
        private final io.bidmachine.rendering.internal.detector.brokencreative.algorithm.a a;
        private final Bitmap b;
        private final p c;

        public C0001a(io.bidmachine.rendering.internal.detector.brokencreative.algorithm.a aVar, Bitmap bitmap, p pVar) {
            wh.p.g(aVar, "algorithm");
            wh.p.g(bitmap, "image");
            wh.p.g(pVar, "callback");
            this.a = aVar;
            this.b = bitmap;
            this.c = pVar;
        }

        public void runTask() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Boolean boolB = this.a.b(this.b);
            if (boolB != null) {
                this.c.invoke(this, new BrokenCreativeAlgorithmResult(boolB.booleanValue(), this.a.a(), System.currentTimeMillis() - jCurrentTimeMillis));
            } else {
                this.c.invoke(this, null);
            }
        }
    }

    public static final class b extends CancelableTask {
        private final Handler a;
        private final double b;
        private final List c;
        private final l d;
        private final CoroutineTaskManager e;
        private final WeakReference f;
        private final List g;
        private final List h;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.detector.brokencreative.a$b$a, reason: collision with other inner class name */
        public final class C0002a implements io.bidmachine.rendering.internal.screenshot.b {
            public C0002a() {
            }

            public void a() {
                b.this.c();
            }

            public void a(Bitmap bitmap) {
                wh.p.g(bitmap, "bitmap");
                b.this.a(bitmap);
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.detector.brokencreative.a$b$b, reason: collision with other inner class name */
        public static final class C0003b extends Lambda implements p {
            public C0003b() {
                super(2);
            }

            public final void a(C0001a c0001a, BrokenCreativeAlgorithmResult brokenCreativeAlgorithmResult) {
                wh.p.g(c0001a, "algorithmTask");
                b.this.a(c0001a, brokenCreativeAlgorithmResult);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((C0001a) obj, (BrokenCreativeAlgorithmResult) obj2);
                return s.a;
            }
        }

        public b(View view, Handler handler, double d, List list, l lVar) {
            wh.p.g(view, "view");
            wh.p.g(handler, "screenshotCallbackHandler");
            wh.p.g(list, "algorithms");
            wh.p.g(lVar, "callback");
            this.a = handler;
            this.b = d;
            this.c = list;
            this.d = lVar;
            this.e = new CoroutineTaskManager(j0.a(new kotlinx.coroutines.b("DetectorTaskManager").plus(i2.b(null, 1, null)).plus(u0.a())));
            this.f = new WeakReference(view);
            this.g = new CopyOnWriteArrayList();
            this.h = new CopyOnWriteArrayList();
        }

        private final void b() {
            if (a()) {
                this.d.invoke(this.h);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c() {
            b();
        }

        public void runTask() {
            View view = (View) this.f.get();
            if (view == null) {
                return;
            }
            io.bidmachine.rendering.internal.screenshot.a.a.a(view, this.a, new C0002a());
        }

        public void setCancel(boolean z) {
            super.setCancel(z);
            if (z) {
                Iterator it = this.g.iterator();
                while (it.hasNext()) {
                    this.e.cancel((C0001a) it.next());
                }
                this.g.clear();
            }
        }

        private final boolean a() {
            return !isCanceled();
        }

        private final void a(C0001a c0001a) {
            this.g.remove(c0001a);
            if (!this.g.isEmpty()) {
                return;
            }
            b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(C0001a c0001a, BrokenCreativeAlgorithmResult brokenCreativeAlgorithmResult) {
            if (brokenCreativeAlgorithmResult != null) {
                this.h.add(brokenCreativeAlgorithmResult);
            }
            a(c0001a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(Bitmap bitmap) {
            if (!a()) {
                ImageUtilsKt.recycleSafely(bitmap);
                return;
            }
            Bitmap bitmapCreateDownscaledBitmapSafely = ImageUtilsKt.createDownscaledBitmapSafely(bitmap, this.b);
            if (!wh.p.b(bitmapCreateDownscaledBitmapSafely, bitmap)) {
                ImageUtilsKt.recycleSafely(bitmap);
            }
            if (!a()) {
                ImageUtilsKt.recycleSafely(bitmap);
                return;
            }
            List list = this.c;
            ArrayList<C0001a> arrayList = new ArrayList(t.r(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C0001a((io.bidmachine.rendering.internal.detector.brokencreative.algorithm.a) it.next(), bitmapCreateDownscaledBitmapSafely, new C0003b()));
            }
            this.g.addAll(arrayList);
            for (C0001a c0001a : arrayList) {
                if (!this.e.executeSafely(c0001a)) {
                    a(c0001a);
                }
            }
        }
    }

    public static final class c extends Lambda implements vh.a {
        public static final c a = new c();

        public c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final HandlerTaskManager invoke() {
            HandlerThread handlerThread = new HandlerThread("BrokenCreativeDetectorTaskManager");
            handlerThread.start();
            return new HandlerTaskManager(new Handler(handlerThread.getLooper()));
        }
    }

    public static final class d extends Lambda implements l {
        public d() {
            super(1);
        }

        public final void a(List list) {
            wh.p.g(list, "it");
            a.this.a(list);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return s.a;
        }
    }

    public a(int i, String str, BrokenCreativeDetectorParams brokenCreativeDetectorParams, io.bidmachine.rendering.internal.detector.brokencreative.b bVar) {
        wh.p.g(str, "adElementName");
        wh.p.g(brokenCreativeDetectorParams, "brokenCreativeDetectorParams");
        wh.p.g(bVar, "brokenCreativeDetectorListener");
        this.a = i;
        this.b = str;
        this.c = brokenCreativeDetectorParams;
        this.d = bVar;
        this.e = kotlin.b.b(c.a);
        this.f = new CopyOnWriteArrayList();
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.j = new Object();
    }

    private final void b() {
        synchronized (this.j) {
            b bVar = this.f2l;
            if (bVar != null) {
                d().cancel(bVar);
            }
        }
    }

    private final HandlerTaskManager d() {
        return (HandlerTaskManager) this.e.getValue();
    }

    private final boolean e() {
        return this.h.get();
    }

    private final boolean f() {
        return this.g.get();
    }

    private final boolean g() {
        return this.i.get();
    }

    private final void h() {
        synchronized (this.j) {
            b();
            if (a()) {
                b bVar = this.f2l;
                if (bVar != null) {
                    d().scheduleSafely(bVar, this.c.getTimeout());
                }
            }
        }
    }

    public final void c() {
        this.h.set(true);
        i();
    }

    public final void i() {
        synchronized (this.j) {
            this.g.set(false);
            b();
            this.f2l = null;
            s sVar = s.a;
        }
    }

    private final boolean a() {
        return (!f() || g() || e()) ? false : true;
    }

    private final void a(BrokenCreativeEvent brokenCreativeEvent) {
        if (a()) {
            o.b("BrokenCreativeDetector", "Notify detector result: %s", new Object[]{brokenCreativeEvent});
            this.d.a(brokenCreativeEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List list) {
        if (a()) {
            Iterator it = list.iterator();
            double d2 = 0.0d;
            double d3 = 0.0d;
            while (it.hasNext()) {
                BrokenCreativeAlgorithmResult brokenCreativeAlgorithmResult = (BrokenCreativeAlgorithmResult) it.next();
                float weight = brokenCreativeAlgorithmResult.getAlgorithmParams().getWeight();
                if (brokenCreativeAlgorithmResult.isBroken()) {
                    d3 += (double) weight;
                }
                d2 += (double) weight;
            }
            boolean z = (d2 != 0.0d ? d3 / d2 : 0.0d) >= this.c.getWeightThreshold();
            if (!this.c.isErrorOnly() || z) {
                BrokenCreativeEvent brokenCreativeEvent = new BrokenCreativeEvent(io.bidmachine.rendering.internal.detector.brokencreative.c.a.a(z), this.a, this.b, System.currentTimeMillis() - this.f1k, list);
                if (this.c.isAllowDuplicate() || !this.f.contains(brokenCreativeEvent)) {
                    this.f.add(brokenCreativeEvent);
                    a(brokenCreativeEvent);
                }
            }
            StopDetectorAfter stopAfter = this.c.getStopAfter();
            if (!(stopAfter == StopDetectorAfter.ValidCreative && z) && ((stopAfter != StopDetectorAfter.BrokenCreative || z) && stopAfter != StopDetectorAfter.Never)) {
                this.i.set(true);
            } else {
                h();
            }
        }
    }

    public final void a(View view) {
        wh.p.g(view, "view");
        if (g() || e()) {
            return;
        }
        synchronized (this.j) {
            if (this.g.compareAndSet(false, true)) {
                List algorithms = this.c.getAlgorithms();
                ArrayList arrayList = new ArrayList(t.r(algorithms, 10));
                Iterator it = algorithms.iterator();
                while (it.hasNext()) {
                    arrayList.add(io.bidmachine.rendering.internal.detector.brokencreative.algorithm.b.a.a((BrokenCreativeAlgorithmParams) it.next()));
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f1k = System.currentTimeMillis();
                this.f2l = new b(view, d().getHandler(), this.c.getDownscaleFactor(), arrayList, new d());
                h();
                s sVar = s.a;
            }
        }
    }
}
