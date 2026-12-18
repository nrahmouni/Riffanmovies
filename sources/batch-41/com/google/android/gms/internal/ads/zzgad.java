package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzgad extends zzgac implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) ((zzfxd) this).zza).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = ((zzfxd) this).zza.iterator();
        it.getClass();
        zzfvf zzfvfVar = ((zzfxd) this).zzb;
        zzfvfVar.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (zzfvfVar.zza(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new zzgad(((SortedSet) ((zzfxd) this).zza).headSet(obj), ((zzfxd) this).zzb);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) ((zzfxd) this).zza;
        while (true) {
            zzfvf zzfvfVar = ((zzfxd) this).zzb;
            Object objLast = sortedSetHeadSet.last();
            if (zzfvfVar.zza(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new zzgad(((SortedSet) ((zzfxd) this).zza).subSet(obj, obj2), ((zzfxd) this).zzb);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new zzgad(((SortedSet) ((zzfxd) this).zza).tailSet(obj), ((zzfxd) this).zzb);
    }

    public zzgad(SortedSet sortedSet, zzfvf zzfvfVar) {
        super(sortedSet, zzfvfVar);
    }
}
