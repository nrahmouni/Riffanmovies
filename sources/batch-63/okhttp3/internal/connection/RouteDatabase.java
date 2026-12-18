package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.Route;
import wh.p;

/* JADX INFO: compiled from: RouteDatabase.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class RouteDatabase {
    private final Set<Route> failedRoutes = new LinkedHashSet();

    public final synchronized void connected(Route route) {
        p.g(route, "route");
        this.failedRoutes.remove(route);
    }

    public final synchronized void failed(Route route) {
        p.g(route, "failedRoute");
        this.failedRoutes.add(route);
    }

    public final synchronized boolean shouldPostpone(Route route) {
        p.g(route, "route");
        return this.failedRoutes.contains(route);
    }
}
