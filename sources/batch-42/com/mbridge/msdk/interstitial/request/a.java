package com.mbridge.msdk.interstitial.request;

import android.content.Context;
import android.os.Build;
import com.ironsource.je;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.k0;

/* JADX INFO: compiled from: InterstitialLoadVideoRequest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a extends com.mbridge.msdk.foundation.same.net.wrapper.b {
    public a(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.foundation.same.net.wrapper.a, com.mbridge.msdk.foundation.same.net.wrapper.c
    public void addExtraParams(String str, e eVar) {
        super.addExtraParams(str, eVar);
        eVar.a(je.G, "1");
        eVar.a("os_version", Build.VERSION.RELEASE);
        eVar.a("package_name", k0.t(this.mContext));
        eVar.a("app_version_name", k0.B(this.mContext));
        eVar.a("app_version_code", k0.A(this.mContext) + VersionInfo.MAVEN_GROUP);
        eVar.a("orientation", k0.F(this.mContext) + VersionInfo.MAVEN_GROUP);
        eVar.a(je.B, k0.n());
        eVar.a("brand", k0.s());
        eVar.a("gaid", VersionInfo.MAVEN_GROUP);
        eVar.a("gaid2", f.c());
        int iS = k0.s(this.mContext);
        eVar.a("network_type", iS + VersionInfo.MAVEN_GROUP);
        eVar.a("network_str", k0.a(this.mContext, iS) + VersionInfo.MAVEN_GROUP);
        eVar.a("language", k0.p(this.mContext));
        eVar.a("timezone", k0.w());
        eVar.a("useragent", k0.i());
        eVar.a("sdk_version", "MAL_16.9.71");
        eVar.a("screen_size", k0.n(this.mContext) + "x" + k0.m(this.mContext));
        com.mbridge.msdk.foundation.same.net.wrapper.f.a(eVar, this.mContext);
        com.mbridge.msdk.foundation.same.net.wrapper.f.b(eVar);
        com.mbridge.msdk.foundation.same.net.wrapper.f.d(eVar);
        com.mbridge.msdk.foundation.same.net.wrapper.f.j(eVar);
    }
}
