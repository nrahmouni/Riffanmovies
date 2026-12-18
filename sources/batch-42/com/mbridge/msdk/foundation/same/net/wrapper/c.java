package com.mbridge.msdk.foundation.same.net.wrapper;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.je;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.vi;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.out.CustomInfoManager;
import com.mbridge.msdk.tracker.network.k;
import com.mbridge.msdk.tracker.network.l;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CommonAsyncHttpRequest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c {
    private static final String TAG = "c";
    public Context mContext;

    private String asUrlParams(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            StringBuilder sb = new StringBuilder();
            try {
                for (String str : map.keySet()) {
                    if (!TextUtils.isEmpty(str)) {
                        String str2 = map.get(str);
                        if (TextUtils.isEmpty(str2)) {
                            str2 = VersionInfo.MAVEN_GROUP;
                        }
                        sb.append("&");
                        sb.append(str);
                        sb.append("=");
                        sb.append(str2);
                    }
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b(TAG, e.getMessage());
                }
                sb = null;
            }
            if (sb != null && sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }

    private static com.mbridge.msdk.tracker.network.h<?> createRequest(int i, int i2, String str, com.mbridge.msdk.foundation.same.net.b bVar, String str2, long j) {
        if (i == 0) {
            return new k(i2, str, str2, j, new i(bVar));
        }
        if (i != 1) {
            return null;
        }
        return new com.mbridge.msdk.tracker.network.i(i2, str, str2, j, new i(bVar));
    }

    /* JADX WARN: Code duplicated, block: B:100:? */
    /* JADX WARN: Code duplicated, block: B:101:? */
    /* JADX WARN: Code duplicated, block: B:18:0x005b */
    /* JADX WARN: Code duplicated, block: B:20:0x006e */
    /* JADX WARN: Code duplicated, block: B:25:0x0087 */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:35:0x00af */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc */
    /* JADX WARN: Code duplicated, block: B:43:0x00db */
    /* JADX WARN: Code duplicated, block: B:44:0x00dd */
    /* JADX WARN: Code duplicated, block: B:52:0x0100 */
    /* JADX WARN: Code duplicated, block: B:53:0x0102 */
    /* JADX WARN: Code duplicated, block: B:56:0x0122 */
    /* JADX WARN: Code duplicated, block: B:58:0x012e */
    /* JADX WARN: Code duplicated, block: B:66:0x0167 */
    /* JADX WARN: Code duplicated, block: B:68:0x0173 */
    /* JADX WARN: Code duplicated, block: B:69:0x0175 */
    /* JADX WARN: Code duplicated, block: B:70:0x018e */
    /* JADX WARN: Code duplicated, block: B:73:0x0199 */
    /* JADX WARN: Code duplicated, block: B:78:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:79:0x01ba */
    /* JADX WARN: Code duplicated, block: B:83:0x01d2 */
    /* JADX WARN: Code duplicated, block: B:87:0x01eb */
    /* JADX WARN: Code duplicated, block: B:98:0x0081 */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0175, please report this as an issue */
    private void post(int i, String str, e eVar, com.mbridge.msdk.foundation.same.net.b bVar, boolean z, boolean z2, String str2, long j) {
        Exception e;
        e eVar2;
        e eVar3;
        boolean zContains;
        String str3;
        String str4;
        JSONArray jSONArrayB;
        String str5;
        com.mbridge.msdk.setting.g gVarD;
        com.mbridge.msdk.setting.a aVarJ;
        com.mbridge.msdk.tracker.network.h<?> hVarCreateRequest;
        String str6;
        String str7;
        com.mbridge.msdk.setting.g gVarD2;
        int iY0;
        String strK;
        String str8;
        int iK;
        Exception e2;
        if (eVar == null) {
            try {
                eVar2 = new e();
            } catch (Exception e3) {
                e = e3;
                eVar2 = eVar;
                o0.a(TAG, e.getMessage());
                eVar3 = eVar2;
                o0.c(TAG, "post url = " + str);
                zContains = str.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().d);
                str3 = VersionInfo.MAVEN_GROUP;
                if (zContains) {
                    gVarD2 = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                    if (gVarD2 != null) {
                        iK = gVarD2.K();
                        try {
                            str8 = eVar3.a().get(vi.a);
                            if (!z2) {
                                try {
                                    if (!com.mbridge.msdk.foundation.same.report.b.a(gVarD2, str8)) {
                                        return;
                                    }
                                } catch (Exception e4) {
                                    e2 = e4;
                                    e2.printStackTrace();
                                }
                            }
                        } catch (Exception e5) {
                            e2 = e5;
                            str8 = VersionInfo.MAVEN_GROUP;
                        }
                        strK = gVarD2.k();
                        iY0 = gVarD2.y0();
                        eVar3.a("a_stid", gVarD2.a());
                    } else {
                        iY0 = 0;
                        strK = "UNKNOWN";
                        str8 = VersionInfo.MAVEN_GROUP;
                        iK = 1;
                    }
                    eVar3.a("country_code", strK);
                    try {
                        if (iK == 2) {
                            if (!TextUtils.isEmpty(str8)) {
                                return;
                            }
                            if (com.mbridge.msdk.foundation.same.report.b.a(gVarD2, str8)) {
                                if (iY0 != 1) {
                                }
                                com.mbridge.msdk.foundation.same.net.f.b().a(com.mbridge.msdk.foundation.same.net.utils.d.h().j, com.mbridge.msdk.foundation.same.net.utils.d.h().n, eVar3.toString(), false, bVar);
                                return;
                            } else if (z2) {
                                if (iY0 != 1) {
                                    return;
                                }
                                com.mbridge.msdk.foundation.same.net.f.b().a(com.mbridge.msdk.foundation.same.net.utils.d.h().j, com.mbridge.msdk.foundation.same.net.utils.d.h().n, eVar3.toString(), false, bVar);
                                return;
                            }
                        } else if (iK == 1) {
                            com.mbridge.msdk.foundation.same.net.f.b().a(com.mbridge.msdk.foundation.same.net.utils.d.h().j, com.mbridge.msdk.foundation.same.net.utils.d.h().n, eVar3.toString(), false, bVar);
                            return;
                        }
                    } catch (Exception e6) {
                        e6.printStackTrace();
                    }
                } else {
                    if (str.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().h)) {
                        if (str.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().d0)) {
                            if (eVar3 != null) {
                                str4 = str + "?" + eVar3.toString();
                            } else {
                                str4 = str;
                            }
                            jSONArrayB = com.mbridge.msdk.foundation.db.middle.b.a().b();
                            if (jSONArrayB != null) {
                                String string = jSONArrayB.toString();
                                eVar3 = new e();
                                eVar3.a(e.k, string);
                            }
                            str5 = str4;
                        }
                        hVarCreateRequest = createRequest(i, 1, str5, bVar, str2, j);
                        if (hVarCreateRequest != null) {
                            if (eVar3 != null) {
                                str6 = eVar3.a().get("local_rid");
                                if (TextUtils.isEmpty(str6)) {
                                    str6 = VersionInfo.MAVEN_GROUP;
                                }
                                hVarCreateRequest.a("local_id", str6);
                                str7 = eVar3.a().get("ad_type");
                                if (!TextUtils.isEmpty(str7)) {
                                    str3 = str7;
                                }
                                hVarCreateRequest.a("ad_type", str3);
                                hVarCreateRequest.a(eVar3.a());
                            }
                            hVarCreateRequest.d(canTrack());
                            hVarCreateRequest.b("Content-Type", "application/x-www-form-urlencoded");
                            l.a().b().a(hVarCreateRequest);
                        }
                    }
                    gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                    if (gVarD != null) {
                        com.mbridge.msdk.foundation.same.net.f.b().a(com.mbridge.msdk.foundation.same.net.utils.d.h().l, com.mbridge.msdk.foundation.same.net.utils.d.h().p, eVar3.toString(), false, bVar);
                        return;
                    }
                }
                str5 = str;
                hVarCreateRequest = createRequest(i, 1, str5, bVar, str2, j);
                if (hVarCreateRequest != null) {
                    if (eVar3 != null) {
                        str6 = eVar3.a().get("local_rid");
                        if (TextUtils.isEmpty(str6)) {
                            str6 = VersionInfo.MAVEN_GROUP;
                        }
                        hVarCreateRequest.a("local_id", str6);
                        str7 = eVar3.a().get("ad_type");
                        if (!TextUtils.isEmpty(str7)) {
                            str3 = str7;
                        }
                        hVarCreateRequest.a("ad_type", str3);
                        hVarCreateRequest.a(eVar3.a());
                    }
                    hVarCreateRequest.d(canTrack());
                    hVarCreateRequest.b("Content-Type", "application/x-www-form-urlencoded");
                    l.a().b().a(hVarCreateRequest);
                }
            }
        } else {
            eVar2 = eVar;
        }
        try {
            addExtraParams(str, eVar2);
            f.k(eVar2);
            com.mbridge.msdk.foundation.same.net.e eVarA = com.mbridge.msdk.foundation.same.net.utils.c.b().a(eVar2);
            if (eVarA != null && bVar != null) {
                bVar.onSuccess(eVarA);
                return;
            }
        } catch (Exception e7) {
            e = e7;
            o0.a(TAG, e.getMessage());
        }
        eVar3 = eVar2;
        o0.c(TAG, "post url = " + str);
        zContains = str.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().d);
        str3 = VersionInfo.MAVEN_GROUP;
        if (zContains) {
            gVarD2 = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (gVarD2 != null) {
                iK = gVarD2.K();
                try {
                    str8 = eVar3.a().get(vi.a);
                    if (!z2) {
                        try {
                            if (!com.mbridge.msdk.foundation.same.report.b.a(gVarD2, str8)) {
                                return;
                            }
                        } catch (Exception e8) {
                            e2 = e8;
                            e2.printStackTrace();
                        }
                    }
                } catch (Exception e9) {
                    e2 = e9;
                    str8 = VersionInfo.MAVEN_GROUP;
                }
                strK = gVarD2.k();
                iY0 = gVarD2.y0();
                eVar3.a("a_stid", gVarD2.a());
            } else {
                iY0 = 0;
                strK = "UNKNOWN";
                str8 = VersionInfo.MAVEN_GROUP;
                iK = 1;
            }
            eVar3.a("country_code", strK);
            try {
                if (iK == 2) {
                    if (!TextUtils.isEmpty(str8)) {
                        return;
                    }
                    if (com.mbridge.msdk.foundation.same.report.b.a(gVarD2, str8)) {
                        if (iY0 != 1 || iY0 == 3) {
                            com.mbridge.msdk.foundation.same.net.f.b().a(com.mbridge.msdk.foundation.same.net.utils.d.h().j, com.mbridge.msdk.foundation.same.net.utils.d.h().n, eVar3.toString(), false, bVar);
                            return;
                        }
                    } else if (z2) {
                        if (iY0 != 1 && iY0 != 3) {
                            return;
                        }
                        com.mbridge.msdk.foundation.same.net.f.b().a(com.mbridge.msdk.foundation.same.net.utils.d.h().j, com.mbridge.msdk.foundation.same.net.utils.d.h().n, eVar3.toString(), false, bVar);
                        return;
                    }
                } else if (iK == 1) {
                    com.mbridge.msdk.foundation.same.net.f.b().a(com.mbridge.msdk.foundation.same.net.utils.d.h().j, com.mbridge.msdk.foundation.same.net.utils.d.h().n, eVar3.toString(), false, bVar);
                    return;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else {
            if (str.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().h)) {
                if (str.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().d0)) {
                    if (eVar3 != null) {
                        str4 = str + "?" + eVar3.toString();
                    } else {
                        str4 = str;
                    }
                    jSONArrayB = com.mbridge.msdk.foundation.db.middle.b.a().b();
                    if (jSONArrayB != null) {
                        String string2 = jSONArrayB.toString();
                        eVar3 = new e();
                        eVar3.a(e.k, string2);
                    }
                    str5 = str4;
                }
                hVarCreateRequest = createRequest(i, 1, str5, bVar, str2, j);
                if (hVarCreateRequest != null) {
                    if (eVar3 != null && eVar3.a() != null) {
                        str6 = eVar3.a().get("local_rid");
                        if (TextUtils.isEmpty(str6)) {
                            str6 = VersionInfo.MAVEN_GROUP;
                        }
                        hVarCreateRequest.a("local_id", str6);
                        str7 = eVar3.a().get("ad_type");
                        if (!TextUtils.isEmpty(str7)) {
                            str3 = str7;
                        }
                        hVarCreateRequest.a("ad_type", str3);
                        hVarCreateRequest.a(eVar3.a());
                    }
                    hVarCreateRequest.d(canTrack());
                    hVarCreateRequest.b("Content-Type", "application/x-www-form-urlencoded");
                    l.a().b().a(hVarCreateRequest);
                }
            }
            gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (gVarD != null && (aVarJ = gVarD.j()) != null && aVarJ.h() == 1) {
                com.mbridge.msdk.foundation.same.net.f.b().a(com.mbridge.msdk.foundation.same.net.utils.d.h().l, com.mbridge.msdk.foundation.same.net.utils.d.h().p, eVar3.toString(), false, bVar);
                return;
            }
        }
        str5 = str;
        hVarCreateRequest = createRequest(i, 1, str5, bVar, str2, j);
        if (hVarCreateRequest != null) {
            if (eVar3 != null) {
                str6 = eVar3.a().get("local_rid");
                if (TextUtils.isEmpty(str6)) {
                    str6 = VersionInfo.MAVEN_GROUP;
                }
                hVarCreateRequest.a("local_id", str6);
                str7 = eVar3.a().get("ad_type");
                if (!TextUtils.isEmpty(str7)) {
                    str3 = str7;
                }
                hVarCreateRequest.a("ad_type", str3);
                hVarCreateRequest.a(eVar3.a());
            }
            hVarCreateRequest.d(canTrack());
            hVarCreateRequest.b("Content-Type", "application/x-www-form-urlencoded");
            l.a().b().a(hVarCreateRequest);
        }
    }

    public boolean canTrack() {
        return true;
    }

    public void get(int i, String str, e eVar, com.mbridge.msdk.foundation.same.net.b bVar, String str2, long j) {
        get(i, str, eVar, bVar, false, false, str2, j);
    }

    public void getLoadOrSetting(int i, String str, e eVar, com.mbridge.msdk.foundation.same.net.b bVar, String str2, long j) {
        getLoadOrSetting(i, str, eVar, bVar, true, str2, j);
    }

    public void postFocusReport(int i, String str, e eVar, com.mbridge.msdk.foundation.same.net.b bVar, String str2, long j) {
        post(i, str, eVar, bVar, false, true, str2, j);
    }

    public void postV5(int i, String str, e eVar, com.mbridge.msdk.foundation.same.net.b bVar, String str2, long j) {
        String str3 = eVar.a().get("sign");
        if (TextUtils.isEmpty(str3)) {
            str3 = VersionInfo.MAVEN_GROUP;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        eVar.a(je.q1, jCurrentTimeMillis + VersionInfo.MAVEN_GROUP);
        eVar.a("st", SameMD5.getMD5(jCurrentTimeMillis + str3));
        post(i, str, eVar, bVar, false, false, str2, j);
    }

    public void addExtraParams(String str, e eVar) {
        if (eVar == null) {
            o0.b(TAG, "addExtraParams error, params is null,frame work error");
            return;
        }
        String strA = Aa.a();
        if (strA == null) {
            strA = VersionInfo.MAVEN_GROUP;
        }
        eVar.a("channel", strA);
        eVar.a("band_width", com.mbridge.msdk.foundation.same.net.a.b().a() + VersionInfo.MAVEN_GROUP);
        eVar.a("open", com.mbridge.msdk.foundation.same.a.S);
        if (com.mbridge.msdk.util.b.a() && !TextUtils.isEmpty(str) && str.contains("setting")) {
            String strB = Aa.b();
            if (!TextUtils.isEmpty(strB)) {
                eVar.a("keyword", strB);
            }
        }
        String str2 = eVar.a().get(MBridgeConstans.PROPERTIES_UNIT_ID);
        if (str2 != null) {
            String customInfoByUnitId = CustomInfoManager.getInstance().getCustomInfoByUnitId(str2, str);
            if (!TextUtils.isEmpty(customInfoByUnitId)) {
                eVar.a("ch_info", customInfoByUnitId);
            }
            com.mbridge.msdk.setting.l lVarE = com.mbridge.msdk.setting.h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), str2);
            if (lVarE != null && !TextUtils.isEmpty(lVarE.a())) {
                eVar.a("u_stid", lVarE.a());
            }
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.i()) {
            eVar.a("dev_source", MBridgeConstans.API_REUQEST_CATEGORY_APP);
        }
        if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
            eVar.a("re_domain", "1");
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x018c */
    /* JADX WARN: Code duplicated, block: B:52:0x0192 */
    /* JADX WARN: Code duplicated, block: B:54:0x01a4 */
    /* JADX WARN: Code duplicated, block: B:58:0x01bd */
    /* JADX WARN: Code duplicated, block: B:70:? */
    public void get(int i, String str, e eVar, com.mbridge.msdk.foundation.same.net.b bVar, boolean z, boolean z2, String str2, long j) {
        Exception e;
        e eVar2;
        e eVar3;
        String str3;
        com.mbridge.msdk.setting.g gVarB;
        com.mbridge.msdk.tracker.network.h<?> hVarCreateRequest;
        String str4;
        String str5;
        JSONObject jSONObject;
        String str6 = VersionInfo.MAVEN_GROUP;
        if (eVar == null) {
            try {
                eVar2 = new e();
            } catch (Exception e2) {
                e = e2;
                eVar2 = eVar;
                o0.a(TAG, e.getMessage());
                eVar3 = eVar2;
                if (str.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().i)) {
                    try {
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put("uri", com.mbridge.msdk.foundation.same.net.utils.d.h().m + Uri.parse(str).getPath());
                            jSONObject.put(vi.a, eVar3.b());
                        } catch (Throwable th) {
                            o0.b(TAG, th.getMessage());
                        }
                        com.mbridge.msdk.foundation.same.net.f.b().a(com.mbridge.msdk.foundation.same.net.utils.d.h().m, com.mbridge.msdk.foundation.same.net.utils.d.h().q, jSONObject.toString(), true, bVar);
                        return;
                    } catch (Throwable th2) {
                        o0.b(TAG, th2.getMessage());
                    }
                }
                str3 = str + "?" + eVar3.toString();
                gVarB = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
                if (str3.length() < gVarB.m0()) {
                }
                if (str3.length() < gVarB.L()) {
                }
                hVarCreateRequest = createRequest(i, 0, str, bVar, str2, j);
                if (hVarCreateRequest != null) {
                    if (eVar3.a() != null) {
                        str4 = eVar3.a().get("local_rid");
                        if (TextUtils.isEmpty(str4)) {
                            str4 = VersionInfo.MAVEN_GROUP;
                        }
                        hVarCreateRequest.a("local_id", str4);
                        str5 = eVar3.a().get("ad_type");
                        if (!TextUtils.isEmpty(str5)) {
                            str6 = str5;
                        }
                        hVarCreateRequest.a("ad_type", str6);
                        hVarCreateRequest.a(eVar3.a());
                    }
                    hVarCreateRequest.d(canTrack());
                    l.a().b().a(hVarCreateRequest);
                }
            }
        } else {
            eVar2 = eVar;
        }
        try {
            addExtraParams(str, eVar2);
            f.k(eVar2);
            String str7 = eVar2.a().get("sign");
            if (TextUtils.isEmpty(str7)) {
                str7 = VersionInfo.MAVEN_GROUP;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            eVar2.a(je.q1, jCurrentTimeMillis + VersionInfo.MAVEN_GROUP);
            if (com.mbridge.msdk.util.b.a()) {
                eVar2.a("st", SameMD5.getMD5(str7 + jCurrentTimeMillis));
            } else {
                eVar2.a("st", SameMD5.getMD5(jCurrentTimeMillis + str7));
            }
            com.mbridge.msdk.foundation.same.net.e eVarA = com.mbridge.msdk.foundation.same.net.utils.c.b().a(eVar2);
            if (eVarA != null && bVar != null) {
                bVar.onSuccess(eVarA);
                return;
            }
        } catch (Exception e3) {
            e = e3;
            o0.a(TAG, e.getMessage());
        }
        eVar3 = eVar2;
        if (str.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().i) && com.mbridge.msdk.foundation.same.net.utils.d.h().s) {
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("uri", com.mbridge.msdk.foundation.same.net.utils.d.h().m + Uri.parse(str).getPath());
                    jSONObject.put(vi.a, eVar3.b());
                } catch (Throwable th3) {
                    o0.b(TAG, th3.getMessage());
                }
                com.mbridge.msdk.foundation.same.net.f.b().a(com.mbridge.msdk.foundation.same.net.utils.d.h().m, com.mbridge.msdk.foundation.same.net.utils.d.h().q, jSONObject.toString(), true, bVar);
                return;
            } catch (Throwable th4) {
                o0.b(TAG, th4.getMessage());
            }
        }
        str3 = str + "?" + eVar3.toString();
        gVarB = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
        if (str3.length() < gVarB.m0() && str3.contains(com.mbridge.msdk.foundation.same.net.utils.d.h().i)) {
            post(i, str, eVar3, bVar, z2, false, str2, j);
            return;
        }
        if (str3.length() < gVarB.L() && z) {
            post(i, str, eVar3, bVar, z2, false, str2, j);
            return;
        }
        hVarCreateRequest = createRequest(i, 0, str, bVar, str2, j);
        if (hVarCreateRequest != null) {
            if (eVar3.a() != null) {
                str4 = eVar3.a().get("local_rid");
                if (TextUtils.isEmpty(str4)) {
                    str4 = VersionInfo.MAVEN_GROUP;
                }
                hVarCreateRequest.a("local_id", str4);
                str5 = eVar3.a().get("ad_type");
                if (!TextUtils.isEmpty(str5)) {
                    str6 = str5;
                }
                hVarCreateRequest.a("ad_type", str6);
                hVarCreateRequest.a(eVar3.a());
            }
            hVarCreateRequest.d(canTrack());
            l.a().b().a(hVarCreateRequest);
        }
    }

    public void getLoadOrSetting(int i, String str, e eVar, com.mbridge.msdk.foundation.same.net.b bVar, boolean z, String str2, long j) {
        get(i, str, eVar, bVar, z, false, str2, j);
    }

    public c(Context context) {
        if (context == null) {
            this.mContext = com.mbridge.msdk.foundation.controller.c.m().d();
        } else {
            this.mContext = context.getApplicationContext();
        }
    }

    public void choiceV3OrV5BySetting(int i, e eVar, com.mbridge.msdk.foundation.same.net.b bVar, String str, long j) {
        int iB;
        e eVar2;
        com.mbridge.msdk.setting.g gVarB = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
        if (TextUtils.isEmpty(str)) {
            iB = gVarB.p0();
        } else {
            iB = gVarB.B();
        }
        String strA = com.mbridge.msdk.foundation.same.net.utils.d.h().a(str, iB);
        if (iB < 2) {
            postV5(i, strA, eVar, bVar, "campaign", j);
            return;
        }
        if (iB % 2 == 0) {
            if (eVar == null) {
                eVar2 = new e();
            } else {
                eVar2 = eVar;
            }
            JSONArray jSONArrayB = com.mbridge.msdk.foundation.db.middle.b.a().b();
            if (jSONArrayB != null) {
                String string = jSONArrayB.toString();
                int i2 = com.mbridge.msdk.foundation.same.net.utils.d.h().i();
                if (i2 > 0 && string.length() > i2) {
                    post(i, strA, eVar2, bVar, "campaign", j);
                    return;
                }
                eVar2.a(e.k, string);
            }
        } else {
            eVar2 = eVar;
        }
        getLoadOrSetting(i, strA, eVar2, bVar, "campaign", j);
    }

    public void getCampaign(int i, String str, e eVar, com.mbridge.msdk.foundation.same.net.b bVar, long j) {
        int iB;
        e eVar2;
        try {
            com.mbridge.msdk.setting.g gVarB = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
            if (TextUtils.isEmpty(str)) {
                iB = gVarB.p0();
            } else {
                iB = gVarB.B();
            }
            String strA = com.mbridge.msdk.foundation.same.net.utils.d.h().a(str, iB);
            if (iB < 2) {
                postV5(i, strA, eVar, bVar, true, "campaign", j);
                return;
            }
            if (iB % 2 == 0) {
                if (eVar == null) {
                    eVar2 = new e();
                } else {
                    eVar2 = eVar;
                }
                JSONArray jSONArrayB = com.mbridge.msdk.foundation.db.middle.b.a().b();
                if (jSONArrayB != null) {
                    String string = jSONArrayB.toString();
                    int i2 = com.mbridge.msdk.foundation.same.net.utils.d.h().i();
                    if (i2 > 0 && string.length() > i2) {
                        post(i, strA, eVar2, bVar, true, false, "campaign", j);
                        return;
                    }
                    eVar2.a(e.k, string);
                }
            } else {
                eVar2 = eVar;
            }
            get(i, strA, eVar2, bVar, true, true, "campaign", j);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b(TAG, e.getMessage());
            }
        }
    }

    public void postV5(int i, String str, e eVar, com.mbridge.msdk.foundation.same.net.b bVar, boolean z, String str2, long j) {
        String str3 = eVar.a().get("sign");
        if (str3 == null) {
            str3 = VersionInfo.MAVEN_GROUP;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        eVar.a(je.q1, jCurrentTimeMillis + VersionInfo.MAVEN_GROUP);
        eVar.a("st", SameMD5.getMD5(jCurrentTimeMillis + str3));
        post(i, str, eVar, bVar, z, false, str2, j);
    }

    public void get(int i, String str, Map<String, String> map, com.mbridge.msdk.foundation.same.net.b bVar, String str2, long j) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(MBridgeConstans.APP_ID, com.mbridge.msdk.foundation.controller.c.m().b());
        map.put("sdk_version", "MAL_16.9.71");
        map.put(je.G, "1");
        String strAsUrlParams = asUrlParams(map);
        if (!TextUtils.isEmpty(strAsUrlParams)) {
            str = str + "?" + strAsUrlParams;
        }
        String str3 = str;
        if (MBridgeConstans.DEBUG) {
            o0.a("AppletsModel", "get wx scheme url = " + str3);
        }
        com.mbridge.msdk.tracker.network.h<?> hVarCreateRequest = createRequest(i, 0, str3, bVar, str2, j);
        if (hVarCreateRequest != null) {
            String str4 = map.get("local_rid");
            boolean zIsEmpty = TextUtils.isEmpty(str4);
            String str5 = VersionInfo.MAVEN_GROUP;
            if (zIsEmpty) {
                str4 = VersionInfo.MAVEN_GROUP;
            }
            hVarCreateRequest.a("local_id", str4);
            String str6 = map.get("ad_type");
            if (!TextUtils.isEmpty(str6)) {
                str5 = str6;
            }
            hVarCreateRequest.a("ad_type", str5);
            hVarCreateRequest.a(map);
            hVarCreateRequest.d(canTrack());
            l.a().b().a(hVarCreateRequest);
        }
    }

    public void post(int i, String str, e eVar, com.mbridge.msdk.foundation.same.net.b bVar, String str2, long j) {
        post(i, str, eVar, bVar, false, false, str2, j);
    }
}
