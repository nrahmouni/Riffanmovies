package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzevq implements zzetu {
    public zzevq(zzbze zzbzeVar, zzgdm zzgdmVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final int zza() {
        return 47;
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final o5.i zzb() {
        final o5.i iVarZzh = zzgdb.zzh(null);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfY)).booleanValue()) {
            iVarZzh = zzgdb.zzh(null);
        }
        final o5.i iVarZzh2 = zzgdb.zzh(null);
        return zzgdb.zzc(new o5.i[]{iVarZzh, iVarZzh2}).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzevp
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new zzevr((String) iVarZzh.get(), (String) iVarZzh2.get());
            }
        }, zzcad.zza);
    }
}
