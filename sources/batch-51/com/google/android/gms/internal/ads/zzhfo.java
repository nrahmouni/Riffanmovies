package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzhfo implements Iterator {
    public int zza = 0;
    public final /* synthetic */ zzhfp zzb;

    public zzhfo(zzhfp zzhfpVar) {
        this.zzb = zzhfpVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.zza;
        zzhfp zzhfpVar = this.zzb;
        return i < zzhfpVar.zza.size() || zzhfpVar.zzb.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.zza;
        zzhfp zzhfpVar = this.zzb;
        List list = zzhfpVar.zza;
        if (i >= list.size()) {
            list.add(zzhfpVar.zzb.next());
            return next();
        }
        int i2 = this.zza;
        this.zza = i2 + 1;
        return list.get(i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
