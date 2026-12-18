package com.fyber.inneractive.sdk.click;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.activities.InternalStoreWebpageActivity;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.network.h0;
import com.fyber.inneractive.sdk.util.C;
import com.fyber.inneractive.sdk.util.F;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.web.W;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class g implements a {
    public W a;
    public boolean b;
    public f c;
    public final g0 d;
    public final com.fyber.inneractive.sdk.util.g e;
    public boolean f = false;

    @Override // com.fyber.inneractive.sdk.click.a
    public final boolean a(Uri uri, r rVar) {
        com.fyber.inneractive.sdk.ignite.m mVar;
        W w;
        com.fyber.inneractive.sdk.ignite.m mVar2 = com.fyber.inneractive.sdk.ignite.m.NONE;
        if (rVar != null) {
            mVar = rVar.l;
            this.b = rVar.k;
            this.a = rVar.j;
        } else {
            mVar = mVar2;
        }
        return mVar != mVar2 && IAConfigManager.O.E.n() && (w = this.a) != null && w.l;
    }

    @Override // com.fyber.inneractive.sdk.click.a
    public final void cancel() {
        this.f = true;
        this.c = null;
    }

    public g(f fVar, g0 g0Var, com.fyber.inneractive.sdk.util.g gVar) {
        this.c = fVar;
        this.d = g0Var;
        this.e = gVar;
    }

    @Override // com.fyber.inneractive.sdk.click.a
    public final b a(Context context, Uri uri, List list) {
        PackageInfo packageInfo;
        C c;
        W w = this.a;
        if (w != null) {
            boolean z = this.b;
            if (w.C) {
                F f = F.FAILED;
                IllegalStateException illegalStateException = new IllegalStateException("Store controller is already open");
                context.getClass();
                c = new C(f, illegalStateException);
            } else {
                w.C = true;
                try {
                    context.getClass();
                } catch (Throwable unused) {
                }
                w.D = true;
                if (w.j.equals("invalid_task_id") && !w.z) {
                    w.d = z ? com.fyber.inneractive.sdk.ignite.m.TRUE_SINGLE_TAP : com.fyber.inneractive.sdk.ignite.m.SINGLE_TAP;
                }
                w.B = z;
                if (w.A) {
                    w.d("onInstallationSuccess();");
                } else if (!w.z) {
                    String str = w.c;
                    try {
                        if (TextUtils.isEmpty(str)) {
                            packageInfo = null;
                        } else {
                            packageInfo = com.fyber.inneractive.sdk.util.o.a.getPackageManager().getPackageInfo(str, 0);
                        }
                    } catch (Exception unused2) {
                    }
                    if (packageInfo != null) {
                        w.d("onInstallationSuccess();");
                    } else if (z) {
                        w.b.a(w.c, new com.fyber.inneractive.sdk.ignite.g(w.f, w.d, w.h.a));
                        w.d("onShowInstallStarted();");
                    }
                }
                try {
                    InternalStoreWebpageActivity.startActivity(context, w.e);
                    c = new C(F.OPENED_INTERNAL_STORE, null);
                } catch (ActivityNotFoundException e) {
                    c = new C(F.FAILED, e);
                }
            }
            Throwable th = c.b;
            if (th == null) {
                IAConfigManager.O.s.b(new h0(new e(this, list, uri), uri.toString()));
                return new b(uri.toString(), q.OPEN_INTERNAL_STORE, "IgniteGooglePlay", null);
            }
            if (list != null) {
                list.add(new j(this.a.k, false, q.OPEN_INTERNAL_STORE, th.toString()));
            }
            return r.a(uri.toString(), "IgniteGooglePlay", "mInternalStoreWebpageController.show has failed");
        }
        return r.a(uri.toString(), "IgniteGooglePlay", "mInternalStoreWebpageController is null");
    }
}
