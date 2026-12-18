package r1;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.appevents.codeless.internal.EventBinding;
import java.lang.ref.WeakReference;
import wh.p;

/* JADX INFO: compiled from: RCTCodelessLoggingEventListener.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h {
    public static final h a = new h();

    /* JADX INFO: compiled from: RCTCodelessLoggingEventListener.kt */
    public static final class a implements View.OnTouchListener {
        public final EventBinding a;
        public final WeakReference<View> b;
        public final WeakReference<View> c;
        public final View.OnTouchListener d;
        public boolean e;

        public a(EventBinding eventBinding, View view, View view2) {
            p.g(eventBinding, "mapping");
            p.g(view, "rootView");
            p.g(view2, "hostView");
            this.a = eventBinding;
            this.b = new WeakReference<>(view2);
            this.c = new WeakReference<>(view);
            this.d = s1.d.h(view2);
            this.e = true;
        }

        public final boolean a() {
            return this.e;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            p.g(view, "view");
            p.g(motionEvent, "motionEvent");
            View view2 = this.c.get();
            View view3 = this.b.get();
            if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
                b bVar = b.a;
                b.d(this.a, view2, view3);
            }
            View.OnTouchListener onTouchListener = this.d;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
    }

    public static final a a(EventBinding eventBinding, View view, View view2) {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            p.g(eventBinding, "mapping");
            p.g(view, "rootView");
            p.g(view2, "hostView");
            return new a(eventBinding, view, view2);
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }
}
