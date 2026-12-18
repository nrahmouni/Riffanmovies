package androidx.navigation;

import wh.p;

/* JADX INFO: compiled from: NavigatorProvider.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class NavigatorProviderKt {
    public static final <T extends Navigator<? extends NavDestination>> T get(NavigatorProvider navigatorProvider, String str) {
        p.g(navigatorProvider, "<this>");
        p.g(str, "name");
        return (T) navigatorProvider.getNavigator(str);
    }

    public static final <T extends Navigator<? extends NavDestination>> T get(NavigatorProvider navigatorProvider, di.c<T> cVar) {
        p.g(navigatorProvider, "<this>");
        p.g(cVar, "clazz");
        return (T) navigatorProvider.getNavigator(uh.a.a(cVar));
    }

    public static final void plusAssign(NavigatorProvider navigatorProvider, Navigator<? extends NavDestination> navigator) {
        p.g(navigatorProvider, "<this>");
        p.g(navigator, "navigator");
        navigatorProvider.addNavigator(navigator);
    }

    public static final Navigator<? extends NavDestination> set(NavigatorProvider navigatorProvider, String str, Navigator<? extends NavDestination> navigator) {
        p.g(navigatorProvider, "<this>");
        p.g(str, "name");
        p.g(navigator, "navigator");
        return navigatorProvider.addNavigator(str, navigator);
    }
}
