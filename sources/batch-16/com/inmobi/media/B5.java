package com.inmobi.media;

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class B5 extends Lambda implements vh.l {
    public final /* synthetic */ ArrayList a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B5(C5 c5, ArrayList arrayList) {
        super(1);
        this.a = arrayList;
    }

    public final Object invoke(Object obj) throws JSONException {
        String strK;
        z6 z6Var = (z6) obj;
        wh.p.g(z6Var, "dbData");
        CopyOnWriteArrayList copyOnWriteArrayList = K6.a;
        String str = z6Var.a;
        wh.p.g(str, "fileName");
        D5 d5 = null;
        try {
            Iterator it = K6.a.iterator();
            while (it.hasNext()) {
                Ca ca = (Ca) ((WeakReference) it.next()).get();
                if (wh.p.b(ca != null ? ca.j : null, str)) {
                    return ih.s.a;
                }
            }
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
        String str2 = z6Var.a;
        wh.p.g(str2, "filePath");
        File file = new File(str2);
        if (file.exists() && file.isFile()) {
            try {
                strK = th.g.k(file, null, 1, null);
            } catch (Exception unused) {
                strK = null;
            }
        } else {
            strK = null;
        }
        if (strK != null) {
            JSONObject jSONObject = new JSONObject(strK);
            JSONObject jSONObject2 = jSONObject.getJSONObject("vitals");
            JSONArray jSONArray = jSONObject.getJSONArray("log");
            wh.p.d(jSONObject2);
            wh.p.d(jSONArray);
            d5 = new D5(jSONObject2, jSONArray, z6Var);
        }
        if (d5 != null) {
            this.a.add(d5);
        }
        return ih.s.a;
    }
}
