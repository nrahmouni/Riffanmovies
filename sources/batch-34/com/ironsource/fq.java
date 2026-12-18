package com.ironsource;

import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class fq {
    private final Map<String, do> a;

    public static final class a extends Lambda implements vh.l<String, Pair<? extends String, ? extends do>> {
        public final /* synthetic */ JSONObject a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(JSONObject jSONObject) {
            super(1);
            this.a = jSONObject;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Pair<String, do> invoke(String str) throws JSONException {
            wh.p.f(str, "networkName");
            JSONObject jSONObject = this.a.getJSONObject(str);
            wh.p.f(jSONObject, "providerSettings.getJSONObject(networkName)");
            return ih.i.a(str, new do(str, jSONObject));
        }
    }

    public fq(JSONObject jSONObject) {
        wh.p.g(jSONObject, yr.b);
        Iterator<String> itKeys = jSONObject.keys();
        wh.p.f(itKeys, "providerSettings\n          .keys()");
        Map<String, do> mapT = kotlin.collections.a.t(SequencesKt___SequencesKt.y(ei.n.e(itKeys), new a(jSONObject)));
        this.a = mapT;
        for (Map.Entry<String, do> entry : mapT.entrySet()) {
            entry.getKey();
            do value = entry.getValue();
            if (b(value)) {
                value.b(a(value));
            }
        }
    }

    private final do a(do doVar) {
        return this.a.get(doVar.h());
    }

    private final boolean b(do doVar) {
        if (doVar.o()) {
            if (doVar.l().length() > 0) {
                return true;
            }
        }
        return false;
    }

    public final Map<String, do> a() {
        return this.a;
    }
}
