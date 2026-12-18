package com.fyber.inneractive.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class M {
    public final WeakHashMap b = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakHashMap f220a = new WeakHashMap();
    public final C0017j c = new C0017j(16, new H());
    public final C0017j d = new C0017j(16, new I());

    /* JADX WARN: Code duplicated, block: B:11:0x0042 */
    public final void a(Context context, View view, L l) {
        View rootView;
        IAlog.a("%strackView called with context: %s view: %s", new Object[]{"IAVisibilityTracker: ", context, view});
        if (context == null) {
            throw new IllegalStateException("View must be attached to an Activity context");
        }
        Context applicationContext = context.getApplicationContext();
        WeakHashMap weakHashMap = (WeakHashMap) this.b.get(applicationContext);
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            this.b.put(applicationContext, weakHashMap);
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.getWindow() != null) {
                    rootView = activity.getWindow().getDecorView();
                } else {
                    rootView = view.getRootView();
                }
            } else {
                rootView = view.getRootView();
            }
            ViewTreeObserver viewTreeObserver = rootView.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                J j = new J(this, applicationContext);
                viewTreeObserver.addOnPreDrawListener(j);
                this.f220a.put(applicationContext, new Pair(viewTreeObserver, j));
            }
        }
        weakHashMap.put(view, l);
        b();
    }

    public final void b() {
        for (Context context : this.b.keySet()) {
            IAlog.a("%stracking context: %s", new Object[]{"IAVisibilityTracker: ", context});
            WeakHashMap weakHashMap = (WeakHashMap) this.b.get(context);
            if (weakHashMap != null) {
                Iterator it = weakHashMap.keySet().iterator();
                while (it.hasNext()) {
                    IAlog.a("%stracking view: %s", new Object[]{"IAVisibilityTracker: ", (View) it.next()});
                }
            }
        }
    }

    public final void a(View view) {
        IAlog.a("%sunTrackView called with view", new Object[]{"IAVisibilityTracker: "});
        if (view == null) {
            IAlog.a("%sunTrackView called with a null view!", new Object[]{"IAVisibilityTracker: "});
            return;
        }
        Context context = view.getContext();
        if (context == null) {
            IAlog.a("%sview.getContext() returned null!", new Object[]{"IAVisibilityTracker: "});
            return;
        }
        Map map = (Map) this.b.get(context);
        if (map != null) {
            a(context, map, view);
        } else {
            for (Context context2 : new HashSet(this.b.keySet())) {
                WeakHashMap weakHashMap = (WeakHashMap) this.b.get(context2);
                if (weakHashMap != null) {
                    a(context2, weakHashMap, view);
                }
            }
        }
        b();
    }

    public final void a(Context context, Map map, View view) {
        if (map.remove(view) != null) {
            if (IAlog.a <= 2) {
                IAlog.e("removeViewFromContext found view for removal!", new Object[0]);
            }
            if (map.isEmpty()) {
                this.b.remove(context);
                Pair pair = (Pair) this.f220a.get(context);
                if (pair != null) {
                    if (((ViewTreeObserver) pair.first).isAlive()) {
                        ((ViewTreeObserver) pair.first).removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) pair.second);
                    }
                    this.f220a.remove(context);
                }
            }
        }
    }

    public final void a() {
        this.b.clear();
        Iterator it = this.f220a.keySet().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) this.f220a.get((Context) it.next());
            if (pair != null && ((ViewTreeObserver) pair.first).isAlive()) {
                ((ViewTreeObserver) pair.first).removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) pair.second);
            }
        }
        this.f220a.clear();
    }
}
