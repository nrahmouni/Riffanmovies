package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class u5 {
    public static final Object a = new Object();
    public static final Object b = new Object();
    public static boolean c;
    public static boolean d;
    public static JSONObject e;
    public static JSONObject f;

    public static final void a(JSONObject jSONObject) {
        synchronized (b) {
            Objects.toString(f);
            Objects.toString(jSONObject);
            f = jSONObject;
            d = true;
            Context contextD = Kb.d();
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6 e6VarA = d6.a(contextD, "unified_id_info_store");
                JSONObject jSONObject2 = f;
                if (jSONObject2 == null) {
                    e6VarA.a("publisher_provided_unified_id");
                } else {
                    e6.a(e6VarA, "publisher_provided_unified_id", String.valueOf(jSONObject2), false, 4, null);
                    ih.s sVar = ih.s.a;
                }
            }
        }
    }

    public static final JSONObject b() {
        synchronized (a) {
            if (c) {
                return e;
            }
            c = true;
            Context contextD = Kb.d();
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6 e6VarA = d6.a(contextD, "unified_id_info_store");
                wh.p.g("ufids", "key");
                String string = e6VarA.a.getString("ufids", null);
                if (string != null) {
                    try {
                        e = new JSONObject(string);
                    } catch (JSONException unused) {
                    }
                    return e;
                }
            }
            return null;
        }
    }

    public static final JSONObject a() {
        synchronized (b) {
            if (d) {
                Objects.toString(f);
                return f;
            }
            d = true;
            Context contextD = Kb.d();
            String string = null;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6 e6VarA = d6.a(contextD, "unified_id_info_store");
                wh.p.g("publisher_provided_unified_id", "key");
                string = e6VarA.a.getString("publisher_provided_unified_id", null);
            }
            try {
                f = new JSONObject(string);
            } catch (NullPointerException | JSONException unused) {
            }
            Objects.toString(f);
            return f;
        }
    }

    public static final void b(JSONObject jSONObject) {
        synchronized (a) {
            e = jSONObject;
            c = true;
            Context contextD = Kb.d();
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6 e6VarA = d6.a(contextD, "unified_id_info_store");
                JSONObject jSONObject2 = e;
                if (jSONObject2 == null) {
                    e6VarA.a("ufids");
                } else {
                    e6.a(e6VarA, "ufids", String.valueOf(jSONObject2), false, 4, null);
                }
                SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(contextD).edit();
                JSONObject jSONObject3 = e;
                if (jSONObject3 == null) {
                    editorEdit.remove("InMobi_unifiedId");
                } else {
                    editorEdit.putString("InMobi_unifiedId", String.valueOf(jSONObject3));
                }
                editorEdit.apply();
            }
        }
    }
}
