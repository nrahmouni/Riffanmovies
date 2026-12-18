package p1;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import androidx.annotation.UiThread;
import com.facebook.appevents.x;
import fi.b0;
import fi.y;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.text.Regex;
import w1.g;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: MetadataViewObserver.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class f implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public static final a e = new a(null);
    public static final Map<Integer, f> f = new HashMap();
    public final Set<String> a;
    public final Handler b;
    public final WeakReference<Activity> c;
    public final AtomicBoolean d;

    /* JADX INFO: compiled from: MetadataViewObserver.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        public final String c(String str, String str2) {
            return p.b("r2", str) ? new Regex("[^\\d.]").replace(str2, "") : str2;
        }

        @UiThread
        public final void e(Activity activity) {
            p.g(activity, "activity");
            int iHashCode = activity.hashCode();
            Map mapB = f.b();
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object fVar = mapB.get(numValueOf);
            if (fVar == null) {
                fVar = new f(activity, null);
                mapB.put(numValueOf, fVar);
            }
            f.c((f) fVar);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:21:0x004e */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void d(Map<String, String> map, String str, String str2) {
            switch (str.hashCode()) {
                case 3585:
                    if (str.equals("r3")) {
                        if (y.O(str2, "m", false, 2, null) || y.O(str2, "b", false, 2, null) || y.O(str2, "ge", false, 2, null)) {
                            str2 = "m";
                        } else {
                            str2 = "f";
                        }
                    }
                    map.put(str, str2);
                    return;
                case 3586:
                    if (str.equals("r4")) {
                        str2 = new Regex("[^a-z]+").replace(str2, "");
                    }
                    map.put(str, str2);
                    return;
                case 3587:
                    if (str.equals("r5")) {
                        str2 = new Regex("[^a-z]+").replace(str2, "");
                    }
                    map.put(str, str2);
                    return;
                case 3588:
                    if (str.equals("r6") && b0.U(str2, "-", false, 2, null)) {
                        Object[] array = new Regex("-").split(str2, 0).toArray(new String[0]);
                        if (array != null) {
                            str2 = ((String[]) array)[0];
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                    }
                    map.put(str, str2);
                    return;
                default:
                    map.put(str, str2);
                    return;
            }
        }
    }

    public f(Activity activity) {
        this.a = new LinkedHashSet();
        this.b = new Handler(Looper.getMainLooper());
        this.c = new WeakReference<>(activity);
        this.d = new AtomicBoolean(false);
    }

    public /* synthetic */ f(Activity activity, i iVar) {
        this(activity);
    }

    public static final /* synthetic */ Map b() {
        if (g2.a.d(f.class)) {
            return null;
        }
        try {
            return f;
        } catch (Throwable th) {
            g2.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ void c(f fVar) {
        if (g2.a.d(f.class)) {
            return;
        }
        try {
            fVar.h();
        } catch (Throwable th) {
            g2.a.b(th, f.class);
        }
    }

    public static final void e(View view, f fVar) {
        if (g2.a.d(f.class)) {
            return;
        }
        try {
            p.g(view, "$view");
            p.g(fVar, "this$0");
            if (view instanceof EditText) {
                fVar.f(view);
            }
        } catch (Throwable th) {
            g2.a.b(th, f.class);
        }
    }

    public final void d(final View view) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            g(new Runnable() { // from class: p1.e
                @Override // java.lang.Runnable
                public final void run() {
                    f.e(view, this);
                }
            });
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:53:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:54:0x009d */
    /* JADX WARN: Code duplicated, block: B:56:0x005f */
    public final void f(View view) {
        boolean z;
        boolean z2;
        if (g2.a.d(this)) {
            return;
        }
        try {
            String string = ((EditText) view).getText().toString();
            if (string != null) {
                String string2 = b0.e1(string).toString();
                if (string2 != null) {
                    String lowerCase = string2.toLowerCase();
                    p.f(lowerCase, "(this as java.lang.String).toLowerCase()");
                    if (lowerCase.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z && !this.a.contains(lowerCase) && lowerCase.length() <= 100) {
                        this.a.add(lowerCase);
                        HashMap map = new HashMap();
                        List<String> listB = c.b(view);
                        List<String> listA = null;
                        for (d dVar : d.d.c()) {
                            a aVar = e;
                            String strC = aVar.c(dVar.c(), lowerCase);
                            if (dVar.d().length() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                c cVar = c.a;
                                if (c.f(strC, dVar.d())) {
                                    c cVar2 = c.a;
                                    if (c.e(listB, dVar.b())) {
                                        aVar.d(map, dVar.c(), strC);
                                    } else {
                                        if (listA == null) {
                                            listA = c.a(view);
                                        }
                                        if (c.e(listA, dVar.b())) {
                                            aVar.d(map, dVar.c(), strC);
                                        }
                                    }
                                }
                            } else {
                                c cVar3 = c.a;
                                if (c.e(listB, dVar.b())) {
                                    aVar.d(map, dVar.c(), strC);
                                } else {
                                    if (listA == null) {
                                        listA = c.a(view);
                                    }
                                    if (c.e(listA, dVar.b())) {
                                        aVar.d(map, dVar.c(), strC);
                                    }
                                }
                            }
                        }
                        x.b.e(map);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void g(Runnable runnable) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.b.post(runnable);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void h() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (this.d.getAndSet(true)) {
                return;
            }
            g gVar = g.a;
            View viewE = g.e(this.c.get());
            if (viewE == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = viewE.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnGlobalFocusChangeListener(this);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (view != null) {
                d(view);
            }
            if (view2 != null) {
                d(view2);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
