package com.ironsource.sdk.controller;

import com.ironsource.a9;
import com.ironsource.jh;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.n9;
import com.ironsource.rh;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.tc;
import com.ironsource.to;
import com.ironsource.uk;
import com.ironsource.vk;
import com.ironsource.wk;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
class j {
    private final String a;
    private final tc b;

    public class a implements to {
        public final /* synthetic */ wk a;
        public final /* synthetic */ vk b;

        public a(wk wkVar, vk vkVar) {
            this.a = wkVar;
            this.b = vkVar;
        }

        public void a(rh rhVar) {
            try {
                wk wkVar = this.a;
                vk vkVar = this.b;
                wkVar.b(vkVar, j.this.a(vkVar, rhVar.a()));
            } catch (Exception e) {
                n9.d().a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }

        public void a(rh rhVar, jh jhVar) {
            try {
                wk wkVar = this.a;
                vk vkVar = this.b;
                wkVar.a(vkVar, j.this.a(vkVar, jhVar.b()));
            } catch (Exception e) {
                n9.d().a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public j(String str, tc tcVar) {
        this.a = str;
        this.b = tcVar;
    }

    private rh a(JSONObject jSONObject, String str) throws Exception {
        if (jSONObject.has("folderPath")) {
            return new rh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, jSONObject.getString("folderPath")));
        }
        throw new Exception("Missing params for folder");
    }

    private to a(vk vkVar, wk wkVar) {
        return new a(wkVar, vkVar);
    }

    private JSONObject a(vk vkVar, long j) {
        try {
            return vkVar.e().put(IronSourceConstants.EVENTS_RESULT, j);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
            return IronSourceVideoBridge.jsonObjectInit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(vk vkVar, String str) {
        try {
            return vkVar.e().put(a9.h.f, str);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
            return IronSourceVideoBridge.jsonObjectInit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(vk vkVar, JSONObject jSONObject) {
        try {
            return vkVar.e().put(IronSourceConstants.EVENTS_RESULT, jSONObject);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
            return IronSourceVideoBridge.jsonObjectInit();
        }
    }

    private rh b(JSONObject jSONObject, String str) throws Exception {
        if (!jSONObject.has("filePath") || !jSONObject.has("fileName")) {
            throw new Exception("Missing params for file");
        }
        String string = jSONObject.getString("filePath");
        return new rh(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, string), jSONObject.getString("fileName"));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void a(JSONObject jSONObject, uk ukVar) {
        JSONObject jSONObjectA;
        JSONObject jSONObjectA2;
        vk vkVar = new vk(jSONObject);
        wk wkVar = new wk(ukVar);
        try {
            String strB = vkVar.b();
            JSONObject jSONObjectC = vkVar.c();
            rh rhVarB = b(jSONObjectC, this.a);
            IronSourceStorageUtils.ensurePathSafety(rhVarB, this.a);
            byte b = -1;
            switch (strB.hashCode()) {
                case -2073025383:
                    if (strB.equals("saveFile")) {
                        b = 0;
                    }
                    break;
                case -1137024519:
                    if (strB.equals("deleteFolder")) {
                        b = 2;
                    }
                    break;
                case -318115535:
                    if (strB.equals("getTotalSizeOfFiles")) {
                        b = 4;
                    }
                    break;
                case 537556755:
                    if (strB.equals("updateAttributesOfFile")) {
                        b = 5;
                    }
                    break;
                case 1764172231:
                    if (strB.equals("deleteFile")) {
                        b = 1;
                    }
                    break;
                case 1953259713:
                    if (strB.equals("getFiles")) {
                        b = 3;
                    }
                    break;
            }
            if (b == 0) {
                this.b.a(rhVarB, jSONObjectC.optString("fileUrl"), jSONObjectC.optInt("connectionTimeout"), jSONObjectC.optInt("readTimeout"), a(vkVar, wkVar));
                return;
            }
            if (b == 1) {
                this.b.a(rhVarB);
                jSONObjectA = rhVarB.a();
            } else if (b == 2) {
                this.b.b(rhVarB);
                jSONObjectA = rhVarB.a();
            } else {
                if (b != 3) {
                    if (b == 4) {
                        jSONObjectA2 = a(vkVar, this.b.d(rhVarB));
                    } else {
                        if (b != 5) {
                            return;
                        }
                        this.b.a(rhVarB, jSONObjectC.optJSONObject("attributesToUpdate"));
                        jSONObjectA = rhVarB.a();
                    }
                    wkVar.b(vkVar, jSONObjectA2);
                }
                jSONObjectA = this.b.c(rhVarB);
            }
            jSONObjectA2 = a(vkVar, jSONObjectA);
            wkVar.b(vkVar, jSONObjectA2);
        } catch (Exception e) {
            n9.d().a(e);
            wkVar.a(vkVar, a(vkVar, e.getMessage()));
        }
    }
}
