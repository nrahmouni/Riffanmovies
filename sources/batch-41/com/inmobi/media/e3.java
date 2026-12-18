package com.inmobi.media;

import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class e3 {
    public static JSONArray a(d3 d3Var, List list) {
        wh.p.g(d3Var, "it");
        wh.p.g(list, "skipList");
        JSONArray jSONArray = new JSONArray();
        List list2 = d3.j;
        wh.p.g("ac", "key");
        wh.p.g(list, "skipList");
        if (!list.contains("ac")) {
            jSONArray.put(d3Var.a);
        }
        wh.p.g("bid", "key");
        wh.p.g(list, "skipList");
        if (!list.contains("bid")) {
            jSONArray.put(d3Var.b);
        }
        wh.p.g("its", "key");
        wh.p.g(list, "skipList");
        if (!list.contains("its")) {
            jSONArray.put(d3Var.c);
        }
        wh.p.g("vtm", "key");
        wh.p.g(list, "skipList");
        if (!list.contains("vtm")) {
            jSONArray.put(d3Var.d);
        }
        wh.p.g("plid", "key");
        wh.p.g(list, "skipList");
        if (!list.contains("plid")) {
            jSONArray.put(d3Var.e);
        }
        wh.p.g("catid", "key");
        wh.p.g(list, "skipList");
        if (!list.contains("catid")) {
            jSONArray.put(d3Var.f);
        }
        wh.p.g("hcd", "key");
        wh.p.g(list, "skipList");
        if (!list.contains("hcd")) {
            jSONArray.put(d3Var.g);
        }
        wh.p.g("hsv", "key");
        wh.p.g(list, "skipList");
        if (!list.contains("hsv")) {
            jSONArray.put(d3Var.h);
        }
        wh.p.g("hcv", "key");
        wh.p.g(list, "skipList");
        if (!list.contains("hcv")) {
            jSONArray.put(d3Var.i);
        }
        return jSONArray;
    }
}
