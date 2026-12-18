package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfga {
    public final /* synthetic */ zzfgk zza;
    private final Object zzb;
    private final List zzc;

    public /* synthetic */ zzfga(zzfgk zzfgkVar, Object obj, List list, zzfgj zzfgjVar) {
        this.zza = zzfgkVar;
        this.zzb = obj;
        this.zzc = list;
    }

    public final zzfgi zza(Callable callable) {
        List list = this.zzc;
        zzgcz zzgczVarZzb = zzgdb.zzb(list);
        o5.i iVarZza = zzgczVarZzb.zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzffz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return null;
            }
        }, zzcad.zzg);
        zzfgk zzfgkVar = this.zza;
        return new zzfgi(zzfgkVar, this.zzb, iVarZza, list, zzgczVarZzb.zza(callable, zzfgkVar.zzb));
    }
}
