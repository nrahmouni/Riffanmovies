package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class wi {
    public static final a a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        private final JSONObject a(Context context) {
            try {
                return IronSourceVideoBridge.jsonObjectInit(IronSourceUtils.getLastResponse(context));
            } catch (JSONException unused) {
                return IronSourceVideoBridge.jsonObjectInit();
            }
        }

        public final boolean b(Context context) {
            wh.p.g(context, "context");
            c8 c8VarD = d(context);
            if (c8VarD.d().length() > 0) {
                if (c8VarD.e().length() > 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002a */
        public final qs c(Context context) {
            boolean z;
            wh.p.g(context, "context");
            c8 c8VarD = d(context);
            if (c8VarD.d().length() > 0) {
                z = c8VarD.e().length() > 0;
            }
            if (!z) {
                c8VarD = null;
            }
            if (c8VarD == null) {
                return null;
            }
            qs qsVar = new qs(context, c8VarD.d(), c8VarD.f(), c8VarD.e());
            qsVar.a(qs.a.CACHE);
            return qsVar;
        }

        public final c8 d(Context context) {
            wh.p.g(context, "context");
            JSONObject jSONObjectA = a(context);
            String strOptString = jSONObjectA.optString(qs.l);
            String strOptString2 = jSONObjectA.optString(qs.m);
            String strOptString3 = jSONObjectA.optString(qs.n);
            wh.p.f(strOptString, "cachedAppKey");
            wh.p.f(strOptString2, "cachedUserId");
            wh.p.f(strOptString3, "cachedSettings");
            return new c8(strOptString, strOptString2, strOptString3);
        }
    }

    public static final boolean a(Context context) {
        return a.b(context);
    }

    public static final qs b(Context context) {
        return a.c(context);
    }

    public static final c8 c(Context context) {
        return a.d(context);
    }
}
