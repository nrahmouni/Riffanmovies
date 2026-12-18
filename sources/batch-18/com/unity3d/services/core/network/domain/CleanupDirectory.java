package com.unity3d.services.core.network.domain;

import ei.g;
import ih.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jh.b0;
import jh.s;
import kotlin.Pair;
import kotlin.sequences.SequencesKt___SequencesKt;
import lh.a;
import th.h;
import wh.p;

/* JADX INFO: compiled from: CleanupDirectory.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class CleanupDirectory {
    public final void invoke(File file, int i, long j) {
        List list;
        p.g(file, "directory");
        if (!(file.exists() && file.isDirectory())) {
            throw new IllegalArgumentException(("Directory does not exist or is not a directory: " + file).toString());
        }
        Object obj = null;
        g gVarP = SequencesKt___SequencesKt.p(h.q(file, null, 1, null), CleanupDirectory$invoke$cachedFiles$1.INSTANCE);
        Iterator it = gVarP.iterator();
        long length = 0;
        long length2 = 0;
        while (it.hasNext()) {
            length2 += ((File) it.next()).length();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : gVarP) {
            if (((File) obj2).lastModified() + j < jCurrentTimeMillis) {
                arrayList.add(obj2);
            } else {
                arrayList2.add(obj2);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list2 = (List) pair.component1();
        List list3 = (List) pair.component2();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            length += ((File) it2.next()).length();
        }
        long j2 = length2 - length;
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            ((File) it3.next()).delete();
        }
        long j3 = i * 1024 * 1024;
        if (j2 > j3) {
            for (Object obj3 : SequencesKt___SequencesKt.A(SequencesKt___SequencesKt.B(b0.J(list3), new Comparator() { // from class: com.unity3d.services.core.network.domain.CleanupDirectory$invoke$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return a.a(Long.valueOf(((File) t).lastModified()), Long.valueOf(((File) t2).lastModified()));
                }
            }), i.a(Long.valueOf(j2), s.h()), new vh.p<Pair<? extends Long, ? extends List<? extends File>>, File, Pair<? extends Long, ? extends List<? extends File>>>() { // from class: com.unity3d.services.core.network.domain.CleanupDirectory$invoke$additionalFiles$2
                public final Pair<Long, List<File>> invoke(Pair<Long, ? extends List<? extends File>> pair2, File file2) {
                    p.g(pair2, "<name for destructuring parameter 0>");
                    p.g(file2, "file");
                    return i.a(Long.valueOf(((Number) pair2.component1()).longValue() - file2.length()), b0.o0((List) pair2.component2(), file2));
                }
            })) {
                if (((Number) ((Pair) obj3).component1()).longValue() <= j3) {
                    obj = obj3;
                    break;
                }
            }
            Pair pair2 = (Pair) obj;
            if (pair2 != null && (list = (List) pair2.component2()) != null) {
                list3 = list;
            }
            Iterator it4 = list3.iterator();
            while (it4.hasNext()) {
                ((File) it4.next()).delete();
            }
        }
    }
}
