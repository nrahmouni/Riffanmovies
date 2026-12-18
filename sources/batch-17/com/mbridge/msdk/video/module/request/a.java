package com.mbridge.msdk.video.module.request;

import android.content.Context;
import android.os.Build;
import com.mbridge.msdk.foundation.same.net.wrapper.c;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.k0;

/* JADX INFO: compiled from: BaseVideoViewRequest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a extends c {
    public a(Context context) {
        super(context);
    }

    public void addExtraParams(String str, e eVar) {
        super.addExtraParams(str, eVar);
        eVar.a("platform", "1");
        eVar.a("os_version", Build.VERSION.RELEASE);
        eVar.a("package_name", k0.t(((c) this).mContext));
        eVar.a("app_version_name", k0.B(((c) this).mContext));
        eVar.a("app_version_code", k0.A(((c) this).mContext) + "");
        eVar.a("orientation", k0.F(((c) this).mContext) + "");
        eVar.a("model", k0.n());
        eVar.a("brand", k0.s());
        eVar.a("mnc", k0.r(((c) this).mContext));
        eVar.a("mcc", k0.q(((c) this).mContext));
        eVar.a("gaid", "");
        eVar.a("gaid2", f.c());
        int iS = k0.s(((c) this).mContext);
        eVar.a("network_type", iS + "");
        eVar.a("network_str", k0.a(((c) this).mContext, iS) + "");
        eVar.a("language", k0.p(((c) this).mContext));
        eVar.a("timezone", k0.w());
        eVar.a("useragent", k0.i());
        eVar.a("sdk_version", "MAL_16.9.71");
        eVar.a("screen_size", k0.n(((c) this).mContext) + "x" + k0.m(((c) this).mContext));
    }
}
