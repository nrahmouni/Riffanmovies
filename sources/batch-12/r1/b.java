package r1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.RestrictTo;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.codeless.internal.EventBinding;
import java.lang.ref.WeakReference;
import o1.t;
import wh.p;

/* JADX INFO: compiled from: CodelessLoggingEventListener.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b {
    public static final b a = new b();

    /* JADX INFO: compiled from: CodelessLoggingEventListener.kt */
    public static final class a implements View.OnClickListener {
        public EventBinding a;
        public WeakReference<View> b;
        public WeakReference<View> c;
        public View.OnClickListener d;
        public boolean e;

        public a(EventBinding eventBinding, View view, View view2) {
            p.g(eventBinding, "mapping");
            p.g(view, "rootView");
            p.g(view2, "hostView");
            this.a = eventBinding;
            this.b = new WeakReference<>(view2);
            this.c = new WeakReference<>(view);
            this.d = s1.d.g(view2);
            this.e = true;
        }

        public final boolean a() {
            return this.e;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (g2.a.d(this)) {
                return;
            }
            try {
                if (g2.a.d(this)) {
                    return;
                }
                try {
                    p.g(view, "view");
                    View.OnClickListener onClickListener = this.d;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    View view2 = this.c.get();
                    View view3 = this.b.get();
                    if (view2 != null && view3 != null) {
                        b bVar = b.a;
                        b.d(this.a, view2, view3);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    g2.a.b(th, this);
                    return;
                }
                g2.a.b(th, this);
            } catch (Throwable th2) {
                g2.a.b(th2, this);
            }
        }
    }

    /* JADX INFO: renamed from: r1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CodelessLoggingEventListener.kt */
    public static final class C0010b implements AdapterView.OnItemClickListener {
        public EventBinding a;
        public WeakReference<AdapterView<?>> b;
        public WeakReference<View> c;
        public AdapterView.OnItemClickListener d;
        public boolean e;

        public C0010b(EventBinding eventBinding, View view, AdapterView<?> adapterView) {
            p.g(eventBinding, "mapping");
            p.g(view, "rootView");
            p.g(adapterView, "hostView");
            this.a = eventBinding;
            this.b = new WeakReference<>(adapterView);
            this.c = new WeakReference<>(view);
            this.d = adapterView.getOnItemClickListener();
            this.e = true;
        }

        public final boolean a() {
            return this.e;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j2) {
            p.g(view, "view");
            AdapterView.OnItemClickListener onItemClickListener = this.d;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i, j2);
            }
            View view2 = this.c.get();
            AdapterView<?> adapterView2 = this.b.get();
            if (view2 == null || adapterView2 == null) {
                return;
            }
            b bVar = b.a;
            b.d(this.a, view2, adapterView2);
        }
    }

    public static final a b(EventBinding eventBinding, View view, View view2) {
        if (g2.a.d(b.class)) {
            return null;
        }
        try {
            p.g(eventBinding, "mapping");
            p.g(view, "rootView");
            p.g(view2, "hostView");
            return new a(eventBinding, view, view2);
        } catch (Throwable th) {
            g2.a.b(th, b.class);
            return null;
        }
    }

    public static final C0010b c(EventBinding eventBinding, View view, AdapterView<?> adapterView) {
        if (g2.a.d(b.class)) {
            return null;
        }
        try {
            p.g(eventBinding, "mapping");
            p.g(view, "rootView");
            p.g(adapterView, "hostView");
            return new C0010b(eventBinding, view, adapterView);
        } catch (Throwable th) {
            g2.a.b(th, b.class);
            return null;
        }
    }

    public static final void d(EventBinding eventBinding, View view, View view2) {
        if (g2.a.d(b.class)) {
            return;
        }
        try {
            p.g(eventBinding, "mapping");
            p.g(view, "rootView");
            p.g(view2, "hostView");
            String strB = eventBinding.b();
            Bundle bundleB = g.f.b(eventBinding, view, view2);
            a.f(bundleB);
            t.t().execute(new r1.a(strB, bundleB));
        } catch (Throwable th) {
            g2.a.b(th, b.class);
        }
    }

    public static final void e(String str, Bundle bundle) {
        if (g2.a.d(b.class)) {
            return;
        }
        try {
            p.g(str, "$eventName");
            p.g(bundle, "$parameters");
            AppEventsLogger.b.g(t.l()).c(str, bundle);
        } catch (Throwable th) {
            g2.a.b(th, b.class);
        }
    }

    public final void f(Bundle bundle) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            p.g(bundle, "parameters");
            String string = bundle.getString("_valueToSum");
            if (string != null) {
                bundle.putDouble("_valueToSum", w1.g.g(string));
            }
            bundle.putString("_is_fb_codeless", "1");
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
