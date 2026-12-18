package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class g3 implements o3 {
    private final j3 a;
    private final vf b;
    private final pm<Integer, Integer> c;
    private final p9 d;
    private List<l3> e;

    public g3(j3 j3Var, vf vfVar, pm<Integer, Integer> pmVar, p9 p9Var) {
        wh.p.g(j3Var, "eventBaseData");
        wh.p.g(vfVar, "eventsManager");
        wh.p.g(pmVar, "eventsMapper");
        wh.p.g(p9Var, "currentTimeProvider");
        this.a = j3Var;
        this.b = vfVar;
        this.c = pmVar;
        this.d = p9Var;
        this.e = new ArrayList();
    }

    public /* synthetic */ g3(j3 j3Var, vf vfVar, pm pmVar, p9 p9Var, int i, wh.i iVar) {
        this(j3Var, vfVar, pmVar, (i & 8) != 0 ? new p9.a() : p9Var);
    }

    private final JSONObject b(List<? extends l3> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<? extends l3> it = list.iterator();
        while (it.hasNext()) {
            it.next().a(linkedHashMap);
        }
        return new JSONObject(linkedHashMap);
    }

    @Override // com.ironsource.o3
    public void a() {
        this.e.clear();
    }

    @Override // com.ironsource.o3
    public void a(int i, List<l3> list) {
        wh.p.g(list, "arrayList");
        try {
            Iterator<T> it = this.a.a().iterator();
            while (it.hasNext()) {
                list.add((l3) it.next());
            }
            Iterator<l3> it2 = this.e.iterator();
            while (it2.hasNext()) {
                list.add(it2.next());
            }
            this.b.a(new wb(this.c.a(Integer.valueOf(i)).intValue(), this.d.a(), b(list)));
        } catch (Exception e) {
            n9.d().a(e);
            System.out.println((Object) ("LogRemote | Exception: " + e.getMessage()));
        }
    }

    public final void a(List<l3> list) {
        wh.p.g(list, "<set-?>");
        this.e = list;
    }

    @Override // com.ironsource.o3
    public void a(l3... l3VarArr) {
        wh.p.g(l3VarArr, "analyticsEventEntity");
        for (l3 l3Var : l3VarArr) {
            this.e.add(l3Var);
        }
    }

    public final List<l3> b() {
        return this.e;
    }
}
