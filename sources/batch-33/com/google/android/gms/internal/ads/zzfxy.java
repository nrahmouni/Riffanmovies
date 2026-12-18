package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
class zzfxy extends zzfxz {
    public Object[] zza;
    public int zzb;
    public boolean zzc;

    @Override // com.google.android.gms.internal.ads.zzfxz
    public /* bridge */ /* synthetic */ zzfxz zzb(Object obj) {
        throw null;
    }

    public final void zzd(Object[] objArr, int i) {
        zzfzp.zzb(objArr, 2);
        zzf(2);
        System.arraycopy(objArr, 0, this.zza, this.zzb, 2);
        this.zzb += 2;
    }

    private final void zzf(int i) {
        int length = this.zza.length;
        int iZze = zzfxz.zze(length, this.zzb + i);
        if (iZze > length || this.zzc) {
            this.zza = Arrays.copyOf(this.zza, iZze);
            this.zzc = false;
        }
    }

    public final zzfxz zzc(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            zzf(collection.size());
            if (collection instanceof zzfya) {
                this.zzb = ((zzfya) collection).zza(this.zza, this.zzb);
                return this;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzb(it.next());
        }
        return this;
    }

    public zzfxy(int i) {
        zzfxc.zza(i, "initialCapacity");
        this.zza = new Object[i];
        this.zzb = 0;
    }

    public final zzfxy zza(Object obj) {
        obj.getClass();
        zzf(1);
        Object[] objArr = this.zza;
        int i = this.zzb;
        this.zzb = i + 1;
        objArr[i] = obj;
        return this;
    }
}
