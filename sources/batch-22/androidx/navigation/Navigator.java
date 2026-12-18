package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.CallSuper;
import androidx.navigation.NavDestination;
import ih.s;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import jh.b0;
import kotlin.sequences.SequencesKt___SequencesKt;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: Navigator.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class Navigator<D extends NavDestination> {
    private NavigatorState _state;
    private boolean isAttached;

    /* JADX INFO: compiled from: Navigator.kt */
    public interface Extras {
    }

    /* JADX INFO: compiled from: Navigator.kt */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Name {
        String value();
    }

    public abstract D createDestination();

    public NavDestination navigate(D d, Bundle bundle, NavOptions navOptions, Extras extras) {
        p.g(d, "destination");
        return d;
    }

    public void onRestoreState(Bundle bundle) {
        p.g(bundle, "savedState");
    }

    public Bundle onSaveState() {
        return null;
    }

    public boolean popBackStack() {
        return true;
    }

    public final NavigatorState getState() {
        NavigatorState navigatorState = this._state;
        if (navigatorState != null) {
            return navigatorState;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
    }

    public final boolean isAttached() {
        return this.isAttached;
    }

    public void navigate(List<NavBackStackEntry> list, final NavOptions navOptions, final Extras extras) {
        p.g(list, "entries");
        Iterator it = SequencesKt___SequencesKt.r(SequencesKt___SequencesKt.y(b0.J(list), new l<NavBackStackEntry, NavBackStackEntry>(this) { // from class: androidx.navigation.Navigator.navigate.1
            public final /* synthetic */ Navigator<D> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public final NavBackStackEntry invoke(NavBackStackEntry navBackStackEntry) {
                NavDestination navDestinationNavigate;
                p.g(navBackStackEntry, "backStackEntry");
                NavDestination destination = navBackStackEntry.getDestination();
                if (!(destination instanceof NavDestination)) {
                    destination = null;
                }
                if (destination != null && (navDestinationNavigate = this.this$0.navigate(destination, navBackStackEntry.getArguments(), navOptions, extras)) != null) {
                    return p.b(navDestinationNavigate, destination) ? navBackStackEntry : this.this$0.getState().createBackStackEntry(navDestinationNavigate, navDestinationNavigate.addInDefaultArgs(navBackStackEntry.getArguments()));
                }
                return null;
            }
        })).iterator();
        while (it.hasNext()) {
            getState().push((NavBackStackEntry) it.next());
        }
    }

    @CallSuper
    public void onAttach(NavigatorState navigatorState) {
        p.g(navigatorState, "state");
        this._state = navigatorState;
        this.isAttached = true;
    }

    public void onLaunchSingleTop(NavBackStackEntry navBackStackEntry) {
        p.g(navBackStackEntry, "backStackEntry");
        NavDestination destination = navBackStackEntry.getDestination();
        if (!(destination instanceof NavDestination)) {
            destination = null;
        }
        if (destination == null) {
            return;
        }
        navigate(destination, null, NavOptionsBuilderKt.navOptions(new l<NavOptionsBuilder, s>() { // from class: androidx.navigation.Navigator.onLaunchSingleTop.1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((NavOptionsBuilder) obj);
                return s.a;
            }

            public final void invoke(NavOptionsBuilder navOptionsBuilder) {
                p.g(navOptionsBuilder, "$this$navOptions");
                navOptionsBuilder.setLaunchSingleTop(true);
            }
        }), null);
        getState().onLaunchSingleTop(navBackStackEntry);
    }

    public void popBackStack(NavBackStackEntry navBackStackEntry, boolean z) {
        p.g(navBackStackEntry, "popUpTo");
        List list = (List) getState().getBackStack().getValue();
        if (!list.contains(navBackStackEntry)) {
            throw new IllegalStateException(("popBackStack was called with " + navBackStackEntry + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        NavBackStackEntry navBackStackEntry2 = null;
        while (popBackStack()) {
            navBackStackEntry2 = (NavBackStackEntry) listIterator.previous();
            if (p.b(navBackStackEntry2, navBackStackEntry)) {
                break;
            }
        }
        if (navBackStackEntry2 != null) {
            getState().pop(navBackStackEntry2, z);
        }
    }
}
