package com.mbridge.msdk.reward.request;

import android.content.Context;
import android.os.Build;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.t;

/* JADX INFO: compiled from: RewardMvLoadVideoRequest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class b extends com.mbridge.msdk.foundation.same.net.wrapper.b {
    public b(Context context) {
        super(context);
    }

    public void addExtraParams(String str, e eVar) {
        super.addExtraParams(str, eVar);
        eVar.a("platform", "1");
        eVar.a("os_version", Build.VERSION.RELEASE);
        eVar.a("package_name", k0.t(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext));
        eVar.a("app_version_name", k0.B(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext));
        eVar.a("app_version_code", k0.A(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext) + "");
        eVar.a("orientation", k0.F(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext) + "");
        eVar.a("model", k0.n());
        eVar.a("brand", k0.s());
        eVar.a("gaid", "");
        eVar.a("gaid2", f.c());
        int iS = k0.s(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext);
        eVar.a("network_type", iS + "");
        eVar.a("network_str", k0.a(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext, iS) + "");
        eVar.a("language", k0.p(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext));
        eVar.a("timezone", k0.w());
        eVar.a("useragent", k0.i());
        eVar.a("sdk_version", "MAL_16.9.71");
        eVar.a("screen_size", k0.n(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext) + "x" + k0.m(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext));
        if (com.mbridge.msdk.util.b.a()) {
            eVar.a("gp_version", t.d(((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext));
        }
        eVar.a("version_flag", "1");
        com.mbridge.msdk.foundation.same.net.wrapper.f.a(eVar, ((com.mbridge.msdk.foundation.same.net.wrapper.c) this).mContext);
        com.mbridge.msdk.foundation.same.net.wrapper.f.b(eVar);
        com.mbridge.msdk.foundation.same.net.wrapper.f.d(eVar);
        com.mbridge.msdk.foundation.same.net.wrapper.f.j(eVar);
    }
}
