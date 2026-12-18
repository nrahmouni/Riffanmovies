package com.mbridge.msdk.foundation.same.net.wrapper;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.je;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.r0;

/* JADX INFO: compiled from: CommonRequestParamsForAdd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f {
    public static void a(e eVar, Context context) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            eVar.a("withGP", k0.C() + VersionInfo.MAVEN_GROUP);
            eVar.a("has_wx", k0.D(context) + VersionInfo.MAVEN_GROUP);
            eVar.a("integrated_wx", k0.D() + VersionInfo.MAVEN_GROUP);
            eVar.a("opensdk_ver", k0.B() + VersionInfo.MAVEN_GROUP);
            eVar.a("wx_api_ver", k0.e(com.mbridge.msdk.foundation.controller.c.m().i()) + VersionInfo.MAVEN_GROUP);
            eVar.a(je.a1, k0.r(com.mbridge.msdk.foundation.controller.c.m().d()));
            eVar.a(je.Z0, k0.q(com.mbridge.msdk.foundation.controller.c.m().d()));
            String strJ = k0.j();
            if (!TextUtils.isEmpty(strJ)) {
                eVar.a("hardware", strJ);
            }
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().d() == 1) {
                eVar.a("dnt", "1");
            }
            eVar.a(e.f, com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c() + VersionInfo.MAVEN_GROUP);
            eVar.a("adid_limit", com.mbridge.msdk.foundation.tools.f.a() + VersionInfo.MAVEN_GROUP);
            eVar.a("adid_limit_dev", com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() ? "1" : "0");
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
            eVar.a(e.d, r0.c() + VersionInfo.MAVEN_GROUP);
            eVar.a(e.e, r0.a() + VersionInfo.MAVEN_GROUP);
            eVar.a(e.j, k0.u());
        }
        eVar.a("pkg_source", k0.a(k0.t(context), context));
        if (com.mbridge.msdk.foundation.controller.c.m().j() != null) {
            eVar.a("web_env", com.mbridge.msdk.foundation.controller.c.m().j().toString());
        }
        eVar.a("http_req", MBridgeConstans.API_REUQEST_CATEGORY_APP);
        g.a(eVar, context);
        g(eVar);
    }

    public static void g(e eVar) {
        a(eVar, true);
        i(eVar);
        f(eVar);
        e(eVar);
        a(eVar);
        c(eVar);
        g.a(eVar);
    }

    public static void b(e eVar) {
        eVar.a("api_version", com.mbridge.msdk.foundation.same.a.d);
    }

    public static void c(e eVar) {
        String str = com.mbridge.msdk.util.c.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        eVar.a("cronet_env", str);
    }

    public static void d(e eVar) {
        eVar.a("dyview_type", com.mbridge.msdk.foundation.same.a.w);
    }

    public static void f(e eVar) {
        try {
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.V)) {
                com.mbridge.msdk.foundation.same.a.V = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("b");
            }
            if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.V)) {
                eVar.a("b", com.mbridge.msdk.foundation.same.a.V);
            }
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                com.mbridge.msdk.foundation.same.a.g = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("c");
            }
            if (TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g)) {
                return;
            }
            eVar.a("c", com.mbridge.msdk.foundation.same.a.g);
        } catch (Exception e) {
            o0.b("CommonRequestParamsForAdd", e.getMessage());
        }
    }

    public static void k(e eVar) {
        if (eVar != null) {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                eVar.a(je.B);
                eVar.a("brand");
                eVar.a("screen_size");
                eVar.a("sub_ip");
                eVar.a("network_type");
                eVar.a("useragent");
                eVar.a(je.c0);
                eVar.a("language");
                eVar.a("network_str");
                eVar.a("os_version");
                eVar.a("country_code");
                eVar.a("cronet_env");
                eVar.a("adid_limit");
                eVar.a("adid_limit_dev");
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
                eVar.a(e.d);
                eVar.a(e.e);
                eVar.a("power_rate");
                eVar.a("charging");
                eVar.a("timezone");
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                eVar.a("gaid");
                eVar.a("gaid2");
                eVar.a("az_aid_info");
            }
            g.c(eVar);
        }
    }

    public static void e(e eVar) {
        com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
        if (gVarD == null) {
            gVarD = com.mbridge.msdk.setting.h.b().a();
        }
        if (gVarD.D() == 1) {
            eVar.a("gdpr_consent", com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().e() + VersionInfo.MAVEN_GROUP);
        } else if (gVarD.E0()) {
            eVar.a("gdpr_consent", com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().e() + VersionInfo.MAVEN_GROUP);
        }
        String strF = com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().f();
        if (!TextUtils.isEmpty(strF)) {
            eVar.a("tc_string", strF);
        }
    }

    public static void h(e eVar) {
        String str;
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            eVar.a("withGP", k0.C() + VersionInfo.MAVEN_GROUP);
            eVar.a("has_wx", k0.D(com.mbridge.msdk.foundation.controller.c.m().d()) + VersionInfo.MAVEN_GROUP);
            eVar.a("integrated_wx", k0.D() + VersionInfo.MAVEN_GROUP);
            eVar.a("opensdk_ver", k0.B() + VersionInfo.MAVEN_GROUP);
            eVar.a("wx_api_ver", k0.e(com.mbridge.msdk.foundation.controller.c.m().i()) + VersionInfo.MAVEN_GROUP);
            eVar.a(je.a1, k0.r(com.mbridge.msdk.foundation.controller.c.m().d()));
            eVar.a(je.Z0, k0.q(com.mbridge.msdk.foundation.controller.c.m().d()));
            String strJ = k0.j();
            if (!TextUtils.isEmpty(strJ)) {
                eVar.a("hardware", strJ);
            }
            eVar.a("adid_limit", com.mbridge.msdk.foundation.tools.f.a() + VersionInfo.MAVEN_GROUP);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.b.j()) {
                str = "1";
            } else {
                str = "0";
            }
            eVar.a("adid_limit_dev", str);
        }
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
            eVar.a(e.j, k0.u());
        }
        g.b(eVar);
        a(eVar, false);
        i(eVar);
        f(eVar);
        a(eVar);
        c(eVar);
    }

    public static void i(e eVar) {
        int iA = k0.A();
        if (iA != -1) {
            eVar.a("unknown_source", iA + VersionInfo.MAVEN_GROUP);
        }
    }

    public static void j(e eVar) {
        if (k0.y() == 0) {
            return;
        }
        eVar.a("tun", k0.y() + VersionInfo.MAVEN_GROUP);
    }

    public static void a(e eVar, boolean z) {
        com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
        Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
        if (gVarD != null) {
            if (!TextUtils.isEmpty(gVarD.a()) && z) {
                eVar.a("a_stid", gVarD.a());
            }
            try {
                g.a(eVar, contextD, z, gVarD);
            } catch (Exception e) {
                o0.b("CommonRequestParamsForAdd", e.getMessage());
            }
        }
    }

    public static void a(e eVar) {
        String strB = com.mbridge.msdk.foundation.tools.f.b();
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        eVar.a("az_aid_info", strB);
    }
}
