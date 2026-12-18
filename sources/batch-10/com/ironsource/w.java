package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w implements lt<JSONObject>, jt<u> {
    private final Map<String, f2> a = new LinkedHashMap();
    private int b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ht.values().length];
            try {
                iArr[ht.f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ht.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ht.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ht.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ht.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    private final void b(u uVar) {
        int i;
        int i2;
        int i3 = a.a[uVar.f().ordinal()];
        if (i3 == 2) {
            i = this.b + 1;
        } else if ((i3 != 3 && i3 != 4 && i3 != 5) || (i2 = this.b) <= 0) {
            return;
        } else {
            i = i2 - 1;
        }
        this.b = i;
    }

    public final int a() {
        return this.b;
    }

    public void a(u uVar) {
        wh.p.g(uVar, "record");
        String strC = uVar.c();
        Map<String, f2> map = this.a;
        f2 f2Var = map.get(strC);
        if (f2Var == null) {
            f2Var = new f2();
            map.put(strC, f2Var);
        }
        f2Var.a(uVar.a(new v()));
        b(uVar);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public JSONObject a(kt ktVar) throws JSONException {
        wh.p.g(ktVar, "mode");
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        for (Map.Entry<String, f2> entry : this.a.entrySet()) {
            String key = entry.getKey();
            JSONObject jSONObjectB = entry.getValue().b(ktVar);
            if (jSONObjectB.length() > 0) {
                jSONObjectJsonObjectInit.put(key, jSONObjectB);
            }
        }
        return jSONObjectJsonObjectInit;
    }

    public final boolean b() {
        return !this.a.isEmpty();
    }
}
