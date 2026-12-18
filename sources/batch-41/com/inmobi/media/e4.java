package com.inmobi.media;

import android.content.Context;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class e4 extends R1 {
    public final void a(ArrayList arrayList) {
        wh.p.g(arrayList, "eventIdList");
        if (arrayList.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size() - 1;
        for (int i = 0; i < size; i++) {
            sb.append(arrayList.get(i));
            sb.append(",");
        }
        sb.append(arrayList.get(arrayList.size() - 1));
        a("id IN (" + ((Object) sb) + ')', null);
        wh.p.f("e4", "TAG");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(String str, String str2) {
        super(str, str2);
        wh.p.g(str, "tableName");
        wh.p.g(str2, "tableSchema");
    }

    public final ArrayList b(int i) {
        wh.p.f("e4", "TAG");
        ArrayList<S1> arrayListA = R1.a(this, null, null, null, null, "ts ASC", Integer.valueOf(i), 15);
        ArrayList arrayList = new ArrayList();
        for (S1 s1 : arrayListA) {
            if (s1 != null) {
                arrayList.add(s1);
            }
        }
        return arrayList;
    }

    public final void a(long j) {
        Context contextD = Kb.d();
        if (contextD != null) {
            ConcurrentHashMap concurrentHashMap = e6.b;
            e6.a(d6.a(contextD, "batch_processing_info"), ((R1) this).a.concat("_last_batch_process"), j, false, 4, (Object) null);
        }
    }

    public final void a(int i) {
        ArrayList<S1> arrayListA = R1.a(this, null, null, null, null, "ts ASC", Integer.valueOf(i), 15);
        ArrayList<Integer> arrayList = new ArrayList();
        for (S1 s1 : arrayListA) {
            wh.p.f("e4", "TAG");
            arrayList.add(s1 != null ? Integer.valueOf(s1.c) : null);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : arrayList) {
            if (num != null) {
                arrayList2.add(num);
            }
        }
        a(arrayList2);
    }
}
