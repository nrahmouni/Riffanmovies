package sg.bigo.ads.core.mraid;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sg.bigo.ads.common.utils.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class p {

    @NonNull
    public final WeakReference<View> a;

    @Nullable
    public b d;
    public boolean e;

    @NonNull
    private final ViewTreeObserver.OnPreDrawListener i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private WeakReference<ViewTreeObserver> f81j;
    public float f = -1.0f;
    public Rect g = new Rect();
    public boolean h = false;

    @NonNull
    public final Handler c = new Handler();

    @NonNull
    public final a b = new a();

    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0089 */
        @Override // java.lang.Runnable
        public final void run() {
            View view;
            float f;
            p pVar = p.this;
            boolean z = false;
            pVar.e = false;
            if (pVar.d == null || (view = pVar.a.get()) == null) {
                return;
            }
            Rect rect = new Rect();
            view.getLocalVisibleRect(rect);
            Rect rect2 = new Rect();
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect2);
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            boolean zIsShown = view.isShown();
            float f2 = 0.0f;
            boolean z2 = view.getAlpha() == 0.0f;
            List arrayList = new ArrayList();
            if (globalVisibleRect && zIsShown && !z2) {
                Pair pairA = p.a(rect2, view);
                if (((Boolean) pairA.first).booleanValue()) {
                    f = 0.0f;
                } else {
                    m mVar = new m((List) pairA.second, iArr);
                    float fA = mVar.a();
                    float width = view.getWidth() * view.getHeight();
                    float fWidth = rect.width() * rect.height();
                    if (width > 0.0f) {
                        float f3 = (fWidth * 100.0f) / width;
                        f = ((fWidth - fA) * 100.0f) / width;
                        f2 = f3;
                    } else {
                        f = 0.0f;
                    }
                    arrayList = mVar.a;
                }
            } else {
                f = 0.0f;
            }
            p pVar2 = p.this;
            if (f2 == pVar2.f && rect.equals(pVar2.g)) {
                return;
            }
            p pVar3 = p.this;
            if (pVar3.h) {
                f2 = f;
            }
            pVar3.f = f2;
            pVar3.g = rect;
            DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
            p pVar4 = p.this;
            if (pVar4.h) {
                b bVar = pVar4.d;
                if (globalVisibleRect && zIsShown && !z2) {
                    z = true;
                }
                bVar.a(z, new sg.bigo.ads.core.mraid.b(pVar4.f, p.a(pVar4.g, displayMetrics.densityDpi), p.a(arrayList, displayMetrics.densityDpi)));
                return;
            }
            b bVar2 = pVar4.d;
            if (globalVisibleRect && zIsShown && !z2) {
                z = true;
            }
            bVar2.a(z, new sg.bigo.ads.core.mraid.b(pVar4.f, p.a(pVar4.g, displayMetrics.densityDpi), null));
        }
    }

    public interface b {
        void a(boolean z, sg.bigo.ads.core.mraid.b bVar);
    }

    public p(@NonNull View view) {
        String str;
        this.a = new WeakReference<>(view);
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: sg.bigo.ads.core.mraid.p.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                p pVar = p.this;
                if (!pVar.e) {
                    pVar.e = true;
                    pVar.c.postDelayed(pVar.b, 500L);
                }
                return true;
            }
        };
        this.i = onPreDrawListener;
        this.f81j = new WeakReference<>(null);
        Context context = view.getContext();
        ViewTreeObserver viewTreeObserver = this.f81j.get();
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            View viewA = u.a(context, view);
            if (viewA == null) {
                str = "Unable to set Visibility Tracker due to no available root view.";
            } else {
                ViewTreeObserver viewTreeObserver2 = viewA.getViewTreeObserver();
                if (viewTreeObserver2.isAlive()) {
                    this.f81j = new WeakReference<>(viewTreeObserver2);
                    viewTreeObserver2.addOnPreDrawListener(onPreDrawListener);
                    return;
                }
                str = "Visibility Tracker was unable to track views because the root view tree observer was not alive";
            }
            sg.bigo.ads.common.t.a.a(0, "VisibilityTracker", str);
        }
    }

    public static Rect a(Rect rect, int i) {
        return new Rect((rect.left * 160) / i, (rect.top * 160) / i, (rect.right * 160) / i, (rect.bottom * 160) / i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
    public static /* synthetic */ Pair a(Rect rect, View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ViewGroup viewGroup = (ViewGroup) view.getRootView();
        loop0: while (true) {
            ?? r2 = view;
            view = (ViewGroup) view.getParent();
            while (true) {
                z = true;
                if (view == 0) {
                    z = false;
                    break loop0;
                }
                if (view.getAlpha() == 0.0f) {
                    break loop0;
                }
                for (int iIndexOfChild = view.indexOfChild(r2) + 1; iIndexOfChild < view.getChildCount(); iIndexOfChild++) {
                    View childAt = view.getChildAt(iIndexOfChild);
                    if (childAt.getVisibility() == 0) {
                        Rect rect2 = new Rect();
                        childAt.getGlobalVisibleRect(rect2);
                        if (Rect.intersects(rect, rect2)) {
                            arrayList.add(new Rect(Math.max(rect.left, rect2.left), Math.max(rect.top, rect2.top), Math.min(rect.right, rect2.right), Math.min(rect.bottom, rect2.bottom)));
                        }
                    }
                }
                if (view != viewGroup) {
                    break;
                }
                view = 0;
            }
        }
        return new Pair(Boolean.valueOf(z), arrayList);
    }

    public static /* synthetic */ List a(List list, int i) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((Rect) it.next(), i));
        }
        return arrayList;
    }
}
