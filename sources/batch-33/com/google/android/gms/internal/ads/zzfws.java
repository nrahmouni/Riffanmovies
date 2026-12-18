package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
class zzfws extends zzfwn implements SortedSet {
    public final /* synthetic */ zzfwx zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfws(zzfwx zzfwxVar, SortedMap sortedMap) {
        super(zzfwxVar, sortedMap);
        this.zzc = zzfwxVar;
    }

    public SortedSet headSet(Object obj) {
        return new zzfws(this.zzc, zza().headMap(obj));
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new zzfws(this.zzc, zza().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new zzfws(this.zzc, zza().tailMap(obj));
    }

    public SortedMap zza() {
        return (SortedMap) this.zzd;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return zza().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return zza().firstKey();
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return zza().lastKey();
    }
}
