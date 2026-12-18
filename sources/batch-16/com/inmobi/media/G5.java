package com.inmobi.media;

import java.util.Calendar;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class G5 extends Lambda implements vh.a {
    public final /* synthetic */ H5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G5(H5 h5) {
        super(0);
        this.a = h5;
    }

    public final Object invoke() throws JSONException {
        D5 d5 = this.a.a;
        JSONObject jSONObject = d5.a;
        JSONArray jSONArray = d5.b;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("vitals", jSONObject);
        jSONObject2.put("log", jSONArray);
        String string = jSONObject2.toString();
        wh.p.f(string, "toString(...)");
        N6.a("IncompleteLogFinalizer", string, this.a.a.c.a);
        String str = this.a.a.c.a;
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        z6 z6Var = this.a.a.c;
        Db.d().b(new z6(str, timeInMillis, 0, z6Var.d, true, z6Var.f));
        return ih.s.a;
    }
}
