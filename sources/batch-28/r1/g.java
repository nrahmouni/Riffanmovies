package r1;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.UiThread;
import com.facebook.FacebookException;
import com.facebook.appevents.codeless.internal.EventBinding;
import com.facebook.appevents.codeless.internal.PathComponent;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.j0;
import com.facebook.internal.q;
import com.facebook.internal.x;
import fi.y;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import o1.t;
import wh.p;

/* JADX INFO: compiled from: CodelessMatcher.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class g {
    public static final a f = new a(null);
    public static final String g = g.class.getCanonicalName();
    public static g h;
    public final Handler a;
    public final Set<Activity> b;
    public final Set<c> c;
    public HashSet<String> d;
    public final HashMap<Integer, HashSet<String>> e;

    /* JADX INFO: compiled from: CodelessMatcher.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final synchronized g a() {
            g gVarB;
            if (g.b() == null) {
                g.d(new g(null));
            }
            gVarB = g.b();
            if (gVarB == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
            }
            return gVarB;
        }

        @UiThread
        public final Bundle b(EventBinding eventBinding, View view, View view2) {
            List<s1.a> listC;
            List<b> listA;
            p.g(view, "rootView");
            p.g(view2, "hostView");
            Bundle bundle = new Bundle();
            if (eventBinding != null && (listC = eventBinding.c()) != null) {
                for (s1.a aVar : listC) {
                    if (aVar.d() != null) {
                        if (aVar.d().length() > 0) {
                            bundle.putString(aVar.a(), aVar.d());
                        }
                    }
                    if (aVar.b().size() > 0) {
                        if (p.b(aVar.c(), "relative")) {
                            c.a aVar2 = c.f;
                            List<PathComponent> listB = aVar.b();
                            String simpleName = view2.getClass().getSimpleName();
                            p.f(simpleName, "hostView.javaClass.simpleName");
                            listA = aVar2.a(eventBinding, view2, listB, 0, -1, simpleName);
                        } else {
                            c.a aVar3 = c.f;
                            List<PathComponent> listB2 = aVar.b();
                            String simpleName2 = view.getClass().getSimpleName();
                            p.f(simpleName2, "rootView.javaClass.simpleName");
                            listA = aVar3.a(eventBinding, view, listB2, 0, -1, simpleName2);
                        }
                        for (b bVar : listA) {
                            if (bVar.a() != null) {
                                s1.d dVar = s1.d.a;
                                String strK = s1.d.k(bVar.a());
                                if (strK.length() > 0) {
                                    bundle.putString(aVar.a(), strK);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            return bundle;
        }
    }

    /* JADX INFO: compiled from: CodelessMatcher.kt */
    public static final class b {
        public final WeakReference<View> a;
        public final String b;

        public b(View view, String str) {
            p.g(view, "view");
            p.g(str, "viewMapKey");
            this.a = new WeakReference<>(view);
            this.b = str;
        }

        public final View a() {
            WeakReference<View> weakReference = this.a;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }

        public final String b() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: CodelessMatcher.kt */
    @UiThread
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {
        public static final a f = new a(null);
        public final WeakReference<View> a;
        public List<EventBinding> b;
        public final Handler c;
        public final HashSet<String> d;
        public final String e;

        /* JADX INFO: compiled from: CodelessMatcher.kt */
        public static final class a {
            public a() {
            }

            public /* synthetic */ a(wh.i iVar) {
                this();
            }

            public final List<b> a(EventBinding eventBinding, View view, List<PathComponent> list, int i, int i2, String str) {
                List<View> listB;
                int size;
                List<View> listB2;
                int size2;
                p.g(list, "path");
                p.g(str, "mapKey");
                String str2 = str + '.' + i2;
                ArrayList arrayList = new ArrayList();
                if (view == null) {
                    return arrayList;
                }
                if (i >= list.size()) {
                    arrayList.add(new b(view, str2));
                } else {
                    PathComponent pathComponent = list.get(i);
                    if (p.b(pathComponent.a(), "..")) {
                        ViewParent parent = view.getParent();
                        if ((parent instanceof ViewGroup) && (size = (listB = b((ViewGroup) parent)).size()) > 0) {
                            int i3 = 0;
                            while (true) {
                                int i4 = i3 + 1;
                                arrayList.addAll(a(eventBinding, listB.get(i3), list, i + 1, i3, str2));
                                if (i4 >= size) {
                                    break;
                                }
                                i3 = i4;
                            }
                        }
                        return arrayList;
                    }
                    if (p.b(pathComponent.a(), ".")) {
                        arrayList.add(new b(view, str2));
                        return arrayList;
                    }
                    if (!c(view, pathComponent, i2)) {
                        return arrayList;
                    }
                    if (i == list.size() - 1) {
                        arrayList.add(new b(view, str2));
                    }
                }
                if ((view instanceof ViewGroup) && (size2 = (listB2 = b((ViewGroup) view)).size()) > 0) {
                    int i5 = 0;
                    while (true) {
                        int i6 = i5 + 1;
                        arrayList.addAll(a(eventBinding, listB2.get(i5), list, i + 1, i5, str2));
                        if (i6 >= size2) {
                            break;
                        }
                        i5 = i6;
                    }
                }
                return arrayList;
            }

            public final List<View> b(ViewGroup viewGroup) {
                ArrayList arrayList = new ArrayList();
                int childCount = viewGroup.getChildCount();
                if (childCount > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt.getVisibility() == 0) {
                            p.f(childAt, "child");
                            arrayList.add(childAt);
                        }
                        if (i2 >= childCount) {
                            break;
                        }
                        i = i2;
                    }
                }
                return arrayList;
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
            
                if (wh.p.b(r9.getClass().getSimpleName(), (java.lang.String) r11.get(r11.size() - 1)) != false) goto L16;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean c(android.view.View r9, com.facebook.appevents.codeless.internal.PathComponent r10, int r11) {
                /*
                    Method dump skipped, instruction units count: 321
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: r1.g.c.a.c(android.view.View, com.facebook.appevents.codeless.internal.PathComponent, int):boolean");
            }
        }

        public c(View view, Handler handler, HashSet<String> hashSet, String str) {
            p.g(handler, "handler");
            p.g(hashSet, "listenerSet");
            p.g(str, "activityName");
            this.a = new WeakReference<>(view);
            this.c = handler;
            this.d = hashSet;
            this.e = str;
            handler.postDelayed(this, 200L);
        }

        public final void a(b bVar, View view, EventBinding eventBinding) {
            if (eventBinding == null) {
                return;
            }
            try {
                View viewA = bVar.a();
                if (viewA == null) {
                    return;
                }
                View viewA2 = s1.d.a(viewA);
                if (viewA2 != null && s1.d.a.p(viewA, viewA2)) {
                    e(bVar, view, eventBinding);
                    return;
                }
                String name = viewA.getClass().getName();
                p.f(name, "view.javaClass.name");
                if (y.O(name, "com.facebook.react", false, 2, null)) {
                    return;
                }
                if (!(viewA instanceof AdapterView)) {
                    c(bVar, view, eventBinding);
                } else if (viewA instanceof ListView) {
                    d(bVar, view, eventBinding);
                }
            } catch (Exception e) {
                j0 j0Var = j0.a;
                j0.d0(g.c(), e);
            }
        }

        public final void f(EventBinding eventBinding, View view) {
            if (eventBinding == null || view == null) {
                return;
            }
            String strA = eventBinding.a();
            if ((strA == null || strA.length() == 0) || p.b(eventBinding.a(), this.e)) {
                List<PathComponent> listD = eventBinding.d();
                if (listD.size() > 25) {
                    return;
                }
                Iterator<b> it = f.a(eventBinding, view, listD, 0, -1, this.e).iterator();
                while (it.hasNext()) {
                    a(it.next(), view, eventBinding);
                }
            }
        }

        public final void g() {
            List<EventBinding> list = this.b;
            if (list == null || this.a.get() == null) {
                return;
            }
            int i = 0;
            int size = list.size() - 1;
            if (size < 0) {
                return;
            }
            while (true) {
                int i2 = i + 1;
                f(list.get(i), this.a.get());
                if (i2 > size) {
                    return;
                } else {
                    i = i2;
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0027 */
        public final void c(b bVar, View view, EventBinding eventBinding) {
            boolean z;
            View viewA = bVar.a();
            if (viewA == null) {
                return;
            }
            String strB = bVar.b();
            View.OnClickListener onClickListenerG = s1.d.g(viewA);
            if (onClickListenerG instanceof r1.b.a) {
                if (onClickListenerG != null) {
                    if (((r1.b.a) onClickListenerG).a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnClickListener");
                }
            } else {
                z = false;
            }
            if (!this.d.contains(strB) && !z) {
                viewA.setOnClickListener(r1.b.b(eventBinding, view, viewA));
                this.d.add(strB);
            }
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0029 */
        public final void d(b bVar, View view, EventBinding eventBinding) {
            boolean z;
            AdapterView adapterView = (AdapterView) bVar.a();
            if (adapterView == null) {
                return;
            }
            String strB = bVar.b();
            AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
            if (onItemClickListener instanceof r1.b.b) {
                if (onItemClickListener != null) {
                    if (((r1.b.b) onItemClickListener).a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnItemClickListener");
                }
            } else {
                z = false;
            }
            if (!this.d.contains(strB) && !z) {
                adapterView.setOnItemClickListener(r1.b.c(eventBinding, view, adapterView));
                this.d.add(strB);
            }
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0027 */
        public final void e(b bVar, View view, EventBinding eventBinding) {
            boolean z;
            View viewA = bVar.a();
            if (viewA == null) {
                return;
            }
            String strB = bVar.b();
            View.OnTouchListener onTouchListenerH = s1.d.h(viewA);
            if (onTouchListenerH instanceof h.a) {
                if (onTouchListenerH != null) {
                    if (((h.a) onTouchListenerH).a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener");
                }
            } else {
                z = false;
            }
            if (!this.d.contains(strB) && !z) {
                viewA.setOnTouchListener(h.a(eventBinding, view, viewA));
                this.d.add(strB);
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            g();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            g();
        }

        @Override // java.lang.Runnable
        public void run() {
            View view;
            if (g2.a.d(this)) {
                return;
            }
            try {
                if (g2.a.d(this)) {
                    return;
                }
                try {
                    q qVarF = FetchedAppSettingsManager.f(t.m());
                    if (qVarF != null && qVarF.b()) {
                        List<EventBinding> listB = EventBinding.j.b(qVarF.d());
                        this.b = listB;
                        if (listB == null || (view = this.a.get()) == null) {
                            return;
                        }
                        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.addOnGlobalLayoutListener(this);
                            viewTreeObserver.addOnScrollChangedListener(this);
                        }
                        g();
                    }
                } catch (Throwable th) {
                    g2.a.b(th, this);
                }
            } catch (Throwable th2) {
                g2.a.b(th2, this);
            }
        }
    }

    public g() {
        this.a = new Handler(Looper.getMainLooper());
        Set<Activity> setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        p.f(setNewSetFromMap, "newSetFromMap(WeakHashMap())");
        this.b = setNewSetFromMap;
        this.c = new LinkedHashSet();
        this.d = new HashSet<>();
        this.e = new HashMap<>();
    }

    public /* synthetic */ g(wh.i iVar) {
        this();
    }

    public static final /* synthetic */ g b() {
        if (g2.a.d(g.class)) {
            return null;
        }
        try {
            return h;
        } catch (Throwable th) {
            g2.a.b(th, g.class);
            return null;
        }
    }

    public static final /* synthetic */ String c() {
        if (g2.a.d(g.class)) {
            return null;
        }
        try {
            return g;
        } catch (Throwable th) {
            g2.a.b(th, g.class);
            return null;
        }
    }

    public static final /* synthetic */ void d(g gVar) {
        if (g2.a.d(g.class)) {
            return;
        }
        try {
            h = gVar;
        } catch (Throwable th) {
            g2.a.b(th, g.class);
        }
    }

    public static final void j(g gVar) {
        if (g2.a.d(g.class)) {
            return;
        }
        try {
            p.g(gVar, "this$0");
            gVar.g();
        } catch (Throwable th) {
            g2.a.b(th, g.class);
        }
    }

    @UiThread
    public final void e(Activity activity) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            p.g(activity, "activity");
            if (x.b()) {
                return;
            }
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                this.b.add(activity);
                this.d.clear();
                HashSet<String> hashSet = this.e.get(Integer.valueOf(activity.hashCode()));
                if (hashSet != null) {
                    this.d = hashSet;
                }
                i();
                return;
            }
            throw new FacebookException("Can't add activity to CodelessMatcher on non-UI thread");
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    @UiThread
    public final void f(Activity activity) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            p.g(activity, "activity");
            this.e.remove(Integer.valueOf(activity.hashCode()));
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void g() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            for (Activity activity : this.b) {
                if (activity != null) {
                    View viewE = w1.g.e(activity);
                    String simpleName = activity.getClass().getSimpleName();
                    Handler handler = this.a;
                    HashSet<String> hashSet = this.d;
                    p.f(simpleName, "activityName");
                    this.c.add(new c(viewE, handler, hashSet, simpleName));
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    @UiThread
    public final void h(Activity activity) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            p.g(activity, "activity");
            if (x.b()) {
                return;
            }
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                this.b.remove(activity);
                this.c.clear();
                this.e.put(Integer.valueOf(activity.hashCode()), (HashSet) this.d.clone());
                this.d.clear();
                return;
            }
            throw new FacebookException("Can't remove activity from CodelessMatcher on non-UI thread");
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void i() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                g();
            } else {
                this.a.post(new f(this));
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
