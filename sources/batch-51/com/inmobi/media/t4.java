package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class t4 {
    public static final t4 a = new t4();
    public static JSONObject b;
    public static JSONObject c;
    public static JSONObject d;
    public static RootConfig e;

    @WorkerThread
    public static final JSONObject c() {
        String string;
        int i;
        JSONObject jSONObject;
        String string2;
        String string3;
        Context contextD = Kb.d();
        StringBuilder sb = new StringBuilder();
        sb.append(contextD != null ? contextD.getPackageName() : null);
        sb.append("_preferences");
        SharedPreferences sharedPreferences = contextD != null ? contextD.getSharedPreferences(sb.toString(), 0) : null;
        if (sharedPreferences != null) {
            try {
                wh.p.f("t4", "TAG");
                string = sharedPreferences.getString("IABTCF_TCString", null);
                try {
                    i = sharedPreferences.getInt("IABTCF_gdprApplies", -1);
                } catch (Exception unused) {
                    i = -1;
                }
            } catch (Exception unused2) {
                string = null;
            }
            if (string != null) {
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("gdpr_consent", string);
                    if (i != -1) {
                        jSONObject.put("gdpr", String.valueOf(i));
                    }
                } catch (JSONException unused3) {
                    jSONObject = null;
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject == null) {
                try {
                    wh.p.f("t4", "TAG");
                    string2 = sharedPreferences.getString("IABConsent_ConsentString", null);
                    try {
                        string3 = sharedPreferences.getString("IABConsent_SubjectToGDPR", null);
                    } catch (Exception unused4) {
                        string3 = null;
                    }
                } catch (Exception unused5) {
                    string2 = null;
                }
                if (string2 != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("gdpr_consent", string2);
                        if (string3 != null) {
                            jSONObject2.put("gdpr", string3);
                        }
                        jSONObject = jSONObject2;
                    } catch (JSONException unused6) {
                        jSONObject = null;
                    }
                } else {
                    jSONObject = null;
                }
            }
            if (jSONObject != null) {
                return jSONObject;
            }
        }
        JSONObject jSONObject3 = c;
        if (jSONObject3 == null) {
            return b;
        }
        if (b != null) {
            jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = c;
            Iterator<String> itKeys = jSONObject4 != null ? jSONObject4.keys() : null;
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        JSONObject jSONObject5 = c;
                        jSONObject3.put(next, jSONObject5 != null ? jSONObject5.opt(next) : null);
                    } catch (JSONException unused7) {
                    }
                }
            }
            JSONObject jSONObject6 = b;
            Iterator<String> itKeys2 = jSONObject6 != null ? jSONObject6.keys() : null;
            if (itKeys2 != null) {
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    try {
                        JSONObject jSONObject7 = b;
                        jSONObject3.put(next2, jSONObject7 != null ? jSONObject7.opt(next2) : null);
                    } catch (JSONException unused8) {
                    }
                }
            }
        }
        return jSONObject3;
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
    }

    public static final void i() {
        b = null;
        c = null;
        d = null;
        e = null;
    }

    public final void a(JSONObject jSONObject) {
        d = jSONObject;
    }

    public final JSONObject b() {
        return d;
    }

    public static /* synthetic */ boolean a(t4 t4Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return t4Var.a(z);
    }

    public static final void b(JSONObject jSONObject) {
        if (jSONObject != null) {
            b = jSONObject;
        }
    }

    @VisibleForTesting
    public static final void h() {
        HashMap map = y3.a;
        Config configA = y3.a(Kb.b(), "root");
        wh.p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig");
        e = (RootConfig) configA;
    }

    public final JSONObject g() {
        return b;
    }

    public final void j() {
        LinkedHashMap linkedHashMap = K2.a;
        e = (RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", null);
    }

    @VisibleForTesting
    @WorkerThread
    public static final byte e() {
        JSONObject jSONObjectC = c();
        if (jSONObjectC == null) {
            return (byte) -1;
        }
        if (!jSONObjectC.has("gdpr_consent")) {
            if (!jSONObjectC.has("gdpr_consent_available")) {
                return (byte) -1;
            }
            try {
                return jSONObjectC.getBoolean("gdpr_consent_available") ? (byte) 1 : (byte) 0;
            } catch (JSONException unused) {
                return (byte) -1;
            }
        }
        return (byte) 1;
    }

    public final boolean a(boolean z) {
        if (e == null) {
            j();
        }
        byte bE = e();
        RootConfig rootConfig = e;
        return bE == 1 || wh.p.b(rootConfig != null ? Boolean.valueOf(rootConfig.shouldTransmitRequest()) : null, Boolean.TRUE) || z;
    }

    public final boolean a() {
        return a(this, false, 1, null);
    }

    public static final void c(JSONObject jSONObject) {
        if (jSONObject != null) {
            c = jSONObject;
        }
    }
}
