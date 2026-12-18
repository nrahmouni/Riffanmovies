package lj;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import dj.f;
import ej.c;
import ej.k;
import fj.e;

/* JADX INFO: compiled from: DanmakuTouchHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    public final GestureDetector a;
    public f b;
    public RectF c;
    public float d;
    public float e;
    public final GestureDetector.OnGestureListener f;

    /* JADX INFO: renamed from: lj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DanmakuTouchHelper.java */
    public class C0007a extends GestureDetector.SimpleOnGestureListener {
        public C0007a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (a.this.b == null || a.this.b.getOnDanmakuClickListener() == null) {
                return false;
            }
            a aVar = a.this;
            aVar.d = aVar.b.getXOff();
            a aVar2 = a.this;
            aVar2.e = aVar2.b.getYOff();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (a.this.b.getOnDanmakuClickListener() == null) {
                return;
            }
            a aVar = a.this;
            aVar.d = aVar.b.getXOff();
            a aVar2 = a.this;
            aVar2.e = aVar2.b.getYOff();
            k kVarN = a.this.n(motionEvent.getX(), motionEvent.getY());
            if (kVarN == null || kVarN.isEmpty()) {
                return;
            }
            a.this.l(kVarN, true);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            k kVarN = a.this.n(motionEvent.getX(), motionEvent.getY());
            boolean zL = false;
            if (kVarN != null && !kVarN.isEmpty()) {
                zL = a.this.l(kVarN, false);
            }
            return !zL ? a.this.m() : zL;
        }
    }

    /* JADX INFO: compiled from: DanmakuTouchHelper.java */
    public class b extends k.c<c> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ k c;

        public b(float f, float f2, k kVar) {
            this.a = f;
            this.b = f2;
            this.c = kVar;
        }

        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public int a(c cVar) {
            if (cVar == null) {
                return 0;
            }
            a.this.c.set(cVar.g(), cVar.l(), cVar.i(), cVar.d());
            if (!a.this.c.intersect(this.a - a.this.d, this.b - a.this.e, this.a + a.this.d, this.b + a.this.e)) {
                return 0;
            }
            this.c.a(cVar);
            return 0;
        }
    }

    public static synchronized a j(f fVar) {
        return new a(fVar);
    }

    public boolean k(MotionEvent motionEvent) {
        return this.a.onTouchEvent(motionEvent);
    }

    public final boolean l(k kVar, boolean z) {
        f.a onDanmakuClickListener = this.b.getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            return z ? onDanmakuClickListener.c(kVar) : onDanmakuClickListener.b(kVar);
        }
        return false;
    }

    public final boolean m() {
        f.a onDanmakuClickListener = this.b.getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            return onDanmakuClickListener.a(this.b);
        }
        return false;
    }

    public final k n(float f, float f2) {
        e eVar = new e();
        this.c.setEmpty();
        k currentVisibleDanmakus = this.b.getCurrentVisibleDanmakus();
        if (currentVisibleDanmakus != null && !currentVisibleDanmakus.isEmpty()) {
            currentVisibleDanmakus.c(new b(f, f2, eVar));
        }
        return eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(f fVar) {
        C0007a c0007a = new C0007a();
        this.f = c0007a;
        this.b = fVar;
        this.c = new RectF();
        this.a = new GestureDetector(((View) fVar).getContext(), c0007a);
    }
}
