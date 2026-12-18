package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
class zzfwt implements Iterator {
    public final Iterator zza;
    public final Collection zzb;
    public final /* synthetic */ zzfwu zzc;

    public zzfwt(zzfwu zzfwuVar, Iterator it) {
        this.zzc = zzfwuVar;
        this.zzb = zzfwuVar.zzb;
        this.zza = it;
    }

    public zzfwt(zzfwu zzfwuVar) {
        this.zzc = zzfwuVar;
        Collection collection = zzfwuVar.zzb;
        this.zzb = collection;
        this.zza = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zza.remove();
        zzfwu zzfwuVar = this.zzc;
        zzfwuVar.zze.zzb--;
        zzfwuVar.zzc();
    }

    final void zza() {
        zzfwu zzfwuVar = this.zzc;
        zzfwuVar.zzb();
        if (zzfwuVar.zzb != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zza();
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        zza();
        return this.zza.next();
    }
}
