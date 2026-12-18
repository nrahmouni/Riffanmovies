package com.facebook.internal;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: InstagramCustomTab.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class v extends d {
    public static final a c = new a(null);

    /* JADX INFO: compiled from: InstagramCustomTab.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final Uri a(String str, Bundle bundle) {
            wh.p.g(str, "action");
            if (wh.p.b(str, "oauth")) {
                j0 j0Var = j0.a;
                return j0.g(g0.k(), "oauth/authorize", bundle);
            }
            j0 j0Var2 = j0.a;
            return j0.g(g0.k(), o1.t.w() + "/dialog/" + str, bundle);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, Bundle bundle) {
        super(str, bundle);
        wh.p.g(str, "action");
        b(c.a(str, bundle == null ? new Bundle() : bundle));
    }
}
