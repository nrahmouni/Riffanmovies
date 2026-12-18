package com.fyber.inneractive.sdk.flow;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.util.IAlog;
import com.safedk.android.internal.partials.DTExchangeNetworkBridge;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.flow.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class C0043t implements com.fyber.inneractive.sdk.network.E {
    public final /* synthetic */ C0044u a;

    public C0043t(C0044u c0044u) {
        this.a = c0044u;
    }

    public final void a(Object obj, Exception exc, boolean z) {
        String str = (String) obj;
        IAlog.a("IAVideoContentLoader : Remote ui template callback onNetworkResult from cache: %s", new Object[]{Boolean.valueOf(z)});
        if (exc instanceof com.fyber.inneractive.sdk.network.g) {
            return;
        }
        C0044u c0044u = this.a;
        c0044u.getClass();
        if (TextUtils.isEmpty(str) && z) {
            c0044u.a(exc, "Fetched cached template is ".concat(str == null ? "null" : "empty"), true);
            return;
        }
        com.fyber.inneractive.sdk.player.ui.remote.g gVarI = c0044u.i();
        if (gVarI == null) {
            c0044u.a(null, "Flow Manager is null", z);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            boolean z2 = gVarI.a.i;
            StringBuilder sb = new StringBuilder("Unknown error while receiving template: templateContent is: ");
            sb.append(TextUtils.isEmpty(str) ? "null or empty" : "not null and not empty");
            sb.append(" isFromCache: ");
            sb.append(z2);
            c0044u.a(exc, sb.toString(), z2);
            return;
        }
        com.fyber.inneractive.sdk.player.ui.remote.d dVar = gVarI.a;
        dVar.i = z;
        IAlog.a("%s : schedule UI load timeout task with delay: %d", new Object[]{"RemoteUIWebviewController", 10000});
        com.fyber.inneractive.sdk.util.r.b.postDelayed(dVar.k, 10000);
        try {
            DTExchangeNetworkBridge.webviewLoadData(dVar.b, str, "text/html", "UTF-8");
        } catch (Throwable th) {
            IAlog.a("%s : cancel UI load timeout task", new Object[]{"RemoteUIWebviewController"});
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar.k);
            dVar.a(com.fyber.inneractive.sdk.network.events.b.WEB_VIEW_CRASH_ERROR, "Unable load data: " + th.getMessage(), true, null);
        }
    }
}
