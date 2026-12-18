package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzegv {
    private final zzfdg zza;
    private final zzdpp zzb;
    private final zzdsc zzc;

    public zzegv(zzfdg zzfdgVar, zzdpp zzdppVar, zzdsc zzdscVar) {
        this.zza = zzfdgVar;
        this.zzb = zzdppVar;
        this.zzc = zzdscVar;
    }

    public final void zza(zzfbw zzfbwVar, zzfbt zzfbtVar, int i, zzedi zzediVar, long j) {
        zzdpo zzdpoVarZza;
        zzdsb zzdsbVarZza = this.zzc.zza();
        zzdsbVarZza.zzd(zzfbwVar);
        zzdsbVarZza.zzc(zzfbtVar);
        zzdsbVarZza.zzb("action", "adapter_status");
        zzdsbVarZza.zzb("adapter_l", String.valueOf(j));
        zzdsbVarZza.zzb("sc", Integer.toString(i));
        if (zzediVar != null) {
            zzdsbVarZza.zzb("arec", Integer.toString(zzediVar.zzb().zza));
            String strZza = this.zza.zza(zzediVar.getMessage());
            if (strZza != null) {
                zzdsbVarZza.zzb("areec", strZza);
            }
        }
        zzdpp zzdppVar = this.zzb;
        Iterator it = zzfbtVar.zzt.iterator();
        do {
            if (!it.hasNext()) {
                zzdpoVarZza = null;
                break;
            }
            zzdpoVarZza = zzdppVar.zza((String) it.next());
        } while (zzdpoVarZza == null);
        if (zzdpoVarZza != null) {
            zzdsbVarZza.zzb("ancn", zzdpoVarZza.zza);
            zzbsc zzbscVar = zzdpoVarZza.zzb;
            if (zzbscVar != null) {
                zzdsbVarZza.zzb("adapter_v", zzbscVar.toString());
            }
            zzbsc zzbscVar2 = zzdpoVarZza.zzc;
            if (zzbscVar2 != null) {
                zzdsbVarZza.zzb("adapter_sv", zzbscVar2.toString());
            }
        }
        zzdsbVarZza.zzj();
    }
}
