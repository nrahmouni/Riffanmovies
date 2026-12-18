package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzfwi extends zzfyy {
    public final /* synthetic */ zzfwk zza;

    @Override // com.google.android.gms.internal.ads.zzfyy
    public final Map zza() {
        return this.zza;
    }

    public zzfwi(zzfwk zzfwkVar) {
        this.zza = zzfwkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfyy, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return zzfxe.zza(this.zza.zza.entrySet(), obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzfwj(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfyy, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        zzfwk zzfwkVar = this.zza;
        zzfwx.zzo(zzfwkVar.zzb, entry.getKey());
        return true;
    }
}
