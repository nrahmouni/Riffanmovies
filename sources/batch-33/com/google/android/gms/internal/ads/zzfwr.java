package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
class zzfwr extends zzfwk implements SortedMap {
    public SortedSet zzd;
    public final /* synthetic */ zzfwx zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfwr(zzfwx zzfwxVar, SortedMap sortedMap) {
        super(zzfwxVar, sortedMap);
        this.zze = zzfwxVar;
    }

    public SortedMap headMap(Object obj) {
        return new zzfwr(this.zze, zzf().headMap(obj));
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new zzfwr(this.zze, zzf().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new zzfwr(this.zze, zzf().tailMap(obj));
    }

    public SortedMap zzf() {
        return (SortedMap) ((zzfwk) this).zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfzb
    /* JADX INFO: renamed from: zzg, reason: from bridge method before code generation */
    public SortedSet zze() {
        return new zzfws(this.zze, zzf());
    }

    @Override // com.google.android.gms.internal.ads.zzfwk, com.google.android.gms.internal.ads.zzfzb, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: zzh, reason: from bridge method before code generation */
    public SortedSet keySet() {
        SortedSet sortedSet = this.zzd;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetZze = zze();
        this.zzd = sortedSetZze;
        return sortedSetZze;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return zzf().comparator();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return zzf().firstKey();
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return zzf().lastKey();
    }
}
