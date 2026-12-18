package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.o0;
import org.json.JSONArray;

/* JADX INFO: compiled from: DomainReport.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b {
    private static String a = "DomainReport";

    public static boolean a(com.mbridge.msdk.setting.g gVar, String str) {
        if (gVar != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    int iK = gVar.K();
                    JSONArray jSONArrayI = gVar.I();
                    JSONArray jSONArrayH = gVar.H();
                    if (jSONArrayH != null) {
                        for (int i = 0; i < jSONArrayH.length(); i++) {
                            if (str.contains(jSONArrayH.getString(i))) {
                                return false;
                            }
                        }
                    }
                    if (iK == 2) {
                        if (jSONArrayI == null) {
                            return false;
                        }
                        for (int i2 = 0; i2 < jSONArrayI.length(); i2++) {
                            if (str.contains(jSONArrayI.getString(i2))) {
                                return true;
                            }
                        }
                        return false;
                    }
                }
            } catch (Exception e) {
                o0.b(a, e.getMessage());
            }
        }
        return true;
    }
}
