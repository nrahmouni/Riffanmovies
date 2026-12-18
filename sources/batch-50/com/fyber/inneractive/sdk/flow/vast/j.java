package com.fyber.inneractive.sdk.flow.vast;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.model.vast.l;
import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.network.x;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class j {
    /* JADX WARN: Code duplicated, block: B:7:0x0028 */
    public static InneractiveErrorCode a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.g gVar, r rVar) {
        t tVar;
        InneractiveErrorCode inneractiveErrorCode;
        x xVarA;
        InneractiveErrorCode inneractiveErrorCode2;
        t tVar2;
        Set<com.fyber.inneractive.sdk.model.vast.r> setKeySet;
        String str;
        String str2 = ((com.fyber.inneractive.sdk.response.e) gVar).i;
        if ("VastErrorInvalidFile".equals(str2)) {
            inneractiveErrorCode2 = InneractiveErrorCode.SERVER_INVALID_RESPONSE;
            tVar2 = t.VAST_ERROR_INVALID_RESPONSE;
            if (((com.fyber.inneractive.sdk.response.e) gVar).j != null) {
                xVarA = new x().a(((com.fyber.inneractive.sdk.response.e) gVar).j, "exception");
            } else {
                xVarA = null;
            }
            t tVar3 = tVar2;
            inneractiveErrorCode = inneractiveErrorCode2;
            tVar = tVar3;
        } else if ("ErrorNoCompatibleMediaFile".equals(str2)) {
            inneractiveErrorCode2 = InneractiveErrorCode.SERVER_INVALID_RESPONSE;
            tVar2 = t.VAST_ERROR_NO_COMPATIBLE_MEDIA_FILE;
            LinkedHashMap linkedHashMap = gVar.P;
            if (linkedHashMap == null || (setKeySet = linkedHashMap.keySet()) == null || setKeySet.size() <= 0) {
                xVarA = null;
            } else {
                x xVar = new x();
                JSONArray jSONArray = new JSONArray();
                for (com.fyber.inneractive.sdk.model.vast.r rVar2 : setKeySet) {
                    try {
                        f fVar = (f) linkedHashMap.get(rVar2);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url", rVar2.g);
                        jSONObject.put("bitrate", rVar2.e);
                        jSONObject.put("mime", TextUtils.isEmpty(rVar2.d) ? "na" : rVar2.d);
                        jSONObject.put("delivery", rVar2.a);
                        e eVar = fVar.a;
                        jSONObject.put("reason", eVar != null ? eVar.value : 0);
                        jSONObject.put("required_value", fVar.b);
                        jSONArray.put(jSONObject);
                    } catch (JSONException unused) {
                        IAlog.a("VastResponseValidator: Failed converting media file data to Extra data json!", new Object[0]);
                    }
                }
                xVar.a(jSONArray, "media_files");
                xVarA = xVar;
            }
            t tVar4 = tVar2;
            inneractiveErrorCode = inneractiveErrorCode2;
            tVar = tVar4;
        } else if ("VastErrorTooManyWrappers".equals(str2)) {
            inneractiveErrorCode2 = InneractiveErrorCode.SERVER_INVALID_RESPONSE;
            tVar2 = t.VAST_ERROR_TOO_MANY_WRAPPERS;
            xVarA = new x().a(Integer.valueOf(IAConfigManager.O.i.b), "max");
            t tVar5 = tVar2;
            inneractiveErrorCode = inneractiveErrorCode2;
            tVar = tVar5;
        } else if ("ErrorNoMediaFiles".equals(str2)) {
            inneractiveErrorCode2 = InneractiveErrorCode.SERVER_INVALID_RESPONSE;
            tVar2 = t.VAST_ERROR_NO_MEDIA_FILES;
            xVarA = null;
            t tVar6 = tVar2;
            inneractiveErrorCode = inneractiveErrorCode2;
            tVar = tVar6;
        } else if ("ErrorConfigurationMismatch".equals(str2)) {
            inneractiveErrorCode2 = InneractiveErrorCode.ERROR_CONFIGURATION_MISMATCH;
            tVar2 = t.INTERNAL_CONFIG_MISMATCH;
            xVarA = null;
            t tVar7 = tVar2;
            inneractiveErrorCode = inneractiveErrorCode2;
            tVar = tVar7;
        } else if ("VastErrorUnsecure".equals(str2)) {
            inneractiveErrorCode2 = InneractiveErrorCode.SERVER_INVALID_RESPONSE;
            tVar2 = t.VAST_ERROR_UNSECURE_URL;
            xVarA = null;
            t tVar8 = tVar2;
            inneractiveErrorCode = inneractiveErrorCode2;
            tVar = tVar8;
        } else {
            tVar = null;
            inneractiveErrorCode = null;
            xVarA = null;
        }
        if (tVar != null) {
            JSONArray jSONArrayB = rVar == null ? null : rVar.b();
            w wVar = new w(gVar);
            wVar.b = tVar;
            wVar.a = inneractiveAdRequest;
            wVar.d = jSONArrayB;
            if (xVarA != null) {
                wVar.f.put(xVarA.a);
            }
            wVar.a(null);
        }
        ArrayList<com.fyber.inneractive.sdk.model.vast.h> arrayList = gVar.Q;
        if (arrayList != null && arrayList.size() > 0) {
            u uVar = u.VAST_EVENT_COMPANION_FILTERED;
            JSONArray jSONArrayB2 = rVar == null ? null : rVar.b();
            w wVar2 = new w(gVar);
            wVar2.c = uVar;
            wVar2.a = inneractiveAdRequest;
            wVar2.d = jSONArrayB2;
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray2 = new JSONArray();
            for (com.fyber.inneractive.sdk.model.vast.h hVar : arrayList) {
                hVar.getClass();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("w", hVar.a);
                    jSONObject3.put("h", hVar.b);
                    jSONObject3.put("ctr", hVar.g);
                    jSONObject3.put("clt", hVar.h);
                    String str3 = hVar.f;
                    if (str3 != null) {
                        jSONObject3.put("content", str3);
                        str = "HTMLResource";
                    } else {
                        str = null;
                    }
                    l lVar = hVar.d;
                    if (lVar != null) {
                        jSONObject3.put("content", lVar.b);
                        jSONObject3.put("creativeType", hVar.d.a);
                        str = "StaticResource";
                    }
                    if (!TextUtils.isEmpty(hVar.e)) {
                        jSONObject3.put("content", hVar.e);
                        str = "iFrameResource";
                    }
                    if (str != null) {
                        jSONObject3.put("type", str);
                    }
                    b bVar = hVar.i;
                    if (bVar != null) {
                        jSONObject3.put("reason", bVar.a);
                    }
                } catch (JSONException e) {
                    IAlog.a("Failed creating Companion json object: %s", e.getMessage());
                    jSONObject3 = null;
                }
                jSONArray2.put(jSONObject3);
            }
            try {
                jSONObject2.put("companion_data", jSONArray2);
            } catch (Exception unused2) {
                IAlog.f("Got exception adding param to json object: %s, %s", "companion_data", jSONArray2);
            }
            wVar2.f.put(jSONObject2);
            wVar2.a(null);
        }
        com.fyber.inneractive.sdk.model.vast.b bVar2 = gVar.O;
        int size = bVar2 != null ? bVar2.g.size() : 0;
        ArrayList arrayList2 = gVar.Q;
        int size2 = arrayList2 != null ? arrayList2.size() : 0;
        u uVar2 = u.NUMBER_OF_COMPANIONS;
        JSONArray jSONArrayB3 = rVar == null ? null : rVar.b();
        w wVar3 = new w(gVar);
        wVar3.c = uVar2;
        wVar3.a = inneractiveAdRequest;
        wVar3.d = jSONArrayB3;
        JSONObject jSONObject4 = new JSONObject();
        Integer numValueOf = Integer.valueOf(size + size2);
        try {
            jSONObject4.put("number_of_endcards", numValueOf);
        } catch (Exception unused3) {
            IAlog.f("Got exception adding param to json object: %s, %s", "number_of_endcards", numValueOf);
        }
        wVar3.f.put(jSONObject4);
        wVar3.a(null);
        if (gVar.O != null) {
            i<com.fyber.inneractive.sdk.measurement.i> iVar = new i(gVar);
            if (iVar.size() > 0) {
                JSONObject jSONObject5 = new JSONObject();
                JSONArray jSONArray3 = new JSONArray();
                u uVar3 = u.OMID_VAST_DETECTION;
                JSONArray jSONArrayB4 = rVar == null ? null : rVar.b();
                w wVar4 = new w(gVar);
                wVar4.c = uVar3;
                wVar4.a = inneractiveAdRequest;
                wVar4.d = jSONArrayB4;
                for (com.fyber.inneractive.sdk.measurement.i iVar2 : iVar) {
                    iVar2.getClass();
                    JSONObject jSONObject6 = new JSONObject();
                    try {
                        jSONObject6.put("success", String.valueOf(iVar2.b()));
                        if (!iVar2.b()) {
                            jSONObject6.put("error_reason", iVar2.a());
                        }
                    } catch (JSONException unused4) {
                        jSONObject6 = null;
                    }
                    if (jSONObject6 != null) {
                        jSONArray3.put(jSONObject6);
                    }
                }
                try {
                    jSONObject5.put("verifications", jSONArray3);
                } catch (Exception unused5) {
                    IAlog.f("Got exception adding param to json object: %s, %s", "verifications", jSONArray3);
                }
                wVar4.f.put(jSONObject5);
                wVar4.a(null);
            }
        }
        return inneractiveErrorCode;
    }
}
