package com.fyber.inneractive.sdk.model.vast;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b implements com.fyber.inneractive.sdk.response.i {
    public String a;
    public String b;
    public final PriorityQueue d;
    public o f;
    public final PriorityQueue g;
    public final Comparator h;
    public com.fyber.inneractive.sdk.flow.endcard.j o;
    public v p;
    public final ArrayList e = new ArrayList();
    public int i = 0;
    public int j = 0;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();
    public String n = "";
    public final HashMap c = new HashMap();

    public final List a(x xVar) {
        HashMap map;
        if (xVar == null || (map = this.c) == null) {
            return null;
        }
        return (List) map.get(xVar);
    }

    public b(com.fyber.inneractive.sdk.flow.vast.g gVar, com.fyber.inneractive.sdk.flow.vast.d dVar) {
        this.d = new PriorityQueue(1, gVar);
        this.h = dVar;
        this.g = new PriorityQueue(1, dVar);
    }

    public final void a(x xVar, String str) {
        List arrayList = (List) this.c.get(xVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c.put(xVar, arrayList);
        }
        arrayList.add(str);
    }
}
