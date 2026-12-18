package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.CallSuper;
import androidx.annotation.RestrictTo;
import ih.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import jh.b0;
import jh.p0;
import jh.q0;
import ki.d;
import ki.h;
import ki.q;
import ki.r;
import wh.p;

/* JADX INFO: compiled from: NavigatorState.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class NavigatorState {
    private final h<List<NavBackStackEntry>> _backStack;
    private final h<Set<NavBackStackEntry>> _transitionsInProgress;
    private final q<List<NavBackStackEntry>> backStack;
    private final ReentrantLock backStackLock = new ReentrantLock(true);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    private boolean isNavigating;
    private final q<Set<NavBackStackEntry>> transitionsInProgress;

    public abstract NavBackStackEntry createBackStackEntry(NavDestination navDestination, Bundle bundle);

    public final q<List<NavBackStackEntry>> getBackStack() {
        return this.backStack;
    }

    public final q<Set<NavBackStackEntry>> getTransitionsInProgress() {
        return this.transitionsInProgress;
    }

    public final boolean isNavigating() {
        return this.isNavigating;
    }

    public void markTransitionComplete(NavBackStackEntry navBackStackEntry) {
        p.g(navBackStackEntry, "entry");
        h<Set<NavBackStackEntry>> hVar = this._transitionsInProgress;
        hVar.setValue(q0.g((Set) hVar.getValue(), navBackStackEntry));
    }

    @CallSuper
    public void onLaunchSingleTop(NavBackStackEntry navBackStackEntry) {
        p.g(navBackStackEntry, "backStackEntry");
        h<List<NavBackStackEntry>> hVar = this._backStack;
        hVar.setValue(b0.o0(b0.l0((Iterable) hVar.getValue(), b0.h0((List) this._backStack.getValue())), navBackStackEntry));
    }

    public void pop(NavBackStackEntry navBackStackEntry, boolean z) {
        p.g(navBackStackEntry, "popUpTo");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            h<List<NavBackStackEntry>> hVar = this._backStack;
            Iterable iterable = (Iterable) hVar.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!(!p.b((NavBackStackEntry) obj, navBackStackEntry))) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            hVar.setValue(arrayList);
            s sVar = s.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void popWithTransition(NavBackStackEntry navBackStackEntry, boolean z) {
        Object objPrevious;
        NavBackStackEntry navBackStackEntry2;
        p.g(navBackStackEntry, "popUpTo");
        h<Set<NavBackStackEntry>> hVar = this._transitionsInProgress;
        hVar.setValue(q0.i((Set) hVar.getValue(), navBackStackEntry));
        List list = (List) this.backStack.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                navBackStackEntry2 = (NavBackStackEntry) objPrevious;
            }
        } while (!(!p.b(navBackStackEntry2, navBackStackEntry) && ((List) this.backStack.getValue()).lastIndexOf(navBackStackEntry2) < ((List) this.backStack.getValue()).lastIndexOf(navBackStackEntry)));
        NavBackStackEntry navBackStackEntry3 = (NavBackStackEntry) objPrevious;
        if (navBackStackEntry3 != null) {
            h<Set<NavBackStackEntry>> hVar2 = this._transitionsInProgress;
            hVar2.setValue(q0.i((Set) hVar2.getValue(), navBackStackEntry3));
        }
        pop(navBackStackEntry, z);
    }

    public void push(NavBackStackEntry navBackStackEntry) {
        p.g(navBackStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            h<List<NavBackStackEntry>> hVar = this._backStack;
            hVar.setValue(b0.o0((Collection) hVar.getValue(), navBackStackEntry));
            s sVar = s.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void pushWithTransition(NavBackStackEntry navBackStackEntry) {
        p.g(navBackStackEntry, "backStackEntry");
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) b0.i0((List) this.backStack.getValue());
        if (navBackStackEntry2 != null) {
            h<Set<NavBackStackEntry>> hVar = this._transitionsInProgress;
            hVar.setValue(q0.i((Set) hVar.getValue(), navBackStackEntry2));
        }
        h<Set<NavBackStackEntry>> hVar2 = this._transitionsInProgress;
        hVar2.setValue(q0.i((Set) hVar2.getValue(), navBackStackEntry));
        push(navBackStackEntry);
    }

    public final void setNavigating(boolean z) {
        this.isNavigating = z;
    }

    public NavigatorState() {
        h<List<NavBackStackEntry>> hVarA = r.a(jh.s.h());
        this._backStack = hVarA;
        h<Set<NavBackStackEntry>> hVarA2 = r.a(p0.b());
        this._transitionsInProgress = hVarA2;
        this.backStack = d.b(hVarA);
        this.transitionsInProgress = d.b(hVarA2);
    }
}
