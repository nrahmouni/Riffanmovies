package androidx.navigation;

import androidx.annotation.IdRes;
import wh.p;

/* JADX INFO: compiled from: NavGraph.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class NavGraphKt {
    public static final boolean contains(NavGraph navGraph, @IdRes int i) {
        p.g(navGraph, "<this>");
        return navGraph.findNode(i) != null;
    }

    public static final NavDestination get(NavGraph navGraph, @IdRes int i) {
        p.g(navGraph, "<this>");
        NavDestination navDestinationFindNode = navGraph.findNode(i);
        if (navDestinationFindNode != null) {
            return navDestinationFindNode;
        }
        throw new IllegalArgumentException("No destination for " + i + " was found in " + navGraph);
    }

    public static final void plusAssign(NavGraph navGraph, NavDestination navDestination) {
        p.g(navGraph, "<this>");
        p.g(navDestination, "node");
        navGraph.addDestination(navDestination);
    }

    public static final boolean contains(NavGraph navGraph, String str) {
        p.g(navGraph, "<this>");
        p.g(str, "route");
        return navGraph.findNode(str) != null;
    }

    public static final NavDestination get(NavGraph navGraph, String str) {
        p.g(navGraph, "<this>");
        p.g(str, "route");
        NavDestination navDestinationFindNode = navGraph.findNode(str);
        if (navDestinationFindNode != null) {
            return navDestinationFindNode;
        }
        throw new IllegalArgumentException("No destination for " + str + " was found in " + navGraph);
    }

    public static final void minusAssign(NavGraph navGraph, NavDestination navDestination) {
        p.g(navGraph, "<this>");
        p.g(navDestination, "node");
        navGraph.remove(navDestination);
    }

    public static final void plusAssign(NavGraph navGraph, NavGraph navGraph2) {
        p.g(navGraph, "<this>");
        p.g(navGraph2, "other");
        navGraph.addAll(navGraph2);
    }
}
